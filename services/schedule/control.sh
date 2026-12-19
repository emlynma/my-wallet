#!/usr/bin/env bash
# Description: control.sh start stop restart status
# Usage: ./control.sh {start|stop|restart|status} [profile]
# Author: emlyn ma

set -euo pipefail

cd "$(dirname "${0}")"

app=schedule

app_dir="$(pwd)"
app_jar="${app}.jar"
app_pid_file="${app_dir}/var/${app}.pid"
app_env_file="${app_dir}/var/${app}.env"
app_log_file="${app_dir}/log/console.log"

function usage() {
  echo "Usage: ${0##*/} {start|stop|restart|status} [profile]"
}

function is_app_process() {
  local pid="${1}"
  [[ "${pid}" =~ ^[0-9]+$ ]] || return 1
  kill -0 "${pid}" >/dev/null 2>&1 || return 1
  local cmd
  cmd=$(ps -p "${pid}" -o command= 2>/dev/null || true)
  [[ "${cmd}" == *java* && "${cmd}" == *"-jar ${app_jar}"* ]]
}

# 输出当前进程 pid，未运行时输出空字符串；始终返回 0，避免 set -e 误伤
function get_pid() {
  local pid=""
  # 优先读取 pid 文件，并校验该 pid 确实属于本服务
  if [[ -f "${app_pid_file}" ]]; then
    pid=$(<"${app_pid_file}")
    if is_app_process "${pid}"; then
      echo "${pid}"
      return 0
    fi
  fi
  # 兜底按命令行查找
  pid=$(pgrep -f -- "-jar ${app_jar}" | head -n 1 || true)
  if is_app_process "${pid}"; then
    echo "${pid}"
  fi
  return 0
}

function is_running() {
  [[ -n "$(get_pid)" ]]
}

function start() {
  local env="${1:-dev}"
  local pid
  pid=$(get_pid)
  if [[ -n "${pid}" ]]; then
    echo "${app} is already running (pid ${pid})"
    return 0
  fi

  if [[ ! -f "${app_jar}" ]]; then
    echo "${app_jar} not found in ${app_dir}, please build first" >&2
    return 1
  fi

  local app_cmd
  app_cmd="$(command -v java || true)"
  if [[ -z "${app_cmd}" ]]; then
    echo "java not found in PATH" >&2
    return 1
  fi

  mkdir -p log var

  echo "starting ${app} with profile: ${env} ..."
  nohup "${app_cmd}" -jar "${app_jar}" --spring.profiles.active="${env}" >> "${app_log_file}" 2>&1 &
  pid=$!
  echo "${pid}" > "${app_pid_file}"
  echo "${env}" > "${app_env_file}"

  # 等待进程启动
  sleep 1
  if is_app_process "${pid}"; then
    echo "${app} started successfully (pid ${pid})"
    return 0
  fi

  rm -f "${app_pid_file}" "${app_env_file}"
  echo "${app} failed to start, last log:" >&2
  tail -n 20 "${app_log_file}" 2>/dev/null >&2 || true
  return 1
}

function stop() {
  local pid
  pid=$(get_pid)
  if [[ -z "${pid}" ]]; then
    rm -f "${app_pid_file}" "${app_env_file}"
    echo "${app} is already stopped"
    return 0
  fi

  echo "stopping ${app} (pid ${pid}) ..."
  kill -15 "${pid}" >/dev/null 2>&1 || true

  local i
  for ((i = 0; i < 30; i++)); do
    if ! kill -0 "${pid}" >/dev/null 2>&1; then
      rm -f "${app_pid_file}" "${app_env_file}"
      echo "${app} stopped successfully"
      return 0
    fi
    sleep 1
  done

  echo "graceful shutdown timeout, forcing stop..."
  kill -9 "${pid}" >/dev/null 2>&1 || true
  rm -f "${app_pid_file}" "${app_env_file}"
  echo "${app} has been forcefully stopped"
}

function restart() {
  stop
  start "${1:-dev}"
}

function status() {
  local pid
  pid=$(get_pid)
  if [[ -z "${pid}" ]]; then
    echo "${app} is stopped"
    return 0
  fi
  local env="unknown"
  if [[ -f "${app_env_file}" ]]; then
    env=$(<"${app_env_file}")
  fi
  echo "${app} is running"
  echo "pid is ${pid}"
  echo "env is ${env}"
}

case "${1:-}" in
  start)
    start "${2:-dev}"
    ;;
  stop)
    stop
    ;;
  restart)
    restart "${2:-dev}"
    ;;
  status)
    status
    ;;
  *)
    usage
    exit 1
    ;;
esac

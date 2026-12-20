package emlyn.ma.wallet.data;

import com.baomidou.mybatisplus.autoconfigure.MybatisPlusAutoConfiguration;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

@AutoConfiguration(before = MybatisPlusAutoConfiguration.class)
@MapperScan("emlyn.ma.wallet.data.mapper")
@ComponentScan(
        basePackages = "emlyn.ma.wallet.data",
        excludeFilters = @ComponentScan.Filter(type = FilterType.ANNOTATION, classes = AutoConfiguration.class)
)
public class DataAutoConfiguration {}
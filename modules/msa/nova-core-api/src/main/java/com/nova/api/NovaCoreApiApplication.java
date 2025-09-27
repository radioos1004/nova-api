package com.nova.api;

//import com.nova.db.config.NovaDbAutoConfiguration;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;

@SpringBootApplication
//@MapperScan("com.nova.domain.mapper") // <-- 이 어노테이션을 추가하세요!
//@Import(NovaDbAutoConfiguration.class) // 직접 import
@ComponentScan(basePackages = "com.nova") // 모든 nova 패키지를 스캔하도록 설정
public class NovaCoreApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(NovaCoreApiApplication.class, args);
	}

}

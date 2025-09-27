package com.nova.db.config;


import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.mybatis.spring.boot.autoconfigure.ConfigurationCustomizer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
//import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.env.Environment;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
@MapperScan(basePackages = "com.nova.domain.mapper", sqlSessionFactoryRef = "sqlSessionFactory")
public class DatabaseConfig {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseConfig.class);
    //private final DataSourceProperties dataSourceProperties;

    //private final Environment env;

    //public DatabaseConfig(Environment env,DataSourceProperties dataSourceProperties) {
    //    this.env = env;
    //    this.dataSourceProperties = dataSourceProperties;
    //}
    @Bean
    //@Primary
    @ConditionalOnMissingBean(DataSource.class)
    //@ConfigurationProperties(prefix = "spring.datasource")
    public DataSource dataSource(DataSourceProperties dataSourceProperties) {
        /*
        logger.info("=== DATASOURCE CREATION WITH PROPERTIES ===");
        logger.info("=== URL: {} ===", dataSourceProperties.getUrl());

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(dataSourceProperties.getUrl());
        config.setUsername(dataSourceProperties.getUsername());
        config.setPassword(dataSourceProperties.getPassword());
        config.setDriverClassName(dataSourceProperties.getDriverClassName());

        return new HikariDataSource(config);
        */

        logger.info("DataSource bean created using DataSourceProperties.");
        logger.info("=== Properties - URL: {}, User: {} ===",
                        dataSourceProperties.getUrl(), dataSourceProperties.getUsername());

        return DataSourceBuilder.create()
                        .url(dataSourceProperties.getUrl())
                        .username(dataSourceProperties.getUsername())
                        .password(dataSourceProperties.getPassword())
                        .driverClassName(dataSourceProperties.getDriverClassName())
                        .build();


    }

    @Bean
    public SqlSessionFactory sqlSessionFactory(DataSource dataSource) throws Exception {

        logger.info("sqlSessionFactory bean created");
        SqlSessionFactoryBean sessionFactory = new SqlSessionFactoryBean();
        sessionFactory.setDataSource(dataSource);
        sessionFactory.setMapperLocations(
                        new PathMatchingResourcePatternResolver()
                                        .getResources("classpath:mapper/**/*.xml")
        );

        org.apache.ibatis.session.Configuration configuration = new org.apache.ibatis.session.Configuration();
        configuration.setCacheEnabled(true); // 2nd level cache 활성화
        configuration.setLazyLoadingEnabled(true); // 지연 로딩
        configuration.setAggressiveLazyLoading(false);
        configuration.setMultipleResultSetsEnabled(true);
        configuration.setUseColumnLabel(true);
        configuration.setUseGeneratedKeys(false);
        configuration.setDefaultExecutorType(ExecutorType.SIMPLE);
        configuration.setDefaultStatementTimeout(25); // 25초 타임아웃
        configuration.setMapUnderscoreToCamelCase(true); // 매우 유용!

        // 보안 설정 - SQL Injection 방지를 위한 설정
        configuration.setSafeRowBoundsEnabled(true);
        configuration.setSafeResultHandlerEnabled(true);

        sessionFactory.setConfiguration(configuration);

        sessionFactory.setConfiguration(configuration);

        return sessionFactory.getObject();
    }

    // 트랜잭션 관리자 추가
    @Bean
    public PlatformTransactionManager transactionManager(DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }

    // 추가 설정만 수동으로 구성
    @Configuration
    public class AdditionalMyBatisConfig {

        @Bean
        public ConfigurationCustomizer configurationCustomizer() {
            return configuration -> {
                configuration.setLazyLoadingEnabled(true);
                configuration.setAggressiveLazyLoading(false);
            };
        }
    }
}

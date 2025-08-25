package com.example.api.limepiece.database;

import com.example.api.auth.database.RoutingDataSource;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.LazyConnectionDataSourceProxy;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = {"com.example.api.limepiece.rep.jpa"},
        entityManagerFactoryRef = "limepieceEntityManagerFactory",
        transactionManagerRef = "limepieceTransactionManager"
)
public class LimePieceConfig {
    @Bean
    @ConfigurationProperties("database.datasource.limepiece.master")
    public DataSourceProperties limepieceMasterDatasourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    @ConfigurationProperties("database.datasource.limepiece.master.configure")
    public DataSource limepieceMasterDatasource() {
        return limepieceMasterDatasourceProperties()
                .initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }
    @Bean
    @ConfigurationProperties("database.datasource.limepiece.slave1")
    public DataSourceProperties limepieceSlave1DatasourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    @ConfigurationProperties("database.datasource.limepiece.slave1.configure")
    public DataSource limepieceSlave1Datasource() {
        return limepieceSlave1DatasourceProperties()
                .initializeDataSourceBuilder()
                .type(HikariDataSource.class)
                .build();
    }

    @Bean(name = "limepieceEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean limepieceEntityManagerFactory(
            EntityManagerFactoryBuilder builder,
            @Qualifier("limepieceMasterDatasource") DataSource masterDataSource,
            @Qualifier("limepieceSlave1Datasource") DataSource slave1DataSource
    ) {
        RoutingDataSource routingDataSource = new RoutingDataSource();
        Map<Object, Object> datasourceMap = new HashMap<Object, Object>() {
            {
                put("master", masterDataSource);
                put("slave", slave1DataSource);
            }
        };

        routingDataSource.setTargetDataSources(datasourceMap);
        routingDataSource.setDefaultTargetDataSource(masterDataSource);
        routingDataSource.afterPropertiesSet();

        HashMap<String, Object> properties = new HashMap<>();
        properties.put("hibernate.hbm2ddl.auto", "validate");
        properties.put("hibernate.dialect", "org.hibernate.dialect.MySQL5InnoDBDialect");
        properties.put("hibernate.default_batch_fetch_size", 1000);
        properties.put("hibernate.show_sql", true);
        properties.put("hibernate.format_sql", true);
        properties.put("hibernate.use_sql_comments", true);

        return builder
                .dataSource(new LazyConnectionDataSourceProxy(routingDataSource))
                .packages("com.example.api.limepiece.rep.jpa", "com.example.api.auth.rep.jpa")
                .properties(properties)
                .persistenceUnit("limepieceEntityManager")
                .build();
    }

    @Bean(name = "limepieceTransactionManager")
    public PlatformTransactionManager limepieceTransactionManager(
            final @Qualifier("limepieceEntityManagerFactory") LocalContainerEntityManagerFactoryBean localContainerEntityManagerFactoryBean
    ) {
        return new JpaTransactionManager(localContainerEntityManagerFactoryBean.getObject());
    }
}
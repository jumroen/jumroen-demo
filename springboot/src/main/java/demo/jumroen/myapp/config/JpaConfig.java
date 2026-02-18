package demo.jumroen.myapp.config;

import org.springframework.context.annotation.Configuration;

import demo.jumroen.myapp.common.DynamicQueryHelper;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;

@Configuration
public class JpaConfig {
    @PersistenceUnit
    private EntityManagerFactory emf;

    @PostConstruct
    public void init() {
    	System.out.println("JpaConfig.init() Initializing DynamicQueryHelper with EntityManagerFactory");
        DynamicQueryHelper.init(emf);
    }
}

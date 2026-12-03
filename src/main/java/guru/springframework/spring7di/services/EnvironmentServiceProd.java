package guru.springframework.spring7di.services;


import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("prod_env")
@Service("env")
public class EnvironmentServiceProd implements EnvironmentService {
    @Override
    public String getEnv() {
        return "prod";
    }
}

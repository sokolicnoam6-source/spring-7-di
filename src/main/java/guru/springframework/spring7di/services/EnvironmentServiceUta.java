package guru.springframework.spring7di.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("uta_env")
@Service("env")
public class EnvironmentServiceUta implements EnvironmentService {
    @Override
    public String getEnv() {
        return "uta";
    }
}

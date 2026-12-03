package guru.springframework.spring7di.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("qa_env")
@Service("env")
public class EnvironmentServiceQa implements EnvironmentService {
    @Override
    public String getEnv() {
        return "qa";
    }
}

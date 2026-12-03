package guru.springframework.spring7di.services;

import org.springframework.stereotype.Service;

@Service
public interface EnvironmentService {
    String getEnv();
}
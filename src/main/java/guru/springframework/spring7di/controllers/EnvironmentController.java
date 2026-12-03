package guru.springframework.spring7di.controllers;

import guru.springframework.spring7di.services.EnvironmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;

@Controller
public class EnvironmentController {

    private final EnvironmentService environmentService;

    public EnvironmentController(EnvironmentService environmentService) {
        this.environmentService = environmentService;
    }
     public String getEnvironment() {
        return "you are in " + environmentService.getEnv() +" env";
     }
}

package guru.springframework.spring7di.controllers.Environment;

import guru.springframework.spring7di.controllers.EnvironmentController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles({"prod_env", "EN"})
@SpringBootTest
class EnvironmentControllerProdTest {

    @Autowired
    EnvironmentController environmentController;

    @Test
    void sayEnv(){
        System.out.println(environmentController.getEnvironment());

    }
}
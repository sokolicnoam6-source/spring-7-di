package guru.springframework.spring7di.services;

import org.springframework.stereotype.Service;

@Service("propertyGreetingService")
public class GreetingServicePropertyInjection implements GreetingService{
    @Override
    public String sayGreeting() {
        return "friends dont let friends to property injection!!!";
    }
}

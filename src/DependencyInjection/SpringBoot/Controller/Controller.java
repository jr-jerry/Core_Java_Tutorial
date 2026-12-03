package DependencyInjection.SpringBoot.Controller;

import DependencyInjection.SpringBoot.Service.Service;

public class Controller {
    private Service service;
    public Controller(Service service) {
        this.service = service;
    }
}

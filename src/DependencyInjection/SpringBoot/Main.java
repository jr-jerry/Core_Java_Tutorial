package DependencyInjection.SpringBoot;

import DependencyInjection.SpringBoot.Controller.Controller;
import DependencyInjection.SpringBoot.Service.Service;

public class Main {
    static void main(String[] args) {
        Service service = new Service();
        Controller controller = new Controller(service);
    }
}

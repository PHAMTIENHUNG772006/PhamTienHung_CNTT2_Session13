package Session2.lession2.model;

import java.util.ArrayList;
import java.util.List;

public class PatientService {
    private int id;
    private String name;
    private List<Service> services = new ArrayList<>();

    public PatientService() {
    }

    public PatientService(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addService(Service service) {
        if (service != null) {
            services.add(service);
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Service> getServices() {
        return services;
    }

    @Override
    public String toString() {
        return "PatientService{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", services=" + services +
                '}';
    }
}

package cl.pfequipo1.proyecto_final.config;

import cl.pfequipo1.proyecto_final.entity.Company;
import cl.pfequipo1.proyecto_final.entity.Location;
import cl.pfequipo1.proyecto_final.entity.Sensor;
import cl.pfequipo1.proyecto_final.repository.CompanyRepository;
import cl.pfequipo1.proyecto_final.repository.LocationRepository;
import cl.pfequipo1.proyecto_final.repository.SensorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class DemoDataInitializer implements CommandLineRunner {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private LocationRepository locationRepository;

    @Autowired
    private SensorRepository sensorRepository;

    @Override
    public void run(String... args) {

        // Verificamos si ya existe la company demo
        if (!companyRepository.existsByCompanyName("Demo Mining Company")) {

            System.out.println("=== CREANDO DATOS DEMO ===");

            // Crear Company
            Company company = Company.builder()
                    .companyName("Demo Mining Company")
                    .companyApiKey(UUID.randomUUID().toString())
                    .build();

            company = companyRepository.save(company);

            // Crear Location
            Location location = Location.builder()
                    .company(company)
                    .locationName("Zona Norte Mina")
                    .locationCountry("Chile")
                    .locationCity("Antofagasta")
                    .locationMeta("Ubicación de prueba para demo")
                    .build();

            location = locationRepository.save(location);

            //  Crear Sensor
            Sensor sensor = Sensor.builder()
                    .location(location)
                    .sensorName("Sensor Temperatura Demo")
                    .sensorCategory("TEMPERATURE")
                    .sensorMeta("Sensor demo para pruebas")
                    .sensorApiKey(UUID.randomUUID().toString())
                    .build();

            sensor = sensorRepository.save(sensor);

            System.out.println("=== DATOS DEMO CREADOS ===");
            System.out.println("Company API Key: " + company.getCompanyApiKey());
            System.out.println("Sensor API Key: " + sensor.getSensorApiKey());
            System.out.println("==========================");

        } else {
            System.out.println("Datos demo ya existen. No se crean nuevamente.");
        }
    }
}
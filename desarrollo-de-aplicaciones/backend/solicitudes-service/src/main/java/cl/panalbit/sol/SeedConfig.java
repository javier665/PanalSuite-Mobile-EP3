package cl.panalbit.sol;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration public class SeedConfig {
 @Bean CommandLineRunner seed(SolicitudRepository repo){return args->{if(repo.count()==0){
  Solicitud a=new Solicitud();a.setTitle("Terminal POS sin conexión");a.setDescription("Equipo de caja sin conectividad.");a.setCategory("Infraestructura");a.setPriority("Alta");a.setStatus(Status.IN_PROGRESS);a.setBranch("Farmacia Providencia");a.setAssignee("María Soto");repo.save(a);
  Solicitud b=new Solicitud();b.setTitle("Reposición de insumos");b.setDescription("Reposición requerida para la operación.");b.setCategory("Operaciones");b.setPriority("Media");b.setStatus(Status.NEW);b.setBranch("Tienda Alameda");b.setAssignee("Carlos Vega");repo.save(b);
  Solicitud c=new Solicitud();c.setTitle("Acceso a reporte de ventas");c.setDescription("Permiso habilitado para el usuario.");c.setCategory("Soporte interno");c.setPriority("Baja");c.setStatus(Status.RESOLVED);c.setBranch("Casa matriz");c.setAssignee("Ana Pérez");repo.save(c);
 }};}}

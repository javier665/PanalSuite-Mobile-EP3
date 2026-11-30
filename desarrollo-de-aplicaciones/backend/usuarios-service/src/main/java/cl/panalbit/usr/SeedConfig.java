package cl.panalbit.usr;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration public class SeedConfig {
 @Bean CommandLineRunner seed(UsuarioRepository repo){return args->{if(repo.count()==0){
  repo.save(user("María Soto","Resolutor","maria@panalbit.cl"));
  repo.save(user("Carlos Vega","Resolutor","carlos@panalbit.cl"));
  repo.save(user("Ana Pérez","Supervisor","ana@panalbit.cl"));
 }};}
 private Usuario user(String n,String r,String e){Usuario u=new Usuario();u.setName(n);u.setRole(r);u.setEmail(e);return u;}
}

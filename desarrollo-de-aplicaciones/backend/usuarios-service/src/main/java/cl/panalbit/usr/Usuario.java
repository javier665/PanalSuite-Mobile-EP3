package cl.panalbit.usr;
import jakarta.persistence.*;
@Entity
public class Usuario {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
 private String name; private String role; private String email;
 public Usuario() {}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getRole(){return role;} public void setRole(String v){role=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
}

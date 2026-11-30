package cl.panalbit.sol;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/solicitudes")
@CrossOrigin(origins="*")
public class SolicitudController {
 private final SolicitudRepository repo;
 public SolicitudController(SolicitudRepository repo){this.repo=repo;}
 @GetMapping public List<Solicitud> all(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Solicitud> get(@PathVariable Long id){return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @PostMapping public Solicitud create(@RequestBody Solicitud s){if(s.getStatus()==null)s.setStatus(Status.NEW);return repo.save(s);}
 @PutMapping("/{id}") public ResponseEntity<Solicitud> update(@PathVariable Long id,@RequestBody Solicitud in){return repo.findById(id).map(s->{s.setTitle(in.getTitle());s.setDescription(in.getDescription());s.setCategory(in.getCategory());s.setPriority(in.getPriority());s.setStatus(in.getStatus());s.setBranch(in.getBranch());s.setAssignee(in.getAssignee());return ResponseEntity.ok(repo.save(s));}).orElse(ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();}
}
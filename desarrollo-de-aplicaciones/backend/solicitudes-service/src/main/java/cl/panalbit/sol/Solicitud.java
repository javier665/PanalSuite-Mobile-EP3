package cl.panalbit.sol;
import jakarta.persistence.*;
@Entity
public class Solicitud {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
 private String title; private String description; private String category; private String priority;
 @Enumerated(EnumType.STRING) private Status status; private String branch; private String assignee;
 public Solicitud() {}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getPriority(){return priority;} public void setPriority(String v){priority=v;}
 public Status getStatus(){return status;} public void setStatus(Status v){status=v;}
 public String getBranch(){return branch;} public void setBranch(String v){branch=v;}
 public String getAssignee(){return assignee;} public void setAssignee(String v){assignee=v;}
}

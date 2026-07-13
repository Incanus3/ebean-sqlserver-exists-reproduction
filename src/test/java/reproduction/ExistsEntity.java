package reproduction;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "exists_reproduction")
public class ExistsEntity {
  @Id private long id;
  public ExistsEntity() {}
}
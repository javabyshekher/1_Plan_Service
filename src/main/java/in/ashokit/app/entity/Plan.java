package in.ashokit.app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "plan_details")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Plan {
    @Id
    private String id;
    private String description;
    private String validity;
}

package demo.jumroen.myapp.auth;

import java.util.UUID;

import jakarta.persistence.*;

@Entity
@Table(name = "MyRole")
public class Role {

    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private String objectId;   // PK

    @Column(unique = true, nullable = false)
    private String name;    // เช่น ADMIN, USER

	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
    @PrePersist
    public void generateId() {
        if (this.objectId == null) {
            this.objectId = UUID.randomUUID().toString().replace("-", "");
        }
    }	
}

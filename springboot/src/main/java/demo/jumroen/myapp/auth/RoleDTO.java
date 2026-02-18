package demo.jumroen.myapp.auth;

public class RoleDTO {

	private String objectId;
    private String name;
    
	public RoleDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
    public RoleDTO(String objectId, String name) {
		super();
		this.objectId = objectId;
		this.name = name;
	}
    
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
}

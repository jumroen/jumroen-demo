package demo.jumroen.myapp.auth;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.ZoneId;

/*
 CREATE TABLE UserSession (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    sessionId VARCHAR(255) NOT NULL UNIQUE,
    userName varchar(256) NOT NULL,
    activeCompany VARCHAR(256),
    status VARCHAR(50),
    createdTime TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updatedTime TIMESTAMP DEFAULT CURRENT_TIMESTAMP 
);

 */
@Entity
@Table(name = "UserSession")
public class UserSession {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "sessionId", nullable = false, unique = true)
	private String sessionId;

	@Column(name = "userName", nullable = false)
	private String userName;

	@Column(name = "activeCompany")
	private String activeCompany;

	@Column(name = "status")
	private String status;

	@Column(name = "createdTime", updatable = false)
	private LocalDateTime createdTime = LocalDateTime.now(ZoneId.systemDefault());

	@Column(name = "updatedTime")
	private LocalDateTime updatedTime = LocalDateTime.now(ZoneId.systemDefault());

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSessionId() {
		return sessionId;
	}

	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getActiveCompany() {
		return activeCompany;
	}

	public void setActiveCompany(String activeCompany) {
		this.activeCompany = activeCompany;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getCreatedTime() {
		return createdTime;
	}

	public void setCreatedTime(LocalDateTime createdTime) {
		this.createdTime = createdTime;
	}

	public LocalDateTime getUpdatedTime() {
		return updatedTime;
	}

	public void setUpdatedTime(LocalDateTime updatedTime) {
		this.updatedTime = updatedTime;
	}

}

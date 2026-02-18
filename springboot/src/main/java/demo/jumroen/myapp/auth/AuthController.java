package demo.jumroen.myapp.auth;

import java.time.LocalDateTime;
import java.time.ZoneId;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final UserSessionService sessionService;

	public AuthController(UserSessionService sessionService) {
		this.sessionService = sessionService;
	}

	// 🚪 Logout = just delete server record (client must discard JWT itself)
	@PostMapping("/logout")
	public void logout(Authentication authentication) {
		
		System.out.println("AuthController.logout() pass1");
		
		if (authentication != null && authentication.getPrincipal() instanceof Jwt jwt) {
			//String jwtId = jwt.getId(); // unique JWT id (jti)
			String jwtClaimSid = jwt.getClaim("sid"); // session ID (per device)			
			String userName = jwt.getClaimAsString("preferred_username"); // Keycloak standard claim
			System.out.println("AuthController.logout() pass2 jwtClaimSid=" + jwtClaimSid + " userName=" + userName);
			sessionService.removeSession(jwtClaimSid);
		}
		System.out.println("AuthController.logout() pass3");
	}

	// 👤 Get current session info
	@GetMapping("/session/me")
	public UserSession currentSession(Authentication authentication) {
		System.out.println("AuthController.currentSession() pass1");
		if (authentication != null && authentication.getPrincipal() instanceof Jwt jwt) {
			//String jwtId = jwt.getId();
            //String jwtSubject = jwt.getSubject(); // sub claim
            String jwtClaimSid = jwt.getClaim("sid"); // session ID (per device)			
			String userName = jwt.getClaimAsString("preferred_username"); // Keycloak standard claim			
			System.out.println("AuthController.currentSession() pass2 userName=" + userName + " jwtClaimSid=" + jwtClaimSid);
			return sessionService.getSessionById(jwtClaimSid);
		}
		System.out.println("AuthController.currentSession() pass3");
		return null;
	}

	// 🆕 Create/Update session (called after login)
	@PostMapping("/session")
	public UserSession createSession(Authentication authentication) {
		System.out.println("AuthController.createSession() pass1");
		if (authentication != null && authentication.getPrincipal() instanceof Jwt jwt) {
			
			//String jwtId = jwt.getId();
           // String jwtSubject = jwt.getSubject(); // sub claim
            String jwtClaimSid = jwt.getClaim("sid"); // session ID (per device)			
			String userName = jwt.getClaimAsString("preferred_username"); // Keycloak standard claim
			
			System.out.println("AuthController.createSession() pass2 userName=" + userName + " jwtClaimSid=" + jwtClaimSid);
			return sessionService.createOrUpdateSession(jwtClaimSid, userName);
		}
		System.out.println("AuthController.createSession() pass3");
		throw new RuntimeException("No authentication available");
	}

	// 🔄 Refresh session
	@PostMapping("/session/refresh")
	public void refreshSession(Authentication authentication) {
		
		System.out.println("AuthController.refreshSession() pass1");
		if (authentication != null && authentication.getPrincipal() instanceof Jwt jwt) {
			//String jwtId = jwt.getId();
            //String jwtSubject = jwt.getSubject(); // sub claim
            String jwtClaimSid = jwt.getClaim("sid"); // session ID (per device)			
			String userName = jwt.getClaimAsString("preferred_username"); // Keycloak standard claim
			
			System.out.println("AuthController.refreshSession() pass2 userName=" + userName + " jwtClaimSid=" + jwtClaimSid);
			UserSession session = sessionService.getSessionById(jwtClaimSid);
			if (session != null) {
				session.setUpdatedTime(LocalDateTime.now(ZoneId.systemDefault()));
				sessionService.save(session);
			} else {
				// If missing, recreate
				sessionService.createOrUpdateSession(jwtClaimSid, userName);
			}
		}
		System.out.println("AuthController.refreshSession() pass3");
	}
}

package demo.jumroen.myapp.auth;

import org.springframework.stereotype.Service;

import demo.jumroen.myapp.cf.Company;
import demo.jumroen.myapp.cf.CompanyRepository;
import demo.jumroen.myapp.gf.UserRepository;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;

@Service
public class UserSessionService {

	private final UserSessionRepository sessionRepository;
	private final UserRepository userRepository; // 🔑 inject UserRepository

	public UserSessionService(UserSessionRepository sessionRepository, UserRepository userRepository,
			CompanyRepository companyRepository) {
		super();
		this.sessionRepository = sessionRepository;
		this.userRepository = userRepository;
	}

	public synchronized UserSession createOrUpdateSession(String jwtClaimSid, String userName) {
		
		System.out.println("UserSessionService.createOrUpdateSession() pass1 jwtClaimSid=" + jwtClaimSid + " userName=" + userName);
		
		// Try to find existing session
		Optional<UserSession> optional = sessionRepository.findBySessionId(jwtClaimSid);

		LocalDateTime now = LocalDateTime.now(ZoneId.systemDefault());

		if (optional.isPresent()) {
			System.out.println("UserSessionService.createOrUpdateSession() pass2.1 session exists, update timestamp only");
			// 🟢 Case 1: session exists → update only timestamp
			UserSession existing = optional.get();
			
			if (existing.getActiveCompany() == null) {
				// If activeCompany is not set, try to set it from user
				System.out.println("UserSessionService.createOrUpdateSession() pass2.2 session.getActiveCompany() is null");	
				userRepository.findByUserName(userName).ifPresent(user -> {
					Company company = user.getCompany();
					System.out.println("UserSessionService.createOrUpdateSession() pass2.3 found user, company=" + (company != null ? company.getShortName() : "null"));
					if (company != null) {
						existing.setActiveCompany(company.getObjectId());
						System.out.println("UserSessionService.createOrUpdateSession() pass2.4 setActiveCompany=" + company.getShortName());
					}
				});
			}
			existing.setUpdatedTime(now);
			return sessionRepository.save(existing);
			
		} else {
			System.out.println("UserSessionService.createOrUpdateSession() pass3.1 session not exists, create new");
			// 🆕 Case 2: create new session with all details
			UserSession session = new UserSession();
			session.setSessionId(jwtClaimSid);
			session.setUserName(userName);

			userRepository.findByUserName(userName).ifPresent(user -> {
				Company company = user.getCompany();
				if (company != null) {
					session.setActiveCompany(company.getObjectId());
				}
			});

			session.setCreatedTime(now);
			session.setUpdatedTime(now);
			session.setStatus("ACTIVE");
			System.out.println("UserSessionService.createOrUpdateSession() pass3.2 sessionId=" + session.getSessionId() + " userName=" + session.getUserName() + " activeCompany=" + session.getActiveCompany());

			return sessionRepository.save(session);
		}
	}

	public synchronized void updateLastAccess(String sessionId, LocalDateTime accessTime) {

		UserSession session = sessionRepository.findBySessionId(sessionId).orElseGet(null);
		if (session != null) {
			session.setUpdatedTime(accessTime);
			sessionRepository.save(session);
			return;
		}
	}

	public UserSession getSessionById(String sessionId) {
		return sessionRepository.findBySessionId(sessionId).orElse(null);
	}

	public UserSession getSessionByUserName(String userName) {
		return sessionRepository.findByUserName(userName).orElse(null);
	}

	public void removeSession(String sessionId) {
		sessionRepository.findBySessionId(sessionId).ifPresent(sessionRepository::delete);
	}

	public UserSession save(UserSession session) {
		return sessionRepository.save(session);
	}
}

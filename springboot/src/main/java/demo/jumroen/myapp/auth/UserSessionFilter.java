package demo.jumroen.myapp.auth;

import jakarta.persistence.EntityManager;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import demo.jumroen.myapp.common.MyHelper;

import java.io.IOException;

@Component
public class UserSessionFilter extends OncePerRequestFilter {

	private final UserSessionService userSessionService;
	private final EntityManager entityManager;

	public UserSessionFilter(UserSessionService userSessionService, EntityManager entityManager) {
		this.userSessionService = userSessionService;
		this.entityManager = entityManager;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		try {

			String uri = request.getRequestURI();

			System.out.println("UserSessionFilter.doFilterInternal() pass1.10 start uri=" + uri);
			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
			System.out.println("UserSessionFilter.doFilterInternal() pass1.11 start auth="
					+ (auth != null ? auth.getName() + " class=" + auth.getClass().getName() : "null"));

			if (auth != null && auth.getPrincipal() instanceof Jwt jwt) {
				// String jwtId = jwt.getId(); // jti claim
				// String jwtSubject = jwt.getSubject(); // sub claim
				String jwtClaimSid = jwt.getClaim("sid"); // session ID (per device)
				String userName = jwt.getClaimAsString("preferred_username");

				System.out.println("UserSessionFilter.doFilterInternal() pass2.1 userName=" + userName + " jwtClaimSid="
						+ jwtClaimSid);

				// Ensure session exists/updated -> for update call
				// existing.setUpdatedTime(now);
				UserSession session = userSessionService.createOrUpdateSession(jwtClaimSid, userName);

				System.out.println("UserSessionFilter.doFilterInternal() pass2.2 session="
						+ (session != null ? session.getSessionId() + " userName=" + session.getUserName() : "null"));

				// Store in ThreadLocal
				UserSessionContext.setCurrentUserSession(session);

				
//			       if (session.getActiveCompany() != null) {
//		                Session hibernateSession = entityManager.unwrap(Session.class);
//
//		                if (hibernateSession.getSessionFactory().getDefinedFilterNames().contains("companyFilter")) {		                	
//		                    hibernateSession.enableFilter("companyFilter").setParameter("companyObjectId", session.getActiveCompany());
//		                    
//							System.out.println("UserSessionFilter.doFilterInternal() pass2.3  Enabled companyFilter for companyObjectId="
//											+ session.getActiveCompany());
//		                } else {
//							System.out.println("UserSessionFilter.doFilterInternal() pass2.4  companyFilter not defined — skipped enabling for "
//											+ session.getUserName());
//		                }
//		            }							
			}

			System.out.println("UserSessionFilter.doFilterInternal() pass3 end, before filterChain");

			// Hand over to business logic / controllers
			filterChain.doFilter(request, response);

		} finally {
			System.out.println("UserSessionFilter.doFilterInternal() pass4.1 finally block, clear context");
			// Always clear after request
//			try {
//				// 🧹 Always disable Hibernate filter after request
//				Session hibernateSession = entityManager.unwrap(Session.class);
//		         if (hibernateSession.getEnabledFilter("companyFilter") != null) {
//		                hibernateSession.disableFilter("companyFilter");
//		                System.out.println("UserSessionFilter.doFilterInternal() pass4.2 companyFilter disabled");
//		            }				
//			} catch (Exception e) {
//				System.out.println("UserSessionFilter.doFilterInternal() pass4.3 Failed to disable companyFilter: " + e.getMessage());
//			}
			UserSessionContext.clear();
			MyHelper.clearRequestCache();
		}
	}
}

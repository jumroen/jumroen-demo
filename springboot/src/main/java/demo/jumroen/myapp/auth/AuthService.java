package demo.jumroen.myapp.auth;

import org.springframework.stereotype.Service;

import demo.jumroen.myapp.gf.UserRepository;

@Service
public class AuthService {

	private final UserRepository userRepository;
    private final UserSessionService userSessionService;

    public AuthService(UserRepository userRepository, UserSessionService userSessionService) {
		super();
		this.userRepository = userRepository;
		this.userSessionService = userSessionService;
	}

    // 🔹 At this point AuthService is basically empty.
    // If you still want to keep "register" or "session" helpers,
    // you can add them here later. Otherwise this class may not be needed.

}

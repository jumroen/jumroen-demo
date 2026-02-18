package demo.jumroen.myapp.auth;

public class UserSessionContext {

    // ThreadLocal storage for the current request's UserSession
    private static final ThreadLocal<UserSession> currentUserSession = new ThreadLocal<>();

    // Set session (called from Filter or Interceptor)
    public static void setCurrentUserSession(UserSession session) {
        currentUserSession.set(session);
    }

    // Get session anywhere in code
    public static UserSession getCurrentUserSession() {
        return currentUserSession.get();
    }

    // Clear session (important to avoid memory leaks in thread pools)
    public static void clear() {
        currentUserSession.remove();
    }
}


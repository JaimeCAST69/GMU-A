public class PasswordUtils {

    private static String encodePassword(String raw) {
        return new BCryptPasswordEncoder().encode(raw);
    }

    public static boolean matchPassword(String raw, String encoded) {
        return new BCryptPasswordEncoder().matches(raw, encoded);
    }

    public static String generateEncodedPassword(String username, String fullName) {
        String raw = fullName.charAt(0) + username + LocalDateTime.now().getYear();
        return encodePassword(raw);
    }
}
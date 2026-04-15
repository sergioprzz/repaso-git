package Despues;

public class OnboardingService {
    public String register(String name, String email, String password) {
        String x = validarNombre(name);
        if (validarNombre(name) != null) return validarNombre(name);
        String x1 = validarEmail(email);
        if (validarEmail(email) != null) return validarEmail(email);
        String x2 = validarContraseña(password);
        if (validarContraseña(password) != null) return validarContraseña(password);

        String normalizedName = normalizarNombre(name);
        String userCode = codigo(email, normalizedName);

        StringBuilder sb = imprimir(email, normalizedName, userCode);

        return sb.toString();
    }

    private static StringBuilder imprimir(String email, String normalizedName, String userCode) {
        StringBuilder sb = new StringBuilder();
        sb.append("WELCOME ").append(normalizedName).append("\n");
        sb.append("EMAIL ").append(email.trim().toLowerCase()).append("\n");
        sb.append("USERCODE ").append(userCode).append("\n");
        sb.append("TIPS ").append("Remember to enable 2FA").append("\n");
        return sb;
    }

    private static String codigo(String email, String normalizedName) {
        String userCode = normalizedName.substring(0, 1).toUpperCase() + "-" + Math.abs(email.hashCode());
        return userCode;
    }

    private static String normalizarNombre(String name) {
        String normalizedName = name.trim();
        return normalizedName;
    }

    private static String validarContraseña(String password) {
        if (password == null || password.length() < 8) {
            return "ERROR: weak password";
        }
        return null;
    }

    private static String validarEmail(String email) {
        if (email == null || email.isBlank() || !email.contains("@")) {
            return "ERROR: invalid email";
        }
        return null;
    }

    private static String validarNombre(String name) {
        if (name == null || name.isBlank()) {
            return "ERROR: name required";
        }
        return null;
    }

}

package com.info3c.enemPront.util;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class SenhaPolicy {

    public static final int TAMANHO_MINIMO = 8;
    public static final int TAMANHO_MAXIMO = 64;
    // O BCrypt só considera os primeiros 72 bytes (UTF-8); acima disso a senha seria truncada ou rejeitada.
    public static final int BYTES_MAXIMOS = 72;

    private SenhaPolicy() {
    }

    public static List<String> violacoes(String senha) {
        List<String> problemas = new ArrayList<>();
        if (senha == null || senha.length() < TAMANHO_MINIMO) {
            problemas.add("A senha deve ter no mínimo " + TAMANHO_MINIMO + " caracteres");
        }
        if (senha != null && senha.length() > TAMANHO_MAXIMO) {
            problemas.add("A senha deve ter no máximo " + TAMANHO_MAXIMO + " caracteres");
        }
        if (senha != null && senha.length() <= TAMANHO_MAXIMO
                && senha.getBytes(StandardCharsets.UTF_8).length > BYTES_MAXIMOS) {
            problemas.add("A senha possui caracteres demais para o limite de segurança; use uma senha mais curta");
        }
        if (senha == null || senha.chars().noneMatch(c -> c >= '0' && c <= '9')) {
            problemas.add("A senha deve conter ao menos 1 número");
        }
        if (senha == null || senha.codePoints().noneMatch(SenhaPolicy::ehEspecial)) {
            problemas.add("A senha deve conter ao menos 1 caractere especial");
        }
        return problemas;
    }

    private static boolean ehEspecial(int codePoint) {
        return !Character.isLetterOrDigit(codePoint) && !Character.isWhitespace(codePoint);
    }
}

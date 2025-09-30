package com.integration.votaqui.core.user;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

public final class CpfUtils {

    private static final String HMAC_ALGO = "HmacSHA256";

    public static String normalizeCpf(String cpf) {
        if (cpf == null) return null;
        return cpf.replaceAll("\\D", ""); // apenas dígitos
    }

    public static String maskCpfForDisplay(String cpfNormalized) {
        if (cpfNormalized == null || cpfNormalized.length() != 11) {
            return "***.***.***-**";
        }
        String last2 = cpfNormalized.substring(9);
        return "***.***.***-" + last2;
    }

    public static String hmacSha256Hex(String secret, String cpfNormalized) {
        try {
            SecretKeySpec keySpec = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), HMAC_ALGO);
            Mac mac = Mac.getInstance(HMAC_ALGO);
            mac.init(keySpec);
            byte[] result = mac.doFinal(cpfNormalized.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(result.length * 2);
            for (byte b : result) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception ex) {
            throw new RuntimeException("Erro ao gerar HMAC do CPF", ex);
        }
    }
}

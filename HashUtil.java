import java.security.MessageDigest;

public class HashUtil {

    public static String hash(byte[] data) throws Exception {

        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(data);

        StringBuilder sb = new StringBuilder();
        for(byte b : hashBytes){
            sb.append(String.format("%02x", b));
        }

        return sb.toString();
    }
}
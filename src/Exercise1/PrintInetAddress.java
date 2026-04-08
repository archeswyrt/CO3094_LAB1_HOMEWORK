package Exercise1;

import java.net.*;

public class PrintInetAddress {
    public static void main(String[] args) throws UnknownHostException {

        try {
            System.out.println(InetAddress.getLocalHost().getHostAddress()); // IP
            System.out.println(InetAddress.getLocalHost().getHostName()); // hostname
            System.out.println(InetAddress.getLocalHost().getCanonicalHostName());// canonical
        } catch (UnknownHostException e) {
            System.err.println("Không thể tìm thấy địa chỉ IP cho host: ");
        }
    }
}

package Exercise1;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class WebDownloadSocket {
    public static void main(String[] args) {
        String urlString = "https://www.google.com/"; // có thể thay bằng web thật

        try {
            URL url = new URL(urlString);

            // Mở kết nối HTTP/HTTPS
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            // Thiết lập method + header
            conn.setRequestMethod("GET");
            conn.setRequestProperty("User-Agent", "Mozilla/5.0");
            conn.setInstanceFollowRedirects(true); // tự follow redirect

            int responseCode = conn.getResponseCode();
            System.out.println("Response Code: " + responseCode);

            // Chọn input stream phù hợp
            InputStream inputStream;
            if (responseCode >= 200 && responseCode < 300) {
                inputStream = conn.getInputStream();
            } else {
                inputStream = conn.getErrorStream();
            }

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(inputStream));

            // Ghi ra file
            BufferedWriter writer = new BufferedWriter(
                    new FileWriter("output.html"));

            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }

            // Đóng tài nguyên
            reader.close();
            writer.close();
            conn.disconnect();

            System.out.println("Download completed! Check output.html");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

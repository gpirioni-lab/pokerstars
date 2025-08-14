package u4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import x4.f;

public class a implements d {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final HttpURLConnection f15390a;

    public a(@NonNull HttpURLConnection httpURLConnection) {
        this.f15390a = httpURLConnection;
    }

    private String a(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb2.append(readLine);
                    sb2.append(10);
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb2.toString();
    }

    @Nullable
    public String A0() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.f15390a.getURL() + ". Failed with " + this.f15390a.getResponseCode() + "\n" + a(this.f15390a);
        } catch (IOException e10) {
            f.d("get error failed ", e10);
            return e10.getMessage();
        }
    }

    @Nullable
    public String N() {
        return this.f15390a.getContentType();
    }

    @NonNull
    public InputStream R() throws IOException {
        return this.f15390a.getInputStream();
    }

    public void close() {
        this.f15390a.disconnect();
    }

    public boolean isSuccessful() {
        try {
            return this.f15390a.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }
}

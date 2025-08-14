package yo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bp.e;
import bp.f;
import java.util.Map;
import okhttp3.OkHttpClient;

public class d {
    private static u a(e eVar) {
        return new u(eVar);
    }

    public static u b(@NonNull String str, @Nullable Map<String, String> map, @Nullable OkHttpClient okHttpClient, boolean z10) {
        if (okHttpClient == null) {
            okHttpClient = new OkHttpClient();
        }
        return a(new f(str, map, okHttpClient, z10));
    }

    public static u c(@NonNull String str, Map<String, String> map, boolean z10) {
        return b(str, map, (OkHttpClient) null, z10);
    }
}

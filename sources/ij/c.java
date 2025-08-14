package ij;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Map;
import jo.b;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, String> f38768a;

    static {
        Map<String, String> map;
        try {
            Field declaredField = b.class.getDeclaredField(CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY);
            declaredField.setAccessible(true);
            map = (Map) declaredField.get((Object) null);
        } catch (Throwable th2) {
            Map<String, String> emptyMap = Collections.emptyMap();
            th2.printStackTrace();
            map = emptyMap;
        }
        f38768a = map;
    }

    public static int a(@NonNull String str, @NonNull int[] iArr) {
        String str2 = f38768a.get(str);
        if (str2 == null) {
            return 0;
        }
        int length = str2.length();
        if (length == 1) {
            iArr[0] = str2.charAt(0);
        } else {
            iArr[0] = str2.charAt(0);
            iArr[1] = str2.charAt(1);
        }
        return length;
    }

    public static boolean b(@NonNull String str) {
        return f38768a.containsKey(str);
    }
}

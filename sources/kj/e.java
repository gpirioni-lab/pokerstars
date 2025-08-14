package kj;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import fj.b;
import fj.c;
import java.util.Map;
import kj.d;
import lj.d;

class e implements d.a {

    /* renamed from: a  reason: collision with root package name */
    private final b f39061a;

    e(@NonNull b bVar) {
        this.f39061a = bVar;
    }

    public lj.d a(@NonNull Map<String, String> map) {
        d.a aVar;
        d.a aVar2;
        String str = map.get(TtmlNode.TAG_STYLE);
        if (!TextUtils.isEmpty(str)) {
            aVar2 = null;
            aVar = null;
            for (c next : this.f39061a.b(str)) {
                String a10 = next.a();
                if ("width".equals(a10)) {
                    aVar2 = b(next.c());
                } else if ("height".equals(a10)) {
                    aVar = b(next.c());
                }
                if (aVar2 != null && aVar != null) {
                    break;
                }
            }
        } else {
            aVar2 = null;
            aVar = null;
        }
        if (aVar2 != null && aVar != null) {
            return new lj.d(aVar2, aVar);
        }
        if (aVar2 == null) {
            aVar2 = b(map.get("width"));
        }
        if (aVar == null) {
            aVar = b(map.get("height"));
        }
        if (aVar2 == null && aVar == null) {
            return null;
        }
        return new lj.d(aVar2, aVar);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @Nullable
    public d.a b(@Nullable String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int length = str.length();
        int i10 = length - 1;
        int i11 = i10;
        while (i11 > -1) {
            if (Character.isDigit(str.charAt(i11))) {
                int i12 = i11 + 1;
                try {
                    float parseFloat = Float.parseFloat(str.substring(0, i12));
                    if (i11 == i10) {
                        str2 = null;
                    } else {
                        str2 = str.substring(i12, length);
                    }
                    return new d.a(parseFloat, str2);
                } catch (NumberFormatException unused) {
                    return null;
                }
            } else {
                i11--;
            }
        }
        return null;
    }
}

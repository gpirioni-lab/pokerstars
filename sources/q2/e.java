package q2;

import android.text.TextUtils;
import androidx.core.util.c;

class e implements c {

    /* renamed from: a  reason: collision with root package name */
    private String f13860a;

    /* renamed from: b  reason: collision with root package name */
    private int f13861b;

    /* renamed from: c  reason: collision with root package name */
    private int f13862c;

    e(String str, int i10, int i11) {
        this.f13860a = str;
        this.f13861b = i10;
        this.f13862c = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f13861b < 0 || eVar.f13861b < 0) {
            if (!TextUtils.equals(this.f13860a, eVar.f13860a) || this.f13862c != eVar.f13862c) {
                return false;
            }
            return true;
        } else if (TextUtils.equals(this.f13860a, eVar.f13860a) && this.f13861b == eVar.f13861b && this.f13862c == eVar.f13862c) {
            return true;
        } else {
            return false;
        }
    }

    public int hashCode() {
        return c.b(this.f13860a, Integer.valueOf(this.f13862c));
    }
}

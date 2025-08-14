package r;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class p {

    /* renamed from: a  reason: collision with root package name */
    public String f14069a;

    /* renamed from: b  reason: collision with root package name */
    public String f14070b;

    /* renamed from: c  reason: collision with root package name */
    public String f14071c;

    @Nullable
    public String a() {
        String str = this.f14070b;
        if (str == null) {
            return str;
        }
        if ("".equalsIgnoreCase(str.trim())) {
            return null;
        }
        return this.f14070b;
    }

    public boolean b() {
        return !String.valueOf(false).equalsIgnoreCase(this.f14069a);
    }

    @NonNull
    public String toString() {
        return "LogoProperty{show='" + this.f14069a + '\'' + ", url='" + this.f14070b + '\'' + ", height='" + null + '\'' + ", width='" + null + '\'' + ", contentDescription='" + this.f14071c + '\'' + '}';
    }
}

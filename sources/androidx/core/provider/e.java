package androidx.core.provider;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.i;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.List;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f4569a;

    /* renamed from: b  reason: collision with root package name */
    private final String f4570b;

    /* renamed from: c  reason: collision with root package name */
    private final String f4571c;

    /* renamed from: d  reason: collision with root package name */
    private final List<List<byte[]>> f4572d;

    /* renamed from: e  reason: collision with root package name */
    private final int f4573e;

    /* renamed from: f  reason: collision with root package name */
    private final String f4574f;

    public e(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull List<List<byte[]>> list) {
        this.f4569a = (String) i.g(str);
        this.f4570b = (String) i.g(str2);
        this.f4571c = (String) i.g(str3);
        this.f4572d = (List) i.g(list);
        this.f4573e = 0;
        this.f4574f = a(str, str2, str3);
    }

    private String a(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    @Nullable
    public List<List<byte[]>> b() {
        return this.f4572d;
    }

    public int c() {
        return this.f4573e;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String d() {
        return this.f4574f;
    }

    @NonNull
    public String e() {
        return this.f4569a;
    }

    @NonNull
    public String f() {
        return this.f4570b;
    }

    @NonNull
    public String g() {
        return this.f4571c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f4569a + ", mProviderPackage: " + this.f4570b + ", mQuery: " + this.f4571c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f4572d.size(); i10++) {
            sb2.append(" [");
            List list = this.f4572d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        sb2.append("mCertificatesArray: " + this.f4573e);
        return sb2.toString();
    }

    public e(@NonNull String str, @NonNull String str2, @NonNull String str3, int i10) {
        this.f4569a = (String) i.g(str);
        this.f4570b = (String) i.g(str2);
        this.f4571c = (String) i.g(str3);
        this.f4572d = null;
        i.a(i10 != 0);
        this.f4573e = i10;
        this.f4574f = a(str, str2, str3);
    }
}

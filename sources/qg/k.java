package qg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.pokerstars.mpsrv.mpsrvConstants;
import rg.d;
import tg.b;
import tg.c;

public class k implements o {

    /* renamed from: a  reason: collision with root package name */
    private String f39526a = mpsrvConstants.PYRStatusUnknown;

    /* renamed from: b  reason: collision with root package name */
    private String f39527b;

    /* renamed from: c  reason: collision with root package name */
    private String f39528c = d.j();

    /* renamed from: d  reason: collision with root package name */
    private String f39529d;

    /* renamed from: e  reason: collision with root package name */
    private String f39530e;

    /* renamed from: f  reason: collision with root package name */
    private String f39531f;

    /* renamed from: g  reason: collision with root package name */
    private String f39532g;

    /* renamed from: h  reason: collision with root package name */
    private String f39533h;

    /* renamed from: i  reason: collision with root package name */
    private String f39534i;

    /* renamed from: j  reason: collision with root package name */
    private String f39535j;

    /* renamed from: k  reason: collision with root package name */
    private String f39536k;

    private String e(String str, String str2) {
        if (str != null && str.length() > 0) {
            return str;
        }
        if (str2 == null || str2.length() <= 0) {
            return null;
        }
        return str2;
    }

    @NonNull
    public b a(boolean z10) {
        c cVar = new c();
        cVar.d(TtmlNode.ATTR_ID, this.f39528c);
        cVar.d(AppMeasurementSdk.ConditionalUserProperty.NAME, this.f39526a);
        cVar.d(SessionDescription.ATTR_TYPE, this.f39527b);
        if (z10) {
            cVar.d("fragment", e(this.f39533h, this.f39534i));
            cVar.d("activity", e(this.f39535j, this.f39536k));
        }
        return new b("iglu:com.snowplowanalytics.mobile/screen/jsonschema/1-0-0", cVar);
    }

    @Nullable
    public String b() {
        return this.f39530e;
    }

    @Nullable
    public String c() {
        return this.f39529d;
    }

    @Nullable
    public String d() {
        return this.f39531f;
    }

    public void f() {
        this.f39529d = this.f39526a;
        this.f39531f = this.f39527b;
        this.f39530e = this.f39528c;
    }

    public synchronized void g(@NonNull String str, @NonNull String str2, @Nullable String str3, @Nullable String str4) {
        f();
        this.f39526a = str2;
        this.f39527b = str3;
        this.f39532g = str4;
        if (str != null) {
            this.f39528c = str;
        } else {
            this.f39528c = d.j();
        }
    }

    public synchronized void h(@NonNull String str, @NonNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        g(str, str2, str3, str4);
        this.f39533h = str5;
        this.f39534i = str6;
        this.f39535j = str7;
        this.f39536k = str8;
    }
}

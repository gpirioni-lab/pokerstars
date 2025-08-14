package r;

import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.RemoteConfigComponent;

public class o {

    /* renamed from: a  reason: collision with root package name */
    public c f14064a = new c();

    /* renamed from: b  reason: collision with root package name */
    public String f14065b;

    /* renamed from: c  reason: collision with root package name */
    public int f14066c;

    /* renamed from: d  reason: collision with root package name */
    public String f14067d;

    /* renamed from: e  reason: collision with root package name */
    public String f14068e;

    @NonNull
    public String a() {
        String str = this.f14068e;
        return str != null ? str : RemoteConfigComponent.ACTIVATE_FILE_NAME;
    }

    @NonNull
    public String toString() {
        return "LinkProperty{linkTextProperty=" + this.f14064a.toString() + "url=" + this.f14065b + "actionDescription=" + this.f14068e + '}';
    }
}

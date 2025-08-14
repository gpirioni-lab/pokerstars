package h7;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\f\u001a\u00020\u0001\u0012\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010\b\u001a\u0004\u0018\u00010\u0006R\u0017\u0010\f\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0014"}, d2 = {"Lh7/a;", "", "", "Lh7/e;", "d", "()[Lh7/e;", "", "c", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "eventName", "[Lh7/e;", "eventProperties", "Ljava/lang/String;", "eventError", "eventProperty", "<init>", "(Ljava/lang/Object;[Lh7/e;)V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Object f11597a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e[] f11598b;

    /* renamed from: c  reason: collision with root package name */
    private String f11599c = "";

    public a(@NotNull Object obj, @NotNull e... eVarArr) {
        this.f11597a = obj;
        this.f11598b = eVarArr;
    }

    public final String a() {
        boolean z10;
        for (e eVar : this.f11598b) {
            if (Intrinsics.a(eVar.a(), Constants.IPC_BUNDLE_KEY_SEND_ERROR) && (eVar.b() instanceof String)) {
                if (((CharSequence) eVar.b()).length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    this.f11599c = (String) eVar.b();
                }
            }
        }
        return this.f11599c;
    }

    @NotNull
    public final Object b() {
        return this.f11597a;
    }

    @NotNull
    public final String c() {
        Object obj = this.f11597a;
        if (obj instanceof d) {
            return ((d) obj).getApiName();
        }
        if (obj instanceof c) {
            return ((c) obj).getApiName();
        }
        return "";
    }

    @NotNull
    public final e[] d() {
        return this.f11598b;
    }
}

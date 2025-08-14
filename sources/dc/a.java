package dc;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\n\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0016"}, d2 = {"Ldc/a;", "", "", "toString", "", "hashCode", "other", "", "equals", "Landroid/content/Context;", "a", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "applicationContext", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "accountId", "appInstallId", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f24924a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f24925b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f24926c;

    public a(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        this.f24924a = context;
        this.f24925b = str;
        this.f24926c = str2;
    }

    @NotNull
    public final String a() {
        return this.f24925b;
    }

    @NotNull
    public final String b() {
        return this.f24926c;
    }

    @NotNull
    public final Context c() {
        return this.f24924a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.a(this.f24924a, aVar.f24924a) && Intrinsics.a(this.f24925b, aVar.f24925b) && Intrinsics.a(this.f24926c, aVar.f24926c);
    }

    public int hashCode() {
        return (((this.f24924a.hashCode() * 31) + this.f24925b.hashCode()) * 31) + this.f24926c.hashCode();
    }

    @NotNull
    public String toString() {
        return "MonitoringInternalInitParams(applicationContext=" + this.f24924a + ", accountId=" + this.f24925b + ", appInstallId=" + this.f24926c + ')';
    }
}

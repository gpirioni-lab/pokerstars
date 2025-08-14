package gc;

import bc.b;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lgc/a;", "Lgc/b;", "", "toString", "", "Lbc/a;", "d", "Ljava/util/List;", "()Ljava/util/List;", "setEngagementDetailsList", "(Ljava/util/List;)V", "engagementDetailsList", "pageId", "sessionId", "visitorId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "Lbc/b;", "engagementWithSession", "(Lbc/b;)V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class a extends b {

    /* renamed from: d  reason: collision with root package name */
    private List<bc.a> f26007d;

    public a(@NotNull String str, String str2, String str3, List<bc.a> list) {
        super(str, str2, str3);
        this.f26007d = list;
    }

    public final List<bc.a> d() {
        return this.f26007d;
    }

    @NotNull
    public String toString() {
        return "pageId=" + a() + ", sessionId=" + b() + ", visitorId=" + c() + ", engagementDetails=" + this.f26007d;
    }

    public a(@NotNull b bVar) {
        this(bVar.b(), bVar.c(), bVar.d(), bVar.a());
    }
}

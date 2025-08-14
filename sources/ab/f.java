package ab;

import com.liveperson.infra.i;
import gb.c;
import java.util.List;
import k7.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sa.j0;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0005B\u0017\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006J\b\u0010\b\u001a\u0004\u0018\u00010\u0002R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lab/f;", "", "", "e", "d", "a", "", "c", "b", "Ljava/lang/String;", "getBrandId", "()Ljava/lang/String;", "brandId", "Lsa/j0;", "Lsa/j0;", "getMessagingController", "()Lsa/j0;", "messagingController", "<init>", "(Ljava/lang/String;Lsa/j0;)V", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class f {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f19013c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f19014a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final j0 f19015b;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lab/f$a;", "", "", "a", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            i.d();
            e.k();
            b.f18995d.a();
        }
    }

    public f(@NotNull String str, @NotNull j0 j0Var) {
        this.f19014a = str;
        this.f19015b = j0Var;
    }

    public final String a() {
        boolean z10;
        String k10 = this.f19015b.f28011b.k(this.f19014a);
        if (k10 == null || k10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return k10;
        }
        i iVar = i.instance;
        if (!iVar.getConsumerManager().m()) {
            return k10;
        }
        n8.a f10 = iVar.getConsumerManager().f();
        if (f10 != null) {
            return f10.d();
        }
        return null;
    }

    public final String b() {
        k7.a aVar;
        b c10;
        n8.a f10;
        c c11;
        w7.a consumerManager = i.instance.getConsumerManager();
        cb.a aVar2 = this.f19015b.f28011b;
        if (aVar2 == null || (c11 = aVar2.c(this.f19014a)) == null || (aVar = c11.e()) == null) {
            if (!consumerManager.m()) {
                consumerManager = null;
            }
            if (consumerManager == null || (f10 = consumerManager.f()) == null) {
                aVar = null;
            } else {
                aVar = f10.c();
            }
        }
        if (aVar == null || (c10 = aVar.c()) == null) {
            return null;
        }
        return c10.name();
    }

    public final List<String> c() {
        boolean z10;
        k7.a aVar;
        List<String> d10 = this.f19015b.f28011b.d(this.f19014a);
        if (d10 == null || d10.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return d10;
        }
        i iVar = i.instance;
        if (!iVar.getConsumerManager().m()) {
            return d10;
        }
        n8.a f10 = iVar.getConsumerManager().f();
        if (f10 != null) {
            aVar = f10.c();
        } else {
            aVar = null;
        }
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    public final String d() {
        boolean z10;
        String T = this.f19015b.f28015f.T(this.f19014a);
        if (T == null || T.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return T;
        }
        i iVar = i.instance;
        if (!iVar.getConsumerManager().m()) {
            return T;
        }
        n8.a f10 = iVar.getConsumerManager().f();
        if (f10 != null) {
            return f10.b();
        }
        return null;
    }

    public final String e() {
        boolean z10;
        String j10 = this.f19015b.f28011b.j(this.f19014a, "pusher");
        if (j10 == null || j10.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return w7.b.e().i("pusher", this.f19014a, (String) null);
        }
        return j10;
    }
}

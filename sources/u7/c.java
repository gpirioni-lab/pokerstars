package u7;

import com.liveperson.infra.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r7.a;

@Metadata(bv = {}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b7\u00108J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J \u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u001e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0002J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u001e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0002J&\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J \u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u001e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0002J&\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J \u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u001e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u0002J&\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u0002J.\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J(\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001J\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010 \u001a\u00020\u001fR\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010(R\"\u0010/\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00106\u001a\u0002008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00069"}, d2 = {"Lu7/c;", "", "", "tag", "message", "", "n", "", "exception", "o", "a", "Lu7/b;", "flowTag", "c", "b", "i", "k", "l", "j", "p", "r", "s", "q", "Lr7/a;", "errCode", "d", "f", "g", "e", "pii", "m", "Lu7/d;", "level", "", "Lu7/e;", "h", "Lu7/f;", "Lu7/f;", "loggingDelegate", "Lu7/g;", "Lu7/g;", "history", "Lu7/d;", "getLoggingLevel", "()Lu7/d;", "setLoggingLevel", "(Lu7/d;)V", "loggingLevel", "", "Z", "getDataMaskingEnabled", "()Z", "setDataMaskingEnabled", "(Z)V", "dataMaskingEnabled", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f17176a = new c();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static f f17177b = new a();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final g f17178c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static d f17179d;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f17180e = true;

    static {
        g gVar = new g(100);
        f17178c = gVar;
        d dVar = d.INFO;
        f17179d = dVar;
        gVar.a(new e(dVar, "LivePerson", "== Start of LivePerson Logs ==", (Throwable) null));
    }

    private c() {
    }

    public final void a(@NotNull String str, @NotNull String str2) {
        b(str, str2, (Throwable) null);
    }

    public final void b(@NotNull String str, @NotNull String str2, Throwable th2) {
        g gVar = f17178c;
        d dVar = d.DEBUG;
        gVar.a(new e(dVar, str, str2, th2));
        if (dVar.compareTo(f17179d) <= 0) {
            f fVar = f17177b;
            fVar.d("LivePerson", "[[" + str + "]]  " + str2, th2);
        }
    }

    public final void c(@NotNull String str, @NotNull b bVar, @NotNull String str2) {
        b(str + "::" + bVar.getApiName(), str2, (Throwable) null);
    }

    public final void d(@NotNull String str, @NotNull a aVar, @NotNull String str2) {
        e(str, aVar, str2, (Throwable) null);
    }

    public final void e(@NotNull String str, @NotNull a aVar, @NotNull String str2, Throwable th2) {
        g gVar = f17178c;
        d dVar = d.ERROR;
        gVar.a(new e(dVar, str, '[' + aVar.name() + "] " + str2, th2));
        if (dVar.compareTo(f17179d) <= 0) {
            f fVar = f17177b;
            fVar.e("LivePerson", "[[" + str + "]]  [" + aVar.name() + "] " + str2, th2);
        }
        i iVar = i.instance;
        if (iVar.isInitialized()) {
            iVar.getLoggos().d();
        }
    }

    public final void f(@NotNull String str, @NotNull b bVar, @NotNull a aVar, @NotNull String str2) {
        e(str + "::" + bVar.getApiName(), aVar, str2, (Throwable) null);
    }

    public final void g(@NotNull String str, @NotNull b bVar, @NotNull a aVar, @NotNull String str2, @NotNull Throwable th2) {
        e(str + "::" + bVar.getApiName(), aVar, str2, th2);
    }

    @NotNull
    public final List<e> h(@NotNull d dVar) {
        return f17178c.b(dVar);
    }

    public final void i(@NotNull String str, @NotNull String str2) {
        j(str, str2, (Throwable) null);
    }

    public final void j(@NotNull String str, @NotNull String str2, Throwable th2) {
        g gVar = f17178c;
        d dVar = d.INFO;
        gVar.a(new e(dVar, str, str2, th2));
        if (dVar.compareTo(f17179d) <= 0) {
            f fVar = f17177b;
            fVar.i("LivePerson", "[[" + str + "]]  " + str2, th2);
        }
    }

    public final void k(@NotNull String str, @NotNull b bVar, @NotNull String str2) {
        j(str + "::" + bVar.getApiName(), str2, (Throwable) null);
    }

    public final void l(@NotNull String str, @NotNull b bVar, @NotNull String str2, @NotNull Throwable th2) {
        j(str + "::" + bVar.getApiName(), str2, th2);
    }

    public final String m(Object obj) {
        String str;
        if (f17180e) {
            if (obj != null) {
                str = obj.toString();
            } else {
                str = null;
            }
            if (str != null) {
                if (Intrinsics.a(str, "")) {
                    return "";
                }
                return "********";
            }
        } else if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final void n(@NotNull String str, @NotNull String str2) {
        o(str, str2, (Throwable) null);
    }

    public final void o(@NotNull String str, @NotNull String str2, Throwable th2) {
        g gVar = f17178c;
        d dVar = d.VERBOSE;
        gVar.a(new e(dVar, str, str2, th2));
        if (dVar.compareTo(f17179d) <= 0) {
            f fVar = f17177b;
            fVar.v("LivePerson", "[[" + str + "]]  " + str2, th2);
        }
    }

    public final void p(@NotNull String str, @NotNull String str2) {
        q(str, str2, (Throwable) null);
    }

    public final void q(@NotNull String str, @NotNull String str2, Throwable th2) {
        g gVar = f17178c;
        d dVar = d.WARNING;
        gVar.a(new e(dVar, str, str2, th2));
        if (dVar.compareTo(f17179d) <= 0) {
            f fVar = f17177b;
            fVar.w("LivePerson", "[[" + str + "]]  " + str2, th2);
        }
    }

    public final void r(@NotNull String str, @NotNull b bVar, @NotNull String str2) {
        q(str + "::" + bVar.getApiName(), str2, (Throwable) null);
    }

    public final void s(@NotNull String str, @NotNull b bVar, @NotNull String str2, @NotNull Throwable th2) {
        q(str + "::" + bVar.getApiName(), str2, th2);
    }
}

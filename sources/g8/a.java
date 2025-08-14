package g8;

import android.content.Context;
import gb.x3;
import gb.z3;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s9.g;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010&\u001a\u00020\u0002¢\u0006\u0004\b'\u0010(J\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J&\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0015\u0010\u0010\u001a\u00020\u000f*\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0004J\u001c\u0010\u0012\u001a\u00020\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u0013\u001a\u00020\u0011R\"\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00020\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R0\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0018j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007`\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u00020\u0003*\u00020\u00038BX\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001fR\u0018\u0010\u0004\u001a\u00020\u0003*\u00020\u00058BX\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0018\u0010%\u001a\u00020\u000f*\u00020\u00058BX\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006)"}, d2 = {"Lg8/a;", "", "Landroid/content/Context;", "", "timestamp", "Lgb/x3;", "e", "", "diff", "", "rows", "Lg8/a$a;", "onDateHeaderChangedListener", "a", "row", "", "g", "", "h", "b", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", "contextRef", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "_headersPositionsMap", "c", "I", "_knownListSize", "(J)J", "asDayTimestamp", "d", "(Lgb/x3;)J", "f", "(Lgb/x3;)Z", "isDateHeader", "context", "<init>", "(Landroid/content/Context;)V", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Context> f18505a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<Long, Integer> f18506b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private int f18507c;

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¨\u0006\u000b"}, d2 = {"Lg8/a$a;", "", "", "position", "Lgb/x3;", "messageRow", "", "b", "oldPosition", "newPosition", "a", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: g8.a$a  reason: collision with other inner class name */
    public interface C0259a {
        void a(int i10, int i11);

        void b(int i10, @NotNull x3 x3Var);
    }

    public a(@NotNull Context context) {
        this.f18505a = new WeakReference<>(context);
    }

    private final int a(int i10, List<? extends x3> list, C0259a aVar) {
        x3 e10;
        int i11 = 0;
        for (int l10 = r.l(list); l10 > 0; l10--) {
            x3 x3Var = (x3) list.get(l10);
            x3 x3Var2 = (x3) list.get(l10 - 1);
            if (!f(x3Var) && !g(x3Var, x3Var2)) {
                long c10 = c(d(x3Var));
                Integer num = this.f18506b.get(Long.valueOf(c10));
                if (num == null) {
                    Context context = this.f18505a.get();
                    if (!(context == null || (e10 = e(context, c10)) == null)) {
                        aVar.b(l10, e10);
                        this.f18506b.put(Long.valueOf(c10), Integer.valueOf(l10));
                        i11++;
                    }
                } else if ((num.intValue() + i10) - i11 != l10) {
                    aVar.a(num.intValue() + i10, l10 - i11);
                    this.f18506b.put(Long.valueOf(c10), Integer.valueOf(l10));
                }
            }
        }
        return i11;
    }

    private final long c(long j10) {
        return g.a(j10);
    }

    private final long d(x3 x3Var) {
        return x3Var.j().i();
    }

    private final x3 e(Context context, long j10) {
        return x3.a(j10, b.a(context, j10));
    }

    private final boolean f(x3 x3Var) {
        return x3Var.j().t() == z3.c.DATE_HEADER;
    }

    private final boolean g(x3 x3Var, x3 x3Var2) {
        if (c(d(x3Var)) == c(d(x3Var2))) {
            return true;
        }
        return false;
    }

    public final void b() {
        this.f18506b.clear();
    }

    public final void h(@NotNull List<? extends x3> list, @NotNull C0259a aVar) {
        boolean z10;
        x3 e10;
        int abs = Math.abs(list.size() - this.f18507c);
        x3 x3Var = (x3) z.j0(list);
        if (x3Var != null) {
            x3 x3Var2 = null;
            if (f(x3Var)) {
                x3Var = null;
            }
            if (x3Var != null) {
                boolean z11 = true;
                if (x3Var.j().t() == z3.c.LOADING) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    x3Var = null;
                }
                if (x3Var != null) {
                    if (x3Var.j().t() != z3.c.UNREAD_INDICATOR) {
                        z11 = false;
                    }
                    if (!z11) {
                        x3Var2 = x3Var;
                    }
                    if (x3Var2 != null) {
                        long c10 = c(d(x3Var2));
                        Integer num = this.f18506b.get(Long.valueOf(c10));
                        if (num == null) {
                            Context context = this.f18505a.get();
                            if (context != null && (e10 = e(context, c10)) != null) {
                                aVar.b(0, e10);
                                this.f18506b.put(Long.valueOf(c10), 0);
                                abs++;
                            } else {
                                return;
                            }
                        } else if (num.intValue() != 0) {
                            aVar.a(num.intValue() + abs, 0);
                            this.f18506b.put(Long.valueOf(c10), 0);
                        }
                    }
                }
            }
        }
        this.f18507c = list.size() + a(abs, list, aVar);
    }
}

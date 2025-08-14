package ja;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0016\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nR$\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\n0\u000ej\b\u0012\u0004\u0012\u00020\n`\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lja/b;", "", "", "tag", "message", "", "b", "d", "f", "c", "Lja/a;", "appointmentSchedulerLog", "a", "e", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptionList", "<init>", "()V", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final ArrayList<a> f26249a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    public static final b f26250b = new b();

    private b() {
    }

    public final void a(@NotNull a aVar) {
        f26249a.add(aVar);
    }

    public final void b(@NotNull String str, @NotNull String str2) {
        Iterator<a> it = f26249a.iterator();
        while (it.hasNext()) {
            it.next().a(c.DEBUG, str2);
        }
        Log.d(str, str2);
    }

    public final void c(@NotNull String str, @NotNull String str2) {
        Iterator<a> it = f26249a.iterator();
        while (it.hasNext()) {
            it.next().a(c.ERROR, str2);
        }
        Log.e(str, str2);
    }

    public final void d(@NotNull String str, @NotNull String str2) {
        Iterator<a> it = f26249a.iterator();
        while (it.hasNext()) {
            it.next().a(c.INFO, str2);
        }
        Log.i(str, str2);
    }

    public final void e(@NotNull a aVar) {
        f26249a.remove(aVar);
    }

    public final void f(@NotNull String str, @NotNull String str2) {
        Iterator<a> it = f26249a.iterator();
        while (it.hasNext()) {
            it.next().a(c.WARNING, str2);
        }
        Log.w(str, str2);
    }
}

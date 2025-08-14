package ba;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0016\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0016\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nR$\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\n0\rj\b\u0012\u0004\u0012\u00020\n`\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0013"}, d2 = {"Lba/a;", "", "", "tag", "message", "", "b", "d", "e", "c", "Lba/c;", "structuredContentLog", "a", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptionList", "<init>", "()V", "lp_structured_content_release"}, k = 1, mv = {1, 4, 0})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final ArrayList<c> f20421a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    public static final a f20422b = new a();

    private a() {
    }

    public final void a(@NotNull c cVar) {
        f20421a.add(cVar);
    }

    public final void b(@NotNull String str, @NotNull String str2) {
        Iterator<c> it = f20421a.iterator();
        while (it.hasNext()) {
            it.next().a(b.DEBUG, str2);
        }
        Log.d(str, str2);
    }

    public final void c(@NotNull String str, @NotNull String str2) {
        Iterator<c> it = f20421a.iterator();
        while (it.hasNext()) {
            it.next().a(b.ERROR, str2);
        }
        Log.e(str, str2);
    }

    public final void d(@NotNull String str, @NotNull String str2) {
        Iterator<c> it = f20421a.iterator();
        while (it.hasNext()) {
            it.next().a(b.INFO, str2);
        }
        Log.i(str, str2);
    }

    public final void e(@NotNull String str, @NotNull String str2) {
        Iterator<c> it = f20421a.iterator();
        while (it.hasNext()) {
            it.next().a(b.WARNING, str2);
        }
        Log.w(str, str2);
    }
}

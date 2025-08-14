package b1;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.m;
import androidx.camera.core.t;
import androidx.core.util.i;
import b1.n;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@RequiresApi
public final class w {

    /* renamed from: a  reason: collision with root package name */
    private final List<v> f7966a;

    /* renamed from: b  reason: collision with root package name */
    private final n f7967b;

    w(@NonNull List<v> list, @NonNull n nVar) {
        boolean z10;
        if (!list.isEmpty() || nVar != n.f7875a) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.b(z10, "No preferred quality and fallback strategy.");
        this.f7966a = Collections.unmodifiableList(new ArrayList(list));
        this.f7967b = nVar;
    }

    private void a(@NonNull List<v> list, @NonNull Set<v> set) {
        v vVar;
        if (!list.isEmpty() && !set.containsAll(list)) {
            e2.a("QualitySelector", "Select quality by fallbackStrategy = " + this.f7967b);
            n nVar = this.f7967b;
            if (nVar != n.f7875a) {
                i.j(nVar instanceof n.b, "Currently only support type RuleStrategy");
                n.b bVar = (n.b) this.f7967b;
                List<v> b10 = v.b();
                boolean z10 = false;
                if (bVar.b() == v.f7962f) {
                    vVar = b10.get(0);
                } else if (bVar.b() == v.f7961e) {
                    vVar = b10.get(b10.size() - 1);
                } else {
                    vVar = bVar.b();
                }
                int indexOf = b10.indexOf(vVar);
                if (indexOf != -1) {
                    z10 = true;
                }
                i.i(z10);
                ArrayList arrayList = new ArrayList();
                for (int i10 = indexOf - 1; i10 >= 0; i10--) {
                    v vVar2 = b10.get(i10);
                    if (list.contains(vVar2)) {
                        arrayList.add(vVar2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i11 = indexOf + 1; i11 < b10.size(); i11++) {
                    v vVar3 = b10.get(i11);
                    if (list.contains(vVar3)) {
                        arrayList2.add(vVar3);
                    }
                }
                e2.a("QualitySelector", "sizeSortedQualities = " + b10 + ", fallback quality = " + vVar + ", largerQualities = " + arrayList + ", smallerQualities = " + arrayList2);
                int c10 = bVar.c();
                if (c10 == 0) {
                    return;
                }
                if (c10 == 1) {
                    set.addAll(arrayList);
                    set.addAll(arrayList2);
                } else if (c10 == 2) {
                    set.addAll(arrayList);
                } else if (c10 == 3) {
                    set.addAll(arrayList2);
                    set.addAll(arrayList);
                } else if (c10 == 4) {
                    set.addAll(arrayList2);
                } else {
                    throw new AssertionError("Unhandled fallback strategy: " + this.f7967b);
                }
            }
        }
    }

    private static void b(@NonNull v vVar) {
        boolean a10 = v.a(vVar);
        i.b(a10, "Invalid quality: " + vVar);
    }

    private static void c(@NonNull List<v> list) {
        for (v next : list) {
            boolean a10 = v.a(next);
            i.b(a10, "qualities contain invalid quality: " + next);
        }
    }

    @NonNull
    public static w d(@NonNull v vVar, @NonNull n nVar) {
        i.h(vVar, "quality cannot be null");
        i.h(nVar, "fallbackStrategy cannot be null");
        b(vVar);
        return new w(Arrays.asList(new v[]{vVar}), nVar);
    }

    @NonNull
    public static w e(@NonNull List<v> list, @NonNull n nVar) {
        i.h(list, "qualities cannot be null");
        i.h(nVar, "fallbackStrategy cannot be null");
        i.b(!list.isEmpty(), "qualities cannot be empty");
        c(list);
        return new w(list, nVar);
    }

    @Nullable
    public static Size g(@NonNull t tVar, @NonNull v vVar) {
        b(vVar);
        m e10 = a1.d(tVar).e(vVar);
        if (e10 != null) {
            return new Size(e10.p(), e10.n());
        }
        return null;
    }

    @NonNull
    public static List<v> h(@NonNull t tVar) {
        return a1.d(tVar).f();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<v> f(@NonNull t tVar) {
        List<v> f10 = a1.d(tVar).f();
        if (f10.isEmpty()) {
            e2.l("QualitySelector", "No supported quality on the device.");
            return new ArrayList();
        }
        e2.a("QualitySelector", "supportedQualities = " + f10);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<v> it = this.f7966a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            v next = it.next();
            if (next == v.f7962f) {
                linkedHashSet.addAll(f10);
                break;
            } else if (next == v.f7961e) {
                ArrayList arrayList = new ArrayList(f10);
                Collections.reverse(arrayList);
                linkedHashSet.addAll(arrayList);
                break;
            } else if (f10.contains(next)) {
                linkedHashSet.add(next);
            } else {
                e2.l("QualitySelector", "quality is not supported and will be ignored: " + next);
            }
        }
        a(f10, linkedHashSet);
        return new ArrayList(linkedHashSet);
    }

    @NonNull
    public String toString() {
        return "QualitySelector{preferredQualities=" + this.f7966a + ", fallbackStrategy=" + this.f7967b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}

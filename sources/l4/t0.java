package l4;

import androidx.core.util.d;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import x4.j;

public class t0 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f12077a = false;

    /* renamed from: b  reason: collision with root package name */
    private final Set<b> f12078b = new androidx.collection.b();

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, j> f12079c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Comparator<d<String, Float>> f12080d = new a();

    class a implements Comparator<d<String, Float>> {
        a() {
        }

        /* renamed from: a */
        public int compare(d<String, Float> dVar, d<String, Float> dVar2) {
            float floatValue = ((Float) dVar.f4669b).floatValue();
            float floatValue2 = ((Float) dVar2.f4669b).floatValue();
            if (floatValue2 > floatValue) {
                return 1;
            }
            if (floatValue > floatValue2) {
                return -1;
            }
            return 0;
        }
    }

    public interface b {
        void a(float f10);
    }

    public void a(String str, float f10) {
        if (this.f12077a) {
            j jVar = this.f12079c.get(str);
            if (jVar == null) {
                jVar = new j();
                this.f12079c.put(str, jVar);
            }
            jVar.a(f10);
            if (str.equals("__container")) {
                for (b a10 : this.f12078b) {
                    a10.a(f10);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void b(boolean z10) {
        this.f12077a = z10;
    }
}

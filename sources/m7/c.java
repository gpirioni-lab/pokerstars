package m7;

import com.liveperson.infra.i;
import com.liveperson.infra.v;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private b f12420a = b.PRODUCTION;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f12421a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                m7.c$b[] r0 = m7.c.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f12421a = r0
                m7.c$b r1 = m7.c.b.ALPHA     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f12421a     // Catch:{ NoSuchFieldError -> 0x001d }
                m7.c$b r1 = m7.c.b.QA     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: m7.c.a.<clinit>():void");
        }
    }

    public enum b {
        PRODUCTION,
        ALPHA,
        QA
    }

    public String a() {
        int i10 = a.f12421a[this.f12420a.ordinal()];
        if (i10 == 1) {
            return "lptag-a.liveperson.net";
        }
        if (i10 != 2) {
            return i.instance.getApplicationContext().getResources().getString(v.lptag_domain);
        }
        return i.instance.getApplicationContext().getResources().getString(v.lptag_qa_domain);
    }
}

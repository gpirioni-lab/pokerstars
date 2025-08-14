package km;

import im.o;
import im.p;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import sk.x;

public final class d implements c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final p f42514a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final o f42515b;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f42516a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                im.o$c$c[] r0 = im.o.c.C0767c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                im.o$c$c r1 = im.o.c.C0767c.CLASS     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                im.o$c$c r1 = im.o.c.C0767c.PACKAGE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                im.o$c$c r1 = im.o.c.C0767c.LOCAL     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f42516a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: km.d.a.<clinit>():void");
        }
    }

    public d(@NotNull p pVar, @NotNull o oVar) {
        this.f42514a = pVar;
        this.f42515b = oVar;
    }

    private final x<List<String>, List<String>, Boolean> c(int i10) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z10 = false;
        while (i10 != -1) {
            o.c q10 = this.f42515b.q(i10);
            String q11 = this.f42514a.q(q10.u());
            int i11 = a.f42516a[q10.s().ordinal()];
            if (i11 == 1) {
                linkedList2.addFirst(q11);
            } else if (i11 == 2) {
                linkedList.addFirst(q11);
            } else if (i11 == 3) {
                linkedList2.addFirst(q11);
                z10 = true;
            }
            i10 = q10.t();
        }
        return new x<>(linkedList, linkedList2, Boolean.valueOf(z10));
    }

    public boolean a(int i10) {
        return c(i10).f().booleanValue();
    }

    @NotNull
    public String b(int i10) {
        x<List<String>, List<String>, Boolean> c10 = c(i10);
        List a10 = c10.a();
        String r02 = z.r0(c10.b(), ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (a10.isEmpty()) {
            return r02;
        }
        return z.r0(a10, "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + '/' + r02;
    }

    @NotNull
    public String getString(int i10) {
        return this.f42514a.q(i10);
    }
}

package wf;

import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class a0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a0 f40584a = new a0();

    /* renamed from: b  reason: collision with root package name */
    private static i f40585b;

    /* renamed from: c  reason: collision with root package name */
    private static k f40586c;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40587a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                wf.i[] r0 = wf.i.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                wf.i r1 = wf.i.NationalIdentityCard     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                wf.i r1 = wf.i.DriversLicense     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                wf.i r1 = wf.i.Passport     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f40587a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: wf.a0.a.<clinit>():void");
        }
    }

    private a0() {
    }

    public final i a(int i10) {
        for (i iVar : i.values()) {
            if (iVar.getPyrSwigValue() == i10) {
                return iVar;
            }
        }
        return null;
    }

    public final k b(int i10) {
        T t10;
        boolean z10;
        Iterator<T> it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (((k) t10).getPyrSwigValue() == i10) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        return (k) t10;
    }

    public final i c() {
        return f40585b;
    }

    public final k d() {
        return f40586c;
    }

    @NotNull
    public final List<k> e() {
        int i10;
        i iVar = f40585b;
        if (iVar == null) {
            i10 = -1;
        } else {
            i10 = a.f40587a[iVar.ordinal()];
        }
        if (i10 == 1) {
            return q.e(k.CouncilTownHall);
        }
        if (i10 == 2) {
            return r.m(k.MinistryOfTransport, k.PoliceAuthorityPrefettura, k.VehicleRegistrationAuthority);
        } else if (i10 != 3) {
            return r.j();
        } else {
            return q.e(k.PoliceAuthorityQuestura);
        }
    }

    public final void f() {
        List<k> e10 = e();
        k kVar = f40586c;
        if (kVar != null && !z.X(e10, kVar)) {
            f40586c = null;
        }
        if (e10.size() == 1) {
            f40586c = (k) z.h0(e10);
        }
    }

    public final void g() {
        f40585b = null;
        f40586c = null;
    }

    public final void h(i iVar) {
        f40585b = iVar;
    }

    public final void i(k kVar) {
        f40586c = kVar;
    }
}

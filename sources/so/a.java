package so;

import org.bouncycastle.asn1.cmc.BodyPartID;
import org.joda.time.f;

public class a extends f {

    /* renamed from: h  reason: collision with root package name */
    private static final int f46472h;
    private static final long serialVersionUID = 5472298452022250685L;

    /* renamed from: f  reason: collision with root package name */
    private final f f46473f;

    /* renamed from: g  reason: collision with root package name */
    private final transient C0861a[] f46474g = new C0861a[(f46472h + 1)];

    /* renamed from: so.a$a  reason: collision with other inner class name */
    private static final class C0861a {

        /* renamed from: a  reason: collision with root package name */
        public final long f46475a;

        /* renamed from: b  reason: collision with root package name */
        public final f f46476b;

        /* renamed from: c  reason: collision with root package name */
        C0861a f46477c;

        /* renamed from: d  reason: collision with root package name */
        private String f46478d;

        /* renamed from: e  reason: collision with root package name */
        private int f46479e = Integer.MIN_VALUE;

        /* renamed from: f  reason: collision with root package name */
        private int f46480f = Integer.MIN_VALUE;

        C0861a(f fVar, long j10) {
            this.f46475a = j10;
            this.f46476b = fVar;
        }

        public String a(long j10) {
            C0861a aVar = this.f46477c;
            if (aVar != null && j10 >= aVar.f46475a) {
                return aVar.a(j10);
            }
            if (this.f46478d == null) {
                this.f46478d = this.f46476b.q(this.f46475a);
            }
            return this.f46478d;
        }

        public int b(long j10) {
            C0861a aVar = this.f46477c;
            if (aVar != null && j10 >= aVar.f46475a) {
                return aVar.b(j10);
            }
            if (this.f46479e == Integer.MIN_VALUE) {
                this.f46479e = this.f46476b.s(this.f46475a);
            }
            return this.f46479e;
        }

        public int c(long j10) {
            C0861a aVar = this.f46477c;
            if (aVar != null && j10 >= aVar.f46475a) {
                return aVar.c(j10);
            }
            if (this.f46480f == Integer.MIN_VALUE) {
                this.f46480f = this.f46476b.x(this.f46475a);
            }
            return this.f46480f;
        }
    }

    static {
        Integer num;
        int i10;
        try {
            num = Integer.getInteger("org.joda.time.tz.CachedDateTimeZone.size");
        } catch (SecurityException unused) {
            num = null;
        }
        if (num == null) {
            i10 = 512;
        } else {
            int i11 = 0;
            for (int intValue = num.intValue() - 1; intValue > 0; intValue >>= 1) {
                i11++;
            }
            i10 = 1 << i11;
        }
        f46472h = i10 - 1;
    }

    private a(f fVar) {
        super(fVar.n());
        this.f46473f = fVar;
    }

    private C0861a F(long j10) {
        long j11 = j10 & -4294967296L;
        C0861a aVar = new C0861a(this.f46473f, j11);
        long j12 = BodyPartID.bodyIdMax | j11;
        C0861a aVar2 = aVar;
        while (true) {
            long A = this.f46473f.A(j11);
            if (A == j11 || A > j12) {
                return aVar;
            }
            C0861a aVar3 = new C0861a(this.f46473f, A);
            aVar2.f46477c = aVar3;
            aVar2 = aVar3;
            j11 = A;
        }
        return aVar;
    }

    public static a G(f fVar) {
        if (fVar instanceof a) {
            return (a) fVar;
        }
        return new a(fVar);
    }

    private C0861a H(long j10) {
        int i10 = (int) (j10 >> 32);
        C0861a[] aVarArr = this.f46474g;
        int i11 = f46472h & i10;
        C0861a aVar = aVarArr[i11];
        if (aVar != null && ((int) (aVar.f46475a >> 32)) == i10) {
            return aVar;
        }
        C0861a F = F(j10);
        aVarArr[i11] = F;
        return F;
    }

    public long A(long j10) {
        return this.f46473f.A(j10);
    }

    public long C(long j10) {
        return this.f46473f.C(j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f46473f.equals(((a) obj).f46473f);
        }
        return false;
    }

    public int hashCode() {
        return this.f46473f.hashCode();
    }

    public String q(long j10) {
        return H(j10).a(j10);
    }

    public int s(long j10) {
        return H(j10).b(j10);
    }

    public int x(long j10) {
        return H(j10).c(j10);
    }

    public boolean y() {
        return this.f46473f.y();
    }
}

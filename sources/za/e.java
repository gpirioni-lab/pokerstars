package za;

import com.liveperson.api.response.model.h;
import com.liveperson.infra.c;
import com.liveperson.infra.n;
import java.util.List;
import lb.f;
import sa.n0;
import x8.o;

public class e implements c {

    /* renamed from: a  reason: collision with root package name */
    private String f28949a;

    /* renamed from: b  reason: collision with root package name */
    private String f28950b;

    /* renamed from: c  reason: collision with root package name */
    private List<Integer> f28951c;

    /* renamed from: d  reason: collision with root package name */
    private String f28952d;

    /* renamed from: e  reason: collision with root package name */
    private String f28953e;

    /* renamed from: f  reason: collision with root package name */
    private f7.e f28954f;

    /* renamed from: g  reason: collision with root package name */
    private h f28955g;

    public e(String str, String str2, String str3, String str4, List<Integer> list) {
        this.f28950b = str;
        this.f28949a = str2;
        this.f28952d = str3;
        this.f28953e = str4;
        this.f28951c = list;
    }

    public void execute() {
        if (n0.b().a().E().d() != n.CLOSE) {
            if (this.f28954f == null) {
                if (this.f28949a == null || !com.liveperson.infra.e.b().e(this.f28949a)) {
                    this.f28954f = f7.e.ACCEPT;
                    return;
                }
                this.f28954f = f7.e.READ;
            }
            f fVar = new f(this.f28950b, this.f28952d, this.f28953e, this.f28954f, this.f28951c);
            fVar.l(this.f28955g);
            u7.c.f17176a.a("DeliveryStatusUpdateCommand", String.format("Sending status update request to the agent. Sequence: %s, Status: %s", new Object[]{this.f28951c, this.f28954f}));
            o.c().j(fVar);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, int r13, f7.e r14) {
        /*
            r8 = this;
            r0 = 1
            java.lang.Integer[] r0 = new java.lang.Integer[r0]
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r1 = 0
            r0[r1] = r13
            java.util.List r7 = java.util.Arrays.asList(r0)
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r8.f28954f = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: za.e.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, f7.e):void");
    }

    public e(String str, String str2, String str3, String str4, int i10, f7.e eVar, h hVar) {
        this(str, str2, str3, str4, i10, eVar);
        this.f28955g = hVar;
    }
}

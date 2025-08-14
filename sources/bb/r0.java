package bb;

import com.liveperson.infra.g;
import gb.o3;
import java.util.ArrayList;
import sa.j0;
import sa.p0;

public class r0 extends za.a {

    class a implements g<o3, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            if (r0.this.f28919f != null) {
                r0.this.f28919f.b(p0.QUERY_MESSAGES, new Exception("unexpected QueryMessages"));
            }
        }

        /* renamed from: b */
        public void onSuccess(o3 o3Var) {
            if (r0.this.f28919f != null) {
                r0.this.f28919f.a();
            }
        }
    }

    public r0(j0 j0Var, String str, String str2, String str3, boolean z10) {
        super(j0Var, str, str2, str3, z10);
    }

    public void execute() {
        this.f28917d.f28014e.y1(this.f28916c, new ArrayList(), true, this.f28918e, new a());
    }
}

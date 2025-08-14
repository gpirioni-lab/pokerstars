package bb;

import android.text.TextUtils;
import b7.p;
import cb.f;
import lb.q;
import sa.j0;
import sa.p0;
import u7.c;
import x8.g;
import x8.o;

public class o0 extends e {

    /* renamed from: c  reason: collision with root package name */
    protected final j0 f20499c;

    class a implements g<p.a> {
        a() {
        }

        public void a() {
            o0.this.f20445b.b(p0.SUBSCRIBE, new Exception("SubscribeExConversationsTask"));
        }

        /* renamed from: b */
        public void onSuccess(p.a aVar) {
            o0.this.f20445b.a();
        }
    }

    public o0(j0 j0Var) {
        this.f20499c = j0Var;
    }

    public void execute() {
        c.f17176a.i("SubscribeExConversationsTask", "Running SubscribeExConversation task...");
        String Q = this.f20499c.Q(this.f20451a);
        if (!TextUtils.isEmpty(Q)) {
            long j10 = this.f20499c.f28010a.j(this.f20451a);
            long h10 = this.f20499c.f28010a.h(this.f20451a);
            long j11 = 0;
            if (j10 != 0) {
                j11 = j10 - h10;
            }
            j0 j0Var = this.f20499c;
            f fVar = j0Var.f28010a;
            String str = this.f20451a;
            q qVar = new q(fVar, j11, str, j0Var.f28011b.g(str), Q);
            qVar.a(new a());
            o.c().j(qVar);
        }
    }
}

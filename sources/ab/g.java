package ab;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import c9.d;
import com.liveperson.infra.c;
import com.liveperson.infra.q;
import gb.h4;
import java.util.List;
import sa.j0;
import w7.b;
import w8.h;

public class g implements c {

    /* renamed from: a  reason: collision with root package name */
    private final j0 f19016a;

    /* renamed from: b  reason: collision with root package name */
    private final k7.a f19017b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f19018c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f19019d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f19020e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public String f19021f;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public com.liveperson.infra.g<Void, Exception> f19022g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public f f19023h;

    class a implements com.liveperson.infra.g<Void, Exception> {

        /* renamed from: ab.g$a$a  reason: collision with other inner class name */
        class C0271a implements com.liveperson.infra.g<Void, Exception> {
            C0271a() {
            }

            /* renamed from: a */
            public void onError(Exception exc) {
                if (g.this.f19022g != null) {
                    g.this.f19022g.onError(exc);
                }
            }

            /* renamed from: b */
            public void onSuccess(Void voidR) {
                b.e().k("IS_PUSHER_REGISTERED_PREFERENCE_KEY", g.this.f19018c, true);
                b.e().j("CONSUMER_UNREGISTER_PUSHER_PREFERENCE_KEY", g.this.f19018c);
                if (g.this.f19022g != null) {
                    g.this.f19022g.onSuccess(voidR);
                }
            }
        }

        a() {
        }

        private void c(Exception exc) {
            if (g.this.f19022g != null) {
                g.this.f19022g.onError(exc);
            }
        }

        private void d(String str, String str2, List<String> list) {
            u7.c cVar = u7.c.f17176a;
            cVar.i("RegisterPusherCommand", "Running register pusher with token " + cVar.m(g.this.f19019d));
            String a10 = g.this.f19023h.a();
            String b10 = g.this.f19023h.b();
            d.f17408a.q(g.this.f19020e);
            new h(str, str2, g.this.f19021f, g.this.f19019d, a10, g.this.f19020e, b10, list, true).d(new C0271a()).execute();
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            c(exc);
        }

        /* renamed from: b */
        public void onSuccess(Void voidR) {
            List<String> c10 = g.this.f19023h.c();
            String e10 = g.this.f19023h.e();
            if (TextUtils.isEmpty(e10)) {
                u7.c.f17176a.d("RegisterPusherCommand", r7.a.ERR_0000014C, "pusherDomain does not exists. Failed to register push");
                c(new Exception("Pusher domain is empty!, SDK may not initialized!"));
                return;
            }
            String format = String.format("https://%s/api/account/%s/device/register", new Object[]{e10, g.this.f19018c});
            String d10 = g.this.f19023h.d();
            if (TextUtils.isEmpty(d10)) {
                u7.c.f17176a.p("RegisterPusherCommand", "fetchConsumerIdAndSendRequest: Cannot get consumerId. Quit register pusher");
                c(new Exception("Failed to register pusher. Error: Missing consumerID"));
                return;
            }
            d(format, d10, c10);
        }
    }

    public g(j0 j0Var, String str, String str2, String str3, q qVar, k7.a aVar, @Nullable com.liveperson.infra.g<Void, Exception> gVar) {
        this.f19016a = j0Var;
        this.f19018c = str;
        this.f19019d = str3;
        this.f19020e = qVar.getPlatform();
        this.f19021f = str2;
        this.f19017b = aVar;
        this.f19022g = gVar;
    }

    public void execute() {
        k7.a aVar;
        this.f19023h = new f(this.f19018c, this.f19016a);
        u7.c cVar = u7.c.f17176a;
        cVar.i("RegisterPusherCommand", "execute with token " + cVar.m(this.f19019d));
        if (TextUtils.isEmpty(this.f19021f)) {
            this.f19021f = b.e().i("APP_ID_PREFERENCE_KEY", this.f19018c, "");
        } else {
            b.e().n("APP_ID_PREFERENCE_KEY", this.f19018c, this.f19021f);
        }
        if (TextUtils.isEmpty(this.f19019d)) {
            String i10 = b.e().i("PUSHER_DEVICE_TOKEN_PREFERENCE_KEY", this.f19018c, "");
            this.f19019d = i10;
            if (TextUtils.isEmpty(i10)) {
                cVar.p("RegisterPusherCommand", "device token is empty. skip register pusher.");
                return;
            }
        } else {
            b.e().n("PUSHER_DEVICE_TOKEN_PREFERENCE_KEY", this.f19018c, this.f19019d);
        }
        if (!new h4(this.f19016a.f28011b, this.f19018c, new a()).b() && (aVar = this.f19017b) != null) {
            this.f19016a.w(this.f19018c, aVar, (com.liveperson.infra.d) null, true);
        }
    }
}

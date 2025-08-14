package e8;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.liveperson.infra.o;
import java.lang.ref.WeakReference;
import m7.b;
import o9.n;
import sa.n0;
import u7.c;
import y7.p;
import y7.t;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final n f18407a;

    /* renamed from: b  reason: collision with root package name */
    private a f18408b;

    /* renamed from: c  reason: collision with root package name */
    private a f18409c;

    /* renamed from: d  reason: collision with root package name */
    protected o f18410d;

    /* renamed from: e  reason: collision with root package name */
    private o f18411e;

    /* renamed from: f  reason: collision with root package name */
    private WeakReference<Context> f18412f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f18413g = (!b.b(p.disableTTRPopup));

    /* renamed from: h  reason: collision with root package name */
    private boolean f18414h = b.b(p.ttr_message_off_hours_enabled);

    public d(Context context, Resources resources, View view, n nVar) {
        this.f18407a = nVar;
        this.f18408b = new g(resources, view.findViewById(t.lpui_recycler_view));
        this.f18409c = new f(resources, (TextView) view.findViewById(t.lpmessaging_ui_off_hours_view));
        this.f18412f = new WeakReference<>(context);
    }

    private boolean d(Intent intent) {
        return this.f18407a.a().equals(intent.getStringExtra("CONVERSATION_TARGET_ID"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(Context context, Intent intent) {
        c.f17176a.a("InlineMessagesController", "Off hours broadcast");
        if (d(intent)) {
            k(context, intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(Context context, Intent intent) {
        Context context2;
        c.f17176a.a("InlineMessagesController", "TTR broadcast");
        if (d(intent) && (context2 = this.f18412f.get()) != null) {
            l(context2, intent);
        }
    }

    private void i() {
        if (this.f18414h) {
            o oVar = this.f18411e;
            if (oVar == null) {
                this.f18411e = new o.b().b("BROADCAST_UPDATE_CONVERSATION_OFF_HOURS").c(new c(this));
            } else {
                oVar.e();
            }
        }
    }

    private void k(Context context, Intent intent) {
        this.f18408b.hide();
        this.f18409c.a(context, intent);
    }

    private void l(Context context, Intent intent) {
        this.f18409c.hide();
        this.f18408b.a(context, intent);
    }

    public void c() {
        this.f18409c.hide();
        this.f18408b.hide();
    }

    public void g() {
        this.f18408b.hide();
    }

    public void h(String str) {
        j();
        i();
        n0.b().a().f28013d.r1(str);
    }

    /* access modifiers changed from: protected */
    public void j() {
        if (this.f18413g) {
            o oVar = this.f18410d;
            if (oVar == null) {
                this.f18410d = new o.b().b("BROADCAST_UPDATE_CONVERSATION_TTR").c(new b(this));
            } else {
                oVar.e();
            }
        }
    }

    public void m() {
        o oVar = this.f18411e;
        if (oVar != null) {
            oVar.f();
        }
        o oVar2 = this.f18410d;
        if (oVar2 != null) {
            oVar2.f();
        }
    }
}

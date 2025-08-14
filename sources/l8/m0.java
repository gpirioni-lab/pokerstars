package l8;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.liveperson.infra.g;
import com.liveperson.infra.ui.view.ui.CustomTextView;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import gb.x3;
import gb.z3;
import k9.i;
import p7.e;
import s9.w;
import sa.j0;
import sa.n0;
import y7.s;
import y7.t;
import y7.y;

public class m0 extends i0 implements n7.b {
    private ImageView A;
    /* access modifiers changed from: private */
    public ProgressBar B;
    /* access modifiers changed from: private */
    public CustomTextView C;
    private String D;
    /* access modifiers changed from: private */
    public long E = -1;
    /* access modifiers changed from: private */
    public long F = -1;
    /* access modifiers changed from: private */
    public String G;
    /* access modifiers changed from: private */
    public String H;
    private boolean I = false;
    private boolean K = false;
    /* access modifiers changed from: private */
    public ValueAnimator L;
    /* access modifiers changed from: private */
    public w O;
    private p0 P;
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public ImageView f18660z;

    class a extends p0 {
        a(View view, z3.c cVar) {
            super(view, cVar);
        }

        /* access modifiers changed from: protected */
        public void f() {
            l();
            this.f18672a.setVisibility(4);
            m0.this.f18660z.setVisibility(0);
        }

        /* access modifiers changed from: protected */
        public void g() {
            l();
            this.f18672a.setVisibility(0);
            m0.this.f18660z.setVisibility(4);
            this.f18672a.setImageResource(s.lpmessaging_ui_voice_download);
            m0 m0Var = m0.this;
            m0Var.L0(m0Var.H, m0.this.F, m0.this.E, m0.this.G);
        }

        /* access modifiers changed from: protected */
        public void h() {
            this.f18672a.setVisibility(0);
            m0.this.f18660z.setVisibility(4);
            k();
        }
    }

    class b implements w.d {
        b() {
        }

        public void a(boolean z10, String str) {
            u7.c.f17176a.a("AmsConsumerVoiceViewHolder", "onPlaybackCompleted: audio playback reached end of file");
            m0.this.O.o().c(m0.this);
            m0.this.O0(false);
        }

        public void b(String str, int i10) {
        }
    }

    class c implements g<Integer, Exception> {
        c() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c.f17176a.q("AmsConsumerVoiceViewHolder", "onError: error getting the voice file duration. Set 00:00", exc);
            m0.this.C.setText("00:00");
        }

        /* renamed from: b */
        public void onSuccess(Integer num) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsConsumerVoiceViewHolder", "onSuccess: set the duration string from milliseconds: " + num);
            m0.this.C.setVisibility(0);
            m0.this.C.setText(s9.g.c((long) num.intValue()));
        }
    }

    class d implements w.d {
        d() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(ValueAnimator valueAnimator) {
            m0.this.B.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }

        public void a(boolean z10, String str) {
            u7.c.f17176a.a("AmsConsumerVoiceViewHolder", "onPlaybackCompleted: audio playback reached end of file");
            m0.this.O.o().c(m0.this);
            m0.this.O0(false);
        }

        public void b(String str, int i10) {
            m0.this.O0(true);
            ValueAnimator unused = m0.this.L = ValueAnimator.ofInt(new int[]{0, i10});
            m0.this.L.setDuration((long) i10);
            m0.this.L.setInterpolator(new LinearInterpolator());
            m0.this.B.setMax(i10);
            m0.this.L.addUpdateListener(new n0(this));
            m0.this.L.start();
        }
    }

    public m0(View view, z3.c cVar, String str) {
        super(view, cVar);
        this.f18660z = (ImageView) view.findViewById(t.lpui_voice_play_pause_button);
        this.B = (ProgressBar) view.findViewById(t.lpui_voice_play_progress_bar);
        this.C = (CustomTextView) view.findViewById(t.lpui_voice_duration_text_view);
        this.A = (ImageView) view.findViewById(t.lpui_message_status_image);
        this.D = str;
        this.O = n0.b().a().B();
        this.P = new a(view, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G0(ValueAnimator valueAnimator) {
        this.B.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H0(String str, long j10, long j11, String str2, View view) {
        if (!n0.b().a().f28010a.p(this.D)) {
            u7.c.f17176a.a("AmsConsumerVoiceViewHolder", "onClick: Socket not ready, play fail animation");
            this.P.j();
            return;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConsumerVoiceViewHolder", "onClick: Download voice file " + str);
        j0 a10 = n0.b().a();
        ua.g gVar = ua.g.VOICE;
        String str3 = this.D;
        a10.x(gVar, str3, str3, str, j10, j11, str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I0(String str, View view) {
        if (this.K) {
            u7.c.f17176a.a("AmsConsumerVoiceViewHolder", "Play/pause button clicked. Stop playing");
            i();
            return;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConsumerVoiceViewHolder", "Play/pause button clicked. Start playing file: " + str);
        J0(str);
    }

    /* access modifiers changed from: private */
    public void L0(String str, long j10, long j11, String str2) {
        this.A.setOnClickListener(new k0(this, str, j10, j11, str2));
    }

    private void M0(String str) {
        w.n(str, new c());
    }

    private void N0(String str) {
        this.f18660z.setOnClickListener(new j0(this, str));
    }

    /* access modifiers changed from: private */
    public void O0(boolean z10) {
        Drawable drawable;
        this.K = z10;
        if (z10) {
            drawable = androidx.core.content.a.getDrawable(this.itemView.getContext(), s.lp_messaging_ui_ic_voice_pause);
            this.f18660z.setContentDescription(s9.c.f().getString(i.lp_accessibility_audio_pause_button));
        } else {
            drawable = androidx.core.content.a.getDrawable(this.itemView.getContext(), s.lp_messaging_ui_ic_voice_play);
            this.f18660z.setContentDescription(s9.c.f().getString(i.lp_accessibility_audio_play_button));
            this.L.cancel();
            this.B.setProgress(0);
        }
        this.f18660z.setImageDrawable(drawable);
    }

    public void A() {
        super.A();
        u7.c.f17176a.a("AmsConsumerVoiceViewHolder", "recycle: recycling AmsConsumerVoiceViewHolder");
        if (this.K) {
            this.L.cancel();
            this.B.setProgress(0);
            this.O.o().c(this);
        }
        this.I = false;
        this.K = false;
    }

    public void J0(String str) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConsumerVoiceViewHolder", "playVoiceMessage: play audio file: " + str);
        this.O.o().b(this);
        this.O.D();
        this.O.z(str, str, new d());
    }

    public void K0(String str, int i10, int i11) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsConsumerVoiceViewHolder", "setCurrentPlaying: binding currently playing file. FilePath = " + str + ", Location = " + i10 + ", Duration = " + i11);
        O0(true);
        this.O.o().b(this);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("setCurrentPlaying: current location: ");
        sb2.append(this.O.m());
        cVar.a("AmsConsumerVoiceViewHolder", sb2.toString());
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{i10, i11});
        this.L = ofInt;
        ofInt.setDuration((long) (i11 - i10));
        this.L.setInterpolator(new LinearInterpolator());
        this.B.setMax(i11);
        this.L.addUpdateListener(new l0(this));
        this.L.start();
        this.O.h(str, new b());
    }

    public void P0(String str, e.a aVar, x3 x3Var) {
        this.C.setVisibility(4);
        this.H = x3Var.f().i();
        this.F = x3Var.j().d();
        this.E = x3Var.f().c();
        this.G = x3Var.j().b();
        if (!TextUtils.isEmpty(str)) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsConsumerVoiceViewHolder", this.A.hashCode() + " fullImagePath available loadStatus = " + aVar);
            this.f18660z.setImageDrawable(androidx.core.content.a.getDrawable(this.itemView.getContext(), s.lp_messaging_ui_ic_voice_play));
            M0(str);
            N0(str);
            this.P.d(aVar);
            return;
        }
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a("AmsConsumerVoiceViewHolder", this.A.hashCode() + " previewUri available loadStatus = " + aVar);
        L0(this.H, this.F, this.E, this.G);
        this.P.c(aVar);
    }

    public void Q() {
        Context context = getContext();
        if (context != null) {
            String string = context.getResources().getString(y.lp_accessibility_you);
            String string2 = context.getResources().getString(y.lp_accessibility_voice);
            this.f18629q.setContentDescription(context.getResources().getString(y.lp_accessibility_resend) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + string2);
            C(string + ", " + string2 + ": " + this.f26477n);
        }
    }

    public void i() {
        u7.c.f17176a.a("AmsConsumerVoiceViewHolder", "stopPlaying: stop playing audio file");
        this.O.o().c(this);
        this.O.D();
        O0(false);
    }

    /* access modifiers changed from: protected */
    public int l0(n8.d dVar, z3.c cVar) {
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a("AmsConsumerVoiceViewHolder", "resend: resending message: " + cVar2.m(dVar.e()));
        return n0.b().a().F0(dVar.c(), dVar.b(), this.E, cVar, false);
    }

    public void m(Bundle bundle, n8.d dVar) {
        super.m(bundle, dVar);
        this.P.b(bundle);
        this.E = bundle.getLong("EXTRA_FILE_ROW_ID", this.E);
        String string = bundle.getString("EXTRA_LOCAL_URL", (String) null);
        if (!this.I && !TextUtils.isEmpty(string)) {
            M0(string);
            N0(string);
        }
        Q();
    }
}

package com.liveperson.infra.messaging_ui.uicomponents;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.os.Handler;
import android.os.Message;
import android.os.Vibrator;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.gms.common.util.Strings;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.liveperson.infra.v;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import s9.c0;
import s9.d0;
import s9.e0;
import s9.w;
import sa.j0;
import sa.n0;
import y7.p;
import y7.q;
import y7.s;
import y7.u;
import y7.y;

public class AmsEnterMessage extends o9.f {

    /* renamed from: v0  reason: collision with root package name */
    public static int f18147v0 = 100;
    public int C;
    public Handler D = new Handler();
    private p8.b E = p8.b.ACTIVE;
    private ValueAnimator F;
    private ValueAnimator G;
    protected ProgressBar H;
    protected TextView I;
    protected TextView K;
    protected int L;
    private ViewGroup O;
    private ViewGroup P;
    private ViewGroup Q;
    private ViewGroup R;
    private z7.a S;
    protected ImageButton T;

    /* renamed from: a0  reason: collision with root package name */
    protected ImageButton f18148a0;

    /* renamed from: f0  reason: collision with root package name */
    protected ImageView f18149f0;
    /* access modifiers changed from: private */

    /* renamed from: g0  reason: collision with root package name */
    public CircularProgressIndicator f18150g0;

    /* renamed from: h0  reason: collision with root package name */
    protected n9.a f18151h0;

    /* renamed from: i0  reason: collision with root package name */
    private SpeechRecognizer f18152i0;

    /* renamed from: j0  reason: collision with root package name */
    private boolean f18153j0 = false;

    /* renamed from: k0  reason: collision with root package name */
    private boolean f18154k0 = false;
    /* access modifiers changed from: private */

    /* renamed from: l0  reason: collision with root package name */
    public boolean f18155l0 = false;
    /* access modifiers changed from: private */

    /* renamed from: m0  reason: collision with root package name */
    public String f18156m0 = null;
    /* access modifiers changed from: private */

    /* renamed from: n0  reason: collision with root package name */
    public WeakReference<Timer> f18157n0;

    /* renamed from: o0  reason: collision with root package name */
    private WeakReference<TimerTask> f18158o0;

    /* renamed from: p0  reason: collision with root package name */
    private WeakReference<d0> f18159p0;

    /* renamed from: q0  reason: collision with root package name */
    private WeakReference<w.f> f18160q0;

    /* renamed from: r0  reason: collision with root package name */
    private View.OnClickListener f18161r0;
    /* access modifiers changed from: private */

    /* renamed from: s0  reason: collision with root package name */
    public o f18162s0 = o.STOPPED;

    /* renamed from: t0  reason: collision with root package name */
    private s9.h f18163t0 = new f();

    /* renamed from: u0  reason: collision with root package name */
    private Handler f18164u0 = new Handler(new h());

    class a implements com.liveperson.infra.h {
        a() {
        }

        public void a() {
            AmsEnterMessage.this.o1();
        }

        public void b() {
            u7.c.f17176a.p("AmsEnterMessage", "onPermissionsDenied: Record voice permissions denied by user");
        }
    }

    class b extends androidx.core.view.a {
        b() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.accessibility.l lVar) {
            super.onInitializeAccessibilityNodeInfo(view, lVar);
            lVar.b0((CharSequence) null);
        }

        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            view.setClickable(false);
            view.setLongClickable(true);
        }
    }

    class c extends androidx.core.view.a {
        c() {
        }

        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            view.setClickable(true);
            view.setLongClickable(false);
        }
    }

    class d extends androidx.core.view.a {
        d() {
        }

        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            view.setClickable(true);
            view.setLongClickable(false);
        }
    }

    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18169a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage$o[] r0 = com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage.o.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18169a = r0
                com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage$o r1 = com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage.o.RECORDING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f18169a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage$o r1 = com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage.o.PLAYING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f18169a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage$o r1 = com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage.o.PAUSED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f18169a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage$o r1 = com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage.o.MAX_REACHED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f18169a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage$o r1 = com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage.o.STOPPED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage.e.<clinit>():void");
        }
    }

    class f extends s9.h {
        f() {
        }

        /* access modifiers changed from: protected */
        public void a() {
            AmsEnterMessage.this.m1();
            AmsEnterMessage.this.f0();
        }
    }

    class g implements com.liveperson.infra.h {
        g() {
        }

        public void a() {
            AmsEnterMessage.this.A1();
        }

        public void b() {
            boolean unused = AmsEnterMessage.this.f18155l0 = false;
            u7.c.f17176a.p("AmsEnterMessage", "onPermissionsDenied: Record voice permissions denied by user");
        }
    }

    class h implements Handler.Callback {
        h() {
        }

        public boolean handleMessage(Message message) {
            if (message.what != 117) {
                return true;
            }
            AmsEnterMessage amsEnterMessage = AmsEnterMessage.this;
            amsEnterMessage.f18151h0.d(amsEnterMessage.T, amsEnterMessage.getResources().getString(k9.i.lp_mic_tooltip_release));
            return true;
        }
    }

    class i implements w.f {
        i() {
        }

        public void a() {
            u7.c.f17176a.a("AmsEnterMessage", "refreshProgressBar");
            AmsEnterMessage.this.u1();
        }

        public void b() {
            u7.c.f17176a.a("AmsEnterMessage", "onStopListening");
            AmsEnterMessage.this.f0();
        }
    }

    class j extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        int f18174a = AmsEnterMessage.f18147v0;

        j() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b() {
            AmsEnterMessage.this.f0();
        }

        public void run() {
            this.f18174a--;
            AmsEnterMessage.this.f18150g0.setProgressCompat(this.f18174a, true);
            if (this.f18174a == 0 && AmsEnterMessage.this.f18157n0 != null && AmsEnterMessage.this.f18157n0.get() != null) {
                ((Timer) AmsEnterMessage.this.f18157n0.get()).cancel();
                AmsEnterMessage.this.D.post(new a(this));
            }
        }
    }

    class k implements w.e {
        k() {
        }

        public void a(@Nullable String str) {
            o unused = AmsEnterMessage.this.f18162s0 = o.MAX_REACHED;
            AmsEnterMessage.this.q1(str);
        }

        public void b(@Nullable String str) {
            if (AmsEnterMessage.this.f18162s0 == o.RECORDING) {
                o unused = AmsEnterMessage.this.f18162s0 = o.PAUSED;
                AmsEnterMessage.this.q1(str);
            }
        }
    }

    class l implements com.liveperson.infra.g<String, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f18177a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f18178b;

        class a implements com.liveperson.infra.g<Integer, Exception> {
            a() {
            }

            /* renamed from: a */
            public void onError(Exception exc) {
            }

            /* renamed from: b */
            public void onSuccess(Integer num) {
                l lVar = l.this;
                if (!lVar.f18178b) {
                    AmsEnterMessage.this.K.setText(s9.g.c((long) num.intValue()));
                    AmsEnterMessage amsEnterMessage = AmsEnterMessage.this;
                    String string = amsEnterMessage.getResources().getString(y.lp_accessibility_voice_stop_recording_activated);
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    amsEnterMessage.O0(String.format(string, new Object[]{Long.valueOf(timeUnit.toMinutes((long) num.intValue()) - TimeUnit.HOURS.toMinutes(timeUnit.toHours((long) num.intValue()))), Long.valueOf(timeUnit.toSeconds((long) num.intValue()) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes((long) num.intValue())))}));
                }
            }
        }

        l(Runnable runnable, boolean z10) {
            this.f18177a = runnable;
            this.f18178b = z10;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c.f17176a.b("AmsEnterMessage", "voice recording failed to stop", exc);
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            String unused = AmsEnterMessage.this.f18156m0 = str;
            o unused2 = AmsEnterMessage.this.f18162s0 = o.PAUSED;
            AmsEnterMessage.this.B1();
            Runnable runnable = this.f18177a;
            if (runnable != null) {
                runnable.run();
            } else {
                AmsEnterMessage.this.E1(true);
            }
            w.n(str, new a());
        }
    }

    class m implements w.d {
        m() {
        }

        public void a(boolean z10, String str) {
            AmsEnterMessage.this.B1();
            o unused = AmsEnterMessage.this.f18162s0 = o.PAUSED;
            AmsEnterMessage.this.E1(true);
        }

        public void b(String str, int i10) {
            o unused = AmsEnterMessage.this.f18162s0 = o.PLAYING;
            AmsEnterMessage.this.setDurationText(i10);
            AmsEnterMessage.this.M0(i10);
            AmsEnterMessage.this.E1(true);
        }
    }

    class n implements com.liveperson.infra.h {
        n() {
        }

        public void a() {
            if (!AmsEnterMessage.this.V0()) {
                String string = AmsEnterMessage.this.getResources().getString(k9.i.lp_mic_tooltip_long_press);
                if (!((AccessibilityManager) AmsEnterMessage.this.getContext().getSystemService("accessibility")).isEnabled()) {
                    AmsEnterMessage amsEnterMessage = AmsEnterMessage.this;
                    amsEnterMessage.f18151h0.d(amsEnterMessage.T, string);
                }
                AmsEnterMessage.this.O0(string);
            }
        }

        public void b() {
            u7.c.f17176a.p("AmsEnterMessage", "onPermissionsDenied: Record voice permissions denied by user");
        }
    }

    private enum o {
        STOPPED,
        MAX_REACHED,
        RECORDING,
        PAUSED,
        PLAYING
    }

    public AmsEnterMessage(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: private */
    public void A1() {
        u7.c.f17176a.a("AmsEnterMessage", "startSpeechRecognition");
        this.f18155l0 = true;
        n9.a aVar = this.f18151h0;
        if (aVar != null) {
            aVar.c(true);
        }
        getContext().getApplicationContext().registerReceiver(this.f18163t0, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
        n0.b().a().B().o().d();
        I1();
        this.f27500a.setHint(m7.b.h(v.lp_enter_message_speech_recognition_state));
        if (this.f18152i0 == null) {
            this.f18152i0 = e0.f27872a.a();
        }
        WeakReference<d0> weakReference = this.f18159p0;
        if (weakReference == null || weakReference.get() == null) {
            U0();
            this.f18159p0 = new WeakReference<>(new d0(this.f27500a, this.f18160q0.get()));
        }
        this.f18152i0.setRecognitionListener(this.f18159p0.get());
        this.f18152i0.startListening(n0.b().a().B().A(c0.b().c(getContext())));
        setVoiceControlButtonPreferences(false);
        u1();
    }

    /* access modifiers changed from: private */
    public void B1() {
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    private void C1() {
        ImageView imageView = this.f18149f0;
        if (imageView != null) {
            imageView.setVisibility(8);
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f18149f0.setColorFilter((ColorFilter) null);
                this.F = null;
            }
        }
    }

    private void D1() {
        try {
            getContext().getApplicationContext().unregisterReceiver(this.f18163t0);
        } catch (IllegalArgumentException e10) {
            u7.c.f17176a.q("AmsEnterMessage", "unregisterDetectHeadsetUnpluggedBroadcastReceiver: receiver is not registered", e10);
        }
    }

    /* access modifiers changed from: private */
    public void E1(boolean z10) {
        int i10;
        h0();
        if (this.T != null) {
            int i11 = e.f18169a[this.f18162s0.ordinal()];
            if (i11 == 1 || i11 == 2) {
                z1();
            } else if (i11 == 3 || i11 == 4) {
                y1();
            } else {
                x1();
                if (W0()) {
                    setSpeechRecognitionControlButtonPreferences(true);
                }
            }
            u7.c cVar = u7.c.f17176a;
            cVar.a("AmsEnterMessage", "setVisibility. voiceButtonEnabled " + this.f18153j0);
            ImageButton imageButton = this.T;
            if (this.f18153j0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageButton.setVisibility(i10);
        }
        o oVar = this.f18162s0;
        if (oVar == o.STOPPED || oVar == o.PAUSED) {
            C1();
            B1();
        }
        if ((z10 && this.f27505f.getNextView() == this.P) || (!z10 && this.f27505f.getNextView() == this.O)) {
            this.f27505f.showNext();
        }
    }

    private void F1() {
        if (this.f18155l0) {
            this.f18150g0.setVisibility(0);
        } else {
            this.f18150g0.setVisibility(8);
        }
    }

    private void G1() {
        if (this.f27510k || m7.b.b(p.f18957s)) {
            this.T.setEnabled(true);
            this.T.setAlpha(1.0f);
            return;
        }
        this.T.setEnabled(false);
        this.T.setAlpha(0.5f);
    }

    /* access modifiers changed from: private */
    public void H1() {
        if (!Strings.isEmptyOrWhitespace(this.f18156m0)) {
            n0.b().a().L0(ua.g.VOICE, this.f27506g.b(), this.f27506g.a(), this.f18156m0, "", false);
        }
        this.f18162s0 = o.STOPPED;
        this.f18156m0 = null;
        E1(false);
    }

    private void I1() {
        if (getContext().checkCallingOrSelfPermission("android.permission.VIBRATE") == 0) {
            ((Vibrator) getContext().getSystemService("vibrator")).vibrate((long) m7.b.g(u.lp_on_recording_max_time_vibrate_ms));
        }
    }

    private int L0(int i10, float f10) {
        return Color.argb(Math.round(((float) Color.alpha(i10)) * f10), Color.red(i10), Color.green(i10), Color.blue(i10));
    }

    /* access modifiers changed from: private */
    public void M0(int i10) {
        if (this.H != null && this.K != null) {
            ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{0, i10});
            this.G = ofInt;
            ofInt.setDuration((long) i10);
            this.G.setInterpolator(new LinearInterpolator());
            this.H.setMax(i10);
            this.G.addUpdateListener(new d8.c(this));
            this.G.start();
        }
    }

    private void N0() {
        if (this.f18149f0 != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
            this.F = ofFloat;
            ofFloat.addUpdateListener(new d8.b(this));
            this.F.setDuration(1000);
            this.F.setRepeatMode(2);
            this.F.setRepeatCount(-1);
            this.F.start();
            this.f18149f0.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public void O0(CharSequence charSequence) {
        z7.a aVar = this.S;
        if (aVar != null) {
            aVar.p(charSequence);
        }
    }

    private void Q0(ImageView imageView) {
        imageView.setImageResource(s.lpinfra_ui_ic_voice_recognition);
        imageView.setColorFilter(androidx.core.content.a.getColor(getContext(), q.lp_speech_recognition_icon_color), PorterDuff.Mode.MULTIPLY);
    }

    /* access modifiers changed from: private */
    public void R0() {
        boolean z10;
        String str;
        if (!Strings.isEmptyOrWhitespace(this.f18156m0)) {
            z10 = new File(this.f18156m0).delete();
        } else {
            z10 = false;
        }
        this.f18162s0 = o.STOPPED;
        u7.c cVar = u7.c.f17176a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("deleteRecording: file ");
        sb2.append(this.f18156m0);
        if (z10) {
            str = " deleted";
        } else {
            str = " not deleted";
        }
        sb2.append(str);
        cVar.a("AmsEnterMessage", sb2.toString());
        this.f18156m0 = null;
        E1(false);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void T0() {
        Q0(this.f18148a0);
        d8.l lVar = new d8.l(this);
        this.f18161r0 = lVar;
        this.f18148a0.setOnClickListener(lVar);
        this.f18148a0.setContentDescription(getResources().getString(y.lp_accessibility_voice_recognition_button));
    }

    private void U0() {
        WeakReference<w.f> weakReference = this.f18160q0;
        if (weakReference == null || weakReference.get() == null) {
            this.f18160q0 = new WeakReference<>(new i());
        }
    }

    private boolean W0() {
        boolean b10 = m7.b.b(p.lp_speech_recognition_enabled);
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsEnterMessage", "isVoiceConfigurationEnabled() res = " + b10);
        return b10;
    }

    private boolean X0() {
        boolean z10 = true;
        boolean d10 = w7.b.e().d("site_settings_voice_sharing_enabled_preference_key", "appLevelPreferences", true);
        if (!d10 || !m7.b.b(p.enable_voice_sharing)) {
            z10 = false;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsEnterMessage", "isVoiceConfigurationEnabled() voiceSharingSiteSettingsEnabled = " + d10 + " result = " + z10);
        return z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y0(ValueAnimator valueAnimator) {
        this.H.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
        this.K.setText(s9.g.c(valueAnimator.getCurrentPlayTime()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z0(View view) {
        r1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a1() {
        u7.c.f17176a.a("AmsEnterMessage", "onAfterChangedText: Setting state to 'Not Typing'");
        p8.b bVar = p8.b.ACTIVE;
        this.E = bVar;
        P0(bVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b1(View view) {
        m1();
        f0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c1(View view) {
        o9.o oVar = this.f27507h;
        if (oVar != null) {
            oVar.a(new n());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean d1(View view) {
        o9.o oVar = this.f27507h;
        if (oVar == null) {
            return false;
        }
        oVar.a(new a());
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean e1(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
            if (V0() || accessibilityManager.isEnabled()) {
                return false;
            }
            this.f18164u0.sendEmptyMessageDelayed(117, (long) getResources().getInteger(k9.g.lp_mic_tooltip_long_press_delay_ms));
            return false;
        } else if (action != 1) {
            return false;
        } else {
            this.f18164u0.removeMessages(117);
            this.f18151h0.b();
            return false;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f1(View view) {
        n1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g1(View view) {
        t1(false, (Runnable) null);
    }

    private long getMinutesLimit() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return timeUnit.toMinutes((long) this.L) - TimeUnit.HOURS.toMinutes(timeUnit.toHours((long) this.L));
    }

    private long getSecondsLimit() {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return timeUnit.toSeconds((long) this.L) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes((long) this.L));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h1(View view) {
        s1(false, (Runnable) null);
    }

    private void i1() {
        u7.c.f17176a.a("AmsEnterMessage", "nullifySpeechRecognitionResources");
        j1();
        k1();
        l1();
        D1();
    }

    private void j1() {
        WeakReference<TimerTask> weakReference = this.f18158o0;
        if (!(weakReference == null || weakReference.get() == null)) {
            this.f18158o0.get().cancel();
            this.f18158o0.clear();
        }
        this.f18158o0 = null;
        WeakReference<Timer> weakReference2 = this.f18157n0;
        if (!(weakReference2 == null || weakReference2.get() == null)) {
            this.f18157n0.get().cancel();
            this.f18157n0.get().purge();
        }
        this.f18157n0 = null;
    }

    private void k1() {
        SpeechRecognizer speechRecognizer = this.f18152i0;
        if (speechRecognizer != null) {
            speechRecognizer.stopListening();
            this.f18152i0.cancel();
            this.f18152i0.destroy();
            this.f18152i0.setRecognitionListener((RecognitionListener) null);
        }
        this.f18152i0 = null;
    }

    private void l1() {
        WeakReference<d0> weakReference = this.f18159p0;
        if (!(weakReference == null || weakReference.get() == null)) {
            this.f18159p0.clear();
        }
        this.f18159p0 = null;
        this.f18161r0 = null;
    }

    /* access modifiers changed from: private */
    public void m1() {
        int i10 = e.f18169a[this.f18162s0.ordinal()];
        if (i10 == 1) {
            t1(false, new d8.g(this));
        } else if (i10 != 2) {
            R0();
        } else {
            s1(false, new d8.g(this));
        }
        this.f27500a.setEnabled(true);
        O0(getResources().getString(y.lp_accessibility_voice_trash_activated));
    }

    private void n1() {
        o oVar = this.f18162s0;
        if ((oVar == o.MAX_REACHED || oVar == o.PAUSED) && !Strings.isEmptyOrWhitespace(this.f18156m0)) {
            n0.b().a().B().o().d();
            n0.b().a().B().z(this.f18156m0, "AmsEnterMessage", new m());
        }
    }

    /* access modifiers changed from: private */
    public void o1() {
        if (!V0()) {
            setSpeechRecognitionControlButtonPreferences(false);
            n9.a aVar = this.f18151h0;
            if (aVar != null) {
                aVar.c(true);
            }
            O0(getResources().getString(y.lp_accessibility_voice_mic_activated, new Object[]{Long.valueOf(getMinutesLimit()), Long.valueOf(getSecondsLimit())}));
            this.f18162s0 = o.RECORDING;
            getContext().getApplicationContext().registerReceiver(this.f18163t0, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            n0.b().a().B().o().d();
            I1();
            this.f27500a.setEnabled(false);
            F(this.f27500a);
            E1(true);
            N0();
            M0(this.L);
            setDurationText(this.L);
            n0.b().a().B().C(w.k(), this.L, new k());
        }
    }

    /* access modifiers changed from: private */
    public void p1(ValueAnimator valueAnimator) {
        if (this.f18149f0 != null) {
            int color = getResources().getColor(17170454);
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f18149f0.setColorFilter(L0(color, floatValue), PorterDuff.Mode.SRC_IN);
            if (((double) floatValue) == 0.0d) {
                this.f18149f0.setColorFilter((ColorFilter) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public void q1(@Nullable String str) {
        this.f18156m0 = str;
        C1();
        E1(true);
        if (this.f18162s0 == o.MAX_REACHED) {
            String string = getResources().getString(y.lp_accessibility_voice_recording_limit_reached);
            if (!((AccessibilityManager) getContext().getSystemService("accessibility")).isEnabled()) {
                this.f18151h0.e(this.T, string, true);
            }
            O0(string);
        }
    }

    private void r1() {
        if (!V0()) {
            if (this.f18155l0) {
                f0();
                return;
            }
            o9.o oVar = this.f27507h;
            if (oVar != null) {
                oVar.a(new g());
            }
        }
    }

    private void s1(boolean z10, @Nullable Runnable runnable) {
        if (this.f18162s0 == o.PLAYING) {
            n0.b().a().B().D();
            this.f18162s0 = o.PAUSED;
            B1();
            if (runnable != null) {
                runnable.run();
            } else {
                E1(true);
            }
            if (!z10) {
                O0(getResources().getString(y.lp_accessibility_voice_stop_replay_activated));
            }
        }
    }

    /* access modifiers changed from: private */
    public void setDurationText(int i10) {
        TextView textView = this.I;
        if (textView != null) {
            textView.setText(s9.g.c((long) i10));
        }
    }

    private void setSpeechRecognitionControlButtonPreferences(boolean z10) {
        if (z10) {
            this.R.setVisibility(0);
            F1();
        } else {
            this.R.setVisibility(8);
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsEnterMessage", "setSpeechRecognitionControlButtonPreferences. controlButton = " + z10);
    }

    private void setVoiceControlButtonPreferences(boolean z10) {
        if (z10) {
            this.Q.setVisibility(0);
            this.f18153j0 = true;
        } else {
            this.Q.setVisibility(8);
            this.f18153j0 = false;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsEnterMessage", "setSpeechControlButtonPreferences. controlButton = " + this.f18153j0);
    }

    private void t1(boolean z10, @Nullable Runnable runnable) {
        if (this.f18162s0 == o.RECORDING) {
            D1();
            n0.b().a().B().E(new l(runnable, z10));
        }
    }

    /* access modifiers changed from: private */
    public void u1() {
        u7.c.f17176a.a("AmsEnterMessage", "resetSpeechRecognitionIndicatorProgress");
        j1();
        this.f18150g0.setProgressCompat(f18147v0, true);
        this.f18150g0.setIndicatorDirection(1);
        this.f18150g0.setVisibility(0);
        this.f18157n0 = new WeakReference<>(new Timer());
        this.f18158o0 = new WeakReference<>(new j());
        this.f18157n0.get().schedule(this.f18158o0.get(), 0, (long) (this.C / f18147v0));
    }

    private void v1() {
        Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), 17432576);
        Animation loadAnimation2 = AnimationUtils.loadAnimation(getContext(), 17432577);
        loadAnimation.setDuration(200);
        loadAnimation2.setDuration(200);
        this.f27505f.setInAnimation(loadAnimation);
        this.f27505f.setOutAnimation(loadAnimation2);
    }

    private void w1() {
        this.f27504e.setOnClickListener(new d8.a(this));
        this.f27504e.setColorFilter(androidx.core.content.a.getColor(getContext(), q.lp_voice_trash_button_color), PorterDuff.Mode.MULTIPLY);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void x1() {
        this.T.setImageResource(s.lpinfra_ui_ic_mic);
        this.T.setColorFilter(androidx.core.content.a.getColor(getContext(), q.lp_voice_record_button_color), PorterDuff.Mode.MULTIPLY);
        this.T.setOnClickListener(new d8.i(this));
        this.T.setOnLongClickListener(new d8.j(this));
        this.T.setOnTouchListener(new d8.k(this));
        this.T.setContentDescription(String.format(getResources().getString(y.lp_accessibility_voice_mic_button), new Object[]{Long.valueOf(getMinutesLimit()), Long.valueOf(getSecondsLimit())}));
        androidx.core.view.n0.v0(this.T, new b());
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void y1() {
        this.T.setImageResource(s.lpinfra_ui_ic_replay);
        this.T.setColorFilter(androidx.core.content.a.getColor(getContext(), q.lp_voice_replay_button_color), PorterDuff.Mode.MULTIPLY);
        this.T.setOnClickListener(new d8.h(this));
        this.T.setContentDescription(getResources().getString(y.lp_accessibility_voice_replay_button));
        this.T.setOnLongClickListener((View.OnLongClickListener) null);
        this.T.setOnTouchListener((View.OnTouchListener) null);
        androidx.core.view.n0.v0(this.T, new d());
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void z1() {
        this.T.setImageResource(s.lpinfra_ui_ic_stop);
        this.T.setColorFilter(androidx.core.content.a.getColor(getContext(), q.lp_voice_stop_button_color), PorterDuff.Mode.MULTIPLY);
        if (this.f18162s0 == o.RECORDING) {
            this.T.setOnClickListener(new d8.e(this));
            this.T.setContentDescription(getResources().getString(y.lp_accessibility_voice_stop_recording_button));
        } else {
            this.T.setOnClickListener(new d8.f(this));
            this.T.setContentDescription(getResources().getString(y.lp_accessibility_voice_stop_replay_button));
        }
        this.T.setOnLongClickListener((View.OnLongClickListener) null);
        this.T.setOnTouchListener((View.OnTouchListener) null);
        androidx.core.view.n0.v0(this.T, new c());
    }

    /* access modifiers changed from: protected */
    public boolean H() {
        return this.f18162s0 != o.STOPPED || super.H();
    }

    /* access modifiers changed from: protected */
    public boolean I() {
        return this.f18155l0;
    }

    /* access modifiers changed from: protected */
    public void O(String str) {
        u7.c.f17176a.a("AmsEnterMessage", "onAfterChangedText: Consumer changed text. Clearing all pending runnables and set a new one");
        this.D.removeCallbacksAndMessages((Object) null);
        if (TextUtils.isEmpty(str)) {
            p8.b bVar = p8.b.ACTIVE;
            this.E = bVar;
            P0(bVar);
            return;
        }
        this.D.postDelayed(new d8.d(this), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    public void P() {
        super.P();
        if (V0()) {
            m1();
        }
        f0();
    }

    /* access modifiers changed from: protected */
    public void P0(p8.b bVar) {
        if (y7.i.b().f()) {
            j0 a10 = n0.b().a();
            gb.e i10 = a10.f28010a.i(this.f27506g.b());
            if (i10 != null && i10.z()) {
                a10.a(this.f27506g.a(), this.f27506g.b(), bVar);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void Q() {
        u7.c cVar = u7.c.f17176a;
        cVar.a("AmsEnterMessage", "onBeforeChangedText: Remove all pending 'not typing' action");
        this.D.removeCallbacksAndMessages((Object) null);
        p8.b bVar = this.E;
        p8.b bVar2 = p8.b.COMPOSING;
        if (bVar != bVar2) {
            cVar.a("AmsEnterMessage", "onBeforeChangedText: set the status to 'typing'");
            this.E = bVar2;
            P0(bVar2);
        }
    }

    /* access modifiers changed from: protected */
    public void R(boolean z10) {
        if (!this.f18153j0) {
            return;
        }
        if (z10) {
            this.Q.setVisibility(8);
        } else {
            this.Q.setVisibility(0);
        }
    }

    public void S0(boolean z10) {
        n9.a aVar = this.f18151h0;
        if (aVar != null) {
            aVar.c(z10);
            if (!z10) {
                this.f18151h0.b();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void V() {
        int i10 = e.f18169a[this.f18162s0.ordinal()];
        if (i10 == 1) {
            t1(true, new d8.m(this));
        } else if (i10 == 2) {
            s1(true, new d8.m(this));
        } else if (i10 == 3 || i10 == 4) {
            H1();
        } else {
            super.V();
        }
        this.f27500a.setEnabled(true);
    }

    /* access modifiers changed from: protected */
    public boolean V0() {
        return this.f18162s0 != o.STOPPED;
    }

    /* access modifiers changed from: protected */
    public void W(String str) {
        f0();
        String b10 = this.f27506g.b();
        j0 a10 = n0.b().a();
        cb.f fVar = a10.f28010a;
        if (this.f27525z || (fVar.p(b10) && fVar.q(b10))) {
            A();
            a10.O0(this.f27506g.a(), b10, str, (com.liveperson.api.response.model.h) null);
            o9.o oVar = this.f27507h;
            if (oVar != null) {
                oVar.b();
                return;
            }
            return;
        }
        e0();
    }

    /* access modifiers changed from: protected */
    public void X(String str, String str2, String str3, String str4, String str5, String str6) {
        f0();
        String b10 = this.f27506g.b();
        j0 a10 = n0.b().a();
        cb.f fVar = a10.f28010a;
        if (this.f27525z || (fVar.p(b10) && fVar.q(b10))) {
            A();
            a10.P0(this.f27506g.a(), b10, str, str2, str3, str5, str4, str6);
            o9.o oVar = this.f27507h;
            if (oVar != null) {
                oVar.b();
                return;
            }
            return;
        }
        e0();
    }

    /* access modifiers changed from: protected */
    public boolean d0() {
        return true;
    }

    public void f(boolean z10) {
        boolean z11;
        super.f(z10);
        setVoiceControlButtonPreferences(this.f18154k0);
        setSpeechRecognitionControlButtonPreferences(W0());
        G1();
        if (this.f18153j0) {
            if (this.f18162s0 != o.STOPPED) {
                z11 = true;
            } else {
                z11 = false;
            }
            E1(z11);
        }
    }

    /* access modifiers changed from: protected */
    public void f0() {
        if (this.f18155l0) {
            u7.c.f17176a.a("AmsEnterMessage", "onStopSpeechRecognition");
            this.f18155l0 = false;
            this.f18150g0.setVisibility(4);
            EditText editText = this.f27500a;
            editText.setHint(editText.getContext().getString(y.f18964p0));
            T();
            this.f18153j0 = this.f18154k0;
            if (TextUtils.isEmpty(this.f27500a.getText())) {
                setVoiceControlButtonPreferences(this.f18154k0);
            }
            i1();
        }
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        this.H = (ProgressBar) findViewById(k9.f.lpui_voice_recording_progress_bar);
        this.I = (TextView) findViewById(k9.f.lpui_voice_recording_max_time_text_view);
        this.K = (TextView) findViewById(k9.f.lpui_voice_recording_time_text_view);
        this.L = m7.b.g(u.lp_record_max_time_seconds) * 1000;
        this.C = m7.b.g(u.f18962d);
        if (this.L > 120000) {
            this.L = 120000;
        }
        this.O = (ViewGroup) findViewById(k9.f.lpui_enter_message_layout);
        this.P = (ViewGroup) findViewById(k9.f.lpui_voice_record_layout);
        this.Q = (ViewGroup) findViewById(k9.f.lpui_recording_controls_layout);
        this.R = (ViewGroup) findViewById(k9.f.lpui_speech_recognition_controls_layout);
        this.T = (ImageButton) findViewById(k9.f.lpui_voice_control_button);
        this.f18148a0 = (ImageButton) findViewById(k9.f.lpui_speech_recognition_control_button);
        this.f18151h0 = new n9.a(getContext());
        this.f18149f0 = (ImageView) findViewById(k9.f.lpui_recording_indicator);
        this.f18150g0 = (CircularProgressIndicator) findViewById(k9.f.lpui_speech_recognition_progress_bar);
        boolean X0 = X0();
        this.f18154k0 = X0;
        setVoiceControlButtonPreferences(X0);
        setSpeechRecognitionControlButtonPreferences(W0());
        T0();
        w1();
        v1();
    }

    public void setAnnouncer(z7.a aVar) {
        this.S = aVar;
    }

    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            G1();
        }
    }
}

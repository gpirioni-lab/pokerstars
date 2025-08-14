package l8;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import gb.z3;
import p7.e;
import u7.c;
import y7.m;
import y7.s;
import y7.t;

public abstract class p0 {

    /* renamed from: a  reason: collision with root package name */
    protected ImageView f18672a;

    /* renamed from: b  reason: collision with root package name */
    protected long f18673b = -1;

    /* renamed from: c  reason: collision with root package name */
    public String f18674c;

    /* renamed from: d  reason: collision with root package name */
    private z3.c f18675d;

    /* renamed from: e  reason: collision with root package name */
    public String f18676e;

    /* renamed from: f  reason: collision with root package name */
    public String f18677f;

    /* renamed from: g  reason: collision with root package name */
    private View f18678g;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18679a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                p7.e$a[] r0 = p7.e.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18679a = r0
                p7.e$a r1 = p7.e.a.NOT_STARTED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f18679a     // Catch:{ NoSuchFieldError -> 0x001d }
                p7.e$a r1 = p7.e.a.PREVIEW_ERROR     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f18679a     // Catch:{ NoSuchFieldError -> 0x0028 }
                p7.e$a r1 = p7.e.a.FAILED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f18679a     // Catch:{ NoSuchFieldError -> 0x0033 }
                p7.e$a r1 = p7.e.a.PROCESSING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f18679a     // Catch:{ NoSuchFieldError -> 0x003e }
                p7.e$a r1 = p7.e.a.DOWNLOADING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f18679a     // Catch:{ NoSuchFieldError -> 0x0049 }
                p7.e$a r1 = p7.e.a.UPLOADING     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f18679a     // Catch:{ NoSuchFieldError -> 0x0054 }
                p7.e$a r1 = p7.e.a.REQUESTING_URL     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f18679a     // Catch:{ NoSuchFieldError -> 0x0060 }
                p7.e$a r1 = p7.e.a.COMPLETED     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: l8.p0.a.<clinit>():void");
        }
    }

    public p0(View view, z3.c cVar) {
        this.f18678g = view;
        this.f18672a = (ImageView) view.findViewById(t.lpui_message_status_image);
        this.f18675d = cVar;
        c cVar2 = c.f17176a;
        cVar2.a("AmsDownloadableFileViewProcessor", this.f18672a.hashCode() + " ctor AmsConsumerFileViewHolder. holder hashcode: " + hashCode());
    }

    /* access modifiers changed from: protected */
    public void a() {
        if (this.f18675d == z3.c.CONSUMER_VOICE) {
            this.f18678g.findViewById(t.lpui_voice_play_pause_button).setVisibility(4);
        }
    }

    public void b(Bundle bundle) {
        z3.c cVar;
        this.f18673b = bundle.getLong("EXTRA_FILE_ROW_ID", this.f18673b);
        this.f18674c = bundle.getString("EXTRA_LOCAL_URL", (String) null);
        this.f18677f = bundle.getString("EXTRA_PREVIEW", (String) null);
        this.f18676e = bundle.getString("EXTRA_FILE_TYPE", (String) null);
        int i10 = bundle.getInt("EXTRA_LOAD_STATUS", -1);
        if (i10 > -1) {
            boolean z10 = bundle.getBoolean("EXTRA_FULL_IMAGE_EXISTS", false);
            e.a aVar = e.a.values()[i10];
            if (!TextUtils.isEmpty(this.f18674c) || z10) {
                d(aVar);
                return;
            }
            boolean z11 = bundle.getBoolean("EXTRA_PREVIEW_IMAGE_EXISTS", false);
            if (!TextUtils.isEmpty(this.f18677f) || z11 || (cVar = this.f18675d) == z3.c.CONSUMER_DOCUMENT || cVar == z3.c.CONSUMER_VOICE) {
                c(aVar);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void c(e.a aVar) {
        c cVar = c.f17176a;
        cVar.a("AmsDownloadableFileViewProcessor", this.f18672a.hashCode() + " applyLoadStatusForUploadFlow " + aVar);
        switch (a.f18679a[aVar.ordinal()]) {
            case 1:
            case 2:
                g();
                return;
            case 3:
                l();
                this.f18672a.setVisibility(0);
                this.f18672a.setImageResource(e());
                a();
                return;
            case 4:
            case 5:
            case 6:
            case 7:
                h();
                return;
            case 8:
                f();
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: protected */
    public void d(e.a aVar) {
        c cVar = c.f17176a;
        cVar.a("AmsDownloadableFileViewProcessor", this.f18672a.hashCode() + " applyLoadStatusForUploadFlow " + aVar);
        this.f18672a.setVisibility(4);
        switch (a.f18679a[aVar.ordinal()]) {
            case 1:
            case 8:
                f();
                return;
            case 3:
                l();
                return;
            case 4:
            case 5:
            case 6:
            case 7:
                h();
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: protected */
    public int e() {
        if (this.f18675d == z3.c.CONSUMER_VOICE) {
            return s.lpmessaging_ui_voice_download;
        }
        return s.lpmessaging_ui_image_error_download;
    }

    /* access modifiers changed from: protected */
    public abstract void f();

    /* access modifiers changed from: protected */
    public abstract void g();

    /* access modifiers changed from: protected */
    public abstract void h();

    public void i(long j10) {
        this.f18673b = j10;
    }

    public void j() {
        c cVar = c.f17176a;
        cVar.a("AmsDownloadableFileViewProcessor", this.f18672a.hashCode() + " startFailedAnimation mFileStatusView.getAnimation() = " + this.f18672a.getAnimation());
        if (this.f18672a.getAnimation() == null) {
            Animation loadAnimation = AnimationUtils.loadAnimation(this.f18672a.getContext(), m.lpmessaging_ui__voice_right_left_bounce);
            this.f18672a.setImageResource(s.lpmessaging_ui_voice_download);
            this.f18672a.startAnimation(loadAnimation);
        }
    }

    /* access modifiers changed from: protected */
    public void k() {
        c cVar = c.f17176a;
        cVar.a("AmsDownloadableFileViewProcessor", this.f18672a.hashCode() + " startProgressBar mFileStatusView.getAnimation() = " + this.f18672a.getAnimation());
        if (this.f18672a.getAnimation() == null) {
            p9.c.e(this.f18672a, s.lpmessaging_ui_voice_progress_bar);
        }
    }

    /* access modifiers changed from: protected */
    public void l() {
        c cVar = c.f17176a;
        cVar.a("AmsDownloadableFileViewProcessor", this.f18672a.hashCode() + " startProgressBar mFileStatusView.getAnimation() = " + this.f18672a.getAnimation());
        if (this.f18672a.getAnimation() != null) {
            this.f18672a.clearAnimation();
        }
        if (this.f18675d == z3.c.CONSUMER_VOICE) {
            this.f18678g.findViewById(t.lpui_voice_play_pause_button).setVisibility(0);
        }
    }
}

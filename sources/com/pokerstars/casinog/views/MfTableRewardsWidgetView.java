package com.pokerstars.casinog.views;

import ae.l4;
import ag.f;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.PYRRewardType;
import com.pokerstars.mpsrv.PYRStarsRewardStatus;
import com.pokerstars.mpsrv.StarsRewardInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import vf.k0;
import ze.z;

public final class MfTableRewardsWidgetView extends RelativeLayout {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f30600g = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private int f30601a;

    /* renamed from: b  reason: collision with root package name */
    private int f30602b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private PYRStarsRewardStatus f30603c = PYRStarsRewardStatus.PYRRS_Unknown;

    /* renamed from: d  reason: collision with root package name */
    private int f30604d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f30605e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private l4 f30606f = l4.b(LayoutInflater.from(getContext()), this, true);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30607a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.pokerstars.mpsrv.PYRStarsRewardStatus[] r0 = com.pokerstars.mpsrv.PYRStarsRewardStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mpsrv.PYRStarsRewardStatus r1 = com.pokerstars.mpsrv.PYRStarsRewardStatus.PYRRS_NotOptedIn     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mpsrv.PYRStarsRewardStatus r1 = com.pokerstars.mpsrv.PYRStarsRewardStatus.PYRRS_OptedIn     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f30607a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.views.MfTableRewardsWidgetView.b.<clinit>():void");
        }
    }

    public MfTableRewardsWidgetView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private final void b(StarsRewardInfo starsRewardInfo) {
        boolean z10;
        if (starsRewardInfo == null) {
            starsRewardInfo = Authentication.getStarsRewardInfo();
        }
        if (starsRewardInfo != null) {
            int i10 = this.f30604d;
            if (i10 == 0 || i10 >= ((int) starsRewardInfo.getStarsRewardCount())) {
                z10 = false;
            } else {
                z10 = true;
            }
            this.f30605e = z10;
            this.f30604d = (int) starsRewardInfo.getStarsRewardCount();
            this.f30603c = starsRewardInfo.getStarsRewardStatus();
            if (((int) starsRewardInfo.getBarTarget()) != 0) {
                int barProgress = (int) ((((double) starsRewardInfo.getBarProgress()) / ((double) starsRewardInfo.getBarTarget())) * ((double) 100));
                this.f30602b = barProgress;
                if (barProgress < this.f30601a) {
                    this.f30601a = 0;
                }
            }
        }
    }

    private final void c() {
        setOnClickListener(new z());
    }

    private final void d() {
        int i10 = b.f30607a[this.f30603c.ordinal()];
        if (i10 == 1) {
            this.f30606f.f19831d.setText("!");
            this.f30606f.f19831d.setVisibility(0);
        } else if (i10 != 2) {
            setVisibility(8);
        } else {
            int i11 = this.f30601a;
            int i12 = this.f30602b;
            if (i11 <= i12) {
                this.f30606f.f19830c.B(i11, i12);
                this.f30606f.f19830c.w();
                this.f30601a = this.f30602b;
            }
            if (this.f30605e) {
                this.f30606f.f19829b.setProgress(0.0f);
                this.f30606f.f19829b.w();
            }
            int i13 = this.f30604d;
            if (i13 > 0) {
                if (i13 > 99) {
                    this.f30604d = 99;
                }
                this.f30606f.f19831d.setText(String.valueOf(this.f30604d));
                this.f30606f.f19831d.setVisibility(0);
                return;
            }
            this.f30606f.f19831d.setVisibility(4);
        }
    }

    private final boolean e() {
        boolean z10;
        vf.b w10 = k0.w();
        int i10 = 0;
        if (w10 == null) {
            return false;
        }
        if (w10.v() || Authorization.getRewardType() != PYRRewardType.PYRRT_Stars) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            i10 = 8;
        }
        setVisibility(i10);
        return z10;
    }

    public static /* synthetic */ void g(MfTableRewardsWidgetView mfTableRewardsWidgetView, StarsRewardInfo starsRewardInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            starsRewardInfo = null;
        }
        mfTableRewardsWidgetView.f(starsRewardInfo);
    }

    /* access modifiers changed from: private */
    public static final void setWidgetClickListener$lambda$0(View view) {
        f.f29178a.a();
    }

    public final void f(StarsRewardInfo starsRewardInfo) {
        if (e()) {
            b(starsRewardInfo);
            c();
            d();
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        g(this, (StarsRewardInfo) null, 1, (Object) null);
    }
}

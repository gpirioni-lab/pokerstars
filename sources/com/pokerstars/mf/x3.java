package com.pokerstars.mf;

import ae.w2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.media.AudioAttributesCompat;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.b3;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.video.VideoSize;
import com.pokerstars.casinog.views.ExoPlayerView;
import com.pokerstars.casinog.views.MfLottieAnimationView;
import com.pokerstars.mpbba.api.Navigator;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.j1;
import ld.m1;
import ld.q1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import we.e2;
import we.g0;
import we.p1;

public class x3 {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final b f31794p = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final m<ExoPlayer> f31795q = o.a(a.f31811l);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f31796a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final b4 f31797b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public ExoPlayerView f31798c;

    /* renamed from: d  reason: collision with root package name */
    private l4.j f31799d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public ViewPropertyAnimator f31800e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public View f31801f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f31802g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f31803h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f31804i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f31805j;

    /* renamed from: k  reason: collision with root package name */
    private long f31806k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f31807l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f31808m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public WeakReference<Fragment> f31809n;

    /* renamed from: o  reason: collision with root package name */
    private w2 f31810o;

    static final class a extends t implements Function0<ExoPlayer> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f31811l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final ExoPlayer invoke() {
            return new ExoPlayer.Builder(f0.y0()).build();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final ExoPlayer b() {
            return (ExoPlayer) x3.f31795q.getValue();
        }
    }

    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f31812a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.pokerstars.mf.b4[] r0 = com.pokerstars.mf.b4.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mf.b4 r1 = com.pokerstars.mf.b4.GAME_LOADER     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mf.b4 r1 = com.pokerstars.mf.b4.PROGRESS     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mf.b4 r1 = com.pokerstars.mf.b4.RECONNECTING     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f31812a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.x3.c.<clinit>():void");
        }
    }

    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f31813l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(0);
            this.f31813l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f31813l;
            return "Mf - UGC - Video @ " + str;
        }
    }

    public static final class e implements Player.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x3 f31814a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ w2 f31815b;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            public static final a f31816l = new a();

            a() {
                super(0);
            }

            @NotNull
            public final String invoke() {
                return "Mf - UGC - Video Ready...";
            }
        }

        e(x3 x3Var, w2 w2Var) {
            this.f31814a = x3Var;
            this.f31815b = w2Var;
        }

        /* access modifiers changed from: private */
        public static final void c(x3 x3Var, w2 w2Var) {
            ExoPlayerView f10 = x3Var.f31798c;
            if (f10 != null) {
                f10.setVisibility(0);
            }
            if (!x3Var.v()) {
                w2Var.f20289c.setVisibility(0);
            }
        }

        /* access modifiers changed from: private */
        public static final void d(w2 w2Var) {
            w2Var.f20290d.setVisibility(8);
        }

        public /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            b3.a(this, audioAttributes);
        }

        public /* synthetic */ void onAudioSessionIdChanged(int i10) {
            b3.b(this, i10);
        }

        public /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
            b3.c(this, commands);
        }

        public /* synthetic */ void onCues(CueGroup cueGroup) {
            b3.d(this, cueGroup);
        }

        public /* synthetic */ void onCues(List list) {
            b3.e(this, list);
        }

        public /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            b3.f(this, deviceInfo);
        }

        public /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
            b3.g(this, i10, z10);
        }

        public /* synthetic */ void onEvents(Player player, Player.Events events) {
            b3.h(this, player, events);
        }

        public /* synthetic */ void onIsLoadingChanged(boolean z10) {
            b3.i(this, z10);
        }

        public /* synthetic */ void onIsPlayingChanged(boolean z10) {
            b3.j(this, z10);
        }

        public /* synthetic */ void onLoadingChanged(boolean z10) {
            b3.k(this, z10);
        }

        public /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
            b3.l(this, j10);
        }

        public /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i10) {
            b3.m(this, mediaItem, i10);
        }

        public /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            b3.n(this, mediaMetadata);
        }

        public /* synthetic */ void onMetadata(Metadata metadata) {
            b3.o(this, metadata);
        }

        public /* synthetic */ void onPlayWhenReadyChanged(boolean z10, int i10) {
            b3.p(this, z10, i10);
        }

        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            b3.q(this, playbackParameters);
        }

        public /* synthetic */ void onPlaybackStateChanged(int i10) {
            b3.r(this, i10);
        }

        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            b3.s(this, i10);
        }

        public void onPlayerError(@NotNull PlaybackException playbackException) {
            ExoPlayerView f10;
            if (!this.f31814a.f31804i) {
                Uri t10 = this.f31814a.t();
                if (!(t10 == null || (f10 = this.f31814a.f31798c) == null)) {
                    f10.j(t10.toString());
                }
                this.f31814a.f31804i = true;
                return;
            }
            this.f31814a.f31803h = true;
            this.f31815b.f20291e.setVisibility(0);
            this.f31814a.E(false);
        }

        public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            b3.u(this, playbackException);
        }

        public void onPlayerStateChanged(boolean z10, int i10) {
            Fragment fragment;
            a3.v(a3.f30956a, this, f.UGC, (e) null, (f[]) null, a.f31816l, 6, (Object) null);
            this.f31814a.f31802g = true;
            this.f31815b.f20291e.setVisibility(8);
            if (this.f31814a.f31800e == null) {
                if (!this.f31814a.v()) {
                    this.f31815b.f20290d.setVisibility(0);
                }
                Handler handler = f0.M;
                handler.postDelayed(new y3(this.f31814a, this.f31815b), 200);
                handler.postDelayed(new z3(this.f31815b), 500);
            }
            if (i10 == 4) {
                this.f31814a.z();
                WeakReference i11 = this.f31814a.f31809n;
                if (i11 != null && (fragment = (Fragment) i11.get()) != null) {
                    g3.f(fragment, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
                }
            }
        }

        public /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            b3.w(this, mediaMetadata);
        }

        public /* synthetic */ void onPositionDiscontinuity(int i10) {
            b3.x(this, i10);
        }

        public /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i10) {
            b3.y(this, positionInfo, positionInfo2, i10);
        }

        public /* synthetic */ void onRenderedFirstFrame() {
            b3.z(this);
        }

        public /* synthetic */ void onRepeatModeChanged(int i10) {
            b3.A(this, i10);
        }

        public /* synthetic */ void onSeekBackIncrementChanged(long j10) {
            b3.B(this, j10);
        }

        public /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
            b3.C(this, j10);
        }

        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
            b3.D(this, z10);
        }

        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
            b3.E(this, z10);
        }

        public /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
            b3.F(this, i10, i11);
        }

        public /* synthetic */ void onTimelineChanged(Timeline timeline, int i10) {
            b3.G(this, timeline, i10);
        }

        public /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            b3.H(this, trackSelectionParameters);
        }

        public /* synthetic */ void onTracksChanged(Tracks tracks) {
            b3.I(this, tracks);
        }

        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            b3.J(this, videoSize);
        }

        public /* synthetic */ void onVolumeChanged(float f10) {
            b3.K(this, f10);
        }
    }

    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f31817l = new f();

        f() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Mf - UGC - canceling fade out animation...";
        }
    }

    public static final class g implements DrawerLayout.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x3 f31818a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ DrawerLayout f31819b;

        g(x3 x3Var, DrawerLayout drawerLayout) {
            this.f31818a = x3Var;
            this.f31819b = drawerLayout;
        }

        public void a(@NotNull View view) {
        }

        public void b(@NotNull View view) {
        }

        public void c(int i10) {
        }

        public void d(@NotNull View view, float f10) {
            if (this.f31818a.f31808m) {
                this.f31818a.I(!this.f31819b.isDrawerOpen(8388611));
            }
        }
    }

    static final class h extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ x3 f31820l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(x3 x3Var) {
            super(0);
            this.f31820l = x3Var;
        }

        @NotNull
        public final String invoke() {
            int g10 = this.f31820l.f31805j;
            return "Mf - UGC - creating fade out animation (duration: " + g10 + " ms)";
        }
    }

    static final class i extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final i f31821l = new i();

        i() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Mf - UGC - requesting the fade out animation...";
        }
    }

    public static final class j extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f31822a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ x3 f31823b;

        public static final class a extends AnimatorListenerAdapter {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ x3 f31824a;

            /* renamed from: com.pokerstars.mf.x3$j$a$a  reason: collision with other inner class name */
            static final class C0489a extends t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                public static final C0489a f31825l = new C0489a();

                C0489a() {
                    super(0);
                }

                @NotNull
                public final String invoke() {
                    return "Mf - UGC - removing the fade out animation...";
                }
            }

            a(x3 x3Var) {
                this.f31824a = x3Var;
            }

            /* access modifiers changed from: private */
            public static final void b(x3 x3Var) {
                View j10 = x3Var.f31801f;
                if (j10 != null) {
                    j10.setVisibility(8);
                }
            }

            public void onAnimationEnd(@NotNull Animator animator) {
                a3.v(a3.f30956a, this, f.UGC, (e) null, (f[]) null, C0489a.f31825l, 6, (Object) null);
                f0.M.postDelayed(new a4(this.f31824a), 100);
            }
        }

        j(View view, x3 x3Var) {
            this.f31822a = view;
            this.f31823b = x3Var;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            this.f31822a.setVisibility(8);
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            ViewPropertyAnimator viewPropertyAnimator;
            this.f31822a.setVisibility(8);
            x3 x3Var = this.f31823b;
            View j10 = x3Var.f31801f;
            if (j10 != null) {
                x3 x3Var2 = this.f31823b;
                viewPropertyAnimator = j10.animate().alpha(0.0f).setDuration((long) x3Var2.f31805j).setListener(new a(x3Var2));
            } else {
                viewPropertyAnimator = null;
            }
            x3Var.f31800e = viewPropertyAnimator;
        }
    }

    public x3(@NotNull String str) {
        this(str, (b4) null, 2, (DefaultConstructorMarker) null);
    }

    public x3(@NotNull String str, @NotNull b4 b4Var) {
        this.f31796a = str;
        this.f31797b = b4Var;
        this.f31805j = 1350;
    }

    private final void C(boolean z10) {
        this.f31807l = z10;
    }

    /* access modifiers changed from: private */
    public static final void F(x3 x3Var) {
        ExoPlayerView exoPlayerView = x3Var.f31798c;
        if (exoPlayerView != null) {
            if (x3Var.f31802g && exoPlayerView.f()) {
                x3Var.z();
            }
            f0.M.postDelayed(new w3(exoPlayerView), 100);
        }
        View view = x3Var.f31801f;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public static final void G(ExoPlayerView exoPlayerView) {
        exoPlayerView.setVisibility(8);
    }

    private final void H() {
        ExoPlayerView exoPlayerView = this.f31798c;
        if (exoPlayerView != null) {
            exoPlayerView.b();
            if (!this.f31802g && !this.f31803h && !exoPlayerView.f()) {
                if (this.f31797b != b4.PROGRESS) {
                    exoPlayerView.h();
                }
                exoPlayerView.i();
            }
        }
        l4.j jVar = this.f31799d;
        if (jVar != null && !jVar.r()) {
            jVar.w();
        }
    }

    private final void p(b4 b4Var) {
        w2 w2Var = this.f31810o;
        if (w2Var != null) {
            int i10 = c.f31812a[b4Var.ordinal()];
            if (i10 == 1) {
                w2Var.f20295i.setVisibility(8);
                w2Var.f20296j.setVisibility(8);
                w2Var.f20291e.setVisibility(8);
            } else if (i10 == 2) {
                w2Var.f20295i.setVisibility(8);
                w2Var.f20296j.setVisibility(4);
                w2Var.f20291e.setVisibility(4);
            } else if (i10 == 3) {
                w2Var.f20295i.setVisibility(0);
                w2Var.f20296j.setVisibility(0);
                TextView textView = w2Var.f20288b;
                textView.setVisibility(0);
                textView.setText(e2.b());
                w2Var.f20291e.setVisibility(0);
            }
        }
    }

    private final void q() {
        A();
        f0.M.postDelayed(new v3(this), 333);
    }

    /* access modifiers changed from: private */
    public static final void r(x3 x3Var) {
        View view = x3Var.f31801f;
        boolean z10 = false;
        if (view != null && view.getVisibility() == 0) {
            z10 = true;
        }
        if (z10 && x3Var.f31800e == null) {
            x3Var.H();
        }
    }

    public final void A() {
        if (this.f31800e != null) {
            a3.v(a3.f30956a, this, f.UGC, (e) null, (f[]) null, f.f31817l, 6, (Object) null);
            ViewPropertyAnimator viewPropertyAnimator = this.f31800e;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            this.f31800e = null;
        }
        View view = this.f31801f;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void B(boolean z10) {
        if (this.f31808m != z10) {
            this.f31808m = z10;
        }
    }

    public final void D(Activity activity) {
        if (activity != null) {
            Window window = activity.getWindow();
            if (window != null) {
                window.setBackgroundDrawableResource(17301673);
            }
            DrawerLayout drawerLayout = (DrawerLayout) activity.findViewById(m1.U);
            if (drawerLayout != null) {
                drawerLayout.addDrawerListener(new g(this, drawerLayout));
            }
        }
    }

    public final void E(boolean z10) {
        ViewPropertyAnimator viewPropertyAnimator;
        WeakReference<Fragment> weakReference;
        Fragment fragment;
        s activity;
        View view = this.f31801f;
        if (view == null) {
            return;
        }
        if (z10) {
            if (!(view == null || (weakReference = this.f31809n) == null || (fragment = weakReference.get()) == null || (activity = fragment.getActivity()) == null)) {
                g0.M(activity, view, j1.starsBlack, true);
            }
            if (this.f31797b != b4.RECONNECTING && 0 == this.f31806k) {
                this.f31806k = System.currentTimeMillis();
                q();
            }
        } else if (this.f31800e == null) {
            a3 a3Var = a3.f30956a;
            a3 a3Var2 = a3Var;
            f fVar = f.UGC;
            a3.v(a3Var2, this, fVar, (e) null, (f[]) null, new h(this), 6, (Object) null);
            a3.v(a3Var2, this, fVar, (e) null, (f[]) null, i.f31821l, 6, (Object) null);
            int i10 = c.f31812a[this.f31797b.ordinal()];
            if (i10 == 1) {
                f0.M.postDelayed(new u3(this), (long) this.f31805j);
            } else if (i10 == 2) {
                z();
                View view2 = this.f31798c;
                if (view2 == null) {
                    view2 = this.f31799d;
                }
                if (view2 != null) {
                    viewPropertyAnimator = view2.animate().alpha(0.0f).setDuration(100).setListener(new j(view2, this));
                } else {
                    viewPropertyAnimator = null;
                }
                this.f31800e = viewPropertyAnimator;
                if (sd.a.f28145b && !this.f31807l) {
                    this.f31807l = true;
                    sd.a.d(System.currentTimeMillis() - this.f31806k, "show", p1.C(this.f31796a));
                }
            }
        }
    }

    public final void I(boolean z10) {
        FrameLayout frameLayout;
        ExoPlayerView exoPlayerView = this.f31798c;
        if (exoPlayerView != null) {
            if (z10) {
                exoPlayerView.setVisibility(4);
                if (this.f31802g && exoPlayerView.f()) {
                    exoPlayerView.g();
                }
                if (!v()) {
                    w2 w2Var = this.f31810o;
                    if (w2Var != null) {
                        frameLayout = w2Var.f20290d;
                    } else {
                        frameLayout = null;
                    }
                    if (frameLayout != null) {
                        frameLayout.setVisibility(0);
                    }
                }
            } else {
                exoPlayerView.l();
                if (this.f31802g) {
                    exoPlayerView.setVisibility(0);
                    if (!exoPlayerView.f()) {
                        exoPlayerView.l();
                    }
                }
            }
        }
        l4.j jVar = this.f31799d;
        if (jVar == null) {
            return;
        }
        if (z10) {
            jVar.setVisibility(8);
            if (jVar.r()) {
                jVar.k();
                return;
            }
            return;
        }
        jVar.setVisibility(0);
        if (!jVar.r()) {
            jVar.x();
        }
    }

    /* access modifiers changed from: protected */
    public ExoPlayer s() {
        return f31794p.b();
    }

    public Uri t() {
        return null;
    }

    public String u() {
        if (MfRAMService.R1().U6()) {
            return null;
        }
        return f0.A0().B0();
    }

    public boolean v() {
        return false;
    }

    @NotNull
    public final View w(@NotNull View view, @NotNull LayoutInflater layoutInflater, Fragment fragment) {
        ViewGroup viewGroup;
        FrameLayout frameLayout;
        ExoPlayer player;
        ExoPlayerView exoPlayerView;
        ExoPlayerView exoPlayerView2;
        String str;
        this.f31810o = w2.d(layoutInflater, w2.c(layoutInflater).b(), false);
        this.f31806k = System.currentTimeMillis();
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (fragment != null) {
            this.f31809n = new WeakReference<>(fragment);
        }
        if (viewGroup != null) {
            w2 w2Var = this.f31810o;
            if (w2Var != null) {
                frameLayout = w2Var.f20294h;
            } else {
                frameLayout = null;
            }
            this.f31801f = frameLayout;
            if (w2Var != null) {
                if (this.f31797b == b4.RECONNECTING) {
                    str = "overlay-reconnecting-style";
                } else {
                    str = "overlay-loading-style";
                }
                com.pokerstars.casinog.views.d.K(w2Var.b(), y7.f(str));
            }
            viewGroup.addView(this.f31801f);
            w2 w2Var2 = this.f31810o;
            if (w2Var2 != null) {
                w2Var2.f20291e.setVisibility(0);
                w2Var2.f20296j.setText(z2.r("TXTCLI_Connecting_XX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                p(this.f31797b);
                if (this.f31797b != b4.RECONNECTING) {
                    String u10 = u();
                    if (u10 == null) {
                        MfLottieAnimationView mfLottieAnimationView = w2Var2.f20292f;
                        this.f31799d = mfLottieAnimationView;
                        mfLottieAnimationView.setVisibility(0);
                        mfLottieAnimationView.setRepeatMode(1);
                        mfLottieAnimationView.setRepeatCount(-1);
                        mfLottieAnimationView.setAnimation(q1.interstitial_animation_lottie);
                        mfLottieAnimationView.w();
                    } else if (p1.u(u10)) {
                        if (v()) {
                            exoPlayerView = w2Var2.f20298l;
                        } else {
                            exoPlayerView = w2Var2.f20297k;
                        }
                        ExoPlayerView exoPlayerView3 = exoPlayerView;
                        this.f31798c = exoPlayerView3;
                        if (exoPlayerView3 != null) {
                            ExoPlayerView.d(exoPlayerView3, view.getContext(), true, false, s(), 4, (Object) null);
                        }
                        if (v() && (exoPlayerView2 = this.f31798c) != null) {
                            exoPlayerView2.setResizeMode(4);
                        }
                        if (r.R(u10, "android.resource://", false, 2, (Object) null)) {
                            ExoPlayerView exoPlayerView4 = this.f31798c;
                            if (exoPlayerView4 != null) {
                                exoPlayerView4.j(f0.A0().B0());
                                exoPlayerView4.b();
                                exoPlayerView4.h();
                                exoPlayerView4.i();
                            }
                        } else {
                            Uri build = new Uri.Builder().encodedPath(u10).appendQueryParameter("ng_build", String.valueOf(w.f31748c.i())).build();
                            ExoPlayerView exoPlayerView5 = this.f31798c;
                            if (exoPlayerView5 != null) {
                                exoPlayerView5.j(build.toString());
                            }
                        }
                        a3.v(a3.f30956a, w2Var2, f.UGC, (e) null, (f[]) null, new d(u10), 6, (Object) null);
                    } else {
                        w2Var2.f20295i.setVisibility(0);
                        w2Var2.f20296j.setVisibility(4);
                        w2Var2.f20291e.setVisibility(0);
                        w2Var2.f20292f.setVisibility(8);
                    }
                    new AudioAttributesCompat.a().b(5);
                    ExoPlayerView exoPlayerView6 = this.f31798c;
                    if (!(exoPlayerView6 == null || (player = exoPlayerView6.getPlayer()) == null)) {
                        player.addListener(new e(this, w2Var2));
                    }
                }
                w2Var2.f20294h.setVisibility(0);
            }
        }
        return view;
    }

    @NotNull
    public View x(@NotNull View view, @NotNull LayoutInflater layoutInflater, Bundle bundle) {
        boolean z10;
        View w10 = w(view, layoutInflater, (Fragment) null);
        if (bundle != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        C(z10);
        return w10;
    }

    public final void y() {
        this.f31798c = null;
        this.f31799d = null;
        this.f31800e = null;
        this.f31801f = null;
        WeakReference<Fragment> weakReference = this.f31809n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f31809n = null;
        this.f31810o = null;
    }

    public final void z() {
        if (this.f31801f != null) {
            ExoPlayerView exoPlayerView = this.f31798c;
            if (exoPlayerView != null) {
                exoPlayerView.m();
            }
            l4.j jVar = this.f31799d;
            if (jVar != null) {
                jVar.k();
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x3(String str, b4 b4Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? b4.PROGRESS : b4Var);
    }
}

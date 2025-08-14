package com.pokerstars.casinog.fragments;

import ae.i1;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.res.h;
import androidx.core.graphics.d;
import androidx.fragment.app.s;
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
import com.google.android.material.appbar.AppBarLayout;
import com.pokerstars.casinog.views.ExoPlayerView;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.w2;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ld.j1;
import ld.k1;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.i2;
import we.o0;
import we.p1;
import we.w1;

public abstract class e extends q implements NavigationBarDelegate {
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    public static final a f23954f0 = new a((DefaultConstructorMarker) null);
    private w2 O;
    private String P;
    private Player.Listener Q;
    private AppBarLayout R;
    private Toolbar S;
    private ImageView T;
    private ExoPlayerView X;
    /* access modifiers changed from: private */
    public i1 Y;
    private Drawable Z;

    /* renamed from: a0  reason: collision with root package name */
    private Drawable f23955a0;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b implements Player.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f23956a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ExoPlayerView f23957b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f23958c;

        b(boolean z10, ExoPlayerView exoPlayerView, String str) {
            this.f23956a = z10;
            this.f23957b = exoPlayerView;
            this.f23958c = str;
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

        public void onPlaybackStateChanged(int i10) {
            if (!this.f23956a && i10 == 3) {
                this.f23957b.setVisibility(0);
            }
            if (i10 == 4) {
                ExoPlayer player = this.f23957b.getPlayer();
                if (player != null) {
                    player.seekTo(w1.A(this.f23958c));
                }
                this.f23957b.i();
            }
        }

        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            b3.s(this, i10);
        }

        public /* synthetic */ void onPlayerError(PlaybackException playbackException) {
            b3.t(this, playbackException);
        }

        public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            b3.u(this, playbackException);
        }

        public /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
            b3.v(this, z10, i10);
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

    public static final class c extends w2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f23959a;

        c(e eVar) {
            this.f23959a = eVar;
        }

        public void d() {
            int i02 = MfLobbyService.n1().i0();
            FrameLayout frameLayout = null;
            if (i02 == 1) {
                i1 I0 = this.f23959a.Y;
                if (I0 != null) {
                    frameLayout = I0.b();
                }
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
            } else if (i02 == 3) {
                i1 I02 = this.f23959a.Y;
                if (I02 != null) {
                    frameLayout = I02.b();
                }
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
            }
        }
    }

    private final void J0() {
        i1 i1Var = this.Y;
        if (i1Var != null) {
            i1Var.f19649d.setText(p1.C(z2.r("TXTMOB_Our_Servers_are_currently_unde_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null)));
            i1Var.b().setVisibility(8);
        }
    }

    public static /* synthetic */ void P0(e eVar, String str, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            eVar.O0(str, z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadVideo");
    }

    /* access modifiers changed from: private */
    public static final void Q0(e eVar, View view) {
        eVar.Y0();
    }

    /* access modifiers changed from: private */
    public static final void R0(e eVar, View view) {
        sd.c.f28159a.q("back");
        s activity = eVar.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void S0(int i10) {
        s activity;
        float f10;
        Toolbar toolbar = this.S;
        if (toolbar != null) {
            AppBarLayout appBarLayout = this.R;
            boolean z10 = false;
            int i11 = 255;
            if (appBarLayout != null) {
                float f11 = (float) 255;
                if (appBarLayout.getTotalScrollRange() > 0) {
                    f10 = ((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange());
                } else {
                    f10 = 1.0f;
                }
                i11 = m.j((int) (f11 * f10), 0, 255);
            }
            int j10 = i2.j(toolbar.getResources(), j1.lobby_topbar_default);
            int j11 = i2.j(toolbar.getResources(), j1.lobby_topbar_background);
            toolbar.setTitleTextColor(d.k(j10, i11));
            toolbar.setBackgroundColor(d.k(j11, i11));
            Drawable drawable = this.Z;
            if (drawable == null) {
                drawable = h.f(toolbar.getResources(), k1.ic_arrow_back, (Resources.Theme) null);
                if (drawable != null) {
                    drawable.setTint(j10);
                } else {
                    drawable = null;
                }
            }
            this.Z = drawable;
            Drawable drawable2 = this.f23955a0;
            if (drawable2 == null) {
                drawable2 = h.f(toolbar.getResources(), k1.ic_high_visibility_navigation, (Resources.Theme) null);
            }
            this.f23955a0 = drawable2;
            if (i11 < 150) {
                z10 = true;
            }
            W0(z10);
            View view = getView();
            if (view != null && (activity = getActivity()) != null) {
                g0.f28667a.N(activity, view);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v1, types: [android.view.ViewGroup$MarginLayoutParams] */
    /* JADX WARNING: type inference failed for: r2v11 */
    /* JADX WARNING: type inference failed for: r2v12 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void U0() {
        /*
            r7 = this;
            android.os.Bundle r0 = r7.getArguments()
            r1 = 0
            if (r0 == 0) goto L_0x000e
            java.lang.String r2 = "ARG_SHOW_IMAGE"
            boolean r0 = r0.getBoolean(r2)
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x0054
            android.os.Bundle r0 = r7.getArguments()
            if (r0 == 0) goto L_0x001f
            java.lang.String r2 = "ARG_CATEGORY_ID"
            java.lang.String r2 = r0.getString(r2)
        L_0x001f:
            int r0 = r7.L0(r2)
            android.widget.ImageView r2 = r7.T
            if (r2 == 0) goto L_0x002a
            r2.setImageResource(r0)
        L_0x002a:
            com.google.android.material.appbar.AppBarLayout r0 = r7.R
            if (r0 == 0) goto L_0x0098
            com.pokerstars.casinog.fragments.d r2 = new com.pokerstars.casinog.fragments.d
            r2.<init>(r7)
            r0.addOnOffsetChangedListener((com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener) r2)
            android.animation.StateListAnimator r2 = new android.animation.StateListAnimator
            r2.<init>()
            int[] r4 = new int[r1]
            android.view.View r5 = r7.getView()
            float[] r3 = new float[r3]
            r6 = 1096810496(0x41600000, float:14.0)
            r3[r1] = r6
            java.lang.String r1 = "elevation"
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r5, r1, r3)
            r2.addState(r4, r1)
            r0.setStateListAnimator(r2)
            goto L_0x0098
        L_0x0054:
            com.google.android.material.appbar.AppBarLayout r0 = r7.R
            if (r0 == 0) goto L_0x005d
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            goto L_0x005e
        L_0x005d:
            r0 = r2
        L_0x005e:
            boolean r4 = r0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            if (r4 == 0) goto L_0x0065
            r2 = r0
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r2 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r2
        L_0x0065:
            if (r2 == 0) goto L_0x0098
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.Context r4 = r7.getContext()
            if (r4 == 0) goto L_0x0082
            android.content.res.Resources$Theme r4 = r4.getTheme()
            if (r4 == 0) goto L_0x0082
            r5 = 16843499(0x10102eb, float:2.3695652E-38)
            boolean r4 = r4.resolveAttribute(r5, r0, r3)
            if (r4 != r3) goto L_0x0082
            goto L_0x0083
        L_0x0082:
            r3 = 0
        L_0x0083:
            if (r3 == 0) goto L_0x0095
            int r0 = r0.data
            android.content.res.Resources r3 = r7.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r0 = android.util.TypedValue.complexToDimensionPixelSize(r0, r3)
            r2.height = r0
        L_0x0095:
            r7.S0(r1)
        L_0x0098:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.e.U0():void");
    }

    /* access modifiers changed from: private */
    public static final void V0(e eVar, AppBarLayout appBarLayout, int i10) {
        eVar.S0(i10);
    }

    private final void Y0() {
        ExoPlayerView exoPlayerView = this.X;
        if (exoPlayerView == null) {
            return;
        }
        if (exoPlayerView.isControllerVisible()) {
            exoPlayerView.showController();
        } else {
            exoPlayerView.hideController();
        }
    }

    /* access modifiers changed from: private */
    public static final boolean b1(e eVar, MenuItem menuItem) {
        if (menuItem.getItemId() != m1.action_info) {
            return false;
        }
        eVar.X0();
        return false;
    }

    public abstract int K0();

    public int L0(String str) {
        return o0.d(str);
    }

    /* access modifiers changed from: protected */
    public boolean M0() {
        return false;
    }

    public final void N0(@NotNull String str) {
        boolean z10;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && !Intrinsics.a(str, this.P) && this.T != null) {
            o0.h(str).p().l(this.T, o0.e(str));
            this.P = str;
        }
    }

    public final void O0(@NotNull String str, boolean z10) {
        ExoPlayerView exoPlayerView;
        String queryParameter = UrlUtils.safeParseUri("AbstractCollapsingToolbarFragment", str).getQueryParameter("ng_loopRestartTime");
        if (queryParameter == null) {
            queryParameter = "";
        }
        ExoPlayerView exoPlayerView2 = this.X;
        if (exoPlayerView2 != null) {
            ExoPlayerView.d(exoPlayerView2, exoPlayerView2.getContext(), false, z10, (ExoPlayer) null, 8, (Object) null);
            if (z10 && (exoPlayerView = this.X) != null) {
                exoPlayerView.setControllerAutoShow(false);
                exoPlayerView.setControllerHideOnTouch(true);
                exoPlayerView.setOnClickListener(new c(this));
                exoPlayerView.hideController();
            }
            exoPlayerView2.setResizeMode(3);
            exoPlayerView2.j(str);
            b bVar = new b(z10, exoPlayerView2, queryParameter);
            this.Q = bVar;
            ExoPlayer player = exoPlayerView2.getPlayer();
            if (player != null) {
                player.addListener(bVar);
            }
            if (z10) {
                exoPlayerView2.i();
                exoPlayerView2.setVisibility(0);
            }
        }
    }

    public void T0() {
        this.O = new c(this);
    }

    public void W0(boolean z10) {
        Drawable drawable;
        Toolbar toolbar = this.S;
        if (toolbar != null) {
            if (z10) {
                drawable = this.f23955a0;
            } else {
                drawable = this.Z;
            }
            toolbar.setNavigationIcon(drawable);
        }
    }

    /* access modifiers changed from: protected */
    public void X0() {
    }

    public void Z0() {
        w2 w2Var = this.O;
        if (w2Var != null) {
            w2Var.b();
        }
    }

    /* access modifiers changed from: protected */
    public final void a1() {
        Toolbar toolbar = this.S;
        if (toolbar != null) {
            toolbar.getMenu().clear();
            if (M0()) {
                toolbar.inflateMenu(ld.p1.lobby_info);
                toolbar.setOnMenuItemClickListener(new b(this));
            }
        }
    }

    public /* synthetic */ List getLeftButtons() {
        return com.pokerstars.mpbba.api.e.a(this);
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return null;
    }

    public /* synthetic */ List getRightButtons() {
        return com.pokerstars.mpbba.api.e.b(this);
    }

    public /* synthetic */ String getTitleText() {
        return com.pokerstars.mpbba.api.e.c(this);
    }

    public /* synthetic */ View getTitleView() {
        return com.pokerstars.mpbba.api.e.d(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(K0(), viewGroup, false);
        this.R = (AppBarLayout) inflate.findViewById(m1.appBar);
        this.S = (Toolbar) inflate.findViewById(m1.toolbar);
        this.T = (ImageView) inflate.findViewById(m1.f26675s6);
        this.X = (ExoPlayerView) inflate.findViewById(m1.epvVideoBanner);
        this.Y = i1.a(inflate.findViewById(m1.includeMaintenance));
        return inflate;
    }

    public void onDestroyView() {
        this.R = null;
        this.S = null;
        this.T = null;
        ExoPlayerView exoPlayerView = this.X;
        if (exoPlayerView != null) {
            exoPlayerView.m();
            ExoPlayer player = exoPlayerView.getPlayer();
            if (player != null) {
                Player.Listener listener = this.Q;
                if (listener != null) {
                    player.removeListener(listener);
                }
                player.release();
            }
        }
        this.X = null;
        this.Y = null;
        Z0();
        this.P = null;
        super.onDestroyView();
    }

    public void onPause() {
        ExoPlayerView exoPlayerView = this.X;
        if (exoPlayerView != null) {
            exoPlayerView.g();
        }
        super.onPause();
    }

    public void onResume() {
        super.onResume();
        ExoPlayerView exoPlayerView = this.X;
        if (exoPlayerView != null) {
            exoPlayerView.l();
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        String str;
        super.onViewCreated(view, bundle);
        U0();
        Toolbar toolbar = this.S;
        if (toolbar != null) {
            toolbar.setNavigationIcon(k1.ic_high_visibility_navigation);
            toolbar.setNavigationOnClickListener(new a(this));
            Bundle arguments = getArguments();
            if (arguments != null) {
                str = arguments.getString("ARG_TITLE");
            } else {
                str = null;
            }
            toolbar.setTitle((CharSequence) str);
        }
        a1();
        J0();
        T0();
    }
}

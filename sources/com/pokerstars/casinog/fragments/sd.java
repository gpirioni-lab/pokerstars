package com.pokerstars.casinog.fragments;

import ae.j2;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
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
import com.pokerstars.casinog.views.ExoPlayerView;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.g;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.j1;
import org.jetbrains.annotations.NotNull;
import we.e2;
import we.g0;
import we.o0;

public final class sd extends Fragment implements FragmentDelegate {
    @NotNull
    public static final a S = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public j2 I;
    /* access modifiers changed from: private */
    public b K;
    /* access modifiers changed from: private */
    public ViewGroup L;
    /* access modifiers changed from: private */
    public boolean O;
    private boolean P;
    @NotNull
    private final c Q = new c(this);
    private ExoPlayerView R;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final sd a(@NotNull b bVar) {
            sd sdVar = new sd();
            sdVar.K = bVar;
            return sdVar;
        }
    }

    public interface b {
        void a();

        void b(boolean z10);
    }

    public static final class c implements Player.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ sd f24481a;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ PlaybackException f24482l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(PlaybackException playbackException) {
                super(0);
                this.f24482l = playbackException;
            }

            @NotNull
            public final String invoke() {
                PlaybackException playbackException = this.f24482l;
                return "Mf - TopLevel video failed with error: " + playbackException;
            }
        }

        c(sd sdVar) {
            this.f24481a = sdVar;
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
            j2 y02 = this.f24481a.I;
            if (y02 != null) {
                sd sdVar = this.f24481a;
                if (i10 == 3) {
                    ViewGroup B0 = sdVar.L;
                    if (B0 != null) {
                        B0.setAlpha(1.0f);
                    }
                    ExoPlayerView D0 = sdVar.D0();
                    if (D0 != null) {
                        D0.i();
                    }
                    y02.f19702b.setVisibility(8);
                    if (!sdVar.O) {
                        ExoPlayerView D02 = sdVar.D0();
                        if (D02 != null) {
                            D02.h();
                        }
                        y02.f19706f.setVisibility(8);
                    }
                    b A0 = sdVar.K;
                    if (A0 != null) {
                        A0.b(!sdVar.O);
                    }
                } else if (i10 == 4) {
                    y02.f19706f.setVisibility(0);
                    ExoPlayerView D03 = sdVar.D0();
                    if (D03 != null) {
                        D03.setVisibility(8);
                    }
                    y02.f19702b.setVisibility(0);
                    y02.f19711k.setVisibility(0);
                    b A02 = sdVar.K;
                    if (A02 != null) {
                        A02.a();
                    }
                }
            }
        }

        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
            b3.s(this, i10);
        }

        public void onPlayerError(@NotNull PlaybackException playbackException) {
            a3.F(a3.f30956a, this, (f) null, (e) null, (f[]) null, new a(playbackException), 7, (Object) null);
            b A0 = this.f24481a.K;
            if (A0 != null) {
                A0.a();
            }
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

    @NotNull
    public static final sd E0(@NotNull b bVar) {
        return S.a(bVar);
    }

    public final ExoPlayerView D0() {
        return this.R;
    }

    public /* synthetic */ void computeMinimumSizes(Point point) {
        com.pokerstars.mpbba.api.b.a(this, point);
    }

    public /* synthetic */ boolean forceDialogPresentationOfChildren() {
        return com.pokerstars.mpbba.api.b.b(this);
    }

    public /* synthetic */ Fragment getDrawerFragment(FragmentDelegate.DrawerType drawerType) {
        return com.pokerstars.mpbba.api.b.c(this, drawerType);
    }

    public /* synthetic */ NavigationBarDelegate getNavigationBarDelegate() {
        return com.pokerstars.mpbba.api.b.d(this);
    }

    public /* synthetic */ float getRequestedMinimumHeightPercent() {
        return com.pokerstars.mpbba.api.b.e(this);
    }

    public /* synthetic */ float getRequestedMinimumWidthPercent() {
        return com.pokerstars.mpbba.api.b.f(this);
    }

    @NotNull
    public String getScreenName() {
        return "sn.splash-screen";
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return g0.s();
    }

    public /* synthetic */ Class getStateToFinishOnDismiss() {
        return g.a(this);
    }

    public /* synthetic */ String getStyleName() {
        return com.pokerstars.mpbba.api.b.h(this);
    }

    public /* synthetic */ boolean isTabBarVisible() {
        return com.pokerstars.mpbba.api.b.i(this);
    }

    public void onAttach(@NotNull Context context) {
        Window window;
        super.onAttach(context);
        int color = androidx.core.content.a.getColor(context, j1.start_background);
        s activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setNavigationBarColor(color);
            window.setStatusBarColor(color);
            View view = getView();
            if (view != null) {
                g0.I(view, window);
            }
        }
    }

    public /* synthetic */ boolean onBackPressed() {
        return com.pokerstars.mpbba.api.b.j(this);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        j2 c10 = j2.c(layoutInflater, viewGroup, false);
        this.I = c10;
        return c10.b();
    }

    public void onDestroyView() {
        ExoPlayer player;
        this.I = null;
        ExoPlayerView exoPlayerView = this.R;
        if (!(exoPlayerView == null || (player = exoPlayerView.getPlayer()) == null)) {
            player.removeListener(this.Q);
            player.release();
        }
        this.R = null;
        super.onDestroyView();
    }

    public /* synthetic */ void onFragmentFocusChanged(boolean z10) {
        com.pokerstars.mpbba.api.b.k(this, z10);
    }

    public /* synthetic */ void onNavigationElementsUpdated() {
        com.pokerstars.mpbba.api.b.l(this);
    }

    public void onPause() {
        ExoPlayerView exoPlayerView = this.R;
        if (exoPlayerView != null) {
            exoPlayerView.m();
        }
        super.onPause();
    }

    public void onResume() {
        ExoPlayerView exoPlayerView;
        super.onResume();
        if (this.P && (exoPlayerView = this.R) != null) {
            exoPlayerView.l();
        }
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        boolean z10;
        ExoPlayer player;
        ExoPlayerView exoPlayerView;
        ExoPlayerView exoPlayerView2;
        super.onViewCreated(view, bundle);
        j2 j2Var = this.I;
        if (j2Var != null) {
            f0 A0 = f0.A0();
            j2Var.f19702b.setImageResource(o0.o("&logo_psc_compacted"));
            j2Var.f19702b.setVisibility(8);
            j2Var.f19703c.setText(e2.b());
            boolean z11 = true;
            if (A0.C0().length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.R = j2Var.f19707g;
                this.L = j2Var.f19708h;
                Context context = getContext();
                if (!(context == null || (exoPlayerView2 = this.R) == null)) {
                    ExoPlayerView.d(exoPlayerView2, context, true, false, (ExoPlayer) null, 12, (Object) null);
                }
                ExoPlayerView exoPlayerView3 = this.R;
                if (exoPlayerView3 != null) {
                    exoPlayerView3.j(A0.C0());
                }
                this.O = true;
                ExoPlayerView exoPlayerView4 = this.R;
                if (exoPlayerView4 != null) {
                    exoPlayerView4.setResizeMode(4);
                }
            } else {
                if (A0.B0().length() <= 0) {
                    z11 = false;
                }
                if (z11) {
                    this.R = j2Var.f19704d;
                    this.L = j2Var.f19705e;
                    Context context2 = getContext();
                    if (!(context2 == null || (exoPlayerView = this.R) == null)) {
                        ExoPlayerView.d(exoPlayerView, context2, true, false, (ExoPlayer) null, 12, (Object) null);
                    }
                    ExoPlayerView exoPlayerView5 = this.R;
                    if (exoPlayerView5 != null) {
                        exoPlayerView5.j(A0.B0());
                    }
                } else {
                    j2Var.f19702b.setVisibility(0);
                    j2Var.f19711k.setVisibility(0);
                }
            }
            ExoPlayerView exoPlayerView6 = this.R;
            if (exoPlayerView6 != null && (player = exoPlayerView6.getPlayer()) != null) {
                player.addListener(this.Q);
            }
        }
    }

    public /* synthetic */ boolean shouldClose() {
        return com.pokerstars.mpbba.api.b.m(this);
    }

    public /* synthetic */ boolean showBackButtonInsteadOfLeftDrawerIcon() {
        return com.pokerstars.mpbba.api.b.n(this);
    }

    public /* synthetic */ boolean showLeftBackButton() {
        return com.pokerstars.mpbba.api.b.o(this);
    }

    public /* synthetic */ boolean useParentForDeepLink() {
        return com.pokerstars.mpbba.api.b.p(this);
    }
}

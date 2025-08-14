package cf;

import ae.k;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.ExoPlayerView;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.f1;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.r1;
import le.e;
import oe.d;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class z extends d {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final k f30275m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final String f30276n;

    /* renamed from: o  reason: collision with root package name */
    private final d f30277o;

    public static final class a implements Player.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ExoPlayerView f30278a;

        a(ExoPlayerView exoPlayerView) {
            this.f30278a = exoPlayerView;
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
            this.f30278a.setVisibility(8);
            this.f30278a.m();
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

    static final class b extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ k f30279l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f30280m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(k kVar, String str) {
            super(1);
            this.f30279l = kVar;
            this.f30280m = str;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            if (z10) {
                this.f30279l.f19730f.setVisibility(8);
                this.f30279l.f19730f.setText("");
                return;
            }
            this.f30279l.f19730f.setVisibility(0);
            this.f30279l.f19730f.setText(this.f30280m);
            this.f30279l.b().requestLayout();
        }
    }

    public z(@NotNull k kVar, @NotNull String str, @NotNull JsonObject jsonObject, d dVar, @NotNull e eVar) {
        super(kVar.b(), jsonObject, eVar);
        this.f30275m = kVar;
        this.f30276n = str;
        this.f30277o = dVar;
    }

    private final void J(String str) {
        ExoPlayerView exoPlayerView = this.f30275m.f19728d;
        ExoPlayerView.d(exoPlayerView, exoPlayerView.getContext(), false, false, (ExoPlayer) null, 12, (Object) null);
        exoPlayerView.setResizeMode(3);
        exoPlayerView.h();
        exoPlayerView.j(str);
        exoPlayerView.i();
        exoPlayerView.setVisibility(0);
        ExoPlayer player = exoPlayerView.getPlayer();
        if (player != null) {
            player.addListener(new a(exoPlayerView));
        }
    }

    private final void K(o3 o3Var) {
        k kVar = this.f30275m;
        boolean q10 = o3Var.o().q();
        String l10 = o3Var.l();
        if (!q10 || !Intrinsics.a("table_games", l10)) {
            kVar.f19726b.setVisibility(8);
            return;
        }
        long e10 = o3Var.o().e();
        long d10 = o3Var.o().d();
        e1 a10 = e1.Companion.a(String.valueOf(o3Var.f()));
        String l11 = f1.l(e10, a10, 2, 1, (q) null, false, 48, (Object) null);
        String l12 = f1.l(d10, a10, 2, 1, (q) null, false, 48, (Object) null);
        String string = kVar.b().getResources().getString(r1.s_s, new Object[]{l11, l12});
        kVar.f19726b.setVisibility(0);
        kVar.f19726b.setText(string);
    }

    private final void L(int i10, o3 o3Var, int i11) {
        String str;
        String str2;
        oe.b bVar;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        TextView textView;
        int i14 = i10;
        int i15 = i11;
        String k10 = o3Var.o().k();
        k kVar = this.f30275m;
        d dVar = this.f30277o;
        TextView textView2 = null;
        if (dVar != null) {
            if (i14 < i15) {
                bVar = dVar.a(i10, i15);
            } else {
                bVar = new oe.b(oe.e.f27611e.d(), 1);
            }
            if (bVar.c() == 0.67f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                i12 = 3;
            } else {
                i12 = (int) bVar.a();
            }
            String c10 = o3Var.o().c(i12);
            str2 = o3Var.o().m(i12);
            if (bVar.a() == 1.0f) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11 && (this.f30277o.c() / this.f30277o.d()) * bVar.b() <= 60) {
                TextView[] textViewArr = this.f29526g;
                if (textViewArr != null) {
                    i13 = textViewArr.length;
                } else {
                    i13 = 0;
                }
                if (i13 >= 3) {
                    if (textViewArr != null) {
                        textView = textViewArr[1];
                    } else {
                        textView = null;
                    }
                    if (textView != null) {
                        textView.setVisibility(4);
                    }
                    TextView[] textViewArr2 = this.f29526g;
                    if (textViewArr2 != null) {
                        textView2 = textViewArr2[2];
                    }
                    if (textView2 != null) {
                        textView2.setVisibility(4);
                    }
                }
            }
            str = c10;
        } else {
            String y10 = d.y(this, o3Var.o(), 0, 2, (Object) null);
            str2 = A(o3Var.o());
            str = y10;
        }
        String str3 = str2;
        f.p(this, Long.valueOf(getItemId()), str, new b(kVar, k10), 0, 8, (Object) null);
        if (str3 != null && k1.ICN_ANIMATED.on() && k1.CAN_PLAY_MOVIE.on()) {
            kVar.f19728d.setVisibility(0);
            J(str3);
        }
    }

    private final void M(o3 o3Var) {
        String str;
        boolean P = o3Var.P();
        boolean I = w1.I(z().get("jackpotAsOverlay"), false);
        k kVar = this.f30275m;
        if (P) {
            e1 r10 = o3Var.r();
            if (r10 != null) {
                str = r10.getCode();
            } else {
                str = null;
            }
            String str2 = str;
            long t10 = o3Var.t();
            if (I) {
                kVar.f19735k.setVisibility(0);
                if (str2 != null) {
                    ag.e.b(kVar.f19735k, str2, t10, 0, 4, (Object) null);
                }
                kVar.f19734j.setVisibility(8);
            } else {
                kVar.f19734j.setVisibility(0);
                if (str2 != null) {
                    ag.e.b(kVar.f19734j, str2, t10, 0, 4, (Object) null);
                }
                kVar.f19735k.setVisibility(8);
            }
            kVar.f19745u.setVisibility(8);
            return;
        }
        kVar.f19734j.setVisibility(8);
        kVar.f19735k.setVisibility(8);
        kVar.f19745u.setVisibility(0);
    }

    public void v(int i10, o3 o3Var, int i11) {
        int i12;
        String str;
        k kVar = this.f30275m;
        int i13 = 0;
        this.f29526g = new TextView[]{kVar.f19742r, kVar.f19743s, kVar.f19744t};
        super.v(i10, o3Var, i11);
        if (o3Var != null) {
            kVar.f19745u.setText(o3Var.o().k());
            K(o3Var);
            L(i10, o3Var, i11);
            M(o3Var);
            JsonObject L = w1.L(z().get("title"));
            TextView textView = kVar.f19745u;
            if (w1.I(L.get(StyleConstants.PropertyNames.HIDDEN), false)) {
                i12 = 8;
            } else {
                i12 = 0;
            }
            textView.setVisibility(i12);
            boolean I = w1.I(z().get("topGames"), false);
            ConstraintLayout constraintLayout = kVar.f19739o;
            if (!I) {
                i13 = 8;
            }
            constraintLayout.setVisibility(i13);
            if (I) {
                int i14 = i10 + 1;
                TextView textView2 = kVar.f19738n;
                if (i14 < 10) {
                    str = StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + i14;
                } else {
                    str = String.valueOf(i14);
                }
                textView2.setText(str);
            }
        }
    }

    @NotNull
    public String w() {
        return this.f30276n;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(k kVar, String str, JsonObject jsonObject, d dVar, e eVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, str, jsonObject, dVar, (i10 & 16) != 0 ? e.DEFAULT : eVar);
    }
}

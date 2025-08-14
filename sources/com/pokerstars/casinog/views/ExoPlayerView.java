package com.pokerstars.casinog.views;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.util.Util;
import com.pokerstars.mf.k1;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import ze.e;
import ze.y0;

public final class ExoPlayerView extends PlayerView {

    /* renamed from: a  reason: collision with root package name */
    private boolean f30523a;

    /* renamed from: b  reason: collision with root package name */
    private ExoPlayer f30524b;

    /* renamed from: c  reason: collision with root package name */
    private DataSource.Factory f30525c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f30526d = true;

    public static final class a implements DataSource.Factory {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f30527a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final DefaultDataSource.Factory f30528b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final CacheDataSink f30529c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final FileDataSource f30530d = new FileDataSource();

        public a(@NotNull Context context) {
            this.f30527a = context;
            this.f30528b = new DefaultDataSource.Factory(context, new DefaultHttpDataSource.Factory().setUserAgent(Util.getUserAgent(context, f0.A0().getAppName())));
            this.f30529c = new CacheDataSink(y0.f40945a.a(context), 26214400);
        }

        @NotNull
        public DataSource createDataSource() {
            return new CacheDataSource(y0.f40945a.a(this.f30527a), this.f30528b.createDataSource(), this.f30530d, this.f30529c, 3, (CacheDataSource.EventListener) null);
        }
    }

    public ExoPlayerView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static /* synthetic */ void d(ExoPlayerView exoPlayerView, Context context, boolean z10, boolean z11, ExoPlayer exoPlayer, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        if ((i10 & 8) != 0) {
            exoPlayer = null;
        }
        exoPlayerView.c(context, z10, z11, exoPlayer);
    }

    /* access modifiers changed from: private */
    public static final DataSource k(RawResourceDataSource rawResourceDataSource) {
        return rawResourceDataSource;
    }

    public final void b() {
        setPlayer((Player) null);
        setPlayer(this.f30524b);
    }

    public final void c(@NotNull Context context, boolean z10, boolean z11, ExoPlayer exoPlayer) {
        ExoPlayer exoPlayer2;
        boolean z12;
        DataSource.Factory factory;
        float f10;
        if (exoPlayer == null) {
            exoPlayer2 = new ExoPlayer.Builder(context).build();
        } else {
            exoPlayer2 = exoPlayer;
        }
        this.f30524b = exoPlayer2;
        if (exoPlayer == null) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.f30526d = z12;
        if (k1.VIDEO_CACHE.on()) {
            factory = new a(context);
        } else {
            factory = new DefaultDataSourceFactory(context, Util.getUserAgent(context, f0.A0().getAppName()));
        }
        this.f30525c = factory;
        ExoPlayer exoPlayer3 = this.f30524b;
        if (exoPlayer3 != null) {
            exoPlayer3.setVideoScalingMode(1);
        }
        setUseController(z11);
        ExoPlayer exoPlayer4 = this.f30524b;
        if (exoPlayer4 != null) {
            if (z10) {
                f10 = 0.0f;
            } else {
                f10 = 1.0f;
            }
            exoPlayer4.setVolume(f10);
        }
        setPlayer(this.f30524b);
    }

    public final boolean e() {
        return this.f30523a;
    }

    public final boolean f() {
        if (this.f30523a) {
            ExoPlayer exoPlayer = this.f30524b;
            if (exoPlayer != null && exoPlayer.getPlaybackState() == 3) {
                return true;
            }
        }
        return false;
    }

    public final void g() {
        this.f30523a = false;
        ExoPlayer exoPlayer = this.f30524b;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
        }
    }

    public final void h() {
        ExoPlayer exoPlayer = this.f30524b;
        if (exoPlayer != null) {
            exoPlayer.setRepeatMode(2);
        }
    }

    public final void i() {
        this.f30523a = true;
        ExoPlayer exoPlayer = this.f30524b;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
        }
    }

    public final void j(@NotNull String str) {
        ProgressiveMediaSource progressiveMediaSource;
        ExoPlayer exoPlayer;
        String str2;
        Uri safeParseUri = UrlUtils.safeParseUri("ExoPlayerView", str);
        if (UrlUtils.isNotAboutBlank(safeParseUri)) {
            MediaItem build = new MediaItem.Builder().setUri(safeParseUri).build();
            ProgressiveMediaSource progressiveMediaSource2 = null;
            if (!s.W(str, "android.resource://", false, 2, (Object) null) || safeParseUri.getPath() == null) {
                DataSource.Factory factory = this.f30525c;
                if (factory != null) {
                    progressiveMediaSource2 = new ProgressiveMediaSource.Factory(factory).createMediaSource(build);
                }
                progressiveMediaSource = progressiveMediaSource2;
            } else {
                RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(getContext());
                String path = safeParseUri.getPath();
                if (path == null || (str2 = path.substring(1)) == null) {
                    str2 = "-1";
                }
                rawResourceDataSource.open(new DataSpec(RawResourceDataSource.buildRawResourceUri(Integer.parseInt(str2))));
                progressiveMediaSource = new ProgressiveMediaSource.Factory(new e(rawResourceDataSource)).createMediaSource(build);
            }
            if (!(progressiveMediaSource == null || (exoPlayer = this.f30524b) == null)) {
                exoPlayer.setMediaSource(progressiveMediaSource);
                exoPlayer.prepare();
            }
            if (k1.VIDEO_CACHE.on()) {
                i();
            }
        }
    }

    public final void l() {
        i();
    }

    public final void m() {
        g();
        if (this.f30526d) {
            ExoPlayer exoPlayer = this.f30524b;
            if (exoPlayer != null) {
                exoPlayer.release();
                return;
            }
            return;
        }
        ExoPlayer exoPlayer2 = this.f30524b;
        if (exoPlayer2 != null) {
            exoPlayer2.stop();
        }
    }

    public ExoPlayer getPlayer() {
        return this.f30524b;
    }
}

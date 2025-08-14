package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import com.google.android.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultHlsPlaylistTracker.MediaPlaylistBundle f16906a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Uri f16907b;

    public /* synthetic */ b(DefaultHlsPlaylistTracker.MediaPlaylistBundle mediaPlaylistBundle, Uri uri) {
        this.f16906a = mediaPlaylistBundle;
        this.f16907b = uri;
    }

    public final void run() {
        this.f16906a.lambda$loadPlaylistInternal$0(this.f16907b);
    }
}

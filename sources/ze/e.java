package ze;

import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.pokerstars.casinog.views.ExoPlayerView;

public final /* synthetic */ class e implements DataSource.Factory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RawResourceDataSource f40852a;

    public /* synthetic */ e(RawResourceDataSource rawResourceDataSource) {
        this.f40852a = rawResourceDataSource;
    }

    public final DataSource createDataSource() {
        return ExoPlayerView.k(this.f40852a);
    }
}

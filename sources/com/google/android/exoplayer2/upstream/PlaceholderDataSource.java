package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import java.io.IOException;
import java.util.Map;

@Deprecated
public final class PlaceholderDataSource implements DataSource {
    public static final DataSource.Factory FACTORY = new q();
    public static final PlaceholderDataSource INSTANCE = new PlaceholderDataSource();

    private PlaceholderDataSource() {
    }

    public static /* synthetic */ PlaceholderDataSource a() {
        return new PlaceholderDataSource();
    }

    public void addTransferListener(TransferListener transferListener) {
    }

    public void close() {
    }

    public /* synthetic */ Map getResponseHeaders() {
        return f.a(this);
    }

    @Nullable
    public Uri getUri() {
        return null;
    }

    public long open(DataSpec dataSpec) throws IOException {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    public int read(byte[] bArr, int i10, int i11) {
        throw new UnsupportedOperationException();
    }
}

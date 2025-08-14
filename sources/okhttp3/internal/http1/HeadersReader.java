package okhttp3.internal.http1;

import android.support.v4.media.session.PlaybackStateCompat;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.Headers;
import okio.g;
import org.jetbrains.annotations.NotNull;

public final class HeadersReader {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final int HEADER_LIMIT = 262144;
    private long headerLimit = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
    @NotNull
    private final g source;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public HeadersReader(@NotNull g gVar) {
        this.source = gVar;
    }

    @NotNull
    public final g getSource() {
        return this.source;
    }

    @NotNull
    public final Headers readHeaders() {
        boolean z10;
        Headers.Builder builder = new Headers.Builder();
        while (true) {
            String readLine = readLine();
            if (readLine.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return builder.build();
            }
            builder.addLenient$okhttp(readLine);
        }
    }

    @NotNull
    public final String readLine() {
        String G = this.source.G(this.headerLimit);
        this.headerLimit -= (long) G.length();
        return G;
    }
}

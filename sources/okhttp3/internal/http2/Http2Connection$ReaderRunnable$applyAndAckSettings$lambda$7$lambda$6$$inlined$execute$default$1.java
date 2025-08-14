package okhttp3.internal.http2;

import kotlin.jvm.internal.m0;
import okhttp3.internal.concurrent.Task;

public final class Http2Connection$ReaderRunnable$applyAndAckSettings$lambda$7$lambda$6$$inlined$execute$default$1 extends Task {
    final /* synthetic */ m0 $newPeerSettings$inlined;
    final /* synthetic */ Http2Connection this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Http2Connection$ReaderRunnable$applyAndAckSettings$lambda$7$lambda$6$$inlined$execute$default$1(String str, boolean z10, Http2Connection http2Connection, m0 m0Var) {
        super(str, z10);
        this.this$0 = http2Connection;
        this.$newPeerSettings$inlined = m0Var;
    }

    public long runOnce() {
        this.this$0.getListener$okhttp().onSettings(this.this$0, (Settings) this.$newPeerSettings$inlined.f39149a);
        return -1;
    }
}

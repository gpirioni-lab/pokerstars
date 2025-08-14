package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

public class Struct {

    /* renamed from: a  reason: collision with root package name */
    protected int f5397a;

    /* renamed from: b  reason: collision with root package name */
    protected ByteBuffer f5398b;

    /* access modifiers changed from: protected */
    public void __reset(int i10, ByteBuffer byteBuffer) {
        this.f5398b = byteBuffer;
        if (byteBuffer != null) {
            this.f5397a = i10;
        } else {
            this.f5397a = 0;
        }
    }

    public void __reset() {
        __reset(0, (ByteBuffer) null);
    }
}

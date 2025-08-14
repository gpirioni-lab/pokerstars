package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

public class BaseVector {

    /* renamed from: a  reason: collision with root package name */
    private int f5392a;

    /* renamed from: b  reason: collision with root package name */
    private int f5393b;

    /* renamed from: c  reason: collision with root package name */
    private int f5394c;

    /* renamed from: d  reason: collision with root package name */
    protected ByteBuffer f5395d;

    /* access modifiers changed from: protected */
    public int __element(int i10) {
        return this.f5392a + (i10 * this.f5394c);
    }

    /* access modifiers changed from: protected */
    public void __reset(int i10, int i11, ByteBuffer byteBuffer) {
        this.f5395d = byteBuffer;
        if (byteBuffer != null) {
            this.f5392a = i10;
            this.f5393b = byteBuffer.getInt(i10 - 4);
            this.f5394c = i11;
            return;
        }
        this.f5392a = 0;
        this.f5393b = 0;
        this.f5394c = 0;
    }

    /* access modifiers changed from: protected */
    public int __vector() {
        return this.f5392a;
    }
}

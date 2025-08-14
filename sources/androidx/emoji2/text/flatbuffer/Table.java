package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class Table {

    /* renamed from: a  reason: collision with root package name */
    protected int f5399a;

    /* renamed from: b  reason: collision with root package name */
    protected ByteBuffer f5400b;

    /* renamed from: c  reason: collision with root package name */
    private int f5401c;

    /* renamed from: d  reason: collision with root package name */
    private int f5402d;

    /* renamed from: e  reason: collision with root package name */
    a f5403e = a.b();

    protected static boolean __has_identifier(ByteBuffer byteBuffer, String str) {
        if (str.length() == 4) {
            for (int i10 = 0; i10 < 4; i10++) {
                if (str.charAt(i10) != ((char) byteBuffer.get(byteBuffer.position() + 4 + i10))) {
                    return false;
                }
            }
            return true;
        }
        throw new AssertionError("FlatBuffers: file identifier must be length 4");
    }

    /* access modifiers changed from: protected */
    public int __indirect(int i10) {
        return i10 + this.f5400b.getInt(i10);
    }

    /* access modifiers changed from: protected */
    public int __offset(int i10) {
        if (i10 < this.f5402d) {
            return this.f5400b.getShort(this.f5401c + i10);
        }
        return 0;
    }

    /* access modifiers changed from: protected */
    public void __reset(int i10, ByteBuffer byteBuffer) {
        this.f5400b = byteBuffer;
        if (byteBuffer != null) {
            this.f5399a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f5401c = i11;
            this.f5402d = this.f5400b.getShort(i11);
            return;
        }
        this.f5399a = 0;
        this.f5401c = 0;
        this.f5402d = 0;
    }

    /* access modifiers changed from: protected */
    public String __string(int i10) {
        return __string(i10, this.f5400b, this.f5403e);
    }

    /* access modifiers changed from: protected */
    public Table __union(Table table, int i10) {
        return __union(table, i10, this.f5400b);
    }

    /* access modifiers changed from: protected */
    public int __vector(int i10) {
        int i11 = i10 + this.f5399a;
        return i11 + this.f5400b.getInt(i11) + 4;
    }

    /* access modifiers changed from: protected */
    public ByteBuffer __vector_as_bytebuffer(int i10, int i11) {
        int __offset = __offset(i10);
        if (__offset == 0) {
            return null;
        }
        ByteBuffer order = this.f5400b.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int __vector = __vector(__offset);
        order.position(__vector);
        order.limit(__vector + (__vector_len(__offset) * i11));
        return order;
    }

    /* access modifiers changed from: protected */
    public ByteBuffer __vector_in_bytebuffer(ByteBuffer byteBuffer, int i10, int i11) {
        int __offset = __offset(i10);
        if (__offset == 0) {
            return null;
        }
        int __vector = __vector(__offset);
        byteBuffer.rewind();
        byteBuffer.limit((__vector_len(__offset) * i11) + __vector);
        byteBuffer.position(__vector);
        return byteBuffer;
    }

    /* access modifiers changed from: protected */
    public int __vector_len(int i10) {
        int i11 = i10 + this.f5399a;
        return this.f5400b.getInt(i11 + this.f5400b.getInt(i11));
    }

    protected static int __indirect(int i10, ByteBuffer byteBuffer) {
        return i10 + byteBuffer.getInt(i10);
    }

    protected static int __offset(int i10, int i11, ByteBuffer byteBuffer) {
        int capacity = byteBuffer.capacity() - i11;
        return byteBuffer.getShort((i10 + capacity) - byteBuffer.getInt(capacity)) + capacity;
    }

    protected static String __string(int i10, ByteBuffer byteBuffer, a aVar) {
        int i11 = i10 + byteBuffer.getInt(i10);
        return aVar.a(byteBuffer, i11 + 4, byteBuffer.getInt(i11));
    }

    protected static Table __union(Table table, int i10, ByteBuffer byteBuffer) {
        table.__reset(__indirect(i10, byteBuffer), byteBuffer);
        return table;
    }

    public void __reset() {
        __reset(0, (ByteBuffer) null);
    }
}

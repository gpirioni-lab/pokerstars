package androidx.text.emoji.flatbuffer;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

public class Table {

    /* renamed from: c  reason: collision with root package name */
    private static final ThreadLocal<CharsetDecoder> f6898c = new a();

    /* renamed from: d  reason: collision with root package name */
    public static final ThreadLocal<Charset> f6899d = new b();

    /* renamed from: e  reason: collision with root package name */
    private static final ThreadLocal<CharBuffer> f6900e = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    protected int f6901a;

    /* renamed from: b  reason: collision with root package name */
    protected ByteBuffer f6902b;

    static class a extends ThreadLocal<CharsetDecoder> {
        a() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public CharsetDecoder initialValue() {
            return Charset.forName(WebComponentsConstants.UTF_8).newDecoder();
        }
    }

    static class b extends ThreadLocal<Charset> {
        b() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public Charset initialValue() {
            return Charset.forName(WebComponentsConstants.UTF_8);
        }
    }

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
        return i10 + this.f6902b.getInt(i10);
    }

    /* access modifiers changed from: protected */
    public int __offset(int i10) {
        int i11 = this.f6901a;
        int i12 = i11 - this.f6902b.getInt(i11);
        if (i10 < this.f6902b.getShort(i12)) {
            return this.f6902b.getShort(i12 + i10);
        }
        return 0;
    }

    /* access modifiers changed from: protected */
    public String __string(int i10) {
        CharsetDecoder charsetDecoder = f6898c.get();
        charsetDecoder.reset();
        int i11 = i10 + this.f6902b.getInt(i10);
        ByteBuffer order = this.f6902b.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int i12 = order.getInt(i11);
        int i13 = i11 + 4;
        order.position(i13);
        order.limit(i13 + i12);
        int maxCharsPerByte = (int) (((float) i12) * charsetDecoder.maxCharsPerByte());
        ThreadLocal<CharBuffer> threadLocal = f6900e;
        CharBuffer charBuffer = threadLocal.get();
        if (charBuffer == null || charBuffer.capacity() < maxCharsPerByte) {
            charBuffer = CharBuffer.allocate(maxCharsPerByte);
            threadLocal.set(charBuffer);
        }
        charBuffer.clear();
        try {
            CoderResult decode = charsetDecoder.decode(order, charBuffer, true);
            if (!decode.isUnderflow()) {
                decode.throwException();
            }
            return charBuffer.flip().toString();
        } catch (CharacterCodingException e10) {
            throw new Error(e10);
        }
    }

    /* access modifiers changed from: protected */
    public Table __union(Table table, int i10) {
        int i11 = i10 + this.f6901a;
        table.f6901a = i11 + this.f6902b.getInt(i11);
        table.f6902b = this.f6902b;
        return table;
    }

    /* access modifiers changed from: protected */
    public int __vector(int i10) {
        int i11 = i10 + this.f6901a;
        return i11 + this.f6902b.getInt(i11) + 4;
    }

    /* access modifiers changed from: protected */
    public ByteBuffer __vector_as_bytebuffer(int i10, int i11) {
        int __offset = __offset(i10);
        if (__offset == 0) {
            return null;
        }
        ByteBuffer order = this.f6902b.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int __vector = __vector(__offset);
        order.position(__vector);
        order.limit(__vector + (__vector_len(__offset) * i11));
        return order;
    }

    /* access modifiers changed from: protected */
    public int __vector_len(int i10) {
        int i11 = i10 + this.f6901a;
        return this.f6902b.getInt(i11 + this.f6902b.getInt(i11));
    }

    protected static int __indirect(int i10, ByteBuffer byteBuffer) {
        return i10 + byteBuffer.getInt(i10);
    }

    protected static int __offset(int i10, int i11, ByteBuffer byteBuffer) {
        int capacity = byteBuffer.capacity() - i11;
        return byteBuffer.getShort((i10 + capacity) - byteBuffer.getInt(capacity)) + capacity;
    }
}

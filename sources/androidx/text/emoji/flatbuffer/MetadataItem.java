package androidx.text.emoji.flatbuffer;

import java.nio.ByteBuffer;

public final class MetadataItem extends Table {
    public MetadataItem __assign(int i10, ByteBuffer byteBuffer) {
        __init(i10, byteBuffer);
        return this;
    }

    public void __init(int i10, ByteBuffer byteBuffer) {
        this.f6901a = i10;
        this.f6902b = byteBuffer;
    }

    public int a(int i10) {
        int __offset = __offset(16);
        if (__offset != 0) {
            return this.f6902b.getInt(__vector(__offset) + (i10 * 4));
        }
        return 0;
    }

    public int b() {
        int __offset = __offset(16);
        if (__offset != 0) {
            return __vector_len(__offset);
        }
        return 0;
    }

    public boolean c() {
        int __offset = __offset(6);
        if (__offset == 0 || this.f6902b.get(__offset + this.f6901a) == 0) {
            return false;
        }
        return true;
    }

    public short d() {
        int __offset = __offset(14);
        if (__offset != 0) {
            return this.f6902b.getShort(__offset + this.f6901a);
        }
        return 0;
    }

    public int e() {
        int __offset = __offset(4);
        if (__offset != 0) {
            return this.f6902b.getInt(__offset + this.f6901a);
        }
        return 0;
    }

    public short f() {
        int __offset = __offset(8);
        if (__offset != 0) {
            return this.f6902b.getShort(__offset + this.f6901a);
        }
        return 0;
    }

    public short g() {
        int __offset = __offset(12);
        if (__offset != 0) {
            return this.f6902b.getShort(__offset + this.f6901a);
        }
        return 0;
    }
}

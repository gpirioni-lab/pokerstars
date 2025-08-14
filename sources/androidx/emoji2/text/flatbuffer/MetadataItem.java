package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

public final class MetadataItem extends Table {

    public static final class Vector extends BaseVector {
        public Vector __assign(int i10, int i11, ByteBuffer byteBuffer) {
            __reset(i10, i11, byteBuffer);
            return this;
        }
    }

    public MetadataItem __assign(int i10, ByteBuffer byteBuffer) {
        __init(i10, byteBuffer);
        return this;
    }

    public void __init(int i10, ByteBuffer byteBuffer) {
        __reset(i10, byteBuffer);
    }

    public int a(int i10) {
        int __offset = __offset(16);
        if (__offset != 0) {
            return this.f5400b.getInt(__vector(__offset) + (i10 * 4));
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
        return (__offset == 0 || this.f5400b.get(__offset + this.f5399a) == 0) ? false : true;
    }

    public short d() {
        int __offset = __offset(14);
        if (__offset != 0) {
            return this.f5400b.getShort(__offset + this.f5399a);
        }
        return 0;
    }

    public int e() {
        int __offset = __offset(4);
        if (__offset != 0) {
            return this.f5400b.getInt(__offset + this.f5399a);
        }
        return 0;
    }

    public short f() {
        int __offset = __offset(8);
        if (__offset != 0) {
            return this.f5400b.getShort(__offset + this.f5399a);
        }
        return 0;
    }

    public short g() {
        int __offset = __offset(12);
        if (__offset != 0) {
            return this.f5400b.getShort(__offset + this.f5399a);
        }
        return 0;
    }
}

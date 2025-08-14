package androidx.text.emoji.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class MetadataList extends Table {
    public static MetadataList a(ByteBuffer byteBuffer) {
        return b(byteBuffer, new MetadataList());
    }

    public static MetadataList b(ByteBuffer byteBuffer, MetadataList metadataList) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return metadataList.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public MetadataList __assign(int i10, ByteBuffer byteBuffer) {
        __init(i10, byteBuffer);
        return this;
    }

    public void __init(int i10, ByteBuffer byteBuffer) {
        this.f6901a = i10;
        this.f6902b = byteBuffer;
    }

    public MetadataItem c(MetadataItem metadataItem, int i10) {
        int __offset = __offset(6);
        if (__offset != 0) {
            return metadataItem.__assign(__indirect(__vector(__offset) + (i10 * 4)), this.f6902b);
        }
        return null;
    }

    public int d() {
        int __offset = __offset(6);
        if (__offset != 0) {
            return __vector_len(__offset);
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
}

package androidx.emoji2.text;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.emoji2.text.flatbuffer.MetadataList;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.bouncycastle.asn1.cmc.BodyPartID;

@RequiresApi
class l {

    private static class a implements c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f5439a;

        a(@NonNull ByteBuffer byteBuffer) {
            this.f5439a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        public int a() throws IOException {
            return this.f5439a.getInt();
        }

        public long b() throws IOException {
            return l.c(this.f5439a.getInt());
        }

        public long getPosition() {
            return (long) this.f5439a.position();
        }

        public int readUnsignedShort() throws IOException {
            return l.d(this.f5439a.getShort());
        }

        public void skip(int i10) throws IOException {
            ByteBuffer byteBuffer = this.f5439a;
            byteBuffer.position(byteBuffer.position() + i10);
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private final long f5440a;

        /* renamed from: b  reason: collision with root package name */
        private final long f5441b;

        b(long j10, long j11) {
            this.f5440a = j10;
            this.f5441b = j11;
        }

        /* access modifiers changed from: package-private */
        public long a() {
            return this.f5440a;
        }
    }

    private interface c {
        int a() throws IOException;

        long b() throws IOException;

        long getPosition();

        int readUnsignedShort() throws IOException;

        void skip(int i10) throws IOException;
    }

    private static b a(c cVar) throws IOException {
        long j10;
        cVar.skip(4);
        int readUnsignedShort = cVar.readUnsignedShort();
        if (readUnsignedShort <= 100) {
            cVar.skip(6);
            int i10 = 0;
            while (true) {
                if (i10 >= readUnsignedShort) {
                    j10 = -1;
                    break;
                }
                int a10 = cVar.a();
                cVar.skip(4);
                j10 = cVar.b();
                cVar.skip(4);
                if (1835365473 == a10) {
                    break;
                }
                i10++;
            }
            if (j10 != -1) {
                cVar.skip((int) (j10 - cVar.getPosition()));
                cVar.skip(12);
                long b10 = cVar.b();
                for (int i11 = 0; ((long) i11) < b10; i11++) {
                    int a11 = cVar.a();
                    long b11 = cVar.b();
                    long b12 = cVar.b();
                    if (1164798569 == a11 || 1701669481 == a11) {
                        return new b(b11 + j10, b12);
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }

    static MetadataList b(ByteBuffer byteBuffer) throws IOException {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position((int) a(new a(duplicate)).a());
        return MetadataList.a(duplicate);
    }

    static long c(int i10) {
        return ((long) i10) & BodyPartID.bodyIdMax;
    }

    static int d(short s10) {
        return s10 & BaseWebViewContainer.GENERAL_ERROR_CODE;
    }
}

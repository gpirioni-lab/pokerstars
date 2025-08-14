package g2;

import androidx.annotation.RequiresApi;
import androidx.text.emoji.flatbuffer.MetadataList;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.bouncycastle.asn1.cmc.BodyPartID;

@RequiresApi
class f {

    private static class a implements c {

        /* renamed from: a  reason: collision with root package name */
        private final ByteBuffer f11490a;

        a(ByteBuffer byteBuffer) {
            this.f11490a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        public int a() throws IOException {
            return this.f11490a.getInt();
        }

        public long b() throws IOException {
            return f.c(this.f11490a.getInt());
        }

        public long getPosition() {
            return (long) this.f11490a.position();
        }

        public int readUnsignedShort() throws IOException {
            return f.d(this.f11490a.getShort());
        }

        public void skip(int i10) throws IOException {
            ByteBuffer byteBuffer = this.f11490a;
            byteBuffer.position(byteBuffer.position() + i10);
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private final long f11491a;

        /* renamed from: b  reason: collision with root package name */
        private final long f11492b;

        b(long j10, long j11) {
            this.f11491a = j10;
            this.f11492b = j11;
        }

        /* access modifiers changed from: package-private */
        public long a() {
            return this.f11491a;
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

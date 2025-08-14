package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.q;

public abstract class a implements q {

    /* renamed from: a  reason: collision with root package name */
    protected int f42662a = 0;

    /* access modifiers changed from: package-private */
    public w b() {
        return new w(this);
    }

    public void c(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        f J = f.J(outputStream, f.u(f.v(serializedSize) + serializedSize));
        J.o0(serializedSize);
        a(J);
        J.I();
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.a$a  reason: collision with other inner class name */
    public static abstract class C0781a<BuilderType extends C0781a> implements q.a {
        protected static w c(q qVar) {
            return new w(qVar);
        }

        /* renamed from: b */
        public abstract BuilderType g(e eVar, g gVar) throws IOException;

        /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.a$a$a  reason: collision with other inner class name */
        static final class C0782a extends FilterInputStream {

            /* renamed from: a  reason: collision with root package name */
            private int f42663a;

            C0782a(InputStream inputStream, int i10) {
                super(inputStream);
                this.f42663a = i10;
            }

            public int available() throws IOException {
                return Math.min(super.available(), this.f42663a);
            }

            public int read() throws IOException {
                if (this.f42663a <= 0) {
                    return -1;
                }
                int read = super.read();
                if (read >= 0) {
                    this.f42663a--;
                }
                return read;
            }

            public long skip(long j10) throws IOException {
                long skip = super.skip(Math.min(j10, (long) this.f42663a));
                if (skip >= 0) {
                    this.f42663a = (int) (((long) this.f42663a) - skip);
                }
                return skip;
            }

            public int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f42663a;
                if (i12 <= 0) {
                    return -1;
                }
                int read = super.read(bArr, i10, Math.min(i11, i12));
                if (read >= 0) {
                    this.f42663a -= read;
                }
                return read;
            }
        }
    }
}

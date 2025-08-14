package y5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Queue;
import n6.g;
import n6.k;

public class m<A, B> {

    /* renamed from: a  reason: collision with root package name */
    private final g<b<A>, B> f16291a;

    class a extends g<b<A>, B> {
        a(long j10) {
            super(j10);
        }

        /* access modifiers changed from: protected */
        /* renamed from: n */
        public void j(@NonNull b<A> bVar, @Nullable B b10) {
            bVar.c();
        }
    }

    @VisibleForTesting
    static final class b<A> {

        /* renamed from: d  reason: collision with root package name */
        private static final Queue<b<?>> f16293d = k.e(0);

        /* renamed from: a  reason: collision with root package name */
        private int f16294a;

        /* renamed from: b  reason: collision with root package name */
        private int f16295b;

        /* renamed from: c  reason: collision with root package name */
        private A f16296c;

        private b() {
        }

        static <A> b<A> a(A a10, int i10, int i11) {
            b<A> poll;
            Queue<b<?>> queue = f16293d;
            synchronized (queue) {
                poll = queue.poll();
            }
            if (poll == null) {
                poll = new b<>();
            }
            poll.b(a10, i10, i11);
            return poll;
        }

        private void b(A a10, int i10, int i11) {
            this.f16296c = a10;
            this.f16295b = i10;
            this.f16294a = i11;
        }

        public void c() {
            Queue<b<?>> queue = f16293d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f16295b == bVar.f16295b && this.f16294a == bVar.f16294a && this.f16296c.equals(bVar.f16296c)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (((this.f16294a * 31) + this.f16295b) * 31) + this.f16296c.hashCode();
        }
    }

    public m(long j10) {
        this.f16291a = new a(j10);
    }

    @Nullable
    public B a(A a10, int i10, int i11) {
        b a11 = b.a(a10, i10, i11);
        B g10 = this.f16291a.g(a11);
        a11.c();
        return g10;
    }

    public void b(A a10, int i10, int i11, B b10) {
        this.f16291a.k(b.a(a10, i10, i11), b10);
    }
}

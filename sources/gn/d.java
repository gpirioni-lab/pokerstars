package gn;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class d<T> extends c<T> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f41720c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public Object[] f41721a;

    /* renamed from: b  reason: collision with root package name */
    private int f41722b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends kotlin.collections.b<T> {

        /* renamed from: c  reason: collision with root package name */
        private int f41723c = -1;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d<T> f41724d;

        b(d<T> dVar) {
            this.f41724d = dVar;
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b() {
            /*
                r2 = this;
            L_0x0000:
                int r0 = r2.f41723c
                int r0 = r0 + 1
                r2.f41723c = r0
                gn.d<T> r1 = r2.f41724d
                java.lang.Object[] r1 = r1.f41721a
                int r1 = r1.length
                if (r0 >= r1) goto L_0x001b
                gn.d<T> r0 = r2.f41724d
                java.lang.Object[] r0 = r0.f41721a
                int r1 = r2.f41723c
                r0 = r0[r1]
                if (r0 == 0) goto L_0x0000
            L_0x001b:
                int r0 = r2.f41723c
                gn.d<T> r1 = r2.f41724d
                java.lang.Object[] r1 = r1.f41721a
                int r1 = r1.length
                if (r0 < r1) goto L_0x002a
                r2.c()
                goto L_0x0037
            L_0x002a:
                gn.d<T> r0 = r2.f41724d
                java.lang.Object[] r0 = r0.f41721a
                int r1 = r2.f41723c
                r0 = r0[r1]
                r2.d(r0)
            L_0x0037:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: gn.d.b.b():void");
        }
    }

    private d(Object[] objArr, int i10) {
        super((DefaultConstructorMarker) null);
        this.f41721a = objArr;
        this.f41722b = i10;
    }

    private final void e(int i10) {
        Object[] objArr = this.f41721a;
        if (objArr.length <= i10) {
            this.f41721a = Arrays.copyOf(objArr, objArr.length * 2);
        }
    }

    public int b() {
        return this.f41722b;
    }

    public void c(int i10, @NotNull T t10) {
        e(i10);
        if (this.f41721a[i10] == null) {
            this.f41722b = b() + 1;
        }
        this.f41721a[i10] = t10;
    }

    public T get(int i10) {
        return m.M(this.f41721a, i10);
    }

    @NotNull
    public Iterator<T> iterator() {
        return new b(this);
    }

    public d() {
        this(new Object[20], 0);
    }
}

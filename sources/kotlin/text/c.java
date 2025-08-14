package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

final class c implements Sequence<IntRange> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f43374a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final int f43375b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final int f43376c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final Function2<CharSequence, Integer, Pair<Integer, Integer>> f43377d;

    public static final class a implements Iterator<IntRange>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        private int f43378a = -1;

        /* renamed from: b  reason: collision with root package name */
        private int f43379b;

        /* renamed from: c  reason: collision with root package name */
        private int f43380c;

        /* renamed from: d  reason: collision with root package name */
        private IntRange f43381d;

        /* renamed from: e  reason: collision with root package name */
        private int f43382e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ c f43383f;

        a(c cVar) {
            this.f43383f = cVar;
            int j10 = m.j(cVar.f43375b, 0, cVar.f43374a.length());
            this.f43379b = j10;
            this.f43380c = j10;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
            if (r0 < kotlin.text.c.d(r6.f43383f)) goto L_0x0023;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final void b() {
            /*
                r6 = this;
                int r0 = r6.f43380c
                r1 = 0
                if (r0 >= 0) goto L_0x000c
                r6.f43378a = r1
                r0 = 0
                r6.f43381d = r0
                goto L_0x009e
            L_0x000c:
                kotlin.text.c r0 = r6.f43383f
                int r0 = r0.f43376c
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L_0x0023
                int r0 = r6.f43382e
                int r0 = r0 + r3
                r6.f43382e = r0
                kotlin.text.c r4 = r6.f43383f
                int r4 = r4.f43376c
                if (r0 >= r4) goto L_0x0031
            L_0x0023:
                int r0 = r6.f43380c
                kotlin.text.c r4 = r6.f43383f
                java.lang.CharSequence r4 = r4.f43374a
                int r4 = r4.length()
                if (r0 <= r4) goto L_0x0047
            L_0x0031:
                kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
                int r1 = r6.f43379b
                kotlin.text.c r4 = r6.f43383f
                java.lang.CharSequence r4 = r4.f43374a
                int r4 = kotlin.text.s.f0(r4)
                r0.<init>(r1, r4)
                r6.f43381d = r0
                r6.f43380c = r2
                goto L_0x009c
            L_0x0047:
                kotlin.text.c r0 = r6.f43383f
                kotlin.jvm.functions.Function2 r0 = r0.f43377d
                kotlin.text.c r4 = r6.f43383f
                java.lang.CharSequence r4 = r4.f43374a
                int r5 = r6.f43380c
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L_0x0077
                kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
                int r1 = r6.f43379b
                kotlin.text.c r4 = r6.f43383f
                java.lang.CharSequence r4 = r4.f43374a
                int r4 = kotlin.text.s.f0(r4)
                r0.<init>(r1, r4)
                r6.f43381d = r0
                r6.f43380c = r2
                goto L_0x009c
            L_0x0077:
                java.lang.Object r2 = r0.a()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.b()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f43379b
                kotlin.ranges.IntRange r4 = hl.m.r(r4, r2)
                r6.f43381d = r4
                int r2 = r2 + r0
                r6.f43379b = r2
                if (r0 != 0) goto L_0x0099
                r1 = 1
            L_0x0099:
                int r2 = r2 + r1
                r6.f43380c = r2
            L_0x009c:
                r6.f43378a = r3
            L_0x009e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.c.a.b():void");
        }

        @NotNull
        /* renamed from: c */
        public IntRange next() {
            if (this.f43378a == -1) {
                b();
            }
            if (this.f43378a != 0) {
                IntRange intRange = this.f43381d;
                this.f43381d = null;
                this.f43378a = -1;
                return intRange;
            }
            throw new NoSuchElementException();
        }

        public boolean hasNext() {
            if (this.f43378a == -1) {
                b();
            }
            if (this.f43378a == 1) {
                return true;
            }
            return false;
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(@NotNull CharSequence charSequence, int i10, int i11, @NotNull Function2<? super CharSequence, ? super Integer, Pair<Integer, Integer>> function2) {
        this.f43374a = charSequence;
        this.f43375b = i10;
        this.f43376c = i11;
        this.f43377d = function2;
    }

    @NotNull
    public Iterator<IntRange> iterator() {
        return new a(this);
    }
}

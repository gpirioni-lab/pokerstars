package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class CacheControl {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final CacheControl FORCE_CACHE = new Builder().onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();
    @NotNull
    public static final CacheControl FORCE_NETWORK = new Builder().noCache().build();
    private String headerValue;
    private final boolean immutable;
    private final boolean isPrivate;
    private final boolean isPublic;
    private final int maxAgeSeconds;
    private final int maxStaleSeconds;
    private final int minFreshSeconds;
    private final boolean mustRevalidate;
    private final boolean noCache;
    private final boolean noStore;
    private final boolean noTransform;
    private final boolean onlyIfCached;
    private final int sMaxAgeSeconds;

    public static final class Builder {
        private boolean immutable;
        private int maxAgeSeconds = -1;
        private int maxStaleSeconds = -1;
        private int minFreshSeconds = -1;
        private boolean noCache;
        private boolean noStore;
        private boolean noTransform;
        private boolean onlyIfCached;

        private final int clampToInt(long j10) {
            if (j10 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j10;
        }

        @NotNull
        public final CacheControl build() {
            return new CacheControl(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, (String) null, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final Builder immutable() {
            this.immutable = true;
            return this;
        }

        @NotNull
        public final Builder maxAge(int i10, @NotNull TimeUnit timeUnit) {
            boolean z10;
            if (i10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.maxAgeSeconds = clampToInt(timeUnit.toSeconds((long) i10));
                return this;
            }
            throw new IllegalArgumentException(("maxAge < 0: " + i10).toString());
        }

        @NotNull
        public final Builder maxStale(int i10, @NotNull TimeUnit timeUnit) {
            boolean z10;
            if (i10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.maxStaleSeconds = clampToInt(timeUnit.toSeconds((long) i10));
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + i10).toString());
        }

        @NotNull
        public final Builder minFresh(int i10, @NotNull TimeUnit timeUnit) {
            boolean z10;
            if (i10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.minFreshSeconds = clampToInt(timeUnit.toSeconds((long) i10));
                return this;
            }
            throw new IllegalArgumentException(("minFresh < 0: " + i10).toString());
        }

        @NotNull
        public final Builder noCache() {
            this.noCache = true;
            return this;
        }

        @NotNull
        public final Builder noStore() {
            this.noStore = true;
            return this;
        }

        @NotNull
        public final Builder noTransform() {
            this.noTransform = true;
            return this;
        }

        @NotNull
        public final Builder onlyIfCached() {
            this.onlyIfCached = true;
            return this;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int indexOfElement(String str, String str2, int i10) {
            int length = str.length();
            while (i10 < length) {
                if (s.V(str2, str.charAt(i10), false, 2, (Object) null)) {
                    return i10;
                }
                i10++;
            }
            return str.length();
        }

        static /* synthetic */ int indexOfElement$default(Companion companion, String str, String str2, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                i10 = 0;
            }
            return companion.indexOfElement(str, str2, i10);
        }

        /* JADX WARNING: Removed duplicated region for block: B:12:0x0045  */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final okhttp3.CacheControl parse(@org.jetbrains.annotations.NotNull okhttp3.Headers r30) {
            /*
                r29 = this;
                r0 = r29
                r1 = r30
                int r2 = r30.size()
                r6 = 1
                r7 = 0
                r8 = 1
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = -1
                r13 = -1
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = -1
                r18 = -1
                r19 = 0
                r20 = 0
                r21 = 0
            L_0x001e:
                if (r7 >= r2) goto L_0x018b
                java.lang.String r3 = r1.name(r7)
                java.lang.String r5 = r1.value(r7)
                java.lang.String r4 = "Cache-Control"
                boolean r4 = kotlin.text.r.B(r3, r4, r6)
                if (r4 == 0) goto L_0x0035
                if (r9 == 0) goto L_0x0033
                goto L_0x003d
            L_0x0033:
                r9 = r5
                goto L_0x003e
            L_0x0035:
                java.lang.String r4 = "Pragma"
                boolean r3 = kotlin.text.r.B(r3, r4, r6)
                if (r3 == 0) goto L_0x0180
            L_0x003d:
                r8 = 0
            L_0x003e:
                r3 = 0
            L_0x003f:
                int r4 = r5.length()
                if (r3 >= r4) goto L_0x0180
                java.lang.String r4 = "=,;"
                int r4 = r0.indexOfElement(r5, r4, r3)
                java.lang.String r3 = r5.substring(r3, r4)
                java.lang.CharSequence r3 = kotlin.text.s.n1(r3)
                java.lang.String r3 = r3.toString()
                int r6 = r5.length()
                if (r4 == r6) goto L_0x00ae
                char r6 = r5.charAt(r4)
                r1 = 44
                if (r6 == r1) goto L_0x00ae
                char r1 = r5.charAt(r4)
                r6 = 59
                if (r1 != r6) goto L_0x006e
                goto L_0x00ae
            L_0x006e:
                int r4 = r4 + 1
                int r1 = okhttp3.internal.Util.indexOfNonWhitespace(r5, r4)
                int r4 = r5.length()
                if (r1 >= r4) goto L_0x009b
                char r4 = r5.charAt(r1)
                r6 = 34
                if (r4 != r6) goto L_0x009b
                int r1 = r1 + 1
                r24 = 34
                r26 = 0
                r27 = 4
                r28 = 0
                r23 = r5
                r25 = r1
                int r4 = kotlin.text.s.k0(r23, r24, r25, r26, r27, r28)
                java.lang.String r1 = r5.substring(r1, r4)
                r6 = 1
                int r4 = r4 + r6
                goto L_0x00b1
            L_0x009b:
                java.lang.String r4 = ",;"
                int r4 = r0.indexOfElement(r5, r4, r1)
                java.lang.String r1 = r5.substring(r1, r4)
                java.lang.CharSequence r1 = kotlin.text.s.n1(r1)
                java.lang.String r1 = r1.toString()
                goto L_0x00b1
            L_0x00ae:
                int r4 = r4 + 1
                r1 = 0
            L_0x00b1:
                java.lang.String r6 = "no-cache"
                r0 = 1
                boolean r6 = kotlin.text.r.B(r6, r3, r0)
                if (r6 == 0) goto L_0x00c3
                r0 = r29
                r1 = r30
                r3 = r4
                r6 = 1
                r10 = 1
                goto L_0x003f
            L_0x00c3:
                java.lang.String r6 = "no-store"
                boolean r6 = kotlin.text.r.B(r6, r3, r0)
                if (r6 == 0) goto L_0x00d4
                r0 = r29
                r1 = r30
                r3 = r4
                r6 = 1
                r11 = 1
                goto L_0x003f
            L_0x00d4:
                java.lang.String r6 = "max-age"
                boolean r6 = kotlin.text.r.B(r6, r3, r0)
                if (r6 == 0) goto L_0x00e9
                r6 = -1
                int r12 = okhttp3.internal.Util.toNonNegativeInt(r1, r6)
            L_0x00e1:
                r0 = r29
            L_0x00e3:
                r1 = r30
                r3 = r4
                r6 = 1
                goto L_0x003f
            L_0x00e9:
                java.lang.String r6 = "s-maxage"
                boolean r6 = kotlin.text.r.B(r6, r3, r0)
                if (r6 == 0) goto L_0x00f7
                r6 = -1
                int r13 = okhttp3.internal.Util.toNonNegativeInt(r1, r6)
                goto L_0x00e1
            L_0x00f7:
                java.lang.String r6 = "private"
                boolean r6 = kotlin.text.r.B(r6, r3, r0)
                if (r6 == 0) goto L_0x0108
                r0 = r29
                r1 = r30
                r3 = r4
                r6 = 1
                r14 = 1
                goto L_0x003f
            L_0x0108:
                java.lang.String r6 = "public"
                boolean r6 = kotlin.text.r.B(r6, r3, r0)
                if (r6 == 0) goto L_0x0119
                r0 = r29
                r1 = r30
                r3 = r4
                r6 = 1
                r15 = 1
                goto L_0x003f
            L_0x0119:
                java.lang.String r6 = "must-revalidate"
                boolean r6 = kotlin.text.r.B(r6, r3, r0)
                if (r6 == 0) goto L_0x012b
                r0 = r29
                r1 = r30
                r3 = r4
                r6 = 1
                r16 = 1
                goto L_0x003f
            L_0x012b:
                java.lang.String r6 = "max-stale"
                boolean r6 = kotlin.text.r.B(r6, r3, r0)
                if (r6 == 0) goto L_0x013b
                r3 = 2147483647(0x7fffffff, float:NaN)
                int r17 = okhttp3.internal.Util.toNonNegativeInt(r1, r3)
                goto L_0x00e1
            L_0x013b:
                java.lang.String r6 = "min-fresh"
                boolean r6 = kotlin.text.r.B(r6, r3, r0)
                if (r6 == 0) goto L_0x0149
                r6 = -1
                int r18 = okhttp3.internal.Util.toNonNegativeInt(r1, r6)
                goto L_0x00e1
            L_0x0149:
                r6 = -1
                java.lang.String r1 = "only-if-cached"
                boolean r1 = kotlin.text.r.B(r1, r3, r0)
                if (r1 == 0) goto L_0x015c
                r0 = r29
                r1 = r30
                r3 = r4
                r6 = 1
                r19 = 1
                goto L_0x003f
            L_0x015c:
                java.lang.String r1 = "no-transform"
                boolean r1 = kotlin.text.r.B(r1, r3, r0)
                if (r1 == 0) goto L_0x016e
                r0 = r29
                r1 = r30
                r3 = r4
                r6 = 1
                r20 = 1
                goto L_0x003f
            L_0x016e:
                java.lang.String r1 = "immutable"
                boolean r1 = kotlin.text.r.B(r1, r3, r0)
                r0 = r29
                if (r1 == 0) goto L_0x00e3
                r1 = r30
                r3 = r4
                r6 = 1
                r21 = 1
                goto L_0x003f
            L_0x0180:
                r0 = 1
                r6 = -1
                int r7 = r7 + 1
                r0 = r29
                r1 = r30
                r6 = 1
                goto L_0x001e
            L_0x018b:
                if (r8 != 0) goto L_0x0190
                r22 = 0
                goto L_0x0192
            L_0x0190:
                r22 = r9
            L_0x0192:
                okhttp3.CacheControl r0 = new okhttp3.CacheControl
                r23 = 0
                r9 = r0
                r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.CacheControl.Companion.parse(okhttp3.Headers):okhttp3.CacheControl");
        }
    }

    private CacheControl(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str) {
        this.noCache = z10;
        this.noStore = z11;
        this.maxAgeSeconds = i10;
        this.sMaxAgeSeconds = i11;
        this.isPrivate = z12;
        this.isPublic = z13;
        this.mustRevalidate = z14;
        this.maxStaleSeconds = i12;
        this.minFreshSeconds = i13;
        this.onlyIfCached = z15;
        this.noTransform = z16;
        this.immutable = z17;
        this.headerValue = str;
    }

    public /* synthetic */ CacheControl(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, i10, i11, z12, z13, z14, i12, i13, z15, z16, z17, str);
    }

    @NotNull
    public static final CacheControl parse(@NotNull Headers headers) {
        return Companion.parse(headers);
    }

    /* renamed from: -deprecated_immutable  reason: not valid java name */
    public final boolean m93deprecated_immutable() {
        return this.immutable;
    }

    /* renamed from: -deprecated_maxAgeSeconds  reason: not valid java name */
    public final int m94deprecated_maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    /* renamed from: -deprecated_maxStaleSeconds  reason: not valid java name */
    public final int m95deprecated_maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    /* renamed from: -deprecated_minFreshSeconds  reason: not valid java name */
    public final int m96deprecated_minFreshSeconds() {
        return this.minFreshSeconds;
    }

    /* renamed from: -deprecated_mustRevalidate  reason: not valid java name */
    public final boolean m97deprecated_mustRevalidate() {
        return this.mustRevalidate;
    }

    /* renamed from: -deprecated_noCache  reason: not valid java name */
    public final boolean m98deprecated_noCache() {
        return this.noCache;
    }

    /* renamed from: -deprecated_noStore  reason: not valid java name */
    public final boolean m99deprecated_noStore() {
        return this.noStore;
    }

    /* renamed from: -deprecated_noTransform  reason: not valid java name */
    public final boolean m100deprecated_noTransform() {
        return this.noTransform;
    }

    /* renamed from: -deprecated_onlyIfCached  reason: not valid java name */
    public final boolean m101deprecated_onlyIfCached() {
        return this.onlyIfCached;
    }

    /* renamed from: -deprecated_sMaxAgeSeconds  reason: not valid java name */
    public final int m102deprecated_sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    public final boolean immutable() {
        return this.immutable;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public final boolean isPublic() {
        return this.isPublic;
    }

    public final int maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    public final int maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    public final int minFreshSeconds() {
        return this.minFreshSeconds;
    }

    public final boolean mustRevalidate() {
        return this.mustRevalidate;
    }

    public final boolean noCache() {
        return this.noCache;
    }

    public final boolean noStore() {
        return this.noStore;
    }

    public final boolean noTransform() {
        return this.noTransform;
    }

    public final boolean onlyIfCached() {
        return this.onlyIfCached;
    }

    public final int sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    @NotNull
    public String toString() {
        boolean z10;
        String str = this.headerValue;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.noCache) {
            sb2.append("no-cache, ");
        }
        if (this.noStore) {
            sb2.append("no-store, ");
        }
        if (this.maxAgeSeconds != -1) {
            sb2.append("max-age=");
            sb2.append(this.maxAgeSeconds);
            sb2.append(", ");
        }
        if (this.sMaxAgeSeconds != -1) {
            sb2.append("s-maxage=");
            sb2.append(this.sMaxAgeSeconds);
            sb2.append(", ");
        }
        if (this.isPrivate) {
            sb2.append("private, ");
        }
        if (this.isPublic) {
            sb2.append("public, ");
        }
        if (this.mustRevalidate) {
            sb2.append("must-revalidate, ");
        }
        if (this.maxStaleSeconds != -1) {
            sb2.append("max-stale=");
            sb2.append(this.maxStaleSeconds);
            sb2.append(", ");
        }
        if (this.minFreshSeconds != -1) {
            sb2.append("min-fresh=");
            sb2.append(this.minFreshSeconds);
            sb2.append(", ");
        }
        if (this.onlyIfCached) {
            sb2.append("only-if-cached, ");
        }
        if (this.noTransform) {
            sb2.append("no-transform, ");
        }
        if (this.immutable) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String sb3 = sb2.toString();
        this.headerValue = sb3;
        return sb3;
    }
}

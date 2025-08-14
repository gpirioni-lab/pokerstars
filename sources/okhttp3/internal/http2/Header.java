package okhttp3.internal.http2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.h;
import org.jetbrains.annotations.NotNull;

public final class Header {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final h PSEUDO_PREFIX;
    @NotNull
    public static final h RESPONSE_STATUS;
    @NotNull
    public static final String RESPONSE_STATUS_UTF8 = ":status";
    @NotNull
    public static final h TARGET_AUTHORITY;
    @NotNull
    public static final String TARGET_AUTHORITY_UTF8 = ":authority";
    @NotNull
    public static final h TARGET_METHOD;
    @NotNull
    public static final String TARGET_METHOD_UTF8 = ":method";
    @NotNull
    public static final h TARGET_PATH;
    @NotNull
    public static final String TARGET_PATH_UTF8 = ":path";
    @NotNull
    public static final h TARGET_SCHEME;
    @NotNull
    public static final String TARGET_SCHEME_UTF8 = ":scheme";
    public final int hpackSize;
    @NotNull
    public final h name;
    @NotNull
    public final h value;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        h.a aVar = h.f44232d;
        PSEUDO_PREFIX = aVar.d(":");
        RESPONSE_STATUS = aVar.d(RESPONSE_STATUS_UTF8);
        TARGET_METHOD = aVar.d(TARGET_METHOD_UTF8);
        TARGET_PATH = aVar.d(TARGET_PATH_UTF8);
        TARGET_SCHEME = aVar.d(TARGET_SCHEME_UTF8);
        TARGET_AUTHORITY = aVar.d(TARGET_AUTHORITY_UTF8);
    }

    public Header(@NotNull h hVar, @NotNull h hVar2) {
        this.name = hVar;
        this.value = hVar2;
        this.hpackSize = hVar.size() + 32 + hVar2.size();
    }

    public static /* synthetic */ Header copy$default(Header header, h hVar, h hVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hVar = header.name;
        }
        if ((i10 & 2) != 0) {
            hVar2 = header.value;
        }
        return header.copy(hVar, hVar2);
    }

    @NotNull
    public final h component1() {
        return this.name;
    }

    @NotNull
    public final h component2() {
        return this.value;
    }

    @NotNull
    public final Header copy(@NotNull h hVar, @NotNull h hVar2) {
        return new Header(hVar, hVar2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return Intrinsics.a(this.name, header.name) && Intrinsics.a(this.value, header.value);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return this.name.C() + ": " + this.value.C();
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Header(@org.jetbrains.annotations.NotNull java.lang.String r2, @org.jetbrains.annotations.NotNull java.lang.String r3) {
        /*
            r1 = this;
            okio.h$a r0 = okio.h.f44232d
            okio.h r2 = r0.d(r2)
            okio.h r3 = r0.d(r3)
            r1.<init>((okio.h) r2, (okio.h) r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Header.<init>(java.lang.String, java.lang.String):void");
    }

    public Header(@NotNull h hVar, @NotNull String str) {
        this(hVar, h.f44232d.d(str));
    }
}

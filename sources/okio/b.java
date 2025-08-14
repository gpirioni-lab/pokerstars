package okio;

import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import okio.e;
import org.jetbrains.annotations.NotNull;

public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final e.a f44214a = new e.a();

    /* renamed from: b  reason: collision with root package name */
    private static final int f44215b = -1234567890;

    public static final boolean a(@NotNull byte[] bArr, int i10, @NotNull byte[] bArr2, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            if (bArr[i13 + i10] != bArr2[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException("size=" + j10 + " offset=" + j11 + " byteCount=" + j12);
        }
    }

    public static final int c() {
        return f44215b;
    }

    @NotNull
    public static final e.a d() {
        return f44214a;
    }

    public static final int e(@NotNull h hVar, int i10) {
        return i10 == f44215b ? hVar.size() : i10;
    }

    public static final int f(@NotNull byte[] bArr, int i10) {
        return i10 == f44215b ? bArr.length : i10;
    }

    @NotNull
    public static final e.a g(@NotNull e.a aVar) {
        return aVar == f44214a ? new e.a() : aVar;
    }

    public static final int h(int i10) {
        return ((i10 & 255) << 24) | ((-16777216 & i10) >>> 24) | ((16711680 & i10) >>> 8) | ((65280 & i10) << 8);
    }

    public static final short i(short s10) {
        short s11 = s10 & BaseWebViewContainer.GENERAL_ERROR_CODE;
        return (short) (((s11 & 255) << 8) | ((65280 & s11) >>> 8));
    }

    @NotNull
    public static final String j(byte b10) {
        return r.u(new char[]{p003do.b.f()[(b10 >> 4) & 15], p003do.b.f()[b10 & 15]});
    }

    @NotNull
    public static final String k(int i10) {
        if (i10 == 0) {
            return SessionDescription.SUPPORTED_SDP_VERSION;
        }
        int i11 = 0;
        char[] cArr = {p003do.b.f()[(i10 >> 28) & 15], p003do.b.f()[(i10 >> 24) & 15], p003do.b.f()[(i10 >> 20) & 15], p003do.b.f()[(i10 >> 16) & 15], p003do.b.f()[(i10 >> 12) & 15], p003do.b.f()[(i10 >> 8) & 15], p003do.b.f()[(i10 >> 4) & 15], p003do.b.f()[i10 & 15]};
        while (i11 < 8 && cArr[i11] == '0') {
            i11++;
        }
        return r.v(cArr, i11, 8);
    }
}

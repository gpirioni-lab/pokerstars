package p003do;

import com.google.common.primitives.UnsignedBytes;
import okio.b;
import okio.e;
import okio.f0;
import okio.s;
import okio.x;
import org.jetbrains.annotations.NotNull;

/* renamed from: do.a  reason: invalid package */
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final byte[] f41500a = f0.a("0123456789abcdef");

    @NotNull
    public static final e.a a(@NotNull e eVar, @NotNull e.a aVar) {
        boolean z10;
        e.a g10 = b.g(aVar);
        if (g10.f44223a == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            g10.f44223a = eVar;
            g10.f44224b = true;
            return g10;
        }
        throw new IllegalStateException("already attached to a buffer".toString());
    }

    @NotNull
    public static final byte[] b() {
        return f41500a;
    }

    public static final boolean c(@NotNull x xVar, int i10, @NotNull byte[] bArr, int i11, int i12) {
        int i13 = xVar.f44274c;
        byte[] bArr2 = xVar.f44272a;
        while (i11 < i12) {
            if (i10 == i13) {
                xVar = xVar.f44277f;
                byte[] bArr3 = xVar.f44272a;
                int i14 = xVar.f44273b;
                bArr2 = bArr3;
                i10 = i14;
                i13 = xVar.f44274c;
            }
            if (bArr2[i10] != bArr[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    @NotNull
    public static final String d(@NotNull e eVar, long j10) {
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (eVar.E(j11) == 13) {
                String q02 = eVar.q0(j11);
                eVar.skip(2);
                return q02;
            }
        }
        String q03 = eVar.q0(j10);
        eVar.skip(1);
        return q03;
    }

    public static final int e(@NotNull e eVar, @NotNull s sVar, boolean z10) {
        int i10;
        int i11;
        boolean z11;
        int i12;
        x xVar;
        int i13;
        x xVar2 = eVar.f44221a;
        if (xVar2 != null) {
            byte[] bArr = xVar2.f44272a;
            int i14 = xVar2.f44273b;
            int i15 = xVar2.f44274c;
            int[] f10 = sVar.f();
            x xVar3 = xVar2;
            int i16 = 0;
            int i17 = -1;
            loop0:
            while (true) {
                int i18 = i16 + 1;
                int i19 = f10[i16];
                int i20 = i18 + 1;
                int i21 = f10[i18];
                if (i21 != -1) {
                    i17 = i21;
                }
                if (xVar3 == null) {
                    break;
                }
                if (i19 < 0) {
                    int i22 = i20 + (i19 * -1);
                    while (true) {
                        int i23 = i14 + 1;
                        int i24 = i20 + 1;
                        if ((bArr[i14] & UnsignedBytes.MAX_VALUE) != f10[i20]) {
                            return i17;
                        }
                        if (i24 == i22) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (i23 == i15) {
                            x xVar4 = xVar3.f44277f;
                            i13 = xVar4.f44273b;
                            byte[] bArr2 = xVar4.f44272a;
                            i12 = xVar4.f44274c;
                            if (xVar4 == xVar2) {
                                if (!z11) {
                                    break loop0;
                                }
                                bArr = bArr2;
                                xVar = null;
                            } else {
                                byte[] bArr3 = bArr2;
                                xVar = xVar4;
                                bArr = bArr3;
                            }
                        } else {
                            x xVar5 = xVar3;
                            i12 = i15;
                            i13 = i23;
                            xVar = xVar5;
                        }
                        if (z11) {
                            i11 = f10[i24];
                            i10 = i13;
                            i15 = i12;
                            xVar3 = xVar;
                            break;
                        }
                        i14 = i13;
                        i15 = i12;
                        i20 = i24;
                        xVar3 = xVar;
                    }
                } else {
                    i10 = i14 + 1;
                    byte b10 = bArr[i14] & UnsignedBytes.MAX_VALUE;
                    int i25 = i20 + i19;
                    while (i20 != i25) {
                        if (b10 == f10[i20]) {
                            i11 = f10[i20 + i19];
                            if (i10 == i15) {
                                xVar3 = xVar3.f44277f;
                                i10 = xVar3.f44273b;
                                bArr = xVar3.f44272a;
                                i15 = xVar3.f44274c;
                                if (xVar3 == xVar2) {
                                    xVar3 = null;
                                }
                            }
                        } else {
                            i20++;
                        }
                    }
                    return i17;
                }
                if (i11 >= 0) {
                    return i11;
                }
                i16 = -i11;
                i14 = i10;
            }
            if (z10) {
                return -2;
            }
            return i17;
        } else if (z10) {
            return -2;
        } else {
            return -1;
        }
    }

    public static /* synthetic */ int f(e eVar, s sVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return e(eVar, sVar, z10);
    }
}

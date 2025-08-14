package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class zzuq extends zztt {
    private static final Logger zza = Logger.getLogger(zzuq.class.getName());
    /* access modifiers changed from: private */
    public static final boolean zzb = zzaai.zzx();
    public static final /* synthetic */ int zzf = 0;
    zzur zze;

    private zzuq() {
    }

    /* synthetic */ zzuq(zzup zzup) {
    }

    public static int zzA(zzyu zzyu) {
        int zzX = zzyu.zzX();
        return zzD(zzX) + zzX;
    }

    static int zzB(zzyu zzyu, zzzh zzzh) {
        int zzQ = ((zztl) zzyu).zzQ(zzzh);
        return zzD(zzQ) + zzQ;
    }

    public static int zzC(String str) {
        int i10;
        try {
            i10 = zzaan.zzc(str);
        } catch (zzaam unused) {
            i10 = str.getBytes(zzxs.zzb).length;
        }
        return zzD(i10) + i10;
    }

    public static int zzD(int i10) {
        if ((i10 & -128) == 0) {
            return 1;
        }
        if ((i10 & -16384) == 0) {
            return 2;
        }
        if ((-2097152 & i10) == 0) {
            return 3;
        }
        return (i10 & -268435456) == 0 ? 4 : 5;
    }

    public static int zzE(long j10) {
        int i10;
        if ((-128 & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if ((-34359738368L & j10) != 0) {
            i10 = 6;
            j10 >>>= 28;
        } else {
            i10 = 2;
        }
        if ((-2097152 & j10) != 0) {
            j10 >>>= 14;
            i10 += 2;
        }
        return (j10 & -16384) != 0 ? i10 + 1 : i10;
    }

    @Deprecated
    static int zzy(int i10, zzyu zzyu, zzzh zzzh) {
        int zzQ = ((zztl) zzyu).zzQ(zzzh);
        int zzD = zzD(i10 << 3);
        return zzD + zzD + zzQ;
    }

    public static int zzz(int i10) {
        if (i10 >= 0) {
            return zzD(i10);
        }
        return 10;
    }

    /* access modifiers changed from: package-private */
    public final void zzF(String str, zzaam zzaam) throws IOException {
        zza.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", zzaam);
        byte[] bytes = str.getBytes(zzxs.zzb);
        try {
            int length = bytes.length;
            zzu(length);
            zza(bytes, 0, length);
        } catch (IndexOutOfBoundsException e10) {
            throw new zzun(e10);
        }
    }

    public abstract void zzJ() throws IOException;

    public abstract void zzK(byte b10) throws IOException;

    public abstract void zzL(int i10, boolean z10) throws IOException;

    public abstract void zzM(int i10, zzud zzud) throws IOException;

    public abstract void zza(byte[] bArr, int i10, int i11) throws IOException;

    public abstract int zzb();

    public abstract void zzh(int i10, int i11) throws IOException;

    public abstract void zzi(int i10) throws IOException;

    public abstract void zzj(int i10, long j10) throws IOException;

    public abstract void zzk(long j10) throws IOException;

    public abstract void zzl(int i10, int i11) throws IOException;

    public abstract void zzm(int i10) throws IOException;

    /* access modifiers changed from: package-private */
    public abstract void zzn(int i10, zzyu zzyu, zzzh zzzh) throws IOException;

    public abstract void zzo(int i10, zzyu zzyu) throws IOException;

    public abstract void zzp(int i10, zzud zzud) throws IOException;

    public abstract void zzq(int i10, String str) throws IOException;

    public abstract void zzs(int i10, int i11) throws IOException;

    public abstract void zzt(int i10, int i11) throws IOException;

    public abstract void zzu(int i10) throws IOException;

    public abstract void zzv(int i10, long j10) throws IOException;

    public abstract void zzw(long j10) throws IOException;
}

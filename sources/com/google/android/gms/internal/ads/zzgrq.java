package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgrm;
import com.google.android.gms.internal.ads.zzgrq;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class zzgrq<MessageType extends zzgrq<MessageType, BuilderType>, BuilderType extends zzgrm<MessageType, BuilderType>> extends zzgpr<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    protected zzgul zzc = zzgul.zzc();
    private int zzd = -1;

    private final int zza(zzgtt zzgtt) {
        return zzgti.zza().zzb(getClass()).zza(this);
    }

    static zzgrq zzaC(Class cls) {
        Map map = zzb;
        zzgrq zzgrq = (zzgrq) map.get(cls);
        if (zzgrq == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzgrq = (zzgrq) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (zzgrq == null) {
            zzgrq = (zzgrq) ((zzgrq) zzguu.zzg(cls)).zzb(6, (Object) null, (Object) null);
            if (zzgrq != null) {
                map.put(cls, zzgrq);
            } else {
                throw new IllegalStateException();
            }
        }
        return zzgrq;
    }

    protected static zzgrq zzaE(zzgrq zzgrq, zzgqi zzgqi) throws zzgsc {
        zzgrc zzgrc = zzgrc.zza;
        zzgqq zzl = zzgqi.zzl();
        zzgrq zzaD = zzgrq.zzaD();
        try {
            zzgtt zzb2 = zzgti.zza().zzb(zzaD.getClass());
            zzb2.zzh(zzaD, zzgqr.zzq(zzl), zzgrc);
            zzb2.zzf(zzaD);
            try {
                zzl.zzz(0);
                zzc(zzaD);
                zzc(zzaD);
                return zzaD;
            } catch (zzgsc e10) {
                e10.zzh(zzaD);
                throw e10;
            }
        } catch (zzgsc e11) {
            e = e11;
            if (e.zzl()) {
                e = new zzgsc((IOException) e);
            }
            e.zzh(zzaD);
            throw e;
        } catch (zzguj e12) {
            zzgsc zza = e12.zza();
            zza.zzh(zzaD);
            throw zza;
        } catch (IOException e13) {
            if (e13.getCause() instanceof zzgsc) {
                throw ((zzgsc) e13.getCause());
            }
            zzgsc zzgsc = new zzgsc(e13);
            zzgsc.zzh(zzaD);
            throw zzgsc;
        } catch (RuntimeException e14) {
            if (e14.getCause() instanceof zzgsc) {
                throw ((zzgsc) e14.getCause());
            }
            throw e14;
        }
    }

    protected static zzgrq zzaF(zzgrq zzgrq, byte[] bArr) throws zzgsc {
        zzgrq zzd2 = zzd(zzgrq, bArr, 0, bArr.length, zzgrc.zza);
        zzc(zzd2);
        return zzd2;
    }

    protected static zzgrq zzaG(zzgrq zzgrq, zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        zzgqq zzl = zzgqi.zzl();
        zzgrq zzaD = zzgrq.zzaD();
        try {
            zzgtt zzb2 = zzgti.zza().zzb(zzaD.getClass());
            zzb2.zzh(zzaD, zzgqr.zzq(zzl), zzgrc);
            zzb2.zzf(zzaD);
            try {
                zzl.zzz(0);
                zzc(zzaD);
                return zzaD;
            } catch (zzgsc e10) {
                e10.zzh(zzaD);
                throw e10;
            }
        } catch (zzgsc e11) {
            e = e11;
            if (e.zzl()) {
                e = new zzgsc((IOException) e);
            }
            e.zzh(zzaD);
            throw e;
        } catch (zzguj e12) {
            zzgsc zza = e12.zza();
            zza.zzh(zzaD);
            throw zza;
        } catch (IOException e13) {
            if (e13.getCause() instanceof zzgsc) {
                throw ((zzgsc) e13.getCause());
            }
            zzgsc zzgsc = new zzgsc(e13);
            zzgsc.zzh(zzaD);
            throw zzgsc;
        } catch (RuntimeException e14) {
            if (e14.getCause() instanceof zzgsc) {
                throw ((zzgsc) e14.getCause());
            }
            throw e14;
        }
    }

    protected static zzgrq zzaH(zzgrq zzgrq, InputStream inputStream, zzgrc zzgrc) throws zzgsc {
        zzgqq zzH = zzgqq.zzH(inputStream, 4096);
        zzgrq zzaD = zzgrq.zzaD();
        try {
            zzgtt zzb2 = zzgti.zza().zzb(zzaD.getClass());
            zzb2.zzh(zzaD, zzgqr.zzq(zzH), zzgrc);
            zzb2.zzf(zzaD);
            zzc(zzaD);
            return zzaD;
        } catch (zzgsc e10) {
            e = e10;
            if (e.zzl()) {
                e = new zzgsc((IOException) e);
            }
            e.zzh(zzaD);
            throw e;
        } catch (zzguj e11) {
            zzgsc zza = e11.zza();
            zza.zzh(zzaD);
            throw zza;
        } catch (IOException e12) {
            if (e12.getCause() instanceof zzgsc) {
                throw ((zzgsc) e12.getCause());
            }
            zzgsc zzgsc = new zzgsc(e12);
            zzgsc.zzh(zzaD);
            throw zzgsc;
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof zzgsc) {
                throw ((zzgsc) e13.getCause());
            }
            throw e13;
        }
    }

    protected static zzgrq zzaI(zzgrq zzgrq, byte[] bArr, zzgrc zzgrc) throws zzgsc {
        zzgrq zzd2 = zzd(zzgrq, bArr, 0, bArr.length, zzgrc);
        zzc(zzd2);
        return zzd2;
    }

    protected static zzgrv zzaJ() {
        return zzgrr.zzf();
    }

    protected static zzgrv zzaK(zzgrv zzgrv) {
        int i10;
        int size = zzgrv.size();
        if (size == 0) {
            i10 = 10;
        } else {
            i10 = size + size;
        }
        return zzgrv.zzg(i10);
    }

    protected static zzgry zzaL() {
        return zzgsp.zzf();
    }

    protected static zzgry zzaM(zzgry zzgry) {
        int i10;
        int size = zzgry.size();
        if (size == 0) {
            i10 = 10;
        } else {
            i10 = size + size;
        }
        return zzgry.zza(i10);
    }

    protected static zzgrz zzaN() {
        return zzgtj.zze();
    }

    protected static zzgrz zzaO(zzgrz zzgrz) {
        int i10;
        int size = zzgrz.size();
        if (size == 0) {
            i10 = 10;
        } else {
            i10 = size + size;
        }
        return zzgrz.zzd(i10);
    }

    static Object zzaQ(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }
    }

    protected static Object zzaR(zzgta zzgta, String str, Object[] objArr) {
        return new zzgtk(zzgta, str, objArr);
    }

    protected static void zzaU(Class cls, zzgrq zzgrq) {
        zzgrq.zzaT();
        zzb.put(cls, zzgrq);
    }

    private static zzgrq zzc(zzgrq zzgrq) throws zzgsc {
        if (zzgrq == null || zzgrq.zzaX()) {
            return zzgrq;
        }
        zzgsc zza = new zzguj(zzgrq).zza();
        zza.zzh(zzgrq);
        throw zza;
    }

    private static zzgrq zzd(zzgrq zzgrq, byte[] bArr, int i10, int i11, zzgrc zzgrc) throws zzgsc {
        zzgrq zzaD = zzgrq.zzaD();
        try {
            zzgtt zzb2 = zzgti.zza().zzb(zzaD.getClass());
            zzb2.zzi(zzaD, bArr, 0, i11, new zzgpu(zzgrc));
            zzb2.zzf(zzaD);
            return zzaD;
        } catch (zzgsc e10) {
            e = e10;
            if (e.zzl()) {
                e = new zzgsc((IOException) e);
            }
            e.zzh(zzaD);
            throw e;
        } catch (zzguj e11) {
            zzgsc zza = e11.zza();
            zza.zzh(zzaD);
            throw zza;
        } catch (IOException e12) {
            if (e12.getCause() instanceof zzgsc) {
                throw ((zzgsc) e12.getCause());
            }
            zzgsc zzgsc = new zzgsc(e12);
            zzgsc.zzh(zzaD);
            throw zzgsc;
        } catch (IndexOutOfBoundsException unused) {
            zzgsc zzj = zzgsc.zzj();
            zzj.zzh(zzaD);
            throw zzj;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzgti.zza().zzb(getClass()).zzj(this, (zzgrq) obj);
    }

    public final int hashCode() {
        if (zzaY()) {
            return zzay();
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int zzay = zzay();
        this.zza = zzay;
        return zzay;
    }

    public final String toString() {
        return zzgtc.zza(this, super.toString());
    }

    /* access modifiers changed from: protected */
    public final zzgrm zzaA() {
        return (zzgrm) zzb(5, (Object) null, (Object) null);
    }

    public final zzgrm zzaB() {
        zzgrm zzgrm = (zzgrm) zzb(5, (Object) null, (Object) null);
        zzgrm.zzaj(this);
        return zzgrm;
    }

    /* access modifiers changed from: package-private */
    public final zzgrq zzaD() {
        return (zzgrq) zzb(4, (Object) null, (Object) null);
    }

    public final /* synthetic */ zzgsz zzaP() {
        return (zzgrm) zzb(5, (Object) null, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final void zzaS() {
        zzgti.zza().zzb(getClass()).zzf(this);
        zzaT();
    }

    /* access modifiers changed from: package-private */
    public final void zzaT() {
        this.zzd &= Integer.MAX_VALUE;
    }

    /* access modifiers changed from: package-private */
    public final void zzaV(int i10) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final void zzaW(zzgqx zzgqx) throws IOException {
        zzgti.zza().zzb(getClass()).zzm(this, zzgqy.zza(zzgqx));
    }

    public final boolean zzaX() {
        zzgrq zzgrq;
        byte byteValue = ((Byte) zzb(1, (Object) null, (Object) null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean zzk = zzgti.zza().zzb(getClass()).zzk(this);
        if (true != zzk) {
            zzgrq = null;
        } else {
            zzgrq = this;
        }
        zzb(2, zzgrq, (Object) null);
        return zzk;
    }

    /* access modifiers changed from: package-private */
    public final boolean zzaY() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    /* access modifiers changed from: package-private */
    public final int zzat(zzgtt zzgtt) {
        if (zzaY()) {
            int zza = zzgtt.zza(this);
            if (zza >= 0) {
                return zza;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + zza);
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int zza2 = zzgtt.zza(this);
        if (zza2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | zza2;
            return zza2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + zza2);
    }

    /* access modifiers changed from: package-private */
    public final int zzay() {
        return zzgti.zza().zzb(getClass()).zzb(this);
    }

    public final int zzaz() {
        int i10;
        if (zzaY()) {
            i10 = zza((zzgtt) null);
            if (i10 < 0) {
                throw new IllegalStateException("serialized size must be non-negative, was " + i10);
            }
        } else {
            i10 = this.zzd & Integer.MAX_VALUE;
            if (i10 == Integer.MAX_VALUE) {
                i10 = zza((zzgtt) null);
                if (i10 >= 0) {
                    this.zzd = (this.zzd & Integer.MIN_VALUE) | i10;
                } else {
                    throw new IllegalStateException("serialized size must be non-negative, was " + i10);
                }
            }
        }
        return i10;
    }

    /* access modifiers changed from: protected */
    public abstract Object zzb(int i10, Object obj, Object obj2);

    public final /* synthetic */ zzgta zzbf() {
        return (zzgrq) zzb(6, (Object) null, (Object) null);
    }
}

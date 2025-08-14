package com.google.android.gms.internal.gtm;

import com.google.android.gms.internal.gtm.zzxd;
import com.google.android.gms.internal.gtm.zzxj;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class zzxj<MessageType extends zzxj<MessageType, BuilderType>, BuilderType extends zzxd<MessageType, BuilderType>> extends zztl<MessageType, BuilderType> {
    private static final Map zza = new ConcurrentHashMap();
    protected zzzz zzc = zzzz.zzc();
    private int zzd = -1;

    public static zzxh zzaa(zzyu zzyu, zzyu zzyu2, zzxm zzxm, int i10, zzaao zzaao, boolean z10, Class cls) {
        return new zzxh(zzyu, Collections.emptyList(), zzyu2, new zzxg((zzxm) null, i10, zzaao, true, false), cls);
    }

    public static zzxh zzab(zzyu zzyu, Object obj, zzyu zzyu2, zzxm zzxm, int i10, zzaao zzaao, Class cls) {
        return new zzxh(zzyu, obj, zzyu2, new zzxg(zzxm, i10, zzaao, false, false), cls);
    }

    static zzxj zzac(Class cls) {
        Map map = zza;
        zzxj zzxj = (zzxj) map.get(cls);
        if (zzxj == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzxj = (zzxj) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (zzxj == null) {
            zzxj = (zzxj) ((zzxj) zzaai.zze(cls)).zzb(6, (Object) null, (Object) null);
            if (zzxj != null) {
                map.put(cls, zzxj);
            } else {
                throw new IllegalStateException();
            }
        }
        return zzxj;
    }

    protected static zzxj zzae(zzxj zzxj, InputStream inputStream, zzwt zzwt) throws zzxu {
        zzuh zzuh = new zzuh(inputStream, 4096, (zzug) null);
        zzxj zzad = zzxj.zzad();
        try {
            zzzh zzb = zzzd.zza().zzb(zzad.getClass());
            zzb.zzh(zzad, zzuk.zzq(zzuh), zzwt);
            zzb.zzf(zzad);
            zze(zzad);
            return zzad;
        } catch (zzxu e10) {
            e = e10;
            if (e.zzl()) {
                e = new zzxu((IOException) e);
            }
            e.zzh(zzad);
            throw e;
        } catch (zzzx e11) {
            zzxu zza2 = e11.zza();
            zza2.zzh(zzad);
            throw zza2;
        } catch (IOException e12) {
            if (e12.getCause() instanceof zzxu) {
                throw ((zzxu) e12.getCause());
            }
            zzxu zzxu = new zzxu(e12);
            zzxu.zzh(zzad);
            throw zzxu;
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof zzxu) {
                throw ((zzxu) e13.getCause());
            }
            throw e13;
        }
    }

    protected static zzxj zzaf(zzxj zzxj, byte[] bArr, zzwt zzwt) throws zzxu {
        zzxj zzf = zzf(zzxj, bArr, 0, bArr.length, zzwt);
        zze(zzf);
        return zzf;
    }

    protected static zzxo zzag() {
        return zzxk.zzf();
    }

    protected static zzxr zzah() {
        return zzze.zze();
    }

    protected static zzxr zzai(zzxr zzxr) {
        int i10;
        int size = zzxr.size();
        if (size == 0) {
            i10 = 10;
        } else {
            i10 = size + size;
        }
        return zzxr.zzd(i10);
    }

    static Object zzaj(Method method, Object obj, Object... objArr) {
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

    protected static Object zzak(zzyu zzyu, String str, Object[] objArr) {
        return new zzzf(zzyu, str, objArr);
    }

    protected static void zzan(Class cls, zzxj zzxj) {
        zzxj.zzam();
        zza.put(cls, zzxj);
    }

    protected static final boolean zzap(zzxj zzxj, boolean z10) {
        zzxj zzxj2;
        byte byteValue = ((Byte) zzxj.zzb(1, (Object) null, (Object) null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean zzk = zzzd.zza().zzb(zzxj.getClass()).zzk(zzxj);
        if (z10) {
            if (true != zzk) {
                zzxj2 = null;
            } else {
                zzxj2 = zzxj;
            }
            zzxj.zzb(2, zzxj2, (Object) null);
        }
        return zzk;
    }

    private final int zzc(zzzh zzzh) {
        return zzzd.zza().zzb(getClass()).zza(this);
    }

    private static zzxj zze(zzxj zzxj) throws zzxu {
        if (zzxj == null || zzxj.zzay()) {
            return zzxj;
        }
        zzxu zza2 = new zzzx(zzxj).zza();
        zza2.zzh(zzxj);
        throw zza2;
    }

    private static zzxj zzf(zzxj zzxj, byte[] bArr, int i10, int i11, zzwt zzwt) throws zzxu {
        zzxj zzad = zzxj.zzad();
        try {
            zzzh zzb = zzzd.zza().zzb(zzad.getClass());
            zzb.zzi(zzad, bArr, 0, i11, new zztp(zzwt));
            zzb.zzf(zzad);
            return zzad;
        } catch (zzxu e10) {
            e = e10;
            if (e.zzl()) {
                e = new zzxu((IOException) e);
            }
            e.zzh(zzad);
            throw e;
        } catch (zzzx e11) {
            zzxu zza2 = e11.zza();
            zza2.zzh(zzad);
            throw zza2;
        } catch (IOException e12) {
            if (e12.getCause() instanceof zzxu) {
                throw ((zzxu) e12.getCause());
            }
            zzxu zzxu = new zzxu(e12);
            zzxu.zzh(zzad);
            throw zzxu;
        } catch (IndexOutOfBoundsException unused) {
            zzxu zzj = zzxu.zzj();
            zzj.zzh(zzad);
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
        return zzzd.zza().zzb(getClass()).zzj(this, (zzxj) obj);
    }

    public final int hashCode() {
        if (zzaq()) {
            return zzW();
        }
        int i10 = this.zzb;
        if (i10 != 0) {
            return i10;
        }
        int zzW = zzW();
        this.zzb = zzW;
        return zzW;
    }

    public final String toString() {
        return zzyw.zza(this, super.toString());
    }

    /* access modifiers changed from: package-private */
    public final int zzQ(zzzh zzzh) {
        if (zzaq()) {
            int zza2 = zzzh.zza(this);
            if (zza2 >= 0) {
                return zza2;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + zza2);
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int zza3 = zzzh.zza(this);
        if (zza3 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | zza3;
            return zza3;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + zza3);
    }

    /* access modifiers changed from: package-private */
    public final int zzW() {
        return zzzd.zza().zzb(getClass()).zzb(this);
    }

    public final int zzX() {
        int i10;
        if (zzaq()) {
            i10 = zzc((zzzh) null);
            if (i10 < 0) {
                throw new IllegalStateException("serialized size must be non-negative, was " + i10);
            }
        } else {
            i10 = this.zzd & Integer.MAX_VALUE;
            if (i10 == Integer.MAX_VALUE) {
                i10 = zzc((zzzh) null);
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
    public final zzxd zzY() {
        return (zzxd) zzb(5, (Object) null, (Object) null);
    }

    public final zzxd zzZ() {
        zzxd zzxd = (zzxd) zzb(5, (Object) null, (Object) null);
        zzxd.zzA(this);
        return zzxd;
    }

    /* access modifiers changed from: package-private */
    public final zzxj zzad() {
        return (zzxj) zzb(4, (Object) null, (Object) null);
    }

    /* access modifiers changed from: protected */
    public final void zzal() {
        zzzd.zza().zzb(getClass()).zzf(this);
        zzam();
    }

    /* access modifiers changed from: package-private */
    public final void zzam() {
        this.zzd &= Integer.MAX_VALUE;
    }

    /* access modifiers changed from: package-private */
    public final void zzao(int i10) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    /* access modifiers changed from: package-private */
    public final boolean zzaq() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final /* synthetic */ zzyt zzau() {
        return (zzxd) zzb(5, (Object) null, (Object) null);
    }

    public final /* synthetic */ zzyt zzav() {
        zzxd zzxd = (zzxd) zzb(5, (Object) null, (Object) null);
        zzxd.zzA(this);
        return zzxd;
    }

    public final void zzaw(zzuq zzuq) throws IOException {
        zzzd.zza().zzb(getClass()).zzm(this, zzur.zza(zzuq));
    }

    public final /* synthetic */ zzyu zzax() {
        return (zzxj) zzb(6, (Object) null, (Object) null);
    }

    public final boolean zzay() {
        return zzap(this, true);
    }

    /* access modifiers changed from: protected */
    public abstract Object zzb(int i10, Object obj, Object obj2);
}

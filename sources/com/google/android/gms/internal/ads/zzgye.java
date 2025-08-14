package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class zzgye implements Iterator, Closeable, zzanc {
    private static final zzanb zza = new zzgyd("eof ");
    private static final zzgyl zzb = zzgyl.zzb(zzgye.class);
    protected zzamy zzc;
    protected zzgyf zzd;
    zzanb zze = null;
    long zzf = 0;
    long zzg = 0;
    private final List zzh = new ArrayList();

    public void close() throws IOException {
    }

    public final boolean hasNext() {
        zzanb zzanb = this.zze;
        if (zzanb == zza) {
            return false;
        }
        if (zzanb != null) {
            return true;
        }
        try {
            this.zze = next();
            return true;
        } catch (NoSuchElementException unused) {
            this.zze = zza;
            return false;
        }
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("[");
        for (int i10 = 0; i10 < this.zzh.size(); i10++) {
            if (i10 > 0) {
                sb2.append(";");
            }
            sb2.append(((zzanb) this.zzh.get(i10)).toString());
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* renamed from: zzd */
    public final zzanb next() {
        zzanb zzb2;
        zzanb zzanb = this.zze;
        if (zzanb == null || zzanb == zza) {
            zzgyf zzgyf = this.zzd;
            if (zzgyf == null || this.zzf >= this.zzg) {
                this.zze = zza;
                throw new NoSuchElementException();
            }
            try {
                synchronized (zzgyf) {
                    this.zzd.zze(this.zzf);
                    zzb2 = this.zzc.zzb(this.zzd, this);
                    this.zzf = this.zzd.zzb();
                }
                return zzb2;
            } catch (EOFException unused) {
                throw new NoSuchElementException();
            } catch (IOException unused2) {
                throw new NoSuchElementException();
            }
        } else {
            this.zze = null;
            return zzanb;
        }
    }

    public final List zze() {
        return (this.zzd == null || this.zze == zza) ? this.zzh : new zzgyk(this.zzh, this);
    }

    public final void zzf(zzgyf zzgyf, long j10, zzamy zzamy) throws IOException {
        this.zzd = zzgyf;
        this.zzf = zzgyf.zzb();
        zzgyf.zze(zzgyf.zzb() + j10);
        this.zzg = zzgyf.zzb();
        this.zzc = zzamy;
    }
}

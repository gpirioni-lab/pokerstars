package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.gms.ads.internal.client.zzba;
import java.io.ByteArrayInputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;

public final class zzasm extends zzatm {
    private static final zzatn zzi = new zzatn();
    private final Context zzj;

    public zzasm(zzary zzary, String str, String str2, zzanv zzanv, int i10, int i11, Context context, zzano zzano) {
        super(zzary, "p0JEft1H0Ux+/zQoofBGK8/hHhAdN3veKIjNmetX6I2+7J67s0tf2NBKaWy11XvI", "yaxGJhC1WxugM+8EfEc/xAIuDWtPkz77G//hU7f/vWw=", zzanv, i10, 27);
        this.zzj = context;
    }

    private final String zzc() {
        try {
            if (this.zzb.zzl() != null) {
                this.zzb.zzl().get();
            }
            zzaos zzc = this.zzb.zzc();
            if (zzc == null || !zzc.zzaj()) {
                return null;
            }
            return zzc.zzh();
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        zzapj zzapj;
        int i10;
        boolean z10;
        String str;
        Boolean bool;
        AtomicReference zza = zzi.zza(this.zzj.getPackageName());
        synchronized (zza) {
            zzapj zzapj2 = (zzapj) zza.get();
            if (zzapj2 == null || zzasb.zzd(zzapj2.zza) || zzapj2.zza.equals("E") || zzapj2.zza.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
                if (!zzasb.zzd((String) null)) {
                    i10 = 5;
                } else {
                    if (!zzasb.zzd((String) null)) {
                        bool = Boolean.FALSE;
                    } else {
                        bool = Boolean.FALSE;
                    }
                    bool.booleanValue();
                    i10 = 3;
                }
                if (i10 == 3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                Boolean valueOf = Boolean.valueOf(z10);
                Boolean bool2 = (Boolean) zzba.zzc().zzb(zzbbr.zzci);
                if (((Boolean) zzba.zzc().zzb(zzbbr.zzch)).booleanValue()) {
                    str = zzb();
                } else {
                    str = null;
                }
                if (bool2.booleanValue() && this.zzb.zzp() && zzasb.zzd(str)) {
                    str = zzc();
                }
                zzapj zzapj3 = new zzapj((String) this.zzf.invoke((Object) null, new Object[]{this.zzj, valueOf, str}));
                if (zzasb.zzd(zzapj3.zza) || zzapj3.zza.equals("E")) {
                    int i11 = i10 - 1;
                    if (i11 == 3) {
                        String zzc = zzc();
                        if (!zzasb.zzd(zzc)) {
                            zzapj3.zza = zzc;
                        }
                    } else if (i11 == 4) {
                        throw null;
                    }
                }
                zza.set(zzapj3);
            }
            zzapj = (zzapj) zza.get();
        }
        synchronized (this.zze) {
            if (zzapj != null) {
                this.zze.zzx(zzapj.zza);
                this.zze.zzX(zzapj.zzb);
                this.zze.zzZ(zzapj.zzc);
                this.zze.zzi(zzapj.zzd);
                this.zze.zzw(zzapj.zze);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final String zzb() {
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            byte[] zzf = zzasb.zzf((String) zzba.zzc().zzb(zzbbr.zzcj));
            ArrayList arrayList = new ArrayList();
            arrayList.add(instance.generateCertificate(new ByteArrayInputStream(zzf)));
            if (!Build.TYPE.equals("user")) {
                arrayList.add(instance.generateCertificate(new ByteArrayInputStream(zzasb.zzf((String) zzba.zzc().zzb(zzbbr.zzck)))));
            }
            Context context = this.zzj;
            String packageName = context.getPackageName();
            this.zzb.zzk();
            if (Build.VERSION.SDK_INT <= 30 && !Build.VERSION.CODENAME.equals("S")) {
                return null;
            }
            zzfyw zze = zzfyw.zze();
            context.getPackageManager().requestChecksums(packageName, false, 8, arrayList, new zzato(zze));
            return (String) zze.get();
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
            return null;
        }
    }
}

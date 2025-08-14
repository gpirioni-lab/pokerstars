package com.google.android.gms.internal.ads;

import android.os.Environment;
import android.util.Base64;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public final class zzaxe {
    private final zzaxk zza;
    private final zzayt zzb;
    private final boolean zzc;

    private zzaxe() {
        this.zzb = zzayu.zzd();
        this.zzc = false;
        this.zza = new zzaxk();
    }

    public static zzaxe zza() {
        return new zzaxe();
    }

    private final synchronized String zzd(int i10) {
        return String.format("id=%s,timestamp=%s,event=%s,data=%s\n", new Object[]{this.zzb.zzk(), Long.valueOf(zzt.zzB().elapsedRealtime()), Integer.valueOf(i10 - 1), Base64.encodeToString(((zzayu) this.zzb.zzal()).zzax(), 3)});
    }

    private final synchronized void zze(int i10) {
        FileOutputStream fileOutputStream;
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory != null) {
            try {
                fileOutputStream = new FileOutputStream(new File(externalStorageDirectory, "clearcut_events.txt"), true);
                try {
                    fileOutputStream.write(zzd(i10).getBytes());
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                        zze.zza("Could not close Clearcut output stream.");
                    }
                } catch (IOException unused2) {
                    zze.zza("Could not write Clearcut to file.");
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused3) {
                        zze.zza("Could not close Clearcut output stream.");
                    }
                }
            } catch (FileNotFoundException unused4) {
                zze.zza("Could not find file for Clearcut");
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused5) {
                    zze.zza("Could not close Clearcut output stream.");
                }
                throw th2;
            }
        }
    }

    private final synchronized void zzf(int i10) {
        zzayt zzayt = this.zzb;
        zzayt.zzd();
        zzayt.zzc(zzs.zzd());
        zzaxj zzaxj = new zzaxj(this.zza, ((zzayu) this.zzb.zzal()).zzax(), (zzaxi) null);
        int i11 = i10 - 1;
        zzaxj.zza(i11);
        zzaxj.zzc();
        zze.zza("Logging Event with event code : ".concat(String.valueOf(Integer.toString(i11, 10))));
    }

    public final synchronized void zzb(zzaxd zzaxd) {
        if (this.zzc) {
            try {
                zzaxd.zza(this.zzb);
            } catch (NullPointerException e10) {
                zzt.zzo().zzu(e10, "AdMobClearcutLogger.modify");
            }
        }
    }

    public final synchronized void zzc(int i10) {
        if (this.zzc) {
            if (((Boolean) zzba.zzc().zzb(zzbbr.zzeM)).booleanValue()) {
                zze(i10);
            } else {
                zzf(i10);
            }
        }
    }

    public zzaxe(zzaxk zzaxk) {
        this.zzb = zzayu.zzd();
        this.zza = zzaxk;
        this.zzc = ((Boolean) zzba.zzc().zzb(zzbbr.zzeL)).booleanValue();
    }
}

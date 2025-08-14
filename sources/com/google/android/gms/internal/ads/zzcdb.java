package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class zzcdb extends zzcbp implements TextureView.SurfaceTextureListener, zzcbz {
    private final zzccj zzc;
    private final zzcck zzd;
    private final zzcci zze;
    private zzcbo zzf;
    private Surface zzg;
    private zzcca zzh;
    private String zzi;
    private String[] zzj;
    private boolean zzk;
    private int zzl = 1;
    private zzcch zzm;
    private final boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private float zzs;

    public zzcdb(Context context, zzcck zzcck, zzccj zzccj, boolean z10, boolean z11, zzcci zzcci) {
        super(context);
        this.zzc = zzccj;
        this.zzd = zzcck;
        this.zzn = z10;
        this.zze = zzcci;
        setSurfaceTextureListener(this);
        zzcck.zza(this);
    }

    private static String zzT(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        return str + "/" + canonicalName + ":" + message;
    }

    private final void zzU() {
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            zzcca.zzQ(true);
        }
    }

    private final void zzV() {
        if (!this.zzo) {
            this.zzo = true;
            zzs.zza.post(new zzccw(this));
            zzn();
            this.zzd.zzb();
            if (this.zzp) {
                zzp();
            }
        }
    }

    private final void zzW(boolean z10, @Nullable Integer num) {
        zzcca zzcca = this.zzh;
        if (zzcca != null && !z10) {
            zzcca.zzP(num);
        } else if (this.zzi != null && this.zzg != null) {
            if (z10) {
                if (zzad()) {
                    zzcca.zzU();
                    zzY();
                } else {
                    zzcaa.zzj("No valid ExoPlayerAdapter exists when switch source.");
                    return;
                }
            }
            if (this.zzi.startsWith("cache:")) {
                zzcdu zzp2 = this.zzc.zzp(this.zzi);
                if (zzp2 instanceof zzced) {
                    zzcca zza = ((zzced) zzp2).zza();
                    this.zzh = zza;
                    zza.zzP(num);
                    if (!this.zzh.zzV()) {
                        zzcaa.zzj("Precached video player has been released.");
                        return;
                    }
                } else if (zzp2 instanceof zzcea) {
                    zzcea zzcea = (zzcea) zzp2;
                    String zzF = zzF();
                    ByteBuffer zzk2 = zzcea.zzk();
                    boolean zzl2 = zzcea.zzl();
                    String zzi2 = zzcea.zzi();
                    if (zzi2 == null) {
                        zzcaa.zzj("Stream cache URL is null.");
                        return;
                    }
                    zzcca zzE = zzE(num);
                    this.zzh = zzE;
                    zzE.zzG(new Uri[]{Uri.parse(zzi2)}, zzF, zzk2, zzl2);
                } else {
                    zzcaa.zzj("Stream cache miss: ".concat(String.valueOf(this.zzi)));
                    return;
                }
            } else {
                this.zzh = zzE(num);
                String zzF2 = zzF();
                Uri[] uriArr = new Uri[this.zzj.length];
                int i10 = 0;
                while (true) {
                    String[] strArr = this.zzj;
                    if (i10 >= strArr.length) {
                        break;
                    }
                    uriArr[i10] = Uri.parse(strArr[i10]);
                    i10++;
                }
                this.zzh.zzF(uriArr, zzF2);
            }
            this.zzh.zzL(this);
            zzZ(this.zzg, false);
            if (this.zzh.zzV()) {
                int zzt = this.zzh.zzt();
                this.zzl = zzt;
                if (zzt == 3) {
                    zzV();
                }
            }
        }
    }

    private final void zzX() {
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            zzcca.zzQ(false);
        }
    }

    private final void zzY() {
        if (this.zzh != null) {
            zzZ((Surface) null, true);
            zzcca zzcca = this.zzh;
            if (zzcca != null) {
                zzcca.zzL((zzcbz) null);
                this.zzh.zzH();
                this.zzh = null;
            }
            this.zzl = 1;
            this.zzk = false;
            this.zzo = false;
            this.zzp = false;
        }
    }

    private final void zzZ(Surface surface, boolean z10) {
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            try {
                zzcca.zzS(surface, z10);
            } catch (IOException e10) {
                zzcaa.zzk("", e10);
            }
        } else {
            zzcaa.zzj("Trying to set surface before player is initialized.");
        }
    }

    private final void zzaa() {
        zzab(this.zzq, this.zzr);
    }

    private final void zzab(int i10, int i11) {
        float f10 = i11 > 0 ? ((float) i10) / ((float) i11) : 1.0f;
        if (this.zzs != f10) {
            this.zzs = f10;
            requestLayout();
        }
    }

    private final boolean zzac() {
        return zzad() && this.zzl != 1;
    }

    private final boolean zzad() {
        zzcca zzcca = this.zzh;
        return zzcca != null && zzcca.zzV() && !this.zzk;
    }

    /* access modifiers changed from: protected */
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f10 = this.zzs;
        if (f10 != 0.0f && this.zzm == null) {
            float f11 = (float) measuredWidth;
            float f12 = f11 / ((float) measuredHeight);
            if (f10 > f12) {
                measuredHeight = (int) (f11 / f10);
            }
            if (f10 < f12) {
                measuredWidth = (int) (((float) measuredHeight) * f10);
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        zzcch zzcch = this.zzm;
        if (zzcch != null) {
            zzcch.zzc(measuredWidth, measuredHeight);
        }
    }

    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        if (this.zzn) {
            zzcch zzcch = new zzcch(getContext());
            this.zzm = zzcch;
            zzcch.zzd(surfaceTexture, i10, i11);
            this.zzm.start();
            SurfaceTexture zzb = this.zzm.zzb();
            if (zzb != null) {
                surfaceTexture = zzb;
            } else {
                this.zzm.zze();
                this.zzm = null;
            }
        }
        Surface surface = new Surface(surfaceTexture);
        this.zzg = surface;
        if (this.zzh == null) {
            zzW(false, (Integer) null);
        } else {
            zzZ(surface, true);
            if (!this.zze.zza) {
                zzU();
            }
        }
        if (this.zzq == 0 || this.zzr == 0) {
            zzab(i10, i11);
        } else {
            zzaa();
        }
        zzs.zza.post(new zzccv(this));
    }

    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zzo();
        zzcch zzcch = this.zzm;
        if (zzcch != null) {
            zzcch.zze();
            this.zzm = null;
        }
        if (this.zzh != null) {
            zzX();
            Surface surface = this.zzg;
            if (surface != null) {
                surface.release();
            }
            this.zzg = null;
            zzZ((Surface) null, true);
        }
        zzs.zza.post(new zzccz(this));
        return true;
    }

    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        zzcch zzcch = this.zzm;
        if (zzcch != null) {
            zzcch.zzc(i10, i11);
        }
        zzs.zza.post(new zzccp(this, i10, i11));
    }

    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.zzd.zzf(this);
        this.zza.zza(surfaceTexture, this.zzf);
    }

    /* access modifiers changed from: protected */
    public final void onWindowVisibilityChanged(int i10) {
        zze.zza("AdExoPlayerView3 window visibility changed to " + i10);
        zzs.zza.post(new zzccy(this, i10));
        super.onWindowVisibilityChanged(i10);
    }

    public final void zzA(int i10) {
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            zzcca.zzN(i10);
        }
    }

    public final void zzB(int i10) {
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            zzcca.zzR(i10);
        }
    }

    public final void zzC(@Nullable String str, @Nullable String[] strArr, @Nullable Integer num) {
        if (str != null) {
            boolean z10 = true;
            if (strArr == null) {
                this.zzj = new String[]{str};
            } else {
                this.zzj = (String[]) Arrays.copyOf(strArr, strArr.length);
            }
            String str2 = this.zzi;
            if (!this.zze.zzl || str2 == null || str.equals(str2) || this.zzl != 4) {
                z10 = false;
            }
            this.zzi = str;
            zzW(z10, num);
        }
    }

    public final void zzD(int i10, int i11) {
        this.zzq = i10;
        this.zzr = i11;
        zzaa();
    }

    /* access modifiers changed from: package-private */
    public final zzcca zzE(@Nullable Integer num) {
        zzcev zzcev = new zzcev(this.zzc.getContext(), this.zze, this.zzc, num);
        zzcaa.zzi("ExoPlayerAdapter initialized.");
        return zzcev;
    }

    /* access modifiers changed from: package-private */
    public final String zzF() {
        return zzt.zzp().zzc(this.zzc.getContext(), this.zzc.zzn().zza);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzG(String str) {
        zzcbo zzcbo = this.zzf;
        if (zzcbo != null) {
            zzcbo.zzb("ExoPlayerAdapter error", str);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzH() {
        zzcbo zzcbo = this.zzf;
        if (zzcbo != null) {
            zzcbo.zza();
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzI() {
        zzcbo zzcbo = this.zzf;
        if (zzcbo != null) {
            zzcbo.zzf();
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzJ(boolean z10, long j10) {
        this.zzc.zzv(z10, j10);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzK(String str) {
        zzcbo zzcbo = this.zzf;
        if (zzcbo != null) {
            zzcbo.zzc("ExoPlayerAdapter exception", str);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzL() {
        zzcbo zzcbo = this.zzf;
        if (zzcbo != null) {
            zzcbo.zzg();
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzM() {
        zzcbo zzcbo = this.zzf;
        if (zzcbo != null) {
            zzcbo.zzh();
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzN() {
        zzcbo zzcbo = this.zzf;
        if (zzcbo != null) {
            zzcbo.zzi();
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzO(int i10, int i11) {
        zzcbo zzcbo = this.zzf;
        if (zzcbo != null) {
            zzcbo.zzj(i10, i11);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzP() {
        float zza = this.zzb.zza();
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            try {
                zzcca.zzT(zza, false);
            } catch (IOException e10) {
                zzcaa.zzk("", e10);
            }
        } else {
            zzcaa.zzj("Trying to set volume before player is initialized.");
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzQ(int i10) {
        zzcbo zzcbo = this.zzf;
        if (zzcbo != null) {
            zzcbo.onWindowVisibilityChanged(i10);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzR() {
        zzcbo zzcbo = this.zzf;
        if (zzcbo != null) {
            zzcbo.zzd();
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzS() {
        zzcbo zzcbo = this.zzf;
        if (zzcbo != null) {
            zzcbo.zze();
        }
    }

    public final int zza() {
        if (zzac()) {
            return (int) this.zzh.zzy();
        }
        return 0;
    }

    public final int zzb() {
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            return zzcca.zzr();
        }
        return -1;
    }

    public final int zzc() {
        if (zzac()) {
            return (int) this.zzh.zzz();
        }
        return 0;
    }

    public final int zzd() {
        return this.zzr;
    }

    public final int zze() {
        return this.zzq;
    }

    public final long zzf() {
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            return zzcca.zzx();
        }
        return -1;
    }

    public final long zzg() {
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            return zzcca.zzA();
        }
        return -1;
    }

    public final long zzh() {
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            return zzcca.zzB();
        }
        return -1;
    }

    public final void zzi(boolean z10, long j10) {
        if (this.zzc != null) {
            zzcan.zze.execute(new zzccx(this, z10, j10));
        }
    }

    public final String zzj() {
        return "ExoPlayer/2".concat(true != this.zzn ? "" : " spherical");
    }

    public final void zzk(String str, Exception exc) {
        String zzT = zzT(str, exc);
        zzcaa.zzj("ExoPlayerAdapter error: ".concat(zzT));
        this.zzk = true;
        if (this.zze.zza) {
            zzX();
        }
        zzs.zza.post(new zzcco(this, zzT));
        zzt.zzo().zzt(exc, "AdExoPlayerView.onError");
    }

    public final void zzl(String str, Exception exc) {
        String zzT = zzT("onLoadException", exc);
        zzcaa.zzj("ExoPlayerAdapter exception: ".concat(zzT));
        zzt.zzo().zzt(exc, "AdExoPlayerView.onException");
        zzs.zza.post(new zzccr(this, zzT));
    }

    public final void zzm(int i10) {
        if (this.zzl != i10) {
            this.zzl = i10;
            if (i10 == 3) {
                zzV();
            } else if (i10 == 4) {
                if (this.zze.zza) {
                    zzX();
                }
                this.zzd.zze();
                this.zzb.zzc();
                zzs.zza.post(new zzccu(this));
            }
        }
    }

    public final void zzn() {
        zzs.zza.post(new zzccs(this));
    }

    public final void zzo() {
        if (zzac()) {
            if (this.zze.zza) {
                zzX();
            }
            this.zzh.zzO(false);
            this.zzd.zze();
            this.zzb.zzc();
            zzs.zza.post(new zzcct(this));
        }
    }

    public final void zzp() {
        if (zzac()) {
            if (this.zze.zza) {
                zzU();
            }
            this.zzh.zzO(true);
            this.zzd.zzc();
            this.zzb.zzb();
            this.zza.zzb();
            zzs.zza.post(new zzccq(this));
            return;
        }
        this.zzp = true;
    }

    public final void zzq(int i10) {
        if (zzac()) {
            this.zzh.zzI((long) i10);
        }
    }

    public final void zzr(zzcbo zzcbo) {
        this.zzf = zzcbo;
    }

    public final void zzs(@Nullable String str) {
        if (str != null) {
            zzC(str, (String[]) null, (Integer) null);
        }
    }

    public final void zzt() {
        if (zzad()) {
            this.zzh.zzU();
            zzY();
        }
        this.zzd.zze();
        this.zzb.zzc();
        this.zzd.zzd();
    }

    public final void zzu(float f10, float f11) {
        zzcch zzcch = this.zzm;
        if (zzcch != null) {
            zzcch.zzf(f10, f11);
        }
    }

    public final void zzv() {
        zzs.zza.post(new zzcda(this));
    }

    @Nullable
    public final Integer zzw() {
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            return zzcca.zzC();
        }
        return null;
    }

    public final void zzx(int i10) {
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            zzcca.zzJ(i10);
        }
    }

    public final void zzy(int i10) {
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            zzcca.zzK(i10);
        }
    }

    public final void zzz(int i10) {
        zzcca zzcca = this.zzh;
        if (zzcca != null) {
            zzcca.zzM(i10);
        }
    }
}

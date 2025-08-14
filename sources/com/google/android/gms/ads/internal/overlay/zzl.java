package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zza;
import com.google.android.gms.ads.internal.zzb;
import com.google.android.gms.ads.internal.zzj;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzaqx;
import com.google.android.gms.internal.ads.zzaxe;
import com.google.android.gms.internal.ads.zzbbr;
import com.google.android.gms.internal.ads.zzbcj;
import com.google.android.gms.internal.ads.zzbct;
import com.google.android.gms.internal.ads.zzbhh;
import com.google.android.gms.internal.ads.zzbhj;
import com.google.android.gms.internal.ads.zzbit;
import com.google.android.gms.internal.ads.zzbjd;
import com.google.android.gms.internal.ads.zzbjj;
import com.google.android.gms.internal.ads.zzbjk;
import com.google.android.gms.internal.ads.zzbrf;
import com.google.android.gms.internal.ads.zzbrg;
import com.google.android.gms.internal.ads.zzbrv;
import com.google.android.gms.internal.ads.zzbsb;
import com.google.android.gms.internal.ads.zzbxb;
import com.google.android.gms.internal.ads.zzcaa;
import com.google.android.gms.internal.ads.zzcag;
import com.google.android.gms.internal.ads.zzcfi;
import com.google.android.gms.internal.ads.zzcfu;
import com.google.android.gms.internal.ads.zzcgv;
import com.google.android.gms.internal.ads.zzcgx;
import com.google.android.gms.internal.ads.zzcob;
import com.google.android.gms.internal.ads.zzddw;
import com.google.android.gms.internal.ads.zzdrh;
import com.google.android.gms.internal.ads.zzech;
import com.google.android.gms.internal.ads.zzecs;
import com.google.android.gms.internal.ads.zzect;
import com.google.android.gms.internal.ads.zzecu;
import com.google.android.gms.internal.ads.zzfbe;
import com.google.android.gms.internal.ads.zzfbi;
import com.google.android.gms.internal.ads.zzfgo;
import com.google.android.gms.internal.ads.zzfik;
import com.google.android.gms.internal.ads.zzfip;
import com.google.android.gms.internal.ads.zzfoe;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.Collections;
import okhttp3.internal.http2.Http2Connection;

public class zzl extends zzbsb implements zzad {
    @VisibleForTesting
    static final int zza = Color.argb(0, 0, 0, 0);
    protected final Activity zzb;
    @VisibleForTesting
    @Nullable
    AdOverlayInfoParcel zzc;
    @VisibleForTesting
    zzcfi zzd;
    @VisibleForTesting
    zzh zze;
    @VisibleForTesting
    zzr zzf;
    @VisibleForTesting
    boolean zzg = false;
    @VisibleForTesting
    FrameLayout zzh;
    @VisibleForTesting
    WebChromeClient.CustomViewCallback zzi;
    @VisibleForTesting
    boolean zzj = false;
    @VisibleForTesting
    boolean zzk = false;
    @VisibleForTesting
    zzg zzl;
    @VisibleForTesting
    boolean zzm = false;
    @VisibleForTesting
    int zzn = 1;
    private final Object zzo = new Object();
    private Runnable zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs = false;
    private boolean zzt = false;
    private boolean zzu = true;

    public zzl(Activity activity) {
        this.zzb = activity;
    }

    private final void zzI(Configuration configuration) {
        boolean z10;
        int i10;
        zzj zzj2;
        zzj zzj3;
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        boolean z11 = true;
        boolean z12 = false;
        if (adOverlayInfoParcel == null || (zzj3 = adOverlayInfoParcel.zzo) == null || !zzj3.zzb) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean zze2 = zzt.zzq().zze(this.zzb, configuration);
        if ((!this.zzk || z10) && !zze2) {
            AdOverlayInfoParcel adOverlayInfoParcel2 = this.zzc;
            if (!(adOverlayInfoParcel2 == null || (zzj2 = adOverlayInfoParcel2.zzo) == null || !zzj2.zzg)) {
                z12 = true;
            }
        } else {
            z11 = false;
        }
        Window window = this.zzb.getWindow();
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzbc)).booleanValue()) {
            View decorView = window.getDecorView();
            if (!z11) {
                i10 = 256;
            } else if (z12) {
                i10 = 5894;
            } else {
                i10 = 5380;
            }
            decorView.setSystemUiVisibility(i10);
        } else if (z11) {
            window.addFlags(1024);
            window.clearFlags(2048);
            if (z12) {
                window.getDecorView().setSystemUiVisibility(4098);
            }
        } else {
            window.addFlags(2048);
            window.clearFlags(1024);
        }
    }

    private static final void zzJ(@Nullable zzfip zzfip, @Nullable View view) {
        if (zzfip != null && view != null) {
            zzt.zzA().zzh(zzfip, view);
        }
    }

    public final void zzA(int i10) {
        if (this.zzb.getApplicationInfo().targetSdkVersion >= ((Integer) zzba.zzc().zzb(zzbbr.zzfQ)).intValue()) {
            if (this.zzb.getApplicationInfo().targetSdkVersion <= ((Integer) zzba.zzc().zzb(zzbbr.zzfR)).intValue()) {
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= ((Integer) zzba.zzc().zzb(zzbbr.zzfS)).intValue()) {
                    if (i11 <= ((Integer) zzba.zzc().zzb(zzbbr.zzfT)).intValue()) {
                        return;
                    }
                }
            }
        }
        try {
            this.zzb.setRequestedOrientation(i10);
        } catch (Throwable th2) {
            zzt.zzo().zzt(th2, "AdOverlay.setRequestedOrientation");
        }
    }

    public final void zzB(boolean z10) {
        if (z10) {
            this.zzl.setBackgroundColor(0);
        } else {
            this.zzl.setBackgroundColor(-16777216);
        }
    }

    public final void zzC(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        FrameLayout frameLayout = new FrameLayout(this.zzb);
        this.zzh = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        this.zzh.addView(view, -1, -1);
        this.zzb.setContentView(this.zzh);
        this.zzr = true;
        this.zzi = customViewCallback;
        this.zzg = true;
    }

    /* access modifiers changed from: protected */
    public final void zzD(boolean z10) throws zzf {
        zzcgv zzcgv;
        boolean z11;
        zzcgx zzcgx;
        String str;
        zza zza2;
        if (!this.zzr) {
            this.zzb.requestWindowFeature(1);
        }
        Window window = this.zzb.getWindow();
        if (window != null) {
            zzcfi zzcfi = this.zzc.zzd;
            zzb zzb2 = null;
            if (zzcfi != null) {
                zzcgv = zzcfi.zzN();
            } else {
                zzcgv = null;
            }
            boolean z12 = false;
            if (zzcgv == null || !zzcgv.zzK()) {
                z11 = false;
            } else {
                z11 = true;
            }
            this.zzm = false;
            if (z11) {
                int i10 = this.zzc.zzj;
                if (i10 == 6) {
                    if (this.zzb.getResources().getConfiguration().orientation == 1) {
                        z12 = true;
                    }
                    this.zzm = z12;
                } else if (i10 == 7) {
                    if (this.zzb.getResources().getConfiguration().orientation == 2) {
                        z12 = true;
                    }
                    this.zzm = z12;
                }
            }
            zzcaa.zze("Delay onShow to next orientation change: " + z12);
            zzA(this.zzc.zzj);
            window.setFlags(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE, Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
            zzcaa.zze("Hardware acceleration on the AdActivity window enabled.");
            if (!this.zzk) {
                this.zzl.setBackgroundColor(-16777216);
            } else {
                this.zzl.setBackgroundColor(zza);
            }
            this.zzb.setContentView(this.zzl);
            this.zzr = true;
            if (z10) {
                try {
                    zzt.zzz();
                    Activity activity = this.zzb;
                    zzcfi zzcfi2 = this.zzc.zzd;
                    if (zzcfi2 != null) {
                        zzcgx = zzcfi2.zzO();
                    } else {
                        zzcgx = null;
                    }
                    zzcfi zzcfi3 = this.zzc.zzd;
                    if (zzcfi3 != null) {
                        str = zzcfi3.zzS();
                    } else {
                        str = null;
                    }
                    AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
                    zzcag zzcag = adOverlayInfoParcel.zzm;
                    zzcfi zzcfi4 = adOverlayInfoParcel.zzd;
                    if (zzcfi4 != null) {
                        zza2 = zzcfi4.zzj();
                    } else {
                        zza2 = null;
                    }
                    zzcfi zza3 = zzcfu.zza(activity, zzcgx, str, true, z11, (zzaqx) null, (zzbct) null, zzcag, (zzbcj) null, (com.google.android.gms.ads.internal.zzl) null, zza2, zzaxe.zza(), (zzfbe) null, (zzfbi) null, (zzecs) null);
                    this.zzd = zza3;
                    zzcgv zzN = zza3.zzN();
                    AdOverlayInfoParcel adOverlayInfoParcel2 = this.zzc;
                    zzbhh zzbhh = adOverlayInfoParcel2.zzp;
                    zzbhj zzbhj = adOverlayInfoParcel2.zze;
                    zzz zzz = adOverlayInfoParcel2.zzi;
                    zzcfi zzcfi5 = adOverlayInfoParcel2.zzd;
                    if (zzcfi5 != null) {
                        zzb2 = zzcfi5.zzN().zzd();
                    }
                    zzN.zzM((com.google.android.gms.ads.internal.client.zza) null, zzbhh, (zzo) null, zzbhj, zzz, true, (zzbit) null, zzb2, (zzbrg) null, (zzbxb) null, (zzech) null, (zzfik) null, (zzdrh) null, (zzfgo) null, (zzbjk) null, (zzddw) null, (zzbjj) null, (zzbjd) null, (zzcob) null);
                    this.zzd.zzN().zzA(new zzd(this));
                    AdOverlayInfoParcel adOverlayInfoParcel3 = this.zzc;
                    String str2 = adOverlayInfoParcel3.zzl;
                    if (str2 != null) {
                        this.zzd.loadUrl(str2);
                    } else {
                        String str3 = adOverlayInfoParcel3.zzh;
                        if (str3 != null) {
                            this.zzd.loadDataWithBaseURL(adOverlayInfoParcel3.zzf, str3, "text/html", WebComponentsConstants.UTF_8, (String) null);
                        } else {
                            throw new zzf("No URL or HTML to display in ad overlay.");
                        }
                    }
                    zzcfi zzcfi6 = this.zzc.zzd;
                    if (zzcfi6 != null) {
                        zzcfi6.zzar(this);
                    }
                } catch (Exception e10) {
                    zzcaa.zzh("Error obtaining webview.", e10);
                    throw new zzf("Could not obtain webview for the overlay.", e10);
                }
            } else {
                zzcfi zzcfi7 = this.zzc.zzd;
                this.zzd = zzcfi7;
                zzcfi7.zzak(this.zzb);
            }
            this.zzd.zzaf(this);
            zzcfi zzcfi8 = this.zzc.zzd;
            if (zzcfi8 != null) {
                zzJ(zzcfi8.zzQ(), this.zzl);
            }
            if (this.zzc.zzk != 5) {
                ViewParent parent = this.zzd.getParent();
                if (parent != null && (parent instanceof ViewGroup)) {
                    ((ViewGroup) parent).removeView(this.zzd.zzF());
                }
                if (this.zzk) {
                    this.zzd.zzaj();
                }
                this.zzl.addView(this.zzd.zzF(), -1, -1);
            }
            if (!z10 && !this.zzm) {
                zze();
            }
            if (this.zzc.zzk != 5) {
                zzw(z11);
                if (this.zzd.zzaw()) {
                    zzy(z11, true);
                    return;
                }
                return;
            }
            zzect zze2 = zzecu.zze();
            zze2.zza(this.zzb);
            zze2.zzb(this);
            zze2.zzc(this.zzc.zzq);
            zze2.zzd(this.zzc.zzr);
            try {
                zzf(zze2.zze());
            } catch (RemoteException | zzf e11) {
                throw new zzf(e11.getMessage(), e11);
            }
        } else {
            throw new zzf("Invalid activity, no window available.");
        }
    }

    public final void zzE() {
        synchronized (this.zzo) {
            this.zzq = true;
            Runnable runnable = this.zzp;
            if (runnable != null) {
                zzfoe zzfoe = zzs.zza;
                zzfoe.removeCallbacks(runnable);
                zzfoe.post(this.zzp);
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void zzF() {
        AdOverlayInfoParcel adOverlayInfoParcel;
        zzo zzo2;
        if (this.zzb.isFinishing() && !this.zzs) {
            this.zzs = true;
            zzcfi zzcfi = this.zzd;
            if (zzcfi != null) {
                zzcfi.zzW(this.zzn - 1);
                synchronized (this.zzo) {
                    if (!this.zzq && this.zzd.zzax()) {
                        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeF)).booleanValue() && !this.zzt && (adOverlayInfoParcel = this.zzc) != null && (zzo2 = adOverlayInfoParcel.zzc) != null) {
                            zzo2.zzbu();
                        }
                        zze zze2 = new zze(this);
                        this.zzp = zze2;
                        zzs.zza.postDelayed(zze2, ((Long) zzba.zzc().zzb(zzbbr.zzaV)).longValue());
                        return;
                    }
                }
            }
            zzc();
        }
    }

    public final boolean zzG() {
        this.zzn = 1;
        if (this.zzd == null) {
            return true;
        }
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zziz)).booleanValue() || !this.zzd.canGoBack()) {
            boolean zzaC = this.zzd.zzaC();
            if (!zzaC) {
                this.zzd.zzd("onbackblocked", Collections.emptyMap());
            }
            return zzaC;
        }
        this.zzd.goBack();
        return false;
    }

    public final void zzb() {
        this.zzn = 3;
        this.zzb.finish();
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel != null && adOverlayInfoParcel.zzk == 5) {
            this.zzb.overridePendingTransition(0, 0);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final void zzc() {
        zzcfi zzcfi;
        zzo zzo2;
        if (!this.zzt) {
            this.zzt = true;
            zzcfi zzcfi2 = this.zzd;
            if (zzcfi2 != null) {
                this.zzl.removeView(zzcfi2.zzF());
                zzh zzh2 = this.zze;
                if (zzh2 != null) {
                    this.zzd.zzak(zzh2.zzd);
                    this.zzd.zzan(false);
                    ViewGroup viewGroup = this.zze.zzc;
                    View zzF = this.zzd.zzF();
                    zzh zzh3 = this.zze;
                    viewGroup.addView(zzF, zzh3.zza, zzh3.zzb);
                    this.zze = null;
                } else if (this.zzb.getApplicationContext() != null) {
                    this.zzd.zzak(this.zzb.getApplicationContext());
                }
                this.zzd = null;
            }
            AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
            if (!(adOverlayInfoParcel == null || (zzo2 = adOverlayInfoParcel.zzc) == null)) {
                zzo2.zzby(this.zzn);
            }
            AdOverlayInfoParcel adOverlayInfoParcel2 = this.zzc;
            if (adOverlayInfoParcel2 != null && (zzcfi = adOverlayInfoParcel2.zzd) != null) {
                zzJ(zzcfi.zzQ(), this.zzc.zzd.zzF());
            }
        }
    }

    public final void zzd() {
        this.zzl.zzb = true;
    }

    /* access modifiers changed from: protected */
    public final void zze() {
        this.zzd.zzX();
    }

    public final void zzf(zzecu zzecu) throws zzf, RemoteException {
        zzbrv zzbrv;
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel == null || (zzbrv = adOverlayInfoParcel.zzv) == null) {
            throw new zzf("noioou");
        }
        zzbrv.zzg(ObjectWrapper.wrap(zzecu));
    }

    public final void zzg() {
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel != null && this.zzg) {
            zzA(adOverlayInfoParcel.zzj);
        }
        if (this.zzh != null) {
            this.zzb.setContentView(this.zzl);
            this.zzr = true;
            this.zzh.removeAllViews();
            this.zzh = null;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.zzi;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.zzi = null;
        }
        this.zzg = false;
    }

    public final void zzh(int i10, int i11, Intent intent) {
    }

    public final void zzi() {
        this.zzn = 1;
    }

    public final void zzj() {
        this.zzn = 2;
        this.zzb.finish();
    }

    public final void zzk(IObjectWrapper iObjectWrapper) {
        zzI((Configuration) ObjectWrapper.unwrap(iObjectWrapper));
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0075 A[Catch:{ zzf -> 0x00f9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00c8 A[Catch:{ zzf -> 0x00f9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00ed A[Catch:{ zzf -> 0x00f9 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void zzl(android.os.Bundle r9) {
        /*
            r8 = this;
            boolean r0 = r8.zzr
            r1 = 1
            if (r0 != 0) goto L_0x000a
            android.app.Activity r0 = r8.zzb
            r0.requestWindowFeature(r1)
        L_0x000a:
            r0 = 0
            if (r9 == 0) goto L_0x0017
            java.lang.String r2 = "com.google.android.gms.ads.internal.overlay.hasResumed"
            boolean r2 = r9.getBoolean(r2, r0)
            if (r2 == 0) goto L_0x0017
            r2 = 1
            goto L_0x0018
        L_0x0017:
            r2 = 0
        L_0x0018:
            r8.zzj = r2
            r2 = 4
            android.app.Activity r3 = r8.zzb     // Catch:{ zzf -> 0x00f9 }
            android.content.Intent r3 = r3.getIntent()     // Catch:{ zzf -> 0x00f9 }
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r3 = com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel.zza(r3)     // Catch:{ zzf -> 0x00f9 }
            r8.zzc = r3     // Catch:{ zzf -> 0x00f9 }
            if (r3 == 0) goto L_0x00f1
            com.google.android.gms.internal.ads.zzcag r3 = r3.zzm     // Catch:{ zzf -> 0x00f9 }
            int r3 = r3.zzc     // Catch:{ zzf -> 0x00f9 }
            r4 = 7500000(0x7270e0, float:1.0509738E-38)
            if (r3 <= r4) goto L_0x0034
            r8.zzn = r2     // Catch:{ zzf -> 0x00f9 }
        L_0x0034:
            android.app.Activity r3 = r8.zzb     // Catch:{ zzf -> 0x00f9 }
            android.content.Intent r3 = r3.getIntent()     // Catch:{ zzf -> 0x00f9 }
            if (r3 == 0) goto L_0x004a
            android.app.Activity r3 = r8.zzb     // Catch:{ zzf -> 0x00f9 }
            android.content.Intent r3 = r3.getIntent()     // Catch:{ zzf -> 0x00f9 }
            java.lang.String r4 = "shouldCallOnOverlayOpened"
            boolean r3 = r3.getBooleanExtra(r4, r1)     // Catch:{ zzf -> 0x00f9 }
            r8.zzu = r3     // Catch:{ zzf -> 0x00f9 }
        L_0x004a:
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r3 = r8.zzc     // Catch:{ zzf -> 0x00f9 }
            com.google.android.gms.ads.internal.zzj r4 = r3.zzo     // Catch:{ zzf -> 0x00f9 }
            r5 = 5
            if (r4 == 0) goto L_0x0058
            boolean r6 = r4.zza     // Catch:{ zzf -> 0x00f9 }
            r8.zzk = r6     // Catch:{ zzf -> 0x00f9 }
            if (r6 == 0) goto L_0x0073
            goto L_0x005e
        L_0x0058:
            int r6 = r3.zzk     // Catch:{ zzf -> 0x00f9 }
            if (r6 != r5) goto L_0x0071
            r8.zzk = r1     // Catch:{ zzf -> 0x00f9 }
        L_0x005e:
            int r3 = r3.zzk     // Catch:{ zzf -> 0x00f9 }
            if (r3 == r5) goto L_0x0073
            int r3 = r4.zzf     // Catch:{ zzf -> 0x00f9 }
            r4 = -1
            if (r3 == r4) goto L_0x0073
            com.google.android.gms.ads.internal.overlay.zzk r3 = new com.google.android.gms.ads.internal.overlay.zzk     // Catch:{ zzf -> 0x00f9 }
            r4 = 0
            r3.<init>(r8, r4)     // Catch:{ zzf -> 0x00f9 }
            r3.zzb()     // Catch:{ zzf -> 0x00f9 }
            goto L_0x0073
        L_0x0071:
            r8.zzk = r0     // Catch:{ zzf -> 0x00f9 }
        L_0x0073:
            if (r9 != 0) goto L_0x00a1
            boolean r9 = r8.zzu     // Catch:{ zzf -> 0x00f9 }
            if (r9 == 0) goto L_0x008b
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r9 = r8.zzc     // Catch:{ zzf -> 0x00f9 }
            com.google.android.gms.internal.ads.zzcwv r9 = r9.zzt     // Catch:{ zzf -> 0x00f9 }
            if (r9 == 0) goto L_0x0082
            r9.zze()     // Catch:{ zzf -> 0x00f9 }
        L_0x0082:
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r9 = r8.zzc     // Catch:{ zzf -> 0x00f9 }
            com.google.android.gms.ads.internal.overlay.zzo r9 = r9.zzc     // Catch:{ zzf -> 0x00f9 }
            if (r9 == 0) goto L_0x008b
            r9.zzbv()     // Catch:{ zzf -> 0x00f9 }
        L_0x008b:
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r9 = r8.zzc     // Catch:{ zzf -> 0x00f9 }
            int r3 = r9.zzk     // Catch:{ zzf -> 0x00f9 }
            if (r3 == r1) goto L_0x00a1
            com.google.android.gms.ads.internal.client.zza r9 = r9.zzb     // Catch:{ zzf -> 0x00f9 }
            if (r9 == 0) goto L_0x0098
            r9.onAdClicked()     // Catch:{ zzf -> 0x00f9 }
        L_0x0098:
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r9 = r8.zzc     // Catch:{ zzf -> 0x00f9 }
            com.google.android.gms.internal.ads.zzddw r9 = r9.zzu     // Catch:{ zzf -> 0x00f9 }
            if (r9 == 0) goto L_0x00a1
            r9.zzbK()     // Catch:{ zzf -> 0x00f9 }
        L_0x00a1:
            com.google.android.gms.ads.internal.overlay.zzg r9 = new com.google.android.gms.ads.internal.overlay.zzg     // Catch:{ zzf -> 0x00f9 }
            android.app.Activity r3 = r8.zzb     // Catch:{ zzf -> 0x00f9 }
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r4 = r8.zzc     // Catch:{ zzf -> 0x00f9 }
            java.lang.String r6 = r4.zzn     // Catch:{ zzf -> 0x00f9 }
            com.google.android.gms.internal.ads.zzcag r7 = r4.zzm     // Catch:{ zzf -> 0x00f9 }
            java.lang.String r7 = r7.zza     // Catch:{ zzf -> 0x00f9 }
            java.lang.String r4 = r4.zzs     // Catch:{ zzf -> 0x00f9 }
            r9.<init>(r3, r6, r7, r4)     // Catch:{ zzf -> 0x00f9 }
            r8.zzl = r9     // Catch:{ zzf -> 0x00f9 }
            r3 = 1000(0x3e8, float:1.401E-42)
            r9.setId(r3)     // Catch:{ zzf -> 0x00f9 }
            com.google.android.gms.ads.internal.util.zzaa r9 = com.google.android.gms.ads.internal.zzt.zzq()     // Catch:{ zzf -> 0x00f9 }
            android.app.Activity r3 = r8.zzb     // Catch:{ zzf -> 0x00f9 }
            r9.zzl(r3)     // Catch:{ zzf -> 0x00f9 }
            com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel r9 = r8.zzc     // Catch:{ zzf -> 0x00f9 }
            int r3 = r9.zzk     // Catch:{ zzf -> 0x00f9 }
            if (r3 == r1) goto L_0x00ed
            r4 = 2
            if (r3 == r4) goto L_0x00e0
            r9 = 3
            if (r3 == r9) goto L_0x00dc
            if (r3 != r5) goto L_0x00d4
            r8.zzD(r0)     // Catch:{ zzf -> 0x00f9 }
            return
        L_0x00d4:
            com.google.android.gms.ads.internal.overlay.zzf r9 = new com.google.android.gms.ads.internal.overlay.zzf     // Catch:{ zzf -> 0x00f9 }
            java.lang.String r0 = "Could not determine ad overlay type."
            r9.<init>(r0)     // Catch:{ zzf -> 0x00f9 }
            throw r9     // Catch:{ zzf -> 0x00f9 }
        L_0x00dc:
            r8.zzD(r1)     // Catch:{ zzf -> 0x00f9 }
            return
        L_0x00e0:
            com.google.android.gms.ads.internal.overlay.zzh r1 = new com.google.android.gms.ads.internal.overlay.zzh     // Catch:{ zzf -> 0x00f9 }
            com.google.android.gms.internal.ads.zzcfi r9 = r9.zzd     // Catch:{ zzf -> 0x00f9 }
            r1.<init>(r9)     // Catch:{ zzf -> 0x00f9 }
            r8.zze = r1     // Catch:{ zzf -> 0x00f9 }
            r8.zzD(r0)     // Catch:{ zzf -> 0x00f9 }
            return
        L_0x00ed:
            r8.zzD(r0)     // Catch:{ zzf -> 0x00f9 }
            return
        L_0x00f1:
            com.google.android.gms.ads.internal.overlay.zzf r9 = new com.google.android.gms.ads.internal.overlay.zzf     // Catch:{ zzf -> 0x00f9 }
            java.lang.String r0 = "Could not get info for ad overlay."
            r9.<init>(r0)     // Catch:{ zzf -> 0x00f9 }
            throw r9     // Catch:{ zzf -> 0x00f9 }
        L_0x00f9:
            r9 = move-exception
            java.lang.String r9 = r9.getMessage()
            com.google.android.gms.internal.ads.zzcaa.zzj(r9)
            r8.zzn = r2
            android.app.Activity r9 = r8.zzb
            r9.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.overlay.zzl.zzl(android.os.Bundle):void");
    }

    public final void zzm() {
        zzcfi zzcfi = this.zzd;
        if (zzcfi != null) {
            try {
                this.zzl.removeView(zzcfi.zzF());
            } catch (NullPointerException unused) {
            }
        }
        zzF();
    }

    public final void zzn() {
        if (this.zzm) {
            this.zzm = false;
            zze();
        }
    }

    public final void zzo() {
        zzo zzo2;
        zzg();
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (!(adOverlayInfoParcel == null || (zzo2 = adOverlayInfoParcel.zzc) == null)) {
            zzo2.zzbo();
        }
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzeH)).booleanValue() && this.zzd != null && (!this.zzb.isFinishing() || this.zze == null)) {
            this.zzd.onPause();
        }
        zzF();
    }

    public final void zzp(int i10, String[] strArr, int[] iArr) {
        zzl zzl2;
        if (i10 == 12345) {
            zzect zze2 = zzecu.zze();
            zze2.zza(this.zzb);
            if (this.zzc.zzk == 5) {
                zzl2 = this;
            } else {
                zzl2 = null;
            }
            zze2.zzb(zzl2);
            try {
                this.zzc.zzv.zzf(strArr, iArr, ObjectWrapper.wrap(zze2.zze()));
            } catch (RemoteException unused) {
            }
        }
    }

    public final void zzq() {
    }

    public final void zzr() {
        zzo zzo2;
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (!(adOverlayInfoParcel == null || (zzo2 = adOverlayInfoParcel.zzc) == null)) {
            zzo2.zzbL();
        }
        zzI(this.zzb.getResources().getConfiguration());
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzeH)).booleanValue()) {
            zzcfi zzcfi = this.zzd;
            if (zzcfi == null || zzcfi.zzaz()) {
                zzcaa.zzj("The webview does not exist. Ignoring action.");
            } else {
                this.zzd.onResume();
            }
        }
    }

    public final void zzs(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.zzj);
    }

    public final void zzt() {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeH)).booleanValue()) {
            zzcfi zzcfi = this.zzd;
            if (zzcfi == null || zzcfi.zzaz()) {
                zzcaa.zzj("The webview does not exist. Ignoring action.");
            } else {
                this.zzd.onResume();
            }
        }
    }

    public final void zzu() {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzeH)).booleanValue() && this.zzd != null && (!this.zzb.isFinishing() || this.zze == null)) {
            this.zzd.onPause();
        }
        zzF();
    }

    public final void zzv() {
        zzo zzo2;
        AdOverlayInfoParcel adOverlayInfoParcel = this.zzc;
        if (adOverlayInfoParcel != null && (zzo2 = adOverlayInfoParcel.zzc) != null) {
            zzo2.zzbx();
        }
    }

    public final void zzw(boolean z10) {
        boolean z11;
        int i10;
        int i11;
        int intValue = ((Integer) zzba.zzc().zzb(zzbbr.zzeK)).intValue();
        int i12 = 0;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzaY)).booleanValue() || z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        zzq zzq2 = new zzq();
        zzq2.zzd = 50;
        if (true != z11) {
            i10 = 0;
        } else {
            i10 = intValue;
        }
        zzq2.zza = i10;
        if (true != z11) {
            i12 = intValue;
        }
        zzq2.zzb = i12;
        zzq2.zzc = intValue;
        this.zzf = new zzr(this.zzb, zzq2, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        if (true != z11) {
            i11 = 9;
        } else {
            i11 = 11;
        }
        layoutParams.addRule(i11);
        zzy(z10, this.zzc.zzg);
        this.zzl.addView(this.zzf, layoutParams);
    }

    public final void zzx() {
        this.zzr = true;
    }

    public final void zzy(boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        AdOverlayInfoParcel adOverlayInfoParcel;
        zzj zzj2;
        AdOverlayInfoParcel adOverlayInfoParcel2;
        zzj zzj3;
        boolean z14 = true;
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzaW)).booleanValue() || (adOverlayInfoParcel2 = this.zzc) == null || (zzj3 = adOverlayInfoParcel2.zzo) == null || !zzj3.zzh) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzaX)).booleanValue() || (adOverlayInfoParcel = this.zzc) == null || (zzj2 = adOverlayInfoParcel.zzo) == null || !zzj2.zzi) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (z10 && z11 && z12 && !z13) {
            new zzbrf(this.zzd, "useCustomClose").zzg("Custom close has been disabled for interstitial ads in this ad slot.");
        }
        zzr zzr2 = this.zzf;
        if (zzr2 != null) {
            if (!z13 && (!z11 || z12)) {
                z14 = false;
            }
            zzr2.zzb(z14);
        }
    }

    public final void zzz() {
        this.zzl.removeView(this.zzf);
        zzw(true);
    }
}

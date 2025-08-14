package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

final class zzkb extends zzm implements zziw {
    public static final /* synthetic */ int zzd = 0;
    private final zzlw zzA;
    private final long zzB;
    private int zzC;
    private int zzD;
    private boolean zzE;
    private int zzF;
    private zzlr zzG;
    private zzcl zzH;
    private zzbv zzI;
    private zzbv zzJ;
    /* access modifiers changed from: private */
    @Nullable
    public zzam zzK;
    /* access modifiers changed from: private */
    @Nullable
    public zzam zzL;
    @Nullable
    private AudioTrack zzM;
    /* access modifiers changed from: private */
    @Nullable
    public Object zzN;
    @Nullable
    private Surface zzO;
    private int zzP;
    private zzfc zzQ;
    /* access modifiers changed from: private */
    @Nullable
    public zzid zzR;
    /* access modifiers changed from: private */
    @Nullable
    public zzid zzS;
    private int zzT;
    private zzk zzU;
    private float zzV;
    /* access modifiers changed from: private */
    public boolean zzW;
    private zzdx zzX;
    private boolean zzY;
    private boolean zzZ;
    private zzz zzaa;
    /* access modifiers changed from: private */
    public zzdn zzab;
    private zzbv zzac;
    private zzlg zzad;
    private int zzae;
    private long zzaf;
    private final zzjg zzag;
    private zzvm zzah;
    final zzxm zzb;
    final zzcl zzc;
    private final zzeb zze;
    private final Context zzf;
    private final zzcp zzg;
    private final zzln[] zzh;
    private final zzxl zzi;
    private final zzej zzj;
    private final zzkl zzk;
    /* access modifiers changed from: private */
    public final zzep zzl;
    private final CopyOnWriteArraySet zzm;
    private final zzct zzn;
    private final List zzo;
    private final boolean zzp;
    private final zztr zzq;
    /* access modifiers changed from: private */
    public final zzlx zzr;
    private final Looper zzs;
    private final zzxt zzt;
    private final zzdz zzu;
    private final zzjx zzv;
    private final zzjz zzw;
    private final zzhx zzx;
    private final zzib zzy;
    private final zzlv zzz;

    static {
        zzbq.zzb("media3.exoplayer");
    }

    /* JADX WARNING: type inference failed for: r5v6, types: [com.google.android.gms.internal.ads.zzxs, com.google.android.gms.internal.ads.zzlx, java.lang.Object] */
    @SuppressLint({"HandlerLeak"})
    public zzkb(zziv zziv, @Nullable zzcp zzcp) {
        zzoh zza;
        Object obj;
        zziv zziv2 = zziv;
        zzcp zzcp2 = zzcp;
        zzeb zzeb = new zzeb(zzdz.zza);
        this.zze = zzeb;
        try {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            String str = zzfk.zze;
            zzes.zze("ExoPlayerImpl", "Init " + hexString + " [AndroidXMedia3/1.1.0] [" + str + "]");
            Context applicationContext = zziv2.zza.getApplicationContext();
            this.zzf = applicationContext;
            ? apply = zziv2.zzh.apply(zziv2.zzb);
            this.zzr = apply;
            this.zzU = zziv2.zzj;
            this.zzP = zziv2.zzk;
            this.zzW = false;
            this.zzB = zziv2.zzo;
            zzjx zzjx = new zzjx(this, (zzjw) null);
            this.zzv = zzjx;
            zzjz zzjz = new zzjz((zzjy) null);
            this.zzw = zzjz;
            Handler handler = new Handler(zziv2.zzi);
            Handler handler2 = handler;
            zzln[] zza2 = ((zzip) zziv2.zzc).zza.zza(handler, zzjx, zzjx, zzjx, zzjx);
            this.zzh = zza2;
            int length = zza2.length;
            zzxl zzxl = (zzxl) zziv2.zze.zza();
            this.zzi = zzxl;
            this.zzq = zziv.zza(((zziq) zziv2.zzd).zza);
            zzxx zzg2 = zzxx.zzg(((zzit) zziv2.zzg).zza);
            this.zzt = zzg2;
            this.zzp = zziv2.zzl;
            this.zzG = zziv2.zzm;
            Looper looper = zziv2.zzi;
            this.zzs = looper;
            zzdz zzdz = zziv2.zzb;
            this.zzu = zzdz;
            this.zzg = zzcp2;
            zzep zzep = new zzep(looper, zzdz, new zzjf(this));
            this.zzl = zzep;
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.zzm = copyOnWriteArraySet;
            this.zzo = new ArrayList();
            zzjz zzjz2 = zzjz;
            this.zzah = new zzvm(0);
            int length2 = zza2.length;
            CopyOnWriteArraySet copyOnWriteArraySet2 = copyOnWriteArraySet;
            zzxx zzxx = zzg2;
            zzep zzep2 = zzep;
            zzxm zzxm = new zzxm(new zzlq[2], new zzxf[2], zzdh.zza, (Object) null);
            this.zzb = zzxm;
            this.zzn = new zzct();
            zzcj zzcj = new zzcj();
            zzcj.zzc(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 22, 24, 27, 28, 32);
            zzxl.zzm();
            zzcj.zzd(29, true);
            zzcj.zzd(23, false);
            zzcj.zzd(25, false);
            zzcj.zzd(33, false);
            zzcj.zzd(26, false);
            zzcj.zzd(34, false);
            zzcl zze2 = zzcj.zze();
            this.zzc = zze2;
            zzcj zzcj2 = new zzcj();
            zzcj2.zzb(zze2);
            zzcj2.zza(4);
            zzcj2.zza(10);
            this.zzH = zzcj2.zze();
            this.zzj = zzdz.zzb(looper, (Handler.Callback) null);
            zzjg zzjg = new zzjg(this);
            this.zzag = zzjg;
            this.zzad = zzlg.zzi(zzxm);
            apply.zzP(zzcp2, looper);
            int i10 = zzfk.zza;
            if (i10 < 31) {
                zza = new zzoh();
            } else {
                zza = zzjs.zza(applicationContext, this, zziv2.zzp);
            }
            zzoh zzoh = zza;
            zzlr zzlr = this.zzG;
            zzep zzep3 = zzep2;
            zzkl zzkl = r7;
            zzlr zzlr2 = zzlr;
            CopyOnWriteArraySet copyOnWriteArraySet3 = copyOnWriteArraySet2;
            Looper looper2 = looper;
            zzxm zzxm2 = zzxm;
            zzxx zzxx2 = zzxx;
            zzxl zzxl2 = zzxl;
            zzjz zzjz3 = zzjz2;
            zzjx zzjx2 = zzjx;
            zzkl zzkl2 = new zzkl(zza2, zzxl, zzxm2, (zzko) zziv2.zzf.zza(), zzxx2, 0, false, apply, zzlr2, zziv2.zzr, zziv2.zzn, false, looper2, zzdz, zzjg, zzoh, (Looper) null);
            this.zzk = zzkl2;
            this.zzV = 1.0f;
            zzbv zzbv = zzbv.zza;
            this.zzI = zzbv;
            this.zzJ = zzbv;
            this.zzac = zzbv;
            int i11 = -1;
            this.zzae = -1;
            if (i10 >= 21) {
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                if (audioManager != null) {
                    i11 = audioManager.generateAudioSessionId();
                }
                this.zzT = i11;
                obj = null;
            } else {
                AudioTrack audioTrack = this.zzM;
                if (audioTrack == null || audioTrack.getAudioSessionId() == 0) {
                    obj = null;
                } else {
                    this.zzM.release();
                    obj = null;
                    this.zzM = null;
                }
                if (this.zzM == null) {
                    this.zzM = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this.zzT = this.zzM.getAudioSessionId();
            }
            this.zzX = zzdx.zza;
            this.zzY = true;
            apply.getClass();
            zzep3.zzb(apply);
            zzxx2.zze(new Handler(looper2), apply);
            zzjx zzjx3 = zzjx2;
            copyOnWriteArraySet3.add(zzjx3);
            Handler handler3 = handler2;
            this.zzx = new zzhx(zziv2.zza, handler3, zzjx3);
            this.zzy = new zzib(zziv2.zza, handler3, zzjx3);
            zzfk.zzD(obj, obj);
            this.zzz = new zzlv(zziv2.zza);
            this.zzA = new zzlw(zziv2.zza);
            this.zzaa = new zzx(0).zza();
            this.zzab = zzdn.zza;
            this.zzQ = zzfc.zza;
            zzxl2.zzj(this.zzU);
            zzah(1, 10, Integer.valueOf(this.zzT));
            zzah(2, 10, Integer.valueOf(this.zzT));
            zzah(1, 3, this.zzU);
            zzah(2, 4, Integer.valueOf(this.zzP));
            zzah(2, 5, 0);
            zzah(1, 9, Boolean.valueOf(this.zzW));
            zzjz zzjz4 = zzjz3;
            zzah(2, 7, zzjz4);
            zzah(6, 8, zzjz4);
            zzeb.zze();
        } catch (Throwable th2) {
            this.zze.zze();
            throw th2;
        }
    }

    static /* bridge */ /* synthetic */ void zzP(zzkb zzkb, SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        zzkb.zzaj(surface);
        zzkb.zzO = surface;
    }

    private final int zzX(zzlg zzlg) {
        if (zzlg.zza.zzo()) {
            return this.zzae;
        }
        return zzlg.zza.zzn(zzlg.zzb.zza, this.zzn).zzd;
    }

    /* access modifiers changed from: private */
    public static int zzY(boolean z10, int i10) {
        return (!z10 || i10 == 1) ? 1 : 2;
    }

    private final long zzZ(zzlg zzlg) {
        if (!zzlg.zzb.zzb()) {
            return zzfk.zzr(zzaa(zzlg));
        }
        zzlg.zza.zzn(zzlg.zzb.zza, this.zzn);
        long j10 = zzlg.zzc;
        if (j10 != C.TIME_UNSET) {
            return zzfk.zzr(j10) + zzfk.zzr(0);
        }
        long j11 = zzlg.zza.zze(zzX(zzlg), this.zza, 0).zzn;
        return zzfk.zzr(0);
    }

    private final long zzaa(zzlg zzlg) {
        long j10;
        if (zzlg.zza.zzo()) {
            return zzfk.zzp(this.zzaf);
        }
        if (zzlg.zzo) {
            j10 = zzlg.zza();
        } else {
            j10 = zzlg.zzr;
        }
        if (zzlg.zzb.zzb()) {
            return j10;
        }
        zzac(zzlg.zza, zzlg.zzb, j10);
        return j10;
    }

    private static long zzab(zzlg zzlg) {
        zzcv zzcv = new zzcv();
        zzct zzct = new zzct();
        zzlg.zza.zzn(zzlg.zzb.zza, zzct);
        long j10 = zzlg.zzc;
        if (j10 != C.TIME_UNSET) {
            return j10;
        }
        long j11 = zzlg.zza.zze(zzct.zzd, zzcv, 0).zzn;
        return 0;
    }

    private final long zzac(zzcw zzcw, zzts zzts, long j10) {
        zzcw.zzn(zzts.zza, this.zzn);
        return j10;
    }

    @Nullable
    private final Pair zzad(zzcw zzcw, int i10, long j10) {
        if (zzcw.zzo()) {
            this.zzae = i10;
            if (j10 == C.TIME_UNSET) {
                j10 = 0;
            }
            this.zzaf = j10;
            return null;
        }
        if (i10 == -1 || i10 >= zzcw.zzc()) {
            i10 = zzcw.zzg(false);
            long j11 = zzcw.zze(i10, this.zza, 0).zzn;
            j10 = zzfk.zzr(0);
        }
        return zzcw.zzl(this.zza, this.zzn, i10, zzfk.zzp(j10));
    }

    private final zzlg zzae(zzlg zzlg, zzcw zzcw, @Nullable Pair pair) {
        boolean z10;
        zzts zzts;
        zzvs zzvs;
        zzxm zzxm;
        List list;
        int i10;
        long j10;
        zzcw zzcw2 = zzcw;
        Pair pair2 = pair;
        if (zzcw.zzo() || pair2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdy.zzd(z10);
        zzcw zzcw3 = zzlg.zza;
        long zzZ2 = zzZ(zzlg);
        zzlg zzh2 = zzlg.zzh(zzcw);
        if (zzcw.zzo()) {
            zzts zzj2 = zzlg.zzj();
            long zzp2 = zzfk.zzp(this.zzaf);
            zzlg zzc2 = zzh2.zzd(zzj2, zzp2, zzp2, zzp2, 0, zzvs.zza, this.zzb, zzfud.zzl()).zzc(zzj2);
            zzc2.zzp = zzc2.zzr;
            return zzc2;
        }
        Object obj = zzh2.zzb.zza;
        int i11 = zzfk.zza;
        boolean z11 = !obj.equals(pair2.first);
        if (z11) {
            zzts = new zzts(pair2.first);
        } else {
            zzts = zzh2.zzb;
        }
        zzts zzts2 = zzts;
        long longValue = ((Long) pair2.second).longValue();
        long zzp3 = zzfk.zzp(zzZ2);
        if (!zzcw3.zzo()) {
            zzcw3.zzn(obj, this.zzn);
        }
        if (z11 || longValue < zzp3) {
            long j11 = longValue;
            zzts zzts3 = zzts2;
            zzdy.zzf(!zzts3.zzb());
            if (z11) {
                zzvs = zzvs.zza;
            } else {
                zzvs = zzh2.zzh;
            }
            zzvs zzvs2 = zzvs;
            if (z11) {
                zzxm = this.zzb;
            } else {
                zzxm = zzh2.zzi;
            }
            zzxm zzxm2 = zzxm;
            if (z11) {
                list = zzfud.zzl();
            } else {
                list = zzh2.zzj;
            }
            zzlg zzc3 = zzh2.zzd(zzts3, j11, j11, j11, 0, zzvs2, zzxm2, list).zzc(zzts3);
            zzc3.zzp = j11;
            return zzc3;
        } else if (i10 == 0) {
            int zza = zzcw2.zza(zzh2.zzk.zza);
            if (zza != -1 && zzcw2.zzd(zza, this.zzn, false).zzd == zzcw2.zzn(zzts2.zza, this.zzn).zzd) {
                return zzh2;
            }
            zzcw2.zzn(zzts2.zza, this.zzn);
            if (zzts2.zzb()) {
                j10 = this.zzn.zzh(zzts2.zzb, zzts2.zzc);
            } else {
                j10 = this.zzn.zze;
            }
            zzlg zzc4 = zzh2.zzd(zzts2, zzh2.zzr, zzh2.zzr, zzh2.zzd, j10 - zzh2.zzr, zzh2.zzh, zzh2.zzi, zzh2.zzj).zzc(zzts2);
            zzc4.zzp = j10;
            return zzc4;
        } else {
            zzts zzts4 = zzts2;
            zzdy.zzf(!zzts4.zzb());
            long max = Math.max(0, zzh2.zzq - (longValue - zzp3));
            long j12 = zzh2.zzp;
            if (zzh2.zzk.equals(zzh2.zzb)) {
                j12 = longValue + max;
            }
            zzlg zzd2 = zzh2.zzd(zzts4, longValue, longValue, longValue, max, zzh2.zzh, zzh2.zzi, zzh2.zzj);
            zzd2.zzp = j12;
            return zzd2;
        }
    }

    private final zzlj zzaf(zzli zzli) {
        int i10;
        int zzX2 = zzX(this.zzad);
        zzkl zzkl = this.zzk;
        zzcw zzcw = this.zzad.zza;
        if (zzX2 == -1) {
            i10 = 0;
        } else {
            i10 = zzX2;
        }
        return new zzlj(zzkl, zzli, zzcw, i10, this.zzu, zzkl.zzb());
    }

    /* access modifiers changed from: private */
    public final void zzag(int i10, int i11) {
        if (i10 != this.zzQ.zzb() || i11 != this.zzQ.zza()) {
            this.zzQ = new zzfc(i10, i11);
            zzep zzep = this.zzl;
            zzep.zzd(24, new zzjj(i10, i11));
            zzep.zzc();
            zzah(2, 14, new zzfc(i10, i11));
        }
    }

    private final void zzah(int i10, int i11, @Nullable Object obj) {
        zzln[] zzlnArr = this.zzh;
        int length = zzlnArr.length;
        for (int i12 = 0; i12 < 2; i12++) {
            zzln zzln = zzlnArr[i12];
            if (zzln.zzb() == i10) {
                zzlj zzaf2 = zzaf(zzln);
                zzaf2.zzf(i11);
                zzaf2.zze(obj);
                zzaf2.zzd();
            }
        }
    }

    /* access modifiers changed from: private */
    public final void zzai() {
        zzah(1, 2, Float.valueOf(this.zzV * this.zzy.zza()));
    }

    /* access modifiers changed from: private */
    public final void zzaj(@Nullable Object obj) {
        ArrayList<zzlj> arrayList = new ArrayList<>();
        zzln[] zzlnArr = this.zzh;
        int length = zzlnArr.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < 2; i10++) {
            zzln zzln = zzlnArr[i10];
            if (zzln.zzb() == 2) {
                zzlj zzaf2 = zzaf(zzln);
                zzaf2.zzf(1);
                zzaf2.zze(obj);
                zzaf2.zzd();
                arrayList.add(zzaf2);
            }
        }
        Object obj2 = this.zzN;
        if (!(obj2 == null || obj2 == obj)) {
            try {
                for (zzlj zzi2 : arrayList) {
                    zzi2.zzi(this.zzB);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z10 = true;
            }
            Object obj3 = this.zzN;
            Surface surface = this.zzO;
            if (obj3 == surface) {
                surface.release();
                this.zzO = null;
            }
        }
        this.zzN = obj;
        if (z10) {
            zzak(zzil.zzd(new zzkm(3), 1003));
        }
    }

    private final void zzak(@Nullable zzil zzil) {
        zzlg zzlg = this.zzad;
        zzlg zzc2 = zzlg.zzc(zzlg.zzb);
        zzc2.zzp = zzc2.zzr;
        zzc2.zzq = 0;
        zzlg zzg2 = zzc2.zzg(1);
        if (zzil != null) {
            zzg2 = zzg2.zzf(zzil);
        }
        this.zzC++;
        this.zzk.zzo();
        zzam(zzg2, 0, 1, false, 5, C.TIME_UNSET, -1, false);
    }

    /* access modifiers changed from: private */
    public final void zzal(boolean z10, int i10, int i11) {
        boolean z11;
        int i12 = 0;
        if (!z10 || i10 == -1) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11 && i10 != 1) {
            i12 = 1;
        }
        zzlg zzlg = this.zzad;
        if (zzlg.zzl != z11 || zzlg.zzm != i12) {
            this.zzC++;
            if (zzlg.zzo) {
                zzlg = zzlg.zzb();
            }
            zzlg zze2 = zzlg.zze(z11, i12);
            this.zzk.zzn(z11, i12);
            zzam(zze2, 0, i11, false, 5, C.TIME_UNSET, -1, false);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:144:0x03ef  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x040a  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0420  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x043d  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x043f  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x0457 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x0461 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x046c A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x047d A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x0489 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x04a0 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x04ac A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:203:0x04c2  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x04d9  */
    /* JADX WARNING: Removed duplicated region for block: B:213:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x024b  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x027e  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0296  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x02a3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzam(com.google.android.gms.internal.ads.zzlg r43, int r44, int r45, boolean r46, int r47, long r48, int r50, boolean r51) {
        /*
            r42 = this;
            r0 = r42
            r1 = r43
            r2 = r47
            com.google.android.gms.internal.ads.zzlg r3 = r0.zzad
            r0.zzad = r1
            com.google.android.gms.internal.ads.zzcw r4 = r3.zza
            com.google.android.gms.internal.ads.zzcw r5 = r1.zza
            boolean r4 = r4.equals(r5)
            r5 = 1
            r4 = r4 ^ r5
            com.google.android.gms.internal.ads.zzcw r6 = r3.zza
            com.google.android.gms.internal.ads.zzcw r7 = r1.zza
            boolean r8 = r7.zzo()
            r10 = 3
            r11 = -1
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            r13 = 0
            r15 = 0
            if (r8 == 0) goto L_0x0036
            boolean r8 = r6.zzo()
            if (r8 == 0) goto L_0x0036
            android.util.Pair r6 = new android.util.Pair
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r6.<init>(r7, r12)
            goto L_0x00c0
        L_0x0036:
            boolean r8 = r7.zzo()
            boolean r9 = r6.zzo()
            if (r8 == r9) goto L_0x004d
            android.util.Pair r6 = new android.util.Pair
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)
            r6.<init>(r7, r8)
            goto L_0x00c0
        L_0x004d:
            com.google.android.gms.internal.ads.zzts r8 = r3.zzb
            java.lang.Object r8 = r8.zza
            com.google.android.gms.internal.ads.zzct r9 = r0.zzn
            com.google.android.gms.internal.ads.zzct r8 = r6.zzn(r8, r9)
            int r8 = r8.zzd
            com.google.android.gms.internal.ads.zzcv r9 = r0.zza
            com.google.android.gms.internal.ads.zzcv r6 = r6.zze(r8, r9, r13)
            java.lang.Object r6 = r6.zzc
            com.google.android.gms.internal.ads.zzts r8 = r1.zzb
            java.lang.Object r8 = r8.zza
            com.google.android.gms.internal.ads.zzct r9 = r0.zzn
            com.google.android.gms.internal.ads.zzct r8 = r7.zzn(r8, r9)
            int r8 = r8.zzd
            com.google.android.gms.internal.ads.zzcv r9 = r0.zza
            com.google.android.gms.internal.ads.zzcv r7 = r7.zze(r8, r9, r13)
            java.lang.Object r7 = r7.zzc
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x009d
            if (r46 == 0) goto L_0x0081
            if (r2 != 0) goto L_0x0081
            r6 = 1
            goto L_0x008a
        L_0x0081:
            if (r46 == 0) goto L_0x0087
            if (r2 != r5) goto L_0x0087
            r6 = 2
            goto L_0x008a
        L_0x0087:
            if (r4 == 0) goto L_0x0097
            r6 = 3
        L_0x008a:
            android.util.Pair r7 = new android.util.Pair
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7.<init>(r8, r6)
            r6 = r7
            goto L_0x00c0
        L_0x0097:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x009d:
            if (r46 == 0) goto L_0x00b9
            if (r2 != 0) goto L_0x00b9
            com.google.android.gms.internal.ads.zzts r6 = r3.zzb
            long r6 = r6.zzd
            com.google.android.gms.internal.ads.zzts r8 = r1.zzb
            long r8 = r8.zzd
            int r16 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r16 >= 0) goto L_0x00b9
            android.util.Pair r6 = new android.util.Pair
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            java.lang.Integer r8 = java.lang.Integer.valueOf(r15)
            r6.<init>(r7, r8)
            goto L_0x00c0
        L_0x00b9:
            android.util.Pair r6 = new android.util.Pair
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r6.<init>(r7, r12)
        L_0x00c0:
            java.lang.Object r7 = r6.first
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            java.lang.Object r6 = r6.second
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            if (r7 == 0) goto L_0x00f9
            com.google.android.gms.internal.ads.zzcw r9 = r1.zza
            boolean r9 = r9.zzo()
            if (r9 != 0) goto L_0x00f3
            com.google.android.gms.internal.ads.zzcw r9 = r1.zza
            com.google.android.gms.internal.ads.zzts r12 = r1.zzb
            java.lang.Object r12 = r12.zza
            com.google.android.gms.internal.ads.zzct r8 = r0.zzn
            com.google.android.gms.internal.ads.zzct r8 = r9.zzn(r12, r8)
            int r8 = r8.zzd
            com.google.android.gms.internal.ads.zzcw r9 = r1.zza
            com.google.android.gms.internal.ads.zzcv r12 = r0.zza
            com.google.android.gms.internal.ads.zzcv r8 = r9.zze(r8, r12, r13)
            com.google.android.gms.internal.ads.zzbp r8 = r8.zze
            goto L_0x00f4
        L_0x00f3:
            r8 = 0
        L_0x00f4:
            com.google.android.gms.internal.ads.zzbv r9 = com.google.android.gms.internal.ads.zzbv.zza
            r0.zzac = r9
            goto L_0x00fa
        L_0x00f9:
            r8 = 0
        L_0x00fa:
            java.util.List r9 = r3.zzj
            java.util.List r12 = r1.zzj
            boolean r9 = r9.equals(r12)
            if (r9 != 0) goto L_0x0134
            com.google.android.gms.internal.ads.zzbv r9 = r0.zzac
            com.google.android.gms.internal.ads.zzbt r9 = r9.zza()
            java.util.List r12 = r1.zzj
            r10 = 0
        L_0x010d:
            int r11 = r12.size()
            if (r10 >= r11) goto L_0x012e
            java.lang.Object r11 = r12.get(r10)
            com.google.android.gms.internal.ads.zzbz r11 = (com.google.android.gms.internal.ads.zzbz) r11
        L_0x0119:
            int r5 = r11.zza()
            if (r15 >= r5) goto L_0x0129
            com.google.android.gms.internal.ads.zzby r5 = r11.zzb(r15)
            r5.zza(r9)
            int r15 = r15 + 1
            goto L_0x0119
        L_0x0129:
            int r10 = r10 + 1
            r5 = 1
            r15 = 0
            goto L_0x010d
        L_0x012e:
            com.google.android.gms.internal.ads.zzbv r5 = r9.zzu()
            r0.zzac = r5
        L_0x0134:
            com.google.android.gms.internal.ads.zzcw r5 = r42.zzn()
            boolean r9 = r5.zzo()
            if (r9 == 0) goto L_0x0141
            com.google.android.gms.internal.ads.zzbv r5 = r0.zzac
            goto L_0x015c
        L_0x0141:
            int r9 = r42.zzd()
            com.google.android.gms.internal.ads.zzcv r10 = r0.zza
            com.google.android.gms.internal.ads.zzcv r5 = r5.zze(r9, r10, r13)
            com.google.android.gms.internal.ads.zzbp r5 = r5.zze
            com.google.android.gms.internal.ads.zzbv r9 = r0.zzac
            com.google.android.gms.internal.ads.zzbt r9 = r9.zza()
            com.google.android.gms.internal.ads.zzbv r5 = r5.zzg
            r9.zzb(r5)
            com.google.android.gms.internal.ads.zzbv r5 = r9.zzu()
        L_0x015c:
            com.google.android.gms.internal.ads.zzbv r9 = r0.zzI
            boolean r9 = r5.equals(r9)
            r10 = 1
            r9 = r9 ^ r10
            r0.zzI = r5
            boolean r5 = r3.zzl
            boolean r10 = r1.zzl
            if (r5 == r10) goto L_0x016e
            r10 = 1
            goto L_0x016f
        L_0x016e:
            r10 = 0
        L_0x016f:
            int r5 = r3.zze
            int r11 = r1.zze
            if (r5 == r11) goto L_0x0177
            r5 = 1
            goto L_0x0178
        L_0x0177:
            r5 = 0
        L_0x0178:
            if (r5 != 0) goto L_0x017c
            if (r10 == 0) goto L_0x017f
        L_0x017c:
            r42.zzan()
        L_0x017f:
            boolean r11 = r3.zzg
            boolean r12 = r1.zzg
            if (r11 == r12) goto L_0x0187
            r11 = 1
            goto L_0x0188
        L_0x0187:
            r11 = 0
        L_0x0188:
            if (r4 == 0) goto L_0x0197
            com.google.android.gms.internal.ads.zzep r4 = r0.zzl
            com.google.android.gms.internal.ads.zzjl r12 = new com.google.android.gms.internal.ads.zzjl
            r15 = r44
            r12.<init>(r1, r15)
            r15 = 0
            r4.zzd(r15, r12)
        L_0x0197:
            if (r46 == 0) goto L_0x02c5
            com.google.android.gms.internal.ads.zzct r12 = new com.google.android.gms.internal.ads.zzct
            r12.<init>()
            com.google.android.gms.internal.ads.zzcw r15 = r3.zza
            boolean r15 = r15.zzo()
            if (r15 != 0) goto L_0x01d8
            com.google.android.gms.internal.ads.zzts r15 = r3.zzb
            java.lang.Object r15 = r15.zza
            com.google.android.gms.internal.ads.zzcw r4 = r3.zza
            r4.zzn(r15, r12)
            int r4 = r12.zzd
            com.google.android.gms.internal.ads.zzcw r13 = r3.zza
            int r13 = r13.zza(r15)
            com.google.android.gms.internal.ads.zzcw r14 = r3.zza
            r46 = r13
            com.google.android.gms.internal.ads.zzcv r13 = r0.zza
            r18 = r10
            r19 = r11
            r10 = 0
            com.google.android.gms.internal.ads.zzcv r13 = r14.zze(r4, r13, r10)
            java.lang.Object r10 = r13.zzc
            com.google.android.gms.internal.ads.zzcv r11 = r0.zza
            com.google.android.gms.internal.ads.zzbp r11 = r11.zze
            r25 = r46
            r22 = r4
            r21 = r10
            r23 = r11
            r24 = r15
            goto L_0x01e6
        L_0x01d8:
            r18 = r10
            r19 = r11
            r22 = r50
            r21 = 0
            r23 = 0
            r24 = 0
            r25 = -1
        L_0x01e6:
            if (r2 != 0) goto L_0x0210
            com.google.android.gms.internal.ads.zzts r4 = r3.zzb
            boolean r4 = r4.zzb()
            if (r4 == 0) goto L_0x01ff
            com.google.android.gms.internal.ads.zzts r4 = r3.zzb
            int r10 = r4.zzb
            int r4 = r4.zzc
            long r10 = r12.zzh(r10, r4)
            long r12 = zzab(r3)
            goto L_0x0222
        L_0x01ff:
            com.google.android.gms.internal.ads.zzts r4 = r3.zzb
            int r4 = r4.zze
            r10 = -1
            if (r4 == r10) goto L_0x020d
            com.google.android.gms.internal.ads.zzlg r4 = r0.zzad
            long r10 = zzab(r4)
            goto L_0x0221
        L_0x020d:
            long r10 = r12.zze
            goto L_0x0221
        L_0x0210:
            com.google.android.gms.internal.ads.zzts r4 = r3.zzb
            boolean r4 = r4.zzb()
            if (r4 == 0) goto L_0x021f
            long r10 = r3.zzr
            long r12 = zzab(r3)
            goto L_0x0222
        L_0x021f:
            long r10 = r3.zzr
        L_0x0221:
            r12 = r10
        L_0x0222:
            com.google.android.gms.internal.ads.zzco r4 = new com.google.android.gms.internal.ads.zzco
            int r14 = com.google.android.gms.internal.ads.zzfk.zza
            com.google.android.gms.internal.ads.zzts r14 = r3.zzb
            int r15 = r14.zzb
            int r14 = r14.zzc
            long r26 = com.google.android.gms.internal.ads.zzfk.zzr(r10)
            long r28 = com.google.android.gms.internal.ads.zzfk.zzr(r12)
            r20 = r4
            r30 = r15
            r31 = r14
            r20.<init>(r21, r22, r23, r24, r25, r26, r28, r30, r31)
            int r10 = r42.zzd()
            com.google.android.gms.internal.ads.zzlg r11 = r0.zzad
            com.google.android.gms.internal.ads.zzcw r11 = r11.zza
            boolean r11 = r11.zzo()
            if (r11 != 0) goto L_0x027e
            com.google.android.gms.internal.ads.zzlg r11 = r0.zzad
            com.google.android.gms.internal.ads.zzts r12 = r11.zzb
            java.lang.Object r12 = r12.zza
            com.google.android.gms.internal.ads.zzcw r11 = r11.zza
            com.google.android.gms.internal.ads.zzct r13 = r0.zzn
            r11.zzn(r12, r13)
            com.google.android.gms.internal.ads.zzlg r11 = r0.zzad
            com.google.android.gms.internal.ads.zzcw r11 = r11.zza
            int r11 = r11.zza(r12)
            com.google.android.gms.internal.ads.zzlg r13 = r0.zzad
            com.google.android.gms.internal.ads.zzcw r13 = r13.zza
            com.google.android.gms.internal.ads.zzcv r14 = r0.zza
            r46 = r11
            r15 = r12
            r11 = 0
            com.google.android.gms.internal.ads.zzcv r13 = r13.zze(r10, r14, r11)
            java.lang.Object r11 = r13.zzc
            com.google.android.gms.internal.ads.zzcv r12 = r0.zza
            com.google.android.gms.internal.ads.zzbp r12 = r12.zze
            r35 = r46
            r31 = r11
            r33 = r12
            r34 = r15
            goto L_0x0286
        L_0x027e:
            r31 = 0
            r33 = 0
            r34 = 0
            r35 = -1
        L_0x0286:
            long r36 = com.google.android.gms.internal.ads.zzfk.zzr(r48)
            com.google.android.gms.internal.ads.zzco r11 = new com.google.android.gms.internal.ads.zzco
            com.google.android.gms.internal.ads.zzlg r12 = r0.zzad
            com.google.android.gms.internal.ads.zzts r12 = r12.zzb
            boolean r12 = r12.zzb()
            if (r12 == 0) goto L_0x02a3
            com.google.android.gms.internal.ads.zzlg r12 = r0.zzad
            long r12 = zzab(r12)
            long r12 = com.google.android.gms.internal.ads.zzfk.zzr(r12)
            r38 = r12
            goto L_0x02a5
        L_0x02a3:
            r38 = r36
        L_0x02a5:
            com.google.android.gms.internal.ads.zzlg r12 = r0.zzad
            com.google.android.gms.internal.ads.zzts r12 = r12.zzb
            int r13 = r12.zzb
            int r12 = r12.zzc
            r30 = r11
            r32 = r10
            r40 = r13
            r41 = r12
            r30.<init>(r31, r32, r33, r34, r35, r36, r38, r40, r41)
            com.google.android.gms.internal.ads.zzep r10 = r0.zzl
            com.google.android.gms.internal.ads.zzjq r12 = new com.google.android.gms.internal.ads.zzjq
            r12.<init>(r2, r4, r11)
            r2 = 11
            r10.zzd(r2, r12)
            goto L_0x02c9
        L_0x02c5:
            r18 = r10
            r19 = r11
        L_0x02c9:
            if (r7 == 0) goto L_0x02d7
            com.google.android.gms.internal.ads.zzep r2 = r0.zzl
            com.google.android.gms.internal.ads.zzjr r4 = new com.google.android.gms.internal.ads.zzjr
            r4.<init>(r8, r6)
            r10 = 1
            r2.zzd(r10, r4)
            goto L_0x02d8
        L_0x02d7:
            r10 = 1
        L_0x02d8:
            com.google.android.gms.internal.ads.zzil r2 = r3.zzf
            com.google.android.gms.internal.ads.zzil r4 = r1.zzf
            r6 = 10
            if (r2 == r4) goto L_0x02f8
            com.google.android.gms.internal.ads.zzep r2 = r0.zzl
            com.google.android.gms.internal.ads.zzix r4 = new com.google.android.gms.internal.ads.zzix
            r4.<init>(r1)
            r2.zzd(r6, r4)
            com.google.android.gms.internal.ads.zzil r2 = r1.zzf
            if (r2 == 0) goto L_0x02f8
            com.google.android.gms.internal.ads.zzep r2 = r0.zzl
            com.google.android.gms.internal.ads.zziy r4 = new com.google.android.gms.internal.ads.zziy
            r4.<init>(r1)
            r2.zzd(r6, r4)
        L_0x02f8:
            com.google.android.gms.internal.ads.zzxm r2 = r3.zzi
            com.google.android.gms.internal.ads.zzxm r4 = r1.zzi
            if (r2 == r4) goto L_0x0310
            com.google.android.gms.internal.ads.zzxl r2 = r0.zzi
            java.lang.Object r4 = r4.zze
            r2.zzp(r4)
            com.google.android.gms.internal.ads.zzep r2 = r0.zzl
            com.google.android.gms.internal.ads.zziz r4 = new com.google.android.gms.internal.ads.zziz
            r4.<init>(r1)
            r7 = 2
            r2.zzd(r7, r4)
        L_0x0310:
            if (r9 == 0) goto L_0x0320
            com.google.android.gms.internal.ads.zzbv r2 = r0.zzI
            com.google.android.gms.internal.ads.zzep r4 = r0.zzl
            r7 = 14
            com.google.android.gms.internal.ads.zzja r8 = new com.google.android.gms.internal.ads.zzja
            r8.<init>(r2)
            r4.zzd(r7, r8)
        L_0x0320:
            if (r19 == 0) goto L_0x032d
            com.google.android.gms.internal.ads.zzep r2 = r0.zzl
            com.google.android.gms.internal.ads.zzjb r4 = new com.google.android.gms.internal.ads.zzjb
            r4.<init>(r1)
            r7 = 3
            r2.zzd(r7, r4)
        L_0x032d:
            if (r5 != 0) goto L_0x0331
            if (r18 == 0) goto L_0x033c
        L_0x0331:
            com.google.android.gms.internal.ads.zzep r2 = r0.zzl
            com.google.android.gms.internal.ads.zzjc r4 = new com.google.android.gms.internal.ads.zzjc
            r4.<init>(r1)
            r7 = -1
            r2.zzd(r7, r4)
        L_0x033c:
            r2 = 4
            if (r5 == 0) goto L_0x0349
            com.google.android.gms.internal.ads.zzep r4 = r0.zzl
            com.google.android.gms.internal.ads.zzjd r5 = new com.google.android.gms.internal.ads.zzjd
            r5.<init>(r1)
            r4.zzd(r2, r5)
        L_0x0349:
            r4 = 5
            if (r18 == 0) goto L_0x0358
            com.google.android.gms.internal.ads.zzep r5 = r0.zzl
            com.google.android.gms.internal.ads.zzjm r7 = new com.google.android.gms.internal.ads.zzjm
            r8 = r45
            r7.<init>(r1, r8)
            r5.zzd(r4, r7)
        L_0x0358:
            int r5 = r3.zzm
            int r7 = r1.zzm
            r8 = 6
            if (r5 == r7) goto L_0x0369
            com.google.android.gms.internal.ads.zzep r5 = r0.zzl
            com.google.android.gms.internal.ads.zzjn r7 = new com.google.android.gms.internal.ads.zzjn
            r7.<init>(r1)
            r5.zzd(r8, r7)
        L_0x0369:
            boolean r5 = r3.zzk()
            boolean r7 = r43.zzk()
            r9 = 7
            if (r5 == r7) goto L_0x037e
            com.google.android.gms.internal.ads.zzep r5 = r0.zzl
            com.google.android.gms.internal.ads.zzjo r7 = new com.google.android.gms.internal.ads.zzjo
            r7.<init>(r1)
            r5.zzd(r9, r7)
        L_0x037e:
            com.google.android.gms.internal.ads.zzch r5 = r3.zzn
            com.google.android.gms.internal.ads.zzch r7 = r1.zzn
            boolean r5 = r5.equals(r7)
            r7 = 12
            if (r5 != 0) goto L_0x0394
            com.google.android.gms.internal.ads.zzep r5 = r0.zzl
            com.google.android.gms.internal.ads.zzjp r11 = new com.google.android.gms.internal.ads.zzjp
            r11.<init>(r1)
            r5.zzd(r7, r11)
        L_0x0394:
            com.google.android.gms.internal.ads.zzcl r5 = r0.zzH
            com.google.android.gms.internal.ads.zzcp r11 = r0.zzg
            com.google.android.gms.internal.ads.zzcl r12 = r0.zzc
            int r13 = com.google.android.gms.internal.ads.zzfk.zza
            boolean r13 = r11.zzx()
            r14 = r11
            com.google.android.gms.internal.ads.zzm r14 = (com.google.android.gms.internal.ads.zzm) r14
            com.google.android.gms.internal.ads.zzcw r15 = r14.zzn()
            boolean r16 = r15.zzo()
            if (r16 != 0) goto L_0x03bf
            int r10 = r14.zzd()
            com.google.android.gms.internal.ads.zzcv r7 = r14.zza
            r8 = 0
            com.google.android.gms.internal.ads.zzcv r7 = r15.zze(r10, r7, r8)
            boolean r7 = r7.zzi
            if (r7 == 0) goto L_0x03bf
            r10 = 1
            goto L_0x03c0
        L_0x03bf:
            r10 = 0
        L_0x03c0:
            com.google.android.gms.internal.ads.zzcw r7 = r14.zzn()
            boolean r8 = r7.zzo()
            if (r8 == 0) goto L_0x03cf
            r8 = -1
            r9 = 0
        L_0x03cc:
            r17 = 0
            goto L_0x03e3
        L_0x03cf:
            int r8 = r14.zzd()
            r14.zzh()
            r14.zzw()
            r9 = 0
            int r7 = r7.zzk(r8, r9, r9)
            r8 = -1
            if (r7 == r8) goto L_0x03cc
            r17 = 1
        L_0x03e3:
            com.google.android.gms.internal.ads.zzcw r7 = r14.zzn()
            boolean r15 = r7.zzo()
            if (r15 == 0) goto L_0x03ef
        L_0x03ed:
            r7 = 0
            goto L_0x0400
        L_0x03ef:
            int r15 = r14.zzd()
            r14.zzh()
            r14.zzw()
            int r7 = r7.zzj(r15, r9, r9)
            if (r7 == r8) goto L_0x03ed
            r7 = 1
        L_0x0400:
            com.google.android.gms.internal.ads.zzcw r8 = r14.zzn()
            boolean r15 = r8.zzo()
            if (r15 != 0) goto L_0x0420
            int r15 = r14.zzd()
            com.google.android.gms.internal.ads.zzcv r9 = r14.zza
            r49 = r7
            r6 = 0
            com.google.android.gms.internal.ads.zzcv r8 = r8.zze(r15, r9, r6)
            boolean r8 = r8.zzb()
            if (r8 == 0) goto L_0x0424
            r8 = 1
            goto L_0x0425
        L_0x0420:
            r49 = r7
            r6 = 0
        L_0x0424:
            r8 = 0
        L_0x0425:
            com.google.android.gms.internal.ads.zzcw r9 = r14.zzn()
            boolean r15 = r9.zzo()
            if (r15 != 0) goto L_0x043f
            int r15 = r14.zzd()
            com.google.android.gms.internal.ads.zzcv r14 = r14.zza
            com.google.android.gms.internal.ads.zzcv r6 = r9.zze(r15, r14, r6)
            boolean r6 = r6.zzj
            if (r6 == 0) goto L_0x043f
            r6 = 1
            goto L_0x0440
        L_0x043f:
            r6 = 0
        L_0x0440:
            com.google.android.gms.internal.ads.zzcw r7 = r11.zzn()
            boolean r7 = r7.zzo()
            com.google.android.gms.internal.ads.zzcj r9 = new com.google.android.gms.internal.ads.zzcj
            r9.<init>()
            r9.zzb(r12)
            r11 = r13 ^ 1
            r9.zzd(r2, r11)
            if (r10 == 0) goto L_0x045b
            if (r13 != 0) goto L_0x045b
            r2 = 1
            goto L_0x045c
        L_0x045b:
            r2 = 0
        L_0x045c:
            r9.zzd(r4, r2)
            if (r17 == 0) goto L_0x0465
            if (r13 != 0) goto L_0x0465
            r2 = 1
            goto L_0x0466
        L_0x0465:
            r2 = 0
        L_0x0466:
            r4 = 6
            r9.zzd(r4, r2)
            if (r7 != 0) goto L_0x0476
            if (r17 != 0) goto L_0x0472
            if (r8 == 0) goto L_0x0472
            if (r10 == 0) goto L_0x0476
        L_0x0472:
            if (r13 != 0) goto L_0x0476
            r2 = 1
            goto L_0x0477
        L_0x0476:
            r2 = 0
        L_0x0477:
            r4 = 7
            r9.zzd(r4, r2)
            if (r49 == 0) goto L_0x0481
            if (r13 != 0) goto L_0x0481
            r2 = 1
            goto L_0x0482
        L_0x0481:
            r2 = 0
        L_0x0482:
            r4 = 8
            r9.zzd(r4, r2)
            if (r7 != 0) goto L_0x0493
            if (r49 != 0) goto L_0x048f
            if (r8 == 0) goto L_0x0493
            if (r6 == 0) goto L_0x0493
        L_0x048f:
            if (r13 != 0) goto L_0x0493
            r2 = 1
            goto L_0x0494
        L_0x0493:
            r2 = 0
        L_0x0494:
            r4 = 9
            r9.zzd(r4, r2)
            r2 = 10
            r9.zzd(r2, r11)
            if (r10 == 0) goto L_0x04a4
            if (r13 != 0) goto L_0x04a4
            r2 = 1
            goto L_0x04a5
        L_0x04a4:
            r2 = 0
        L_0x04a5:
            r4 = 11
            r9.zzd(r4, r2)
            if (r10 == 0) goto L_0x04b0
            if (r13 != 0) goto L_0x04b0
            r2 = 1
            goto L_0x04b1
        L_0x04b0:
            r2 = 0
        L_0x04b1:
            r4 = 12
            r9.zzd(r4, r2)
            com.google.android.gms.internal.ads.zzcl r2 = r9.zze()
            r0.zzH = r2
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L_0x04ce
            com.google.android.gms.internal.ads.zzep r2 = r0.zzl
            r4 = 13
            com.google.android.gms.internal.ads.zzje r5 = new com.google.android.gms.internal.ads.zzje
            r5.<init>(r0)
            r2.zzd(r4, r5)
        L_0x04ce:
            com.google.android.gms.internal.ads.zzep r2 = r0.zzl
            r2.zzc()
            boolean r2 = r3.zzo
            boolean r3 = r1.zzo
            if (r2 == r3) goto L_0x04f1
            java.util.concurrent.CopyOnWriteArraySet r2 = r0.zzm
            java.util.Iterator r2 = r2.iterator()
        L_0x04df:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x04f1
            java.lang.Object r3 = r2.next()
            com.google.android.gms.internal.ads.zzim r3 = (com.google.android.gms.internal.ads.zzim) r3
            boolean r4 = r1.zzo
            r3.zza(r4)
            goto L_0x04df
        L_0x04f1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzkb.zzam(com.google.android.gms.internal.ads.zzlg, int, int, boolean, int, long, int, boolean):void");
    }

    /* access modifiers changed from: private */
    public final void zzan() {
        int zzf2 = zzf();
        if (zzf2 == 2 || zzf2 == 3) {
            zzao();
            boolean z10 = this.zzad.zzo;
            zzv();
            zzv();
        }
    }

    private final void zzao() {
        IllegalStateException illegalStateException;
        this.zze.zzb();
        if (Thread.currentThread() != this.zzs.getThread()) {
            String format = String.format(Locale.US, "Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", new Object[]{Thread.currentThread().getName(), this.zzs.getThread().getName()});
            if (!this.zzY) {
                if (this.zzZ) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                zzes.zzg("ExoPlayerImpl", format, illegalStateException);
                this.zzZ = true;
                return;
            }
            throw new IllegalStateException(format);
        }
    }

    public final void zzA(zzma zzma) {
        zzao();
        this.zzr.zzO(zzma);
    }

    public final void zzB(zztu zztu) {
        boolean z10;
        zzao();
        List singletonList = Collections.singletonList(zztu);
        zzao();
        zzao();
        zzX(this.zzad);
        zzk();
        this.zzC++;
        if (!this.zzo.isEmpty()) {
            int size = this.zzo.size();
            for (int i10 = size - 1; i10 >= 0; i10--) {
                this.zzo.remove(i10);
            }
            this.zzah = this.zzah.zzh(0, size);
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < singletonList.size(); i11++) {
            zzld zzld = new zzld((zztu) singletonList.get(i11), this.zzp);
            arrayList.add(zzld);
            this.zzo.add(i11, new zzka(zzld.zzb, zzld.zza));
        }
        this.zzah = this.zzah.zzg(0, arrayList.size());
        zzll zzll = new zzll(this.zzo, this.zzah);
        if (zzll.zzo() || zzll.zzc() >= 0) {
            int zzg2 = zzll.zzg(false);
            zzlg zzae2 = zzae(this.zzad, zzll, zzad(zzll, zzg2, C.TIME_UNSET));
            int i12 = zzae2.zze;
            if (!(zzg2 == -1 || i12 == 1)) {
                i12 = (zzll.zzo() || zzg2 >= zzll.zzc()) ? 4 : 2;
            }
            zzlg zzg3 = zzae2.zzg(i12);
            this.zzk.zzq(arrayList, zzg2, zzfk.zzp(C.TIME_UNSET), this.zzah);
            if (this.zzad.zzb.zza.equals(zzg3.zzb.zza) || this.zzad.zza.zzo()) {
                z10 = false;
            } else {
                z10 = true;
            }
            zzam(zzg3, 0, 1, z10, 4, zzaa(zzg3), -1, false);
            return;
        }
        throw new zzan(zzll, -1, C.TIME_UNSET);
    }

    @Nullable
    public final zzil zzE() {
        zzao();
        return this.zzad.zzf;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzT(zzkj zzkj) {
        long j10;
        boolean z10;
        boolean z11;
        int i10 = this.zzC - zzkj.zzb;
        this.zzC = i10;
        boolean z12 = true;
        if (zzkj.zzc) {
            this.zzD = zzkj.zzd;
            this.zzE = true;
        }
        if (zzkj.zze) {
            this.zzF = zzkj.zzf;
        }
        if (i10 == 0) {
            zzcw zzcw = zzkj.zza.zza;
            if (!this.zzad.zza.zzo() && zzcw.zzo()) {
                this.zzae = -1;
                this.zzaf = 0;
            }
            if (!zzcw.zzo()) {
                List zzw2 = ((zzll) zzcw).zzw();
                if (zzw2.size() == this.zzo.size()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zzdy.zzf(z11);
                for (int i11 = 0; i11 < zzw2.size(); i11++) {
                    ((zzka) this.zzo.get(i11)).zzc((zzcw) zzw2.get(i11));
                }
            }
            if (this.zzE) {
                if (zzkj.zza.zzb.equals(this.zzad.zzb) && zzkj.zza.zzd == this.zzad.zzr) {
                    z12 = false;
                }
                if (!z12) {
                    j10 = -9223372036854775807L;
                } else if (zzcw.zzo() || zzkj.zza.zzb.zzb()) {
                    j10 = zzkj.zza.zzd;
                } else {
                    zzlg zzlg = zzkj.zza;
                    zzts zzts = zzlg.zzb;
                    j10 = zzlg.zzd;
                    zzac(zzcw, zzts, j10);
                }
                z10 = z12;
            } else {
                j10 = -9223372036854775807L;
                z10 = false;
            }
            this.zzE = false;
            zzam(zzkj.zza, 1, this.zzF, z10, this.zzD, j10, -1, false);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzU(zzkj zzkj) {
        this.zzj.zzh(new zzjh(this, zzkj));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzV(zzcm zzcm) {
        zzcm.zza(this.zzH);
    }

    public final void zza(int i10, long j10, int i11, boolean z10) {
        boolean z11;
        zzao();
        if (i10 >= 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        zzdy.zzd(z11);
        this.zzr.zzu();
        zzcw zzcw = this.zzad.zza;
        if (zzcw.zzo() || i10 < zzcw.zzc()) {
            this.zzC++;
            if (zzx()) {
                zzes.zzf("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                zzkj zzkj = new zzkj(this.zzad);
                zzkj.zza(1);
                this.zzag.zza.zzU(zzkj);
                return;
            }
            zzlg zzlg = this.zzad;
            int i12 = zzlg.zze;
            if (i12 == 3 || (i12 == 4 && !zzcw.zzo())) {
                zzlg = this.zzad.zzg(2);
            }
            int zzd2 = zzd();
            zzlg zzae2 = zzae(zzlg, zzcw, zzad(zzcw, i10, j10));
            this.zzk.zzl(zzcw, i10, zzfk.zzp(j10));
            zzam(zzae2, 0, 1, true, 1, zzaa(zzae2), zzd2, false);
        }
    }

    public final int zzb() {
        zzao();
        if (zzx()) {
            return this.zzad.zzb.zzb;
        }
        return -1;
    }

    public final int zzc() {
        zzao();
        if (zzx()) {
            return this.zzad.zzb.zzc;
        }
        return -1;
    }

    public final int zzd() {
        zzao();
        int zzX2 = zzX(this.zzad);
        if (zzX2 == -1) {
            return 0;
        }
        return zzX2;
    }

    public final int zze() {
        zzao();
        if (this.zzad.zza.zzo()) {
            return 0;
        }
        zzlg zzlg = this.zzad;
        return zzlg.zza.zza(zzlg.zzb.zza);
    }

    public final int zzf() {
        zzao();
        return this.zzad.zze;
    }

    public final int zzg() {
        zzao();
        return this.zzad.zzm;
    }

    public final int zzh() {
        zzao();
        return 0;
    }

    public final long zzi() {
        zzao();
        if (zzx()) {
            zzlg zzlg = this.zzad;
            if (zzlg.zzk.equals(zzlg.zzb)) {
                return zzfk.zzr(this.zzad.zzp);
            }
            return zzl();
        }
        zzao();
        if (this.zzad.zza.zzo()) {
            return this.zzaf;
        }
        zzlg zzlg2 = this.zzad;
        long j10 = 0;
        if (zzlg2.zzk.zzd != zzlg2.zzb.zzd) {
            return zzfk.zzr(zzlg2.zza.zze(zzd(), this.zza, 0).zzo);
        }
        long j11 = zzlg2.zzp;
        if (this.zzad.zzk.zzb()) {
            zzlg zzlg3 = this.zzad;
            zzlg3.zza.zzn(zzlg3.zzk.zza, this.zzn).zzi(this.zzad.zzk.zzb);
        } else {
            j10 = j11;
        }
        zzlg zzlg4 = this.zzad;
        zzac(zzlg4.zza, zzlg4.zzk, j10);
        return zzfk.zzr(j10);
    }

    public final long zzj() {
        zzao();
        return zzZ(this.zzad);
    }

    public final long zzk() {
        zzao();
        return zzfk.zzr(zzaa(this.zzad));
    }

    public final long zzl() {
        zzao();
        if (!zzx()) {
            zzcw zzn2 = zzn();
            if (zzn2.zzo()) {
                return C.TIME_UNSET;
            }
            return zzfk.zzr(zzn2.zze(zzd(), this.zza, 0).zzo);
        }
        zzlg zzlg = this.zzad;
        zzts zzts = zzlg.zzb;
        zzlg.zza.zzn(zzts.zza, this.zzn);
        return zzfk.zzr(this.zzn.zzh(zzts.zzb, zzts.zzc));
    }

    public final long zzm() {
        zzao();
        return zzfk.zzr(this.zzad.zzq);
    }

    public final zzcw zzn() {
        zzao();
        return this.zzad.zza;
    }

    public final zzdh zzo() {
        zzao();
        return this.zzad.zzi.zzd;
    }

    public final void zzp() {
        zzao();
        boolean zzv2 = zzv();
        int i10 = 2;
        int zzb2 = this.zzy.zzb(zzv2, 2);
        zzal(zzv2, zzb2, zzY(zzv2, zzb2));
        zzlg zzlg = this.zzad;
        if (zzlg.zze == 1) {
            zzlg zzf2 = zzlg.zzf((zzil) null);
            if (true == zzf2.zza.zzo()) {
                i10 = 4;
            }
            zzlg zzg2 = zzf2.zzg(i10);
            this.zzC++;
            this.zzk.zzk();
            zzam(zzg2, 1, 1, false, 5, C.TIME_UNSET, -1, false);
        }
    }

    public final void zzq() {
        AudioTrack audioTrack;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = zzfk.zze;
        String zza = zzbq.zza();
        zzes.zze("ExoPlayerImpl", "Release " + hexString + " [AndroidXMedia3/1.1.0] [" + str + "] [" + zza + "]");
        zzao();
        if (zzfk.zza < 21 && (audioTrack = this.zzM) != null) {
            audioTrack.release();
            this.zzM = null;
        }
        this.zzy.zzd();
        if (!this.zzk.zzp()) {
            zzep zzep = this.zzl;
            zzep.zzd(10, zzji.zza);
            zzep.zzc();
        }
        this.zzl.zze();
        this.zzj.zze((Object) null);
        this.zzt.zzf(this.zzr);
        zzlg zzlg = this.zzad;
        if (zzlg.zzo) {
            this.zzad = zzlg.zzb();
        }
        zzlg zzg2 = this.zzad.zzg(1);
        this.zzad = zzg2;
        zzlg zzc2 = zzg2.zzc(zzg2.zzb);
        this.zzad = zzc2;
        zzc2.zzp = zzc2.zzr;
        this.zzad.zzq = 0;
        this.zzr.zzN();
        this.zzi.zzi();
        Surface surface = this.zzO;
        if (surface != null) {
            surface.release();
            this.zzO = null;
        }
        this.zzX = zzdx.zza;
    }

    public final void zzr(boolean z10) {
        zzao();
        int zzb2 = this.zzy.zzb(z10, zzf());
        zzal(z10, zzb2, zzY(z10, zzb2));
    }

    public final void zzs(@Nullable Surface surface) {
        int i10;
        zzao();
        zzaj(surface);
        if (surface == null) {
            i10 = 0;
        } else {
            i10 = -1;
        }
        zzag(i10, i10);
    }

    public final void zzt(float f10) {
        zzao();
        float max = Math.max(0.0f, Math.min(f10, 1.0f));
        if (this.zzV != max) {
            this.zzV = max;
            zzai();
            zzep zzep = this.zzl;
            zzep.zzd(22, new zzjk(max));
            zzep.zzc();
        }
    }

    public final void zzu() {
        zzao();
        this.zzy.zzb(zzv(), 1);
        zzak((zzil) null);
        this.zzX = new zzdx(zzfud.zzl(), this.zzad.zzr);
    }

    public final boolean zzv() {
        zzao();
        return this.zzad.zzl;
    }

    public final boolean zzw() {
        zzao();
        return false;
    }

    public final boolean zzx() {
        zzao();
        return this.zzad.zzb.zzb();
    }

    public final int zzy() {
        zzao();
        int length = this.zzh.length;
        return 2;
    }

    public final void zzz(zzma zzma) {
        this.zzr.zzt(zzma);
    }
}

package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import java.lang.reflect.Method;
import org.bouncycastle.asn1.cmc.BodyPartID;

final class zzpi {
    private long zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private boolean zzE;
    private long zzF;
    private long zzG;
    private boolean zzH;
    private long zzI;
    private zzdz zzJ;
    private final zzph zza;
    private final long[] zzb;
    @Nullable
    private AudioTrack zzc;
    private int zzd;
    private int zze;
    @Nullable
    private zzpg zzf;
    private int zzg;
    private boolean zzh;
    private long zzi;
    private float zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    @Nullable
    private Method zzn;
    private long zzo;
    private boolean zzp;
    private boolean zzq;
    private long zzr;
    private long zzs;
    private long zzt;
    private long zzu;
    private long zzv;
    private int zzw;
    private int zzx;
    private long zzy;
    private long zzz;

    public zzpi(zzph zzph) {
        this.zza = zzph;
        int i10 = zzfk.zza;
        try {
            this.zzn = AudioTrack.class.getMethod("getLatency", (Class[]) null);
        } catch (NoSuchMethodException unused) {
        }
        this.zzb = new long[10];
        this.zzJ = zzdz.zza;
    }

    private final long zzm(long j10) {
        return (j10 * ((long) this.zzg)) / 1000000;
    }

    private final long zzn(long j10) {
        return (j10 * 1000000) / ((long) this.zzg);
    }

    private final long zzo() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzy != C.TIME_UNSET) {
            return Math.min(this.zzB, this.zzA + zzm(zzfk.zzn(zzfk.zzp(elapsedRealtime) - this.zzy, this.zzj)));
        }
        if (elapsedRealtime - this.zzs >= 5) {
            AudioTrack audioTrack = this.zzc;
            audioTrack.getClass();
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = (long) audioTrack.getPlaybackHeadPosition();
                boolean z10 = this.zzh;
                long j10 = playbackHeadPosition & BodyPartID.bodyIdMax;
                long j11 = 0;
                if (z10) {
                    if (playState == 2) {
                        if (j10 == 0) {
                            this.zzv = this.zzt;
                        }
                        playState = 2;
                    }
                    j10 += this.zzv;
                }
                if (zzfk.zza <= 29) {
                    if (j10 != 0) {
                        j11 = j10;
                    } else if (this.zzt > 0 && playState == 3) {
                        if (this.zzz == C.TIME_UNSET) {
                            this.zzz = elapsedRealtime;
                        }
                    }
                    this.zzz = C.TIME_UNSET;
                    j10 = j11;
                }
                if (this.zzt > j10) {
                    this.zzu++;
                }
                this.zzt = j10;
            }
            this.zzs = elapsedRealtime;
        }
        return this.zzt + this.zzI + (this.zzu << 32);
    }

    private final void zzp() {
        this.zzl = 0;
        this.zzx = 0;
        this.zzw = 0;
        this.zzm = 0;
        this.zzD = 0;
        this.zzG = 0;
        this.zzk = false;
    }

    public final int zza(long j10) {
        return this.zze - ((int) (j10 - (zzo() * ((long) this.zzd))));
    }

    public final long zzb(boolean z10) {
        long j10;
        Method method;
        zzpi zzpi = this;
        AudioTrack audioTrack = zzpi.zzc;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 3) {
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - zzpi.zzm >= 30000) {
                long zzn2 = zzpi.zzn(zzo());
                if (zzn2 != 0) {
                    zzpi.zzb[zzpi.zzw] = zzfk.zzo(zzn2, zzpi.zzj) - nanoTime;
                    zzpi.zzw = (zzpi.zzw + 1) % 10;
                    int i10 = zzpi.zzx;
                    if (i10 < 10) {
                        zzpi.zzx = i10 + 1;
                    }
                    zzpi.zzm = nanoTime;
                    zzpi.zzl = 0;
                    int i11 = 0;
                    while (true) {
                        int i12 = zzpi.zzx;
                        if (i11 >= i12) {
                            break;
                        }
                        zzpi.zzl += zzpi.zzb[i11] / ((long) i12);
                        i11++;
                    }
                }
            }
            if (!zzpi.zzh) {
                zzpg zzpg = zzpi.zzf;
                zzpg.getClass();
                if (zzpg.zzg(nanoTime)) {
                    long zzb2 = zzpg.zzb();
                    long zza2 = zzpg.zza();
                    long zzn3 = zzpi.zzn(zzo());
                    if (Math.abs(zzb2 - nanoTime) > DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) {
                        zzpz zzpz = (zzpz) zzpi.zza;
                        zzes.zzf("DefaultAudioSink", "Spurious audio timestamp (system clock mismatch): " + zza2 + ", " + zzb2 + ", " + nanoTime + ", " + zzn3 + ", " + zzpz.zza.zzG() + ", " + zzpz.zza.zzH());
                        zzpg.zzd();
                    } else {
                        zzpg zzpg2 = zzpg;
                        if (Math.abs(zzpi.zzn(zza2) - zzn3) > DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) {
                            zzpz zzpz2 = (zzpz) zzpi.zza;
                            zzes.zzf("DefaultAudioSink", "Spurious audio timestamp (frame position mismatch): " + zza2 + ", " + zzb2 + ", " + nanoTime + ", " + zzn3 + ", " + zzpz2.zza.zzG() + ", " + zzpz2.zza.zzH());
                            zzpg2.zzd();
                        } else {
                            zzpg2.zzc();
                        }
                    }
                    zzpi = this;
                }
                if (zzpi.zzq && (method = zzpi.zzn) != null && nanoTime - zzpi.zzr >= 500000) {
                    try {
                        AudioTrack audioTrack2 = zzpi.zzc;
                        audioTrack2.getClass();
                        int i13 = zzfk.zza;
                        long intValue = (long) ((Integer) method.invoke(audioTrack2, new Object[0])).intValue();
                        long j11 = zzpi.zzi;
                        Long.signum(intValue);
                        long j12 = (intValue * 1000) - j11;
                        zzpi.zzo = j12;
                        long max = Math.max(j12, 0);
                        zzpi.zzo = max;
                        if (max > DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) {
                            zzes.zzf("DefaultAudioSink", "Ignoring impossibly large audio latency: " + max);
                            zzpi.zzo = 0;
                        }
                    } catch (Exception unused) {
                        zzpi.zzn = null;
                    }
                    zzpi.zzr = nanoTime;
                }
            }
        }
        long nanoTime2 = System.nanoTime() / 1000;
        zzpg zzpg3 = zzpi.zzf;
        zzpg3.getClass();
        boolean zzf2 = zzpg3.zzf();
        if (zzf2) {
            j10 = zzpi.zzn(zzpg3.zza()) + zzfk.zzn(nanoTime2 - zzpg3.zzb(), zzpi.zzj);
        } else {
            if (zzpi.zzx == 0) {
                j10 = zzpi.zzn(zzo());
            } else {
                j10 = zzfk.zzn(zzpi.zzl + nanoTime2, zzpi.zzj);
            }
            if (!z10) {
                j10 = Math.max(0, j10 - zzpi.zzo);
            }
        }
        if (zzpi.zzE != zzf2) {
            zzpi.zzG = zzpi.zzD;
            zzpi.zzF = zzpi.zzC;
        }
        long j13 = nanoTime2 - zzpi.zzG;
        if (j13 < 1000000) {
            long j14 = (j13 * 1000) / 1000000;
            j10 = ((j10 * j14) + ((1000 - j14) * (zzpi.zzF + zzfk.zzn(j13, zzpi.zzj)))) / 1000;
        }
        if (!zzpi.zzk) {
            long j15 = zzpi.zzC;
            if (j10 > j15) {
                zzpi.zzk = true;
                int i14 = zzfk.zza;
                long currentTimeMillis = System.currentTimeMillis() - zzfk.zzr(zzfk.zzo(zzfk.zzr(j10 - j15), zzpi.zzj));
                zzqe zzqe = ((zzpz) zzpi.zza).zza;
                if (zzqe.zzp != null) {
                    ((zzqj) zzqe.zzp).zza.zzc.zzr(currentTimeMillis);
                }
            }
        }
        zzpi.zzD = nanoTime2;
        zzpi.zzC = j10;
        zzpi.zzE = zzf2;
        return j10;
    }

    public final void zzc(long j10) {
        this.zzA = zzo();
        this.zzy = zzfk.zzp(SystemClock.elapsedRealtime());
        this.zzB = j10;
    }

    public final void zzd() {
        zzp();
        this.zzc = null;
        this.zzf = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zze(android.media.AudioTrack r4, boolean r5, int r6, int r7, int r8) {
        /*
            r3 = this;
            r3.zzc = r4
            r3.zzd = r7
            r3.zze = r8
            com.google.android.gms.internal.ads.zzpg r0 = new com.google.android.gms.internal.ads.zzpg
            r0.<init>(r4)
            r3.zzf = r0
            int r4 = r4.getSampleRate()
            r3.zzg = r4
            r4 = 6
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L_0x0025
            int r5 = com.google.android.gms.internal.ads.zzfk.zza
            r2 = 23
            if (r5 >= r2) goto L_0x0025
            r5 = 5
            if (r6 == r5) goto L_0x0026
            if (r6 != r4) goto L_0x0025
            r6 = 6
            goto L_0x0026
        L_0x0025:
            r0 = 0
        L_0x0026:
            r3.zzh = r0
            boolean r4 = com.google.android.gms.internal.ads.zzfk.zzE(r6)
            r3.zzq = r4
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 == 0) goto L_0x003c
            int r8 = r8 / r7
            long r7 = (long) r8
            long r7 = r3.zzn(r7)
            goto L_0x003d
        L_0x003c:
            r7 = r5
        L_0x003d:
            r3.zzi = r7
            r7 = 0
            r3.zzt = r7
            r3.zzu = r7
            r3.zzH = r1
            r3.zzI = r7
            r3.zzv = r7
            r3.zzp = r1
            r3.zzy = r5
            r3.zzz = r5
            r3.zzr = r7
            r3.zzo = r7
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.zzj = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzpi.zze(android.media.AudioTrack, boolean, int, int, int):void");
    }

    public final void zzf(zzdz zzdz) {
        this.zzJ = zzdz;
    }

    public final void zzg() {
        zzpg zzpg = this.zzf;
        zzpg.getClass();
        zzpg.zze();
    }

    public final boolean zzh(long j10) {
        if (j10 > zzm(zzb(false))) {
            return true;
        }
        if (this.zzh) {
            AudioTrack audioTrack = this.zzc;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 2 && zzo() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean zzi() {
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 3) {
            return true;
        }
        return false;
    }

    public final boolean zzj(long j10) {
        return this.zzz != C.TIME_UNSET && j10 > 0 && SystemClock.elapsedRealtime() - this.zzz >= 200;
    }

    public final boolean zzk(long j10) {
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        int playState = audioTrack.getPlayState();
        if (this.zzh) {
            if (playState == 2) {
                this.zzp = false;
                return false;
            } else if (playState == 1) {
                if (zzo() == 0) {
                    return false;
                }
                playState = 1;
            }
        }
        boolean z10 = this.zzp;
        boolean zzh2 = zzh(j10);
        this.zzp = zzh2;
        if (z10 && !zzh2 && playState != 1) {
            zzph zzph = this.zza;
            int i10 = this.zze;
            long zzr2 = zzfk.zzr(this.zzi);
            zzpz zzpz = (zzpz) zzph;
            if (zzpz.zza.zzp != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                zzqe zzqe = zzpz.zza;
                ((zzqj) zzqe.zzp).zza.zzc.zzt(i10, zzr2, elapsedRealtime - zzqe.zzV);
            }
        }
        return true;
    }

    public final boolean zzl() {
        zzp();
        if (this.zzy != C.TIME_UNSET) {
            return false;
        }
        zzpg zzpg = this.zzf;
        zzpg.getClass();
        zzpg.zze();
        return true;
    }
}

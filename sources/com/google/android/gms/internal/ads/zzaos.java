package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import com.urbanairship.util.PendingIntentCompat;
import okhttp3.internal.http2.Http2Connection;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

public final class zzaos extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzaos zzb;
    private long zzA;
    private long zzB;
    private String zzC = "";
    private String zzD = "D";
    private String zzE = "";
    private long zzF;
    private long zzG;
    private long zzH;
    private String zzI = "";
    private long zzJ;
    private long zzK = -1;
    private long zzL = -1;
    private zzaou zzM;
    private long zzN = -1;
    private long zzO = -1;
    private long zzP = -1;
    private long zzQ = -1;
    private long zzR = -1;
    private long zzS = -1;
    private String zzT = "D";
    private String zzU = "D";
    private long zzV = -1;
    private int zzW = 1000;
    private int zzX = 1000;
    private long zzY = -1;
    private long zzZ = -1;
    private int zzaA = 1000;
    private zzgrz zzaB = zzgrq.zzaN();
    private zzaon zzaC;
    private String zzaD = "";
    private long zzaE = -1;
    private long zzaF = -1;
    private long zzaG = -1;
    private long zzaH = -1;
    private long zzaI;
    private long zzaJ = -1;
    private String zzaK = "";
    private zzaoe zzaL;
    private zzaog zzaM;
    private long zzaN = -1;
    private long zzaO = -1;
    private int zzaP;
    private long zzaQ;
    private String zzaR = "";
    private int zzaS = 2;
    private boolean zzaT;
    private String zzaU = "";
    private long zzaV;
    private zzapb zzaW;
    private long zzaX = -1;
    private String zzaY = "";
    private long zzaa = -1;
    private long zzab = -1;
    private long zzac = -1;
    private int zzad = 1000;
    private zzaop zzae;
    /* access modifiers changed from: private */
    public zzgrz zzaf = zzgrq.zzaN();
    private zzaor zzag;
    private long zzah = -1;
    private long zzai = -1;
    private long zzaj = -1;
    private long zzak = -1;
    private long zzal = -1;
    private long zzam = -1;
    private long zzan = -1;
    private long zzao = -1;
    private String zzap = "D";
    private long zzaq = -1;
    private int zzar;
    private int zzas;
    private int zzat;
    private zzapd zzau;
    private long zzav = -1;
    private int zzaw = 1000;
    private int zzax = 1000;
    private String zzay = "D";
    private zzgrz zzaz = zzgrq.zzaN();
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";
    private String zzh = "";
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;
    private long zzr;
    private String zzs = "";
    private long zzt;
    private long zzu;
    private long zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    static {
        zzaos zzaos = new zzaos();
        zzb = zzaos;
        zzgrq.zzaU(zzaos.class, zzaos);
    }

    private zzaos() {
    }

    static /* synthetic */ void zzA(zzaos zzaos, long j10) {
        zzaos.zzd |= C.BUFFER_FLAG_FIRST_SAMPLE;
        zzaos.zzH = j10;
    }

    static /* synthetic */ void zzB(zzaos zzaos, String str) {
        str.getClass();
        zzaos.zzd |= 268435456;
        zzaos.zzI = str;
    }

    static /* synthetic */ void zzC(zzaos zzaos, long j10) {
        zzaos.zzd |= 536870912;
        zzaos.zzJ = j10;
    }

    static /* synthetic */ void zzD(zzaos zzaos, long j10) {
        zzaos.zzd |= 1073741824;
        zzaos.zzK = j10;
    }

    static /* synthetic */ void zzE(zzaos zzaos, long j10) {
        zzaos.zzd |= Integer.MIN_VALUE;
        zzaos.zzL = j10;
    }

    static /* synthetic */ void zzF(zzaos zzaos, long j10) {
        zzaos.zze |= 2;
        zzaos.zzN = j10;
    }

    static /* synthetic */ void zzG(zzaos zzaos, long j10) {
        zzaos.zze |= 4;
        zzaos.zzO = j10;
    }

    static /* synthetic */ void zzH(zzaos zzaos, long j10) {
        zzaos.zze |= 8;
        zzaos.zzP = j10;
    }

    static /* synthetic */ void zzI(zzaos zzaos, long j10) {
        zzaos.zze |= 16;
        zzaos.zzQ = j10;
    }

    static /* synthetic */ void zzJ(zzaos zzaos, long j10) {
        zzaos.zze |= 32;
        zzaos.zzR = j10;
    }

    static /* synthetic */ void zzK(zzaos zzaos, long j10) {
        zzaos.zze |= 64;
        zzaos.zzS = j10;
    }

    static /* synthetic */ void zzL(zzaos zzaos, String str) {
        str.getClass();
        zzaos.zze |= 128;
        zzaos.zzT = str;
    }

    static /* synthetic */ void zzM(zzaos zzaos, String str) {
        str.getClass();
        zzaos.zze |= 256;
        zzaos.zzU = str;
    }

    static /* synthetic */ void zzN(zzaos zzaos, long j10) {
        zzaos.zze |= 4096;
        zzaos.zzY = j10;
    }

    static /* synthetic */ void zzO(zzaos zzaos, long j10) {
        zzaos.zze |= 8192;
        zzaos.zzZ = j10;
    }

    static /* synthetic */ void zzP(zzaos zzaos, long j10) {
        zzaos.zze |= 16384;
        zzaos.zzaa = j10;
    }

    static /* synthetic */ void zzQ(zzaos zzaos, zzaop zzaop) {
        zzaop.getClass();
        zzaos.zzae = zzaop;
        zzaos.zze |= 262144;
    }

    static /* synthetic */ void zzR(zzaos zzaos, zzaop zzaop) {
        zzaop.getClass();
        zzgrz zzgrz = zzaos.zzaf;
        if (!zzgrz.zzc()) {
            zzaos.zzaf = zzgrq.zzaO(zzgrz);
        }
        zzaos.zzaf.add(zzaop);
    }

    static /* synthetic */ void zzT(zzaos zzaos, zzaor zzaor) {
        zzaor.getClass();
        zzaos.zzag = zzaor;
        zzaos.zze |= 524288;
    }

    static /* synthetic */ void zzU(zzaos zzaos, long j10) {
        zzaos.zze |= PKIFailureInfo.badSenderNonce;
        zzaos.zzai = j10;
    }

    static /* synthetic */ void zzV(zzaos zzaos, long j10) {
        zzaos.zze |= 4194304;
        zzaos.zzaj = j10;
    }

    static /* synthetic */ void zzW(zzaos zzaos, long j10) {
        zzaos.zze |= 8388608;
        zzaos.zzak = j10;
    }

    static /* synthetic */ void zzX(zzaos zzaos, long j10) {
        zzaos.zze |= 67108864;
        zzaos.zzan = j10;
    }

    static /* synthetic */ void zzY(zzaos zzaos, long j10) {
        zzaos.zze |= C.BUFFER_FLAG_FIRST_SAMPLE;
        zzaos.zzao = j10;
    }

    static /* synthetic */ void zzZ(zzaos zzaos, String str) {
        str.getClass();
        zzaos.zze |= 268435456;
        zzaos.zzap = str;
    }

    public static zzanv zza() {
        return (zzanv) zzb.zzaA();
    }

    static /* synthetic */ void zzaa(zzaos zzaos, long j10) {
        zzaos.zzf |= 512;
        zzaos.zzaE = j10;
    }

    static /* synthetic */ void zzab(zzaos zzaos, long j10) {
        zzaos.zzf |= 1024;
        zzaos.zzaF = j10;
    }

    static /* synthetic */ void zzac(zzaos zzaos, long j10) {
        zzaos.zzf |= 2048;
        zzaos.zzaG = j10;
    }

    static /* synthetic */ void zzad(zzaos zzaos, long j10) {
        zzaos.zzf |= 4096;
        zzaos.zzaH = j10;
    }

    static /* synthetic */ void zzae(zzaos zzaos, String str) {
        str.getClass();
        zzaos.zzf |= 32768;
        zzaos.zzaK = str;
    }

    static /* synthetic */ void zzaf(zzaos zzaos, String str) {
        str.getClass();
        zzaos.zzf |= 4194304;
        zzaos.zzaR = str;
    }

    static /* synthetic */ void zzag(zzaos zzaos, boolean z10) {
        zzaos.zzf |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        zzaos.zzaT = z10;
    }

    static /* synthetic */ void zzah(zzaos zzaos, long j10) {
        zzaos.zzf |= 67108864;
        zzaos.zzaV = j10;
    }

    static /* synthetic */ void zzam(zzaos zzaos, int i10) {
        zzaos.zzW = i10 - 1;
        zzaos.zze |= 1024;
    }

    static /* synthetic */ void zzan(zzaos zzaos, int i10) {
        zzaos.zzX = i10 - 1;
        zzaos.zze |= 2048;
    }

    static /* synthetic */ void zzao(zzaos zzaos, int i10) {
        zzaos.zzad = i10 - 1;
        zzaos.zze |= 131072;
    }

    static /* synthetic */ void zzap(zzaos zzaos, int i10) {
        zzaos.zzaw = i10 - 1;
        zzaos.zzf |= 8;
    }

    static /* synthetic */ void zzaq(zzaos zzaos, int i10) {
        zzaos.zzax = i10 - 1;
        zzaos.zzf |= 16;
    }

    static /* synthetic */ void zzar(zzaos zzaos, int i10) {
        zzaos.zzaP = i10 - 1;
        zzaos.zzf |= 1048576;
    }

    static /* synthetic */ void zzas(zzaos zzaos, int i10) {
        zzaos.zzaS = 5;
        zzaos.zzf |= 8388608;
    }

    public static zzaos zzd() {
        return zzb;
    }

    public static zzaos zze(byte[] bArr, zzgrc zzgrc) throws zzgsc {
        return (zzaos) zzgrq.zzaI(zzb, bArr, zzgrc);
    }

    static /* synthetic */ void zzi(zzaos zzaos, String str) {
        str.getClass();
        zzaos.zzd |= 1;
        zzaos.zzg = str;
    }

    static /* synthetic */ void zzj(zzaos zzaos, String str) {
        str.getClass();
        zzaos.zzd |= 2;
        zzaos.zzh = str;
    }

    static /* synthetic */ void zzk(zzaos zzaos, long j10) {
        zzaos.zzd |= 4;
        zzaos.zzi = j10;
    }

    static /* synthetic */ void zzl(zzaos zzaos, long j10) {
        zzaos.zzd |= 16;
        zzaos.zzk = j10;
    }

    static /* synthetic */ void zzm(zzaos zzaos, long j10) {
        zzaos.zzd |= 32;
        zzaos.zzl = j10;
    }

    static /* synthetic */ void zzn(zzaos zzaos, long j10) {
        zzaos.zzd |= 1024;
        zzaos.zzq = j10;
    }

    static /* synthetic */ void zzo(zzaos zzaos, long j10) {
        zzaos.zzd |= 2048;
        zzaos.zzr = j10;
    }

    static /* synthetic */ void zzp(zzaos zzaos, long j10) {
        zzaos.zzd |= 8192;
        zzaos.zzt = j10;
    }

    static /* synthetic */ void zzq(zzaos zzaos, long j10) {
        zzaos.zzd |= 16384;
        zzaos.zzu = j10;
    }

    static /* synthetic */ void zzr(zzaos zzaos, long j10) {
        zzaos.zzd |= 32768;
        zzaos.zzv = j10;
    }

    static /* synthetic */ void zzs(zzaos zzaos, long j10) {
        zzaos.zzd |= 65536;
        zzaos.zzw = j10;
    }

    static /* synthetic */ void zzt(zzaos zzaos, long j10) {
        zzaos.zzd |= 524288;
        zzaos.zzz = j10;
    }

    static /* synthetic */ void zzu(zzaos zzaos, long j10) {
        zzaos.zzd |= 1048576;
        zzaos.zzA = j10;
    }

    static /* synthetic */ void zzv(zzaos zzaos, long j10) {
        zzaos.zzd |= PKIFailureInfo.badSenderNonce;
        zzaos.zzB = j10;
    }

    static /* synthetic */ void zzw(zzaos zzaos, String str) {
        str.getClass();
        zzaos.zzd |= 4194304;
        zzaos.zzC = str;
    }

    static /* synthetic */ void zzx(zzaos zzaos, String str) {
        str.getClass();
        zzaos.zzd |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        zzaos.zzE = str;
    }

    static /* synthetic */ void zzy(zzaos zzaos, long j10) {
        zzaos.zzd |= PendingIntentCompat.FLAG_MUTABLE;
        zzaos.zzF = j10;
    }

    static /* synthetic */ void zzz(zzaos zzaos, long j10) {
        zzaos.zzd |= 67108864;
        zzaos.zzG = j10;
    }

    public final boolean zzai() {
        return this.zzaT;
    }

    public final boolean zzaj() {
        return (this.zzd & 4194304) != 0;
    }

    public final boolean zzak() {
        return (this.zzf & C.BUFFER_FLAG_FIRST_SAMPLE) != 0;
    }

    public final int zzal() {
        int zza = zzaob.zza(this.zzaS);
        if (zza == 0) {
            return 3;
        }
        return zza;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzgru zzgru = zzaoy.zza;
            return zzgrq.zzaR(zzb, "\u0001a\u0000\u0003\u0001Įa\u0000\u0003\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000bဂ\n\fဂ\u000b\rဈ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂU\u0016ဂ\u0014\u0017ဂ\u0015\u0018ဈV\u0019ဂZ\u001a᠌W\u001bဈ\u0016\u001cဇX\u001dဈ\u0018\u001eဈY\u001fဂ\u0019 ဂ\u001a!ဂ\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဂ\u001f&ဉ 'ဂ!(ဂ\")ဂ#*ဂ$+\u001b,ဂ%-ဂ&.ဈ'/ဈ(0᠌*1᠌+2ဉ23ဂ,4ဂ-5ဂ.6ဂ/7ဂ08᠌19ဉ3:ဂ4;ဂ5<ဂ6=ဂ7>ဂ:?ဂ;@ဂ=A᠌>B᠌?Cဈ<D᠌@EဉAFဂBGဂ8Hဂ9I᠌CJဂ)Kဈ\u0017L᠌DMဈEN\u001bO᠌FP\u001bQဉGRဈHSဂITဂJUဂKVဂLWဂMXဂNYဈOZဉP[ဉQ\\ဂR]ဂS^᠌TÉဉ[ĭဂ\\Įဈ]", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzaQ", "zzA", "zzB", "zzaR", "zzaV", "zzaS", zzaoa.zza, "zzC", "zzaT", "zzE", "zzaU", "zzF", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzaf", zzaop.class, "zzR", "zzS", "zzT", "zzU", "zzW", zzgru, "zzX", zzgru, "zzae", "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", zzgru, "zzag", "zzah", "zzai", "zzaj", "zzak", "zzan", "zzao", "zzaq", "zzar", zzaox.zza, "zzas", zzaoz.zza, "zzap", "zzat", zzanw.zza, "zzau", "zzav", "zzal", "zzam", "zzaw", zzgru, "zzV", "zzD", "zzax", zzgru, "zzay", "zzaz", zzaol.class, "zzaA", zzgru, "zzaB", zzany.class, "zzaC", "zzaD", "zzaE", "zzaF", "zzaG", "zzaH", "zzaI", "zzaJ", "zzaK", "zzaL", "zzaM", "zzaN", "zzaO", "zzaP", zzaoi.zza, "zzaW", "zzaX", "zzaY"});
        } else if (i11 == 3) {
            return new zzaos();
        } else {
            if (i11 == 4) {
                return new zzanv((zzanu) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzapb zzf() {
        zzapb zzapb = this.zzaW;
        return zzapb == null ? zzapb.zzd() : zzapb;
    }

    public final String zzg() {
        return this.zzaR;
    }

    public final String zzh() {
        return this.zzC;
    }
}

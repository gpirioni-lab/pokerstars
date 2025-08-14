package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.avi.AviExtractor;
import com.google.android.exoplayer2.util.MimeTypes;

final class zzacv implements zzacn {
    public final zzfud zza;
    private final int zzb;

    private zzacv(int i10, zzfud zzfud) {
        this.zzb = i10;
        this.zza = zzfud;
    }

    public static zzacv zzc(int i10, zzfb zzfb) {
        String str;
        String str2;
        zzfb zzfb2 = zzfb;
        zzfua zzfua = new zzfua();
        int zzd = zzfb.zzd();
        int i11 = -2;
        while (zzfb.zza() > 8) {
            int zzh = zzfb.zzh();
            int zzc = zzfb.zzc() + zzfb.zzh();
            zzfb2.zzF(zzc);
            zzacn zzacn = null;
            if (zzh != 1414744396) {
                switch (zzh) {
                    case AviExtractor.FOURCC_strf:
                        if (i11 != 2) {
                            if (i11 != 1) {
                                zzes.zzf("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(zzfk.zzz(i11)));
                                break;
                            } else {
                                int zzj = zzfb.zzj();
                                if (zzj == 1) {
                                    str = MimeTypes.AUDIO_RAW;
                                } else if (zzj == 85) {
                                    str = MimeTypes.AUDIO_MPEG;
                                } else if (zzj == 255) {
                                    str = MimeTypes.AUDIO_AAC;
                                } else if (zzj == 8192) {
                                    str = MimeTypes.AUDIO_AC3;
                                } else if (zzj != 8193) {
                                    str = null;
                                } else {
                                    str = MimeTypes.AUDIO_DTS;
                                }
                                if (str != null) {
                                    int zzj2 = zzfb.zzj();
                                    int zzh2 = zzfb.zzh();
                                    zzfb2.zzH(6);
                                    int zzk = zzfk.zzk(zzfb.zzp());
                                    int zzj3 = zzfb.zzj();
                                    byte[] bArr = new byte[zzj3];
                                    zzfb2.zzC(bArr, 0, zzj3);
                                    zzak zzak = new zzak();
                                    zzak.zzS(str);
                                    zzak.zzw(zzj2);
                                    zzak.zzT(zzh2);
                                    if (MimeTypes.AUDIO_RAW.equals(str) && zzk != 0) {
                                        zzak.zzN(zzk);
                                    }
                                    if (MimeTypes.AUDIO_AAC.equals(str) && zzj3 > 0) {
                                        zzak.zzI(zzfud.zzm(bArr));
                                    }
                                    zzacn = new zzacw(zzak.zzY());
                                    break;
                                } else {
                                    zzes.zzf("StreamFormatChunk", "Ignoring track with unsupported format tag " + zzj);
                                    break;
                                }
                            }
                        } else {
                            zzfb2.zzH(4);
                            int zzh3 = zzfb.zzh();
                            int zzh4 = zzfb.zzh();
                            zzfb2.zzH(4);
                            int zzh5 = zzfb.zzh();
                            switch (zzh5) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = MimeTypes.VIDEO_MP4V;
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = MimeTypes.VIDEO_H264;
                                    break;
                                case 842289229:
                                    str2 = MimeTypes.VIDEO_MP42;
                                    break;
                                case 859066445:
                                    str2 = MimeTypes.VIDEO_MP43;
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = MimeTypes.VIDEO_MJPEG;
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 != null) {
                                zzak zzak2 = new zzak();
                                zzak2.zzX(zzh3);
                                zzak2.zzF(zzh4);
                                zzak2.zzS(str2);
                                zzacn = new zzacw(zzak2.zzY());
                                break;
                            } else {
                                zzes.zzf("StreamFormatChunk", "Ignoring track with unsupported compression " + zzh5);
                                break;
                            }
                        }
                    case AviExtractor.FOURCC_avih:
                        zzacn = zzacs.zzb(zzfb);
                        break;
                    case AviExtractor.FOURCC_strh:
                        zzacn = zzact.zzb(zzfb);
                        break;
                    case AviExtractor.FOURCC_strn:
                        zzacn = zzacx.zzb(zzfb);
                        break;
                }
            } else {
                zzacn = zzc(zzfb.zzh(), zzfb2);
            }
            if (zzacn != null) {
                if (zzacn.zza() == 1752331379) {
                    int i12 = ((zzact) zzacn).zza;
                    if (i12 == 1935960438) {
                        i11 = 2;
                    } else if (i12 == 1935963489) {
                        i11 = 1;
                    } else if (i12 != 1937012852) {
                        zzes.zzf("AviStreamHeaderChunk", "Found unsupported streamType fourCC: ".concat(String.valueOf(Integer.toHexString(i12))));
                        i11 = -1;
                    } else {
                        i11 = 3;
                    }
                }
                zzfua.zzf(zzacn);
            }
            zzfb2.zzG(zzc);
            zzfb2.zzF(zzd);
        }
        return new zzacv(i10, zzfua.zzi());
    }

    public final int zza() {
        return this.zzb;
    }

    @Nullable
    public final zzacn zzb(Class cls) {
        zzfud zzfud = this.zza;
        int size = zzfud.size();
        int i10 = 0;
        while (i10 < size) {
            zzacn zzacn = (zzacn) zzfud.get(i10);
            i10++;
            if (zzacn.getClass() == cls) {
                return zzacn;
            }
        }
        return null;
    }
}

package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.primitives.SignedBytes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class zzail implements zzajz {
    private final List zza;

    public zzail() {
        this(0);
    }

    public zzail(int i10, List list) {
        this.zza = list;
    }

    private final zzajp zzb(zzajy zzajy) {
        return new zzajp(zzd(zzajy));
    }

    private final zzakd zzc(zzajy zzajy) {
        return new zzakd(zzd(zzajy));
    }

    private final List zzd(zzajy zzajy) {
        boolean z10;
        String str;
        int i10;
        List list;
        zzfb zzfb = new zzfb(zzajy.zzd);
        List list2 = this.zza;
        while (zzfb.zza() > 0) {
            int zzl = zzfb.zzl();
            int zzc = zzfb.zzc() + zzfb.zzl();
            if (zzl == 134) {
                list2 = new ArrayList();
                int zzl2 = zzfb.zzl() & 31;
                for (int i11 = 0; i11 < zzl2; i11++) {
                    String zzy = zzfb.zzy(3, zzfqu.zzc);
                    int zzl3 = zzfb.zzl();
                    if ((zzl3 & 128) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        i10 = zzl3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i10 = 1;
                    }
                    byte zzl4 = (byte) zzfb.zzl();
                    zzfb.zzH(1);
                    if (z10) {
                        byte b10 = zzl4 & SignedBytes.MAX_POWER_OF_TWO;
                        int i12 = zzea.zza;
                        list = Collections.singletonList(b10 != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    zzak zzak = new zzak();
                    zzak.zzS(str);
                    zzak.zzK(zzy);
                    zzak.zzu(i10);
                    zzak.zzI(list);
                    list2.add(zzak.zzY());
                }
            }
            zzfb.zzG(zzc);
        }
        return list2;
    }

    @Nullable
    public final zzakb zza(int i10, zzajy zzajy) {
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                return new zzajf(new zzajc(zzajy.zzb));
            }
            if (i10 == 21) {
                return new zzajf(new zzaja());
            }
            if (i10 == 27) {
                return new zzajf(new zzaix(zzb(zzajy), false, false));
            }
            if (i10 == 36) {
                return new zzajf(new zzaiz(zzb(zzajy)));
            }
            if (i10 == 89) {
                return new zzajf(new zzain(zzajy.zzc));
            }
            if (i10 == 138) {
                return new zzajf(new zzaim(zzajy.zzb));
            }
            if (i10 == 172) {
                return new zzajf(new zzaih(zzajy.zzb));
            }
            if (i10 == 257) {
                return new zzajo(new zzaje(MimeTypes.APPLICATION_AIT));
            }
            if (i10 != 128) {
                if (i10 != 129) {
                    if (i10 == 134) {
                        return new zzajo(new zzaje(MimeTypes.APPLICATION_SCTE35));
                    }
                    if (i10 != 135) {
                        switch (i10) {
                            case 15:
                                return new zzajf(new zzaik(false, zzajy.zzb));
                            case 16:
                                return new zzajf(new zzait(zzc(zzajy)));
                            case 17:
                                return new zzajf(new zzajb(zzajy.zzb));
                            default:
                                return null;
                        }
                    }
                }
                return new zzajf(new zzaie(zzajy.zzb));
            }
        }
        return new zzajf(new zzaiq(zzc(zzajy)));
    }

    public zzail(int i10) {
        this.zza = zzfud.zzl();
    }
}

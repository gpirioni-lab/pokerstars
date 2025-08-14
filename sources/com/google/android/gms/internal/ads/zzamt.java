package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import org.bouncycastle.i18n.LocalizedMessage;

public class zzamt extends zzalp {
    private final Object zza = new Object();
    @Nullable
    private final zzalu zzb;

    public zzamt(int i10, String str, zzalu zzalu, @Nullable zzalt zzalt) {
        super(i10, str, zzalt);
        this.zzb = zzalu;
    }

    /* access modifiers changed from: protected */
    public final zzalv zzh(zzall zzall) {
        String str;
        try {
            byte[] bArr = zzall.zzb;
            Map map = zzall.zzc;
            String str2 = LocalizedMessage.DEFAULT_ENCODING;
            if (map != null) {
                String str3 = (String) map.get("Content-Type");
                if (str3 != null) {
                    String[] split = str3.split(";", 0);
                    int i10 = 1;
                    while (true) {
                        if (i10 >= split.length) {
                            break;
                        }
                        String[] split2 = split[i10].trim().split("=", 0);
                        if (split2.length == 2 && split2[0].equals("charset")) {
                            str2 = split2[1];
                            break;
                        }
                        i10++;
                    }
                }
            }
            str = new String(bArr, str2);
        } catch (UnsupportedEncodingException unused) {
            str = new String(zzall.zzb);
        }
        return zzalv.zzb(str, zzamm.zzb(zzall));
    }

    /* access modifiers changed from: protected */
    /* renamed from: zzz */
    public void zzo(String str) {
        zzalu zzalu;
        synchronized (this.zza) {
            zzalu = this.zzb;
        }
        zzalu.zza(str);
    }
}

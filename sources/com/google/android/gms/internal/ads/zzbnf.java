package com.google.android.gms.internal.ads;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

public final class zzbnf {
    public static final zzbnc zza = new zzbne();
    public static final zzbna zzb = zzbnd.zza;
    private static final Charset zzc = Charset.forName(WebComponentsConstants.UTF_8);

    static /* synthetic */ InputStream zza(JSONObject jSONObject) throws JSONException {
        return new ByteArrayInputStream(jSONObject.toString().getBytes(zzc));
    }
}

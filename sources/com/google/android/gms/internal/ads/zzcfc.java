package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsResult;

final class zzcfc implements DialogInterface.OnClickListener {
    final /* synthetic */ JsResult zza;

    zzcfc(JsResult jsResult) {
        this.zza = jsResult;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.zza.confirm();
    }
}

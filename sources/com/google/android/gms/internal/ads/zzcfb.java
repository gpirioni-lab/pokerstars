package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsResult;

final class zzcfb implements DialogInterface.OnClickListener {
    final /* synthetic */ JsResult zza;

    zzcfb(JsResult jsResult) {
        this.zza = jsResult;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.zza.cancel();
    }
}

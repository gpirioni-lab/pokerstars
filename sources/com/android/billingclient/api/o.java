package com.android.billingclient.api;

import android.content.Context;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.cct.CCTDestination;
import com.google.android.datatransport.runtime.Destination;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzfz;
import z4.x;

final class o {

    /* renamed from: a  reason: collision with root package name */
    private boolean f8746a;

    /* renamed from: b  reason: collision with root package name */
    private Transport f8747b;

    o(Context context) {
        try {
            TransportRuntime.initialize(context);
            this.f8747b = TransportRuntime.getInstance().newFactory((Destination) CCTDestination.INSTANCE).getTransport("PLAY_BILLING_LIBRARY", zzfz.class, Encoding.of("proto"), x.f16406a);
        } catch (Throwable unused) {
            this.f8746a = true;
        }
    }

    public final void a(zzfz zzfz) {
        if (this.f8746a) {
            zzb.zzj("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.f8747b.send(Event.ofData(zzfz));
        } catch (Throwable unused) {
            zzb.zzj("BillingLogger", "logging failed.");
        }
    }
}

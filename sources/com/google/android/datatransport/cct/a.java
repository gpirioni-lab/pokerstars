package com.google.android.datatransport.cct;

import com.google.android.datatransport.cct.CctTransportBackend;
import com.google.android.datatransport.runtime.retries.Function;

public final /* synthetic */ class a implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CctTransportBackend f10663a;

    public /* synthetic */ a(CctTransportBackend cctTransportBackend) {
        this.f10663a = cctTransportBackend;
    }

    public final Object apply(Object obj) {
        return this.f10663a.doSend((CctTransportBackend.HttpRequest) obj);
    }
}

package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import java.util.Map;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Map.Entry f17739a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Event f17740b;

    public /* synthetic */ o(Map.Entry entry, Event event) {
        this.f17739a = entry;
        this.f17740b = event;
    }

    public final void run() {
        ((EventHandler) this.f17739a.getKey()).handle(this.f17740b);
    }
}

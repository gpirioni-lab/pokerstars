package com.urbanairship.actions;

import androidx.annotation.NonNull;
import j0.a;

public class ActionRunRequestFactory {

    /* renamed from: a  reason: collision with root package name */
    private final a<String, ActionRunRequest> f36367a;

    public ActionRunRequestFactory() {
        this.f36367a = new mi.a();
    }

    @NonNull
    public ActionRunRequest createActionRequest(@NonNull String str) {
        return this.f36367a.apply(str);
    }

    public ActionRunRequestFactory(a<String, ActionRunRequest> aVar) {
        this.f36367a = aVar;
    }
}

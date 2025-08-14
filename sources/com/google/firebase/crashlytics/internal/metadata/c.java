package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.concurrent.Callable;

public final /* synthetic */ class c implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UserMetadata.SerializeableKeysMap f17814a;

    public /* synthetic */ c(UserMetadata.SerializeableKeysMap serializeableKeysMap) {
        this.f17814a = serializeableKeysMap;
    }

    public final Object call() {
        return this.f17814a.lambda$scheduleSerializationTaskIfNeeded$0();
    }
}

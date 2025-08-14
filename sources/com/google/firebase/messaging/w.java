package com.google.firebase.messaging;

import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class w implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageDownload f17889a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f17890b;

    public /* synthetic */ w(ImageDownload imageDownload, TaskCompletionSource taskCompletionSource) {
        this.f17889a = imageDownload;
        this.f17890b = taskCompletionSource;
    }

    public final void run() {
        this.f17889a.lambda$start$0(this.f17890b);
    }
}

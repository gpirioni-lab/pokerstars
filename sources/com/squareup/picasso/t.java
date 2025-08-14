package com.squareup.picasso;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.File;
import java.io.IOException;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public final class t implements j {
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    final Call.Factory f32316a;

    /* renamed from: b  reason: collision with root package name */
    private final Cache f32317b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f32318c;

    public t(Context context) {
        this(g0.f(context));
    }

    @NonNull
    public Response a(@NonNull Request request) throws IOException {
        return FirebasePerfOkHttpClient.execute(this.f32316a.newCall(request));
    }

    public t(File file) {
        this(file, g0.a(file));
    }

    public t(File file, long j10) {
        this(new OkHttpClient.Builder().cache(new Cache(file, j10)).build());
        this.f32318c = false;
    }

    public t(OkHttpClient okHttpClient) {
        this.f32318c = true;
        this.f32316a = okHttpClient;
        this.f32317b = okHttpClient.cache();
    }
}

package com.urbanairship.images;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.http.HttpResponseCache;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.LruCache;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.utils.NetworkHandler;
import com.urbanairship.UALog;
import java.io.File;
import java.io.IOException;

class a {

    /* renamed from: a  reason: collision with root package name */
    private final LruCache<String, b> f37367a = new C0651a((int) Math.min(NetworkHandler.DISK_CACHE_SIZE, Runtime.getRuntime().maxMemory() / 8));

    /* renamed from: b  reason: collision with root package name */
    private final Context f37368b;

    /* renamed from: com.urbanairship.images.a$a  reason: collision with other inner class name */
    class C0651a extends LruCache<String, b> {
        C0651a(int i10) {
            super(i10);
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public int sizeOf(String str, @NonNull b bVar) {
            if (bVar.f37370a > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) bVar.f37370a;
        }
    }

    private static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final long f37370a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final Drawable f37371b;

        b(@NonNull Drawable drawable, long j10) {
            this.f37371b = drawable;
            this.f37370a = j10;
        }
    }

    a(@NonNull Context context) {
        this.f37368b = context.getApplicationContext();
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull String str, @NonNull Drawable drawable, long j10) {
        if (j10 <= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            this.f37367a.put(str, new b(drawable, j10));
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Drawable b(@NonNull String str) {
        b bVar = this.f37367a.get(str);
        if (bVar == null) {
            return null;
        }
        return bVar.f37371b;
    }

    /* access modifiers changed from: package-private */
    public void c() {
        File file = new File(this.f37368b.getApplicationContext().getCacheDir(), "urbanairship-cache");
        if (!file.exists() && !file.mkdirs()) {
            UALog.e("Failed to create the cache.", new Object[0]);
        }
        if (HttpResponseCache.getInstalled() == null) {
            try {
                HttpResponseCache.install(file, 52428800);
            } catch (IOException unused) {
                UALog.e("Unable to install image loader cache", new Object[0]);
            }
        }
    }
}

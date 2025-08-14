package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.LruCache;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public final class n implements d {

    /* renamed from: a  reason: collision with root package name */
    final LruCache<String, b> f32300a;

    class a extends LruCache<String, b> {
        a(int i10) {
            super(i10);
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public int sizeOf(String str, b bVar) {
            return bVar.f32303b;
        }
    }

    static final class b {

        /* renamed from: a  reason: collision with root package name */
        final Bitmap f32302a;

        /* renamed from: b  reason: collision with root package name */
        final int f32303b;

        b(Bitmap bitmap, int i10) {
            this.f32302a = bitmap;
            this.f32303b = i10;
        }
    }

    public n(@NonNull Context context) {
        this(g0.b(context));
    }

    public int a() {
        return this.f32300a.maxSize();
    }

    public void b(@NonNull String str, @NonNull Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        int j10 = g0.j(bitmap);
        if (j10 > a()) {
            this.f32300a.remove(str);
        } else {
            this.f32300a.put(str, new b(bitmap, j10));
        }
    }

    public void c(String str) {
        for (String next : this.f32300a.snapshot().keySet()) {
            if (next.startsWith(str) && next.length() > str.length() && next.charAt(str.length()) == 10) {
                this.f32300a.remove(next);
            }
        }
    }

    @Nullable
    public Bitmap get(@NonNull String str) {
        b bVar = this.f32300a.get(str);
        if (bVar != null) {
            return bVar.f32302a;
        }
        return null;
    }

    public int size() {
        return this.f32300a.size();
    }

    public n(int i10) {
        this.f32300a = new a(i10);
    }
}

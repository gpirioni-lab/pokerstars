package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.google.android.exoplayer2.RendererCapabilities;
import com.squareup.picasso.u;
import com.squareup.picasso.z;
import com.urbanairship.analytics.MediaEventTemplate;
import java.io.IOException;
import okio.c0;

class p extends g {

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f32311b = {"orientation"};

    enum a {
        MICRO(3, 96, 96),
        MINI(1, 512, RendererCapabilities.MODE_SUPPORT_MASK),
        FULL(2, -1, -1);
        
        final int androidKind;
        final int height;
        final int width;

        private a(int i10, int i11, int i12) {
            this.androidKind = i10;
            this.width = i11;
            this.height = i12;
        }
    }

    p(Context context) {
        super(context);
    }

    static int k(ContentResolver contentResolver, Uri uri) {
        Cursor cursor = null;
        try {
            Cursor query = contentResolver.query(uri, f32311b, (String) null, (String[]) null, (String) null);
            if (query != null) {
                if (query.moveToFirst()) {
                    int i10 = query.getInt(0);
                    query.close();
                    return i10;
                }
            }
            if (query != null) {
                query.close();
            }
            return 0;
        } catch (RuntimeException unused) {
            if (cursor != null) {
                cursor.close();
            }
            return 0;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    static a l(int i10, int i11) {
        a aVar = a.MICRO;
        if (i10 <= aVar.width && i11 <= aVar.height) {
            return aVar;
        }
        a aVar2 = a.MINI;
        if (i10 > aVar2.width || i11 > aVar2.height) {
            return a.FULL;
        }
        return aVar2;
    }

    public boolean c(x xVar) {
        Uri uri = xVar.f32364d;
        if (!"content".equals(uri.getScheme()) || !MediaEventTemplate.MEDIA_EVENT_TEMPLATE.equals(uri.getAuthority())) {
            return false;
        }
        return true;
    }

    public z.a f(x xVar, int i10) throws IOException {
        boolean z10;
        Bitmap bitmap;
        int i11;
        x xVar2 = xVar;
        ContentResolver contentResolver = this.f32272a.getContentResolver();
        int k10 = k(contentResolver, xVar2.f32364d);
        String type = contentResolver.getType(xVar2.f32364d);
        if (type == null || !type.startsWith("video/")) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (xVar.c()) {
            a l10 = l(xVar2.f32368h, xVar2.f32369i);
            if (!z10 && l10 == a.FULL) {
                return new z.a((Bitmap) null, okio.p.k(j(xVar)), u.e.DISK, k10);
            }
            long parseId = ContentUris.parseId(xVar2.f32364d);
            BitmapFactory.Options d10 = z.d(xVar);
            d10.inJustDecodeBounds = true;
            BitmapFactory.Options options = d10;
            z.a(xVar2.f32368h, xVar2.f32369i, l10.width, l10.height, d10, xVar);
            if (z10) {
                if (l10 == a.FULL) {
                    i11 = 1;
                } else {
                    i11 = l10.androidKind;
                }
                bitmap = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, parseId, i11, options);
            } else {
                bitmap = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, parseId, l10.androidKind, options);
            }
            if (bitmap != null) {
                return new z.a(bitmap, (c0) null, u.e.DISK, k10);
            }
        }
        return new z.a((Bitmap) null, okio.p.k(j(xVar)), u.e.DISK, k10);
    }
}

package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import com.squareup.picasso.u;
import com.squareup.picasso.z;
import java.io.IOException;
import java.io.InputStream;
import okio.p;

class f extends z {

    /* renamed from: b  reason: collision with root package name */
    private static final UriMatcher f32270b;

    /* renamed from: a  reason: collision with root package name */
    private final Context f32271a;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f32270b = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "display_photo/#", 4);
    }

    f(Context context) {
        this.f32271a = context;
    }

    private InputStream j(x xVar) throws IOException {
        ContentResolver contentResolver = this.f32271a.getContentResolver();
        Uri uri = xVar.f32364d;
        int match = f32270b.match(uri);
        if (match != 1) {
            if (match != 2) {
                if (match != 3) {
                    if (match != 4) {
                        throw new IllegalStateException("Invalid uri: " + uri);
                    }
                }
            }
            return contentResolver.openInputStream(uri);
        }
        uri = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (uri == null) {
            return null;
        }
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    public boolean c(x xVar) {
        Uri uri = xVar.f32364d;
        if (!"content".equals(uri.getScheme()) || !ContactsContract.Contacts.CONTENT_URI.getHost().equals(uri.getHost()) || f32270b.match(xVar.f32364d) == -1) {
            return false;
        }
        return true;
    }

    public z.a f(x xVar, int i10) throws IOException {
        InputStream j10 = j(xVar);
        if (j10 == null) {
            return null;
        }
        return new z.a(p.k(j10), u.e.DISK);
    }
}

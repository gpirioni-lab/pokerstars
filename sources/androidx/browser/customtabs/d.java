package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.browser.customtabs.a;
import androidx.core.app.m;
import com.google.common.net.HttpHeaders;
import java.util.ArrayList;

public final class d {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final Intent f1634a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final Bundle f1635b;

    @RequiresApi
    private static class a {
        @Nullable
        static String a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    d(@NonNull Intent intent, @Nullable Bundle bundle) {
        this.f1634a = intent;
        this.f1635b = bundle;
    }

    public void a(@NonNull Context context, @NonNull Uri uri) {
        this.f1634a.setData(uri);
        androidx.core.content.a.startActivity(context, this.f1634a, this.f1635b);
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final Intent f1636a = new Intent("android.intent.action.VIEW");

        /* renamed from: b  reason: collision with root package name */
        private final a.C0022a f1637b = new a.C0022a();
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private ArrayList<Bundle> f1638c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private Bundle f1639d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private ArrayList<Bundle> f1640e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private SparseArray<Bundle> f1641f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private Bundle f1642g;

        /* renamed from: h  reason: collision with root package name */
        private int f1643h = 0;

        /* renamed from: i  reason: collision with root package name */
        private boolean f1644i = true;

        public b() {
        }

        @RequiresApi
        private void c() {
            Bundle bundle;
            String a10 = a.a();
            if (!TextUtils.isEmpty(a10)) {
                if (this.f1636a.hasExtra("com.android.browser.headers")) {
                    bundle = this.f1636a.getBundleExtra("com.android.browser.headers");
                } else {
                    bundle = new Bundle();
                }
                if (!bundle.containsKey(HttpHeaders.ACCEPT_LANGUAGE)) {
                    bundle.putString(HttpHeaders.ACCEPT_LANGUAGE, a10);
                    this.f1636a.putExtra("com.android.browser.headers", bundle);
                }
            }
        }

        private void f(@Nullable IBinder iBinder, @Nullable PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            m.b(bundle, "android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f1636a.putExtras(bundle);
        }

        @NonNull
        public d a() {
            if (!this.f1636a.hasExtra("android.support.customtabs.extra.SESSION")) {
                f((IBinder) null, (PendingIntent) null);
            }
            ArrayList<Bundle> arrayList = this.f1638c;
            if (arrayList != null) {
                this.f1636a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.f1640e;
            if (arrayList2 != null) {
                this.f1636a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f1636a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f1644i);
            this.f1636a.putExtras(this.f1637b.a().a());
            Bundle bundle = this.f1642g;
            if (bundle != null) {
                this.f1636a.putExtras(bundle);
            }
            if (this.f1641f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f1641f);
                this.f1636a.putExtras(bundle2);
            }
            this.f1636a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f1643h);
            if (Build.VERSION.SDK_INT >= 24) {
                c();
            }
            return new d(this.f1636a, this.f1639d);
        }

        @NonNull
        public b b(@NonNull Bitmap bitmap) {
            this.f1636a.putExtra("android.support.customtabs.extra.CLOSE_BUTTON_ICON", bitmap);
            return this;
        }

        @NonNull
        public b d(@NonNull a aVar) {
            this.f1642g = aVar.a();
            return this;
        }

        @NonNull
        public b e(@NonNull f fVar) {
            this.f1636a.setPackage(fVar.b().getPackageName());
            f(fVar.a(), fVar.c());
            return this;
        }

        public b(@Nullable f fVar) {
            if (fVar != null) {
                e(fVar);
            }
        }
    }
}

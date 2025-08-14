package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private final ICustomTabsService f1629a;

    /* renamed from: b  reason: collision with root package name */
    private final ComponentName f1630b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f1631c;

    class a extends ICustomTabsCallback.Stub {

        /* renamed from: a  reason: collision with root package name */
        private Handler f1632a = new Handler(Looper.getMainLooper());

        a(b bVar) {
        }

        public void extraCallback(String str, Bundle bundle) throws RemoteException {
        }

        public Bundle extraCallbackWithResult(@NonNull String str, @Nullable Bundle bundle) throws RemoteException {
            return null;
        }

        public void onActivityResized(int i10, int i11, @Nullable Bundle bundle) throws RemoteException {
        }

        public void onMessageChannelReady(Bundle bundle) throws RemoteException {
        }

        public void onNavigationEvent(int i10, Bundle bundle) {
        }

        public void onPostMessage(String str, Bundle bundle) throws RemoteException {
        }

        public void onRelationshipValidationResult(int i10, Uri uri, boolean z10, @Nullable Bundle bundle) throws RemoteException {
        }
    }

    c(ICustomTabsService iCustomTabsService, ComponentName componentName, Context context) {
        this.f1629a = iCustomTabsService;
        this.f1630b = componentName;
        this.f1631c = context;
    }

    public static boolean a(@NonNull Context context, @Nullable String str, @NonNull e eVar) {
        eVar.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, eVar, 33);
    }

    private ICustomTabsCallback.Stub b(@Nullable b bVar) {
        return new a(bVar);
    }

    @Nullable
    private f d(@Nullable b bVar, @Nullable PendingIntent pendingIntent) {
        boolean z10;
        ICustomTabsCallback.Stub b10 = b(bVar);
        if (pendingIntent != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                z10 = this.f1629a.newSessionWithExtras(b10, bundle);
            } catch (RemoteException unused) {
                return null;
            }
        } else {
            z10 = this.f1629a.newSession(b10);
        }
        if (!z10) {
            return null;
        }
        return new f(this.f1629a, b10, this.f1630b, pendingIntent);
    }

    @Nullable
    public f c(@Nullable b bVar) {
        return d(bVar, (PendingIntent) null);
    }

    public boolean e(long j10) {
        try {
            return this.f1629a.warmup(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }
}

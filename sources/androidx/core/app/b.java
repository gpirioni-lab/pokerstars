package androidx.core.app;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.app.SharedElementCallback$OnSharedElementsReadyListener;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class b extends androidx.core.content.a {

    /* renamed from: a  reason: collision with root package name */
    private static f f4293a;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String[] f4294a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f4295b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f4296c;

        a(String[] strArr, Activity activity, int i10) {
            this.f4294a = strArr;
            this.f4295b = activity;
            this.f4296c = i10;
        }

        public void run() {
            int[] iArr = new int[this.f4294a.length];
            PackageManager packageManager = this.f4295b.getPackageManager();
            String packageName = this.f4295b.getPackageName();
            int length = this.f4294a.length;
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = packageManager.checkPermission(this.f4294a[i10], packageName);
            }
            ((e) this.f4295b).onRequestPermissionsResult(this.f4296c, this.f4294a, iArr);
        }
    }

    @RequiresApi
    /* renamed from: androidx.core.app.b$b  reason: collision with other inner class name */
    static class C0038b {
        static void a(Activity activity) {
            activity.finishAffinity();
        }

        static void b(Activity activity, Intent intent, int i10, Bundle bundle) {
            activity.startActivityForResult(intent, i10, bundle);
        }

        static void c(Activity activity, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
            activity.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
        }
    }

    @RequiresApi
    static class c {
        static void a(Activity activity) {
            activity.finishAfterTransition();
        }

        static void b(Activity activity) {
            activity.postponeEnterTransition();
        }

        static void c(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setEnterSharedElementCallback(sharedElementCallback);
        }

        static void d(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setExitSharedElementCallback(sharedElementCallback);
        }

        static void e(Activity activity) {
            activity.startPostponedEnterTransition();
        }
    }

    @RequiresApi
    static class d {
        /* access modifiers changed from: package-private */
        public static void a(Object obj) {
            ((SharedElementCallback$OnSharedElementsReadyListener) obj).onSharedElementsReady();
        }

        static void b(Activity activity, String[] strArr, int i10) {
            activity.requestPermissions(strArr, i10);
        }

        static boolean c(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    public interface e {
        void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr);
    }

    public interface f {
        boolean a(@NonNull Activity activity, @NonNull String[] strArr, int i10);
    }

    public interface g {
        void validateRequestPermissionsRequestCode(int i10);
    }

    @RequiresApi
    static class h extends SharedElementCallback {

        /* renamed from: a  reason: collision with root package name */
        private final q1 f4297a;

        h(q1 q1Var) {
            this.f4297a = q1Var;
        }

        public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
            return this.f4297a.b(view, matrix, rectF);
        }

        public View onCreateSnapshotView(Context context, Parcelable parcelable) {
            return this.f4297a.c(context, parcelable);
        }

        public void onMapSharedElements(List<String> list, Map<String, View> map) {
            this.f4297a.d(list, map);
        }

        public void onRejectSharedElements(List<View> list) {
            this.f4297a.e(list);
        }

        public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
            this.f4297a.f(list, list2, list3);
        }

        public void onSharedElementStart(List<String> list, List<View> list2, List<View> list3) {
            this.f4297a.g(list, list2, list3);
        }

        @RequiresApi
        public void onSharedElementsArrived(List<String> list, List<View> list2, SharedElementCallback$OnSharedElementsReadyListener sharedElementCallback$OnSharedElementsReadyListener) {
            this.f4297a.h(list, list2, new e(sharedElementCallback$OnSharedElementsReadyListener));
        }
    }

    public static void b(@NonNull Activity activity) {
        C0038b.a(activity);
    }

    public static void c(@NonNull Activity activity) {
        c.a(activity);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d(Activity activity) {
        if (!activity.isFinishing() && !g.i(activity)) {
            activity.recreate();
        }
    }

    public static void e(@NonNull Activity activity) {
        c.b(activity);
    }

    public static void f(@NonNull Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new Handler(activity.getMainLooper()).post(new a(activity));
        }
    }

    public static void g(@NonNull Activity activity, @NonNull String[] strArr, int i10) {
        String[] strArr2;
        f fVar = f4293a;
        if (fVar == null || !fVar.a(activity, strArr, i10)) {
            HashSet hashSet = new HashSet();
            int i11 = 0;
            while (i11 < strArr.length) {
                if (!TextUtils.isEmpty(strArr[i11])) {
                    if (!androidx.core.os.a.c() && TextUtils.equals(strArr[i11], "android.permission.POST_NOTIFICATIONS")) {
                        hashSet.add(Integer.valueOf(i11));
                    }
                    i11++;
                } else {
                    throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
                }
            }
            int size = hashSet.size();
            if (size > 0) {
                strArr2 = new String[(strArr.length - size)];
            } else {
                strArr2 = strArr;
            }
            if (size > 0) {
                if (size != strArr.length) {
                    int i12 = 0;
                    for (int i13 = 0; i13 < strArr.length; i13++) {
                        if (!hashSet.contains(Integer.valueOf(i13))) {
                            strArr2[i12] = strArr[i13];
                            i12++;
                        }
                    }
                } else {
                    return;
                }
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (activity instanceof g) {
                    ((g) activity).validateRequestPermissionsRequestCode(i10);
                }
                d.b(activity, strArr, i10);
            } else if (activity instanceof e) {
                new Handler(Looper.getMainLooper()).post(new a(strArr2, activity, i10));
            }
        }
    }

    public static void h(@NonNull Activity activity, @Nullable q1 q1Var) {
        h hVar;
        if (q1Var != null) {
            hVar = new h(q1Var);
        } else {
            hVar = null;
        }
        c.c(activity, hVar);
    }

    public static void i(@NonNull Activity activity, @Nullable q1 q1Var) {
        h hVar;
        if (q1Var != null) {
            hVar = new h(q1Var);
        } else {
            hVar = null;
        }
        c.d(activity, hVar);
    }

    public static boolean j(@NonNull Activity activity, @NonNull String str) {
        if ((androidx.core.os.a.c() || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) && Build.VERSION.SDK_INT >= 23) {
            return d.c(activity, str);
        }
        return false;
    }

    public static void k(@NonNull Activity activity, @NonNull Intent intent, int i10, @Nullable Bundle bundle) {
        C0038b.b(activity, intent, i10, bundle);
    }

    public static void l(@NonNull Activity activity, @NonNull IntentSender intentSender, int i10, @Nullable Intent intent, int i11, int i12, int i13, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        C0038b.c(activity, intentSender, i10, intent, i11, i12, i13, bundle);
    }

    public static void m(@NonNull Activity activity) {
        c.e(activity);
    }
}

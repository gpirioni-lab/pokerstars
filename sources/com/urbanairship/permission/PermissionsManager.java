package com.urbanairship.permission;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.PendingResult;
import com.urbanairship.UALog;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.app.GlobalActivityMonitor;
import com.urbanairship.app.SimpleActivityListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import ti.c;
import ti.d;
import ti.e;
import ti.f;
import ti.g;
import ti.h;
import ti.i;
import ti.j;
import ti.k;
import ti.l;

public class PermissionsManager {

    /* renamed from: a  reason: collision with root package name */
    private final Context f37489a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Permission, PermissionDelegate> f37490b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final List<androidx.core.util.a<Permission>> f37491c = new CopyOnWriteArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final Map<Permission, PermissionStatus> f37492d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final Handler f37493e = new Handler(Looper.getMainLooper());

    /* renamed from: f  reason: collision with root package name */
    private final List<OnPermissionStatusChangedListener> f37494f = new CopyOnWriteArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final Map<PermissionDelegate, PendingResult<PermissionRequestResult>> f37495g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    private final Map<PermissionDelegate, PendingResult<PermissionStatus>> f37496h = new HashMap();

    class a extends SimpleActivityListener {
        a() {
        }

        public void onActivityResumed(@NonNull Activity activity) {
            PermissionsManager.this.u();
        }
    }

    private PermissionsManager(@NonNull Context context) {
        this.f37489a = context.getApplicationContext();
    }

    private PermissionDelegate j(Permission permission) {
        PermissionDelegate permissionDelegate;
        synchronized (this.f37490b) {
            permissionDelegate = this.f37490b.get(permission);
        }
        return permissionDelegate;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(Permission permission, PendingResult pendingResult, PermissionDelegate permissionDelegate, PermissionStatus permissionStatus) {
        UALog.d("Check permission %s status result: %s", permission, permissionStatus);
        r(permission, permissionStatus);
        pendingResult.setResult(permissionStatus);
        synchronized (this.f37496h) {
            this.f37496h.remove(permissionDelegate);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(PermissionDelegate permissionDelegate, Permission permission, PendingResult pendingResult) {
        permissionDelegate.checkPermissionStatus(this.f37489a, new l(this, permission, pendingResult, permissionDelegate));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PendingResult m(Permission permission, PermissionDelegate permissionDelegate) {
        PendingResult pendingResult = new PendingResult();
        if (permissionDelegate == null) {
            UALog.d("No delegate for permission %s", permission);
            pendingResult.setResult(PermissionStatus.NOT_DETERMINED);
            return pendingResult;
        }
        synchronized (this.f37496h) {
            this.f37496h.put(permissionDelegate, pendingResult);
        }
        this.f37493e.post(new i(this, permissionDelegate, permission, pendingResult));
        return pendingResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(Permission permission, PendingResult pendingResult, PermissionDelegate permissionDelegate, PermissionRequestResult permissionRequestResult) {
        UALog.d("Permission %s request result: %s", permission, permissionRequestResult);
        r(permission, permissionRequestResult.getPermissionStatus());
        pendingResult.setResult(permissionRequestResult);
        synchronized (this.f37495g) {
            this.f37495g.remove(permissionDelegate);
        }
    }

    public static PermissionsManager newPermissionsManager(@NonNull Context context) {
        return newPermissionsManager(context, GlobalActivityMonitor.shared(context));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(PermissionDelegate permissionDelegate, Permission permission, PendingResult pendingResult) {
        permissionDelegate.requestPermission(this.f37489a, new k(this, permission, pendingResult, permissionDelegate));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PendingResult p(Permission permission, PermissionDelegate permissionDelegate) {
        PendingResult pendingResult = new PendingResult();
        if (permissionDelegate == null) {
            UALog.d("No delegate for permission %s", permission);
            pendingResult.setResult(PermissionRequestResult.notDetermined());
            return pendingResult;
        }
        synchronized (this.f37495g) {
            this.f37495g.put(permissionDelegate, pendingResult);
        }
        this.f37493e.post(new j(this, permissionDelegate, permission, pendingResult));
        return pendingResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Permission permission, PermissionRequestResult permissionRequestResult) {
        if (permissionRequestResult != null && permissionRequestResult.getPermissionStatus() == PermissionStatus.GRANTED) {
            for (androidx.core.util.a<Permission> accept : this.f37491c) {
                accept.accept(permission);
            }
        }
    }

    private <T> PendingResult<T> s(Permission permission, Map<PermissionDelegate, PendingResult<T>> map, j0.a<PermissionDelegate, PendingResult<T>> aVar) {
        PendingResult<T> pendingResult;
        PermissionDelegate j10 = j(permission);
        if (j10 == null || (pendingResult = map.get(j10)) == null) {
            return aVar.apply(j10);
        }
        return pendingResult;
    }

    /* access modifiers changed from: private */
    /* renamed from: t */
    public void r(@NonNull Permission permission, @NonNull PermissionStatus permissionStatus) {
        PermissionStatus permissionStatus2 = this.f37492d.get(permission);
        if (!(permissionStatus2 == null || permissionStatus2 == permissionStatus)) {
            for (OnPermissionStatusChangedListener onPermissionStatusChanged : this.f37494f) {
                onPermissionStatusChanged.onPermissionStatusChanged(permission, permissionStatus);
            }
        }
        this.f37492d.put(permission, permissionStatus);
    }

    /* access modifiers changed from: private */
    public void u() {
        for (Permission next : getConfiguredPermissions()) {
            checkPermissionStatus(next, new h(this, next));
        }
    }

    public void addAirshipEnabler(@NonNull androidx.core.util.a<Permission> aVar) {
        this.f37491c.add(aVar);
    }

    public void addOnPermissionStatusChangedListener(@NonNull OnPermissionStatusChangedListener onPermissionStatusChangedListener) {
        this.f37494f.add(onPermissionStatusChangedListener);
    }

    public void checkPermissionStatus(@NonNull Permission permission, @NonNull androidx.core.util.a<PermissionStatus> aVar) {
        PendingResult<PermissionStatus> checkPermissionStatus = checkPermissionStatus(permission);
        Objects.requireNonNull(aVar);
        checkPermissionStatus.addResultCallback(new g(aVar));
    }

    @NonNull
    public Set<Permission> getConfiguredPermissions() {
        Set<Permission> keySet;
        synchronized (this.f37490b) {
            keySet = this.f37490b.keySet();
        }
        return keySet;
    }

    public void removeOnPermissionStatusChangedListener(@NonNull OnPermissionStatusChangedListener onPermissionStatusChangedListener) {
        this.f37494f.remove(onPermissionStatusChangedListener);
    }

    public void requestPermission(@NonNull Permission permission, @NonNull androidx.core.util.a<PermissionRequestResult> aVar) {
        requestPermission(permission, false, aVar);
    }

    public void setPermissionDelegate(@NonNull Permission permission, @Nullable PermissionDelegate permissionDelegate) {
        synchronized (this.f37490b) {
            this.f37490b.put(permission, permissionDelegate);
            checkPermissionStatus(permission);
        }
    }

    @VisibleForTesting
    public static PermissionsManager newPermissionsManager(@NonNull Context context, @NonNull ActivityMonitor activityMonitor) {
        PermissionsManager permissionsManager = new PermissionsManager(context);
        activityMonitor.addActivityListener(new a());
        return permissionsManager;
    }

    @NonNull
    public PendingResult<PermissionStatus> checkPermissionStatus(@NonNull Permission permission) {
        PendingResult<PermissionStatus> s10;
        UALog.d("Checking permission for %s", permission);
        synchronized (this.f37496h) {
            s10 = s(permission, this.f37496h, new c(this, permission));
        }
        return s10;
    }

    public void requestPermission(@NonNull Permission permission, boolean z10, @NonNull androidx.core.util.a<PermissionRequestResult> aVar) {
        PendingResult<PermissionRequestResult> requestPermission = requestPermission(permission, z10);
        Objects.requireNonNull(aVar);
        requestPermission.addResultCallback(new f(aVar));
    }

    @NonNull
    public PendingResult<PermissionRequestResult> requestPermission(@NonNull Permission permission) {
        return requestPermission(permission, false);
    }

    @NonNull
    public PendingResult<PermissionRequestResult> requestPermission(@NonNull Permission permission, boolean z10) {
        PendingResult<PermissionRequestResult> s10;
        UALog.d("Requesting permission for %s", permission);
        synchronized (this.f37495g) {
            s10 = s(permission, this.f37495g, new d(this, permission));
            if (z10) {
                s10.addResultCallback(new e(this, permission));
            }
        }
        return s10;
    }
}

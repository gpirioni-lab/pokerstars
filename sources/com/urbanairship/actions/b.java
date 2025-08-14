package com.urbanairship.actions;

import android.os.ResultReceiver;
import androidx.core.util.a;
import com.urbanairship.actions.PromptPermissionAction;
import com.urbanairship.app.GlobalActivityMonitor;
import com.urbanairship.permission.PermissionStatus;

public final /* synthetic */ class b implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PromptPermissionAction.a f36389a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PromptPermissionAction.Args f36390b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PermissionStatus f36391c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ResultReceiver f36392d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ GlobalActivityMonitor f36393e;

    public /* synthetic */ b(PromptPermissionAction.a aVar, PromptPermissionAction.Args args, PermissionStatus permissionStatus, ResultReceiver resultReceiver, GlobalActivityMonitor globalActivityMonitor) {
        this.f36389a = aVar;
        this.f36390b = args;
        this.f36391c = permissionStatus;
        this.f36392d = resultReceiver;
        this.f36393e = globalActivityMonitor;
    }

    public final void accept(Object obj) {
        this.f36389a.b(this.f36390b, this.f36391c, this.f36392d, this.f36393e, (PermissionStatus) obj);
    }
}

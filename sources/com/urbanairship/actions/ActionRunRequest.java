package com.urbanairship.actions;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.actions.ActionRegistry;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

public class ActionRunRequest {

    /* renamed from: a  reason: collision with root package name */
    private ActionRegistry f36349a;

    /* renamed from: b  reason: collision with root package name */
    private String f36350b;

    /* renamed from: c  reason: collision with root package name */
    private Action f36351c;

    /* renamed from: d  reason: collision with root package name */
    private ActionValue f36352d;

    /* renamed from: e  reason: collision with root package name */
    private Bundle f36353e;

    /* renamed from: f  reason: collision with root package name */
    private Executor f36354f = AirshipExecutors.threadPoolExecutor();

    /* renamed from: g  reason: collision with root package name */
    private int f36355g = 0;

    class a extends c {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Semaphore f36356d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(ActionArguments actionArguments, Semaphore semaphore) {
            super(actionArguments);
            this.f36356d = semaphore;
        }

        /* access modifiers changed from: package-private */
        public void b(@NonNull ActionArguments actionArguments, @NonNull ActionResult actionResult) {
            this.f36356d.release();
        }
    }

    class b extends c {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ActionCompletionCallback f36358d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Handler f36359e;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ ActionArguments f36361a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ ActionResult f36362b;

            a(ActionArguments actionArguments, ActionResult actionResult) {
                this.f36361a = actionArguments;
                this.f36362b = actionResult;
            }

            public void run() {
                b.this.f36358d.onFinish(this.f36361a, this.f36362b);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ActionArguments actionArguments, ActionCompletionCallback actionCompletionCallback, Handler handler) {
            super(actionArguments);
            this.f36358d = actionCompletionCallback;
            this.f36359e = handler;
        }

        /* access modifiers changed from: package-private */
        public void b(@NonNull ActionArguments actionArguments, @NonNull ActionResult actionResult) {
            if (this.f36358d != null) {
                if (this.f36359e.getLooper() == Looper.myLooper()) {
                    this.f36358d.onFinish(actionArguments, actionResult);
                } else {
                    this.f36359e.post(new a(actionArguments, actionResult));
                }
            }
        }
    }

    private abstract class c implements Runnable {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public volatile ActionResult f36364a;

        /* renamed from: b  reason: collision with root package name */
        private final ActionArguments f36365b;

        public c(@NonNull ActionArguments actionArguments) {
            this.f36365b = actionArguments;
        }

        /* access modifiers changed from: package-private */
        public abstract void b(@NonNull ActionArguments actionArguments, @NonNull ActionResult actionResult);

        public final void run() {
            this.f36364a = ActionRunRequest.this.c(this.f36365b);
            b(this.f36365b, this.f36364a);
        }
    }

    private ActionRunRequest(@NonNull String str, @Nullable ActionRegistry actionRegistry) {
        this.f36350b = str;
        this.f36349a = actionRegistry;
    }

    @NonNull
    private ActionArguments b() {
        Bundle bundle;
        if (this.f36353e == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(this.f36353e);
        }
        String str = this.f36350b;
        if (str != null) {
            bundle.putString(ActionArguments.REGISTRY_ACTION_NAME_METADATA, str);
        }
        return new ActionArguments(this.f36355g, this.f36352d, bundle);
    }

    /* access modifiers changed from: private */
    @NonNull
    public ActionResult c(@NonNull ActionArguments actionArguments) {
        String str = this.f36350b;
        if (str != null) {
            ActionRegistry.Entry d10 = d(str);
            if (d10 == null) {
                return ActionResult.a(3);
            }
            if (d10.getPredicate() == null || d10.getPredicate().apply(actionArguments)) {
                return d10.getActionForSituation(this.f36355g).a(actionArguments);
            }
            UALog.i("Action %s will not be run. Registry predicate rejected the arguments: %s", this.f36350b, actionArguments);
            return ActionResult.a(2);
        }
        Action action = this.f36351c;
        if (action != null) {
            return action.a(actionArguments);
        }
        return ActionResult.a(3);
    }

    @NonNull
    public static ActionRunRequest createRequest(@NonNull String str) {
        return new ActionRunRequest(str, (ActionRegistry) null);
    }

    @Nullable
    private ActionRegistry.Entry d(@NonNull String str) {
        ActionRegistry actionRegistry = this.f36349a;
        if (actionRegistry != null) {
            return actionRegistry.getEntry(str);
        }
        return UAirship.shared().getActionRegistry().getEntry(str);
    }

    private boolean e(@NonNull ActionArguments actionArguments) {
        Action action = this.f36351c;
        if (action != null) {
            return action.shouldRunOnMainThread();
        }
        ActionRegistry.Entry d10 = d(this.f36350b);
        if (d10 == null || !d10.getActionForSituation(actionArguments.getSituation()).shouldRunOnMainThread()) {
            return false;
        }
        return true;
    }

    public void run() {
        run((Looper) null, (ActionCompletionCallback) null);
    }

    @NonNull
    public ActionResult runSync() {
        ActionArguments b10 = b();
        Semaphore semaphore = new Semaphore(0);
        a aVar = new a(b10, semaphore);
        if (e(b10)) {
            new Handler(Looper.getMainLooper()).post(aVar);
        } else {
            this.f36354f.execute(aVar);
        }
        try {
            semaphore.acquire();
            return aVar.f36364a;
        } catch (InterruptedException e10) {
            UALog.e("Failed to run action with arguments %s", b10);
            Thread.currentThread().interrupt();
            return ActionResult.newErrorResult(e10);
        }
    }

    @NonNull
    public ActionRunRequest setExecutor(@NonNull Executor executor) {
        this.f36354f = executor;
        return this;
    }

    @NonNull
    public ActionRunRequest setMetadata(@Nullable Bundle bundle) {
        this.f36353e = bundle;
        return this;
    }

    @NonNull
    public ActionRunRequest setSituation(int i10) {
        this.f36355g = i10;
        return this;
    }

    @NonNull
    public ActionRunRequest setValue(@Nullable ActionValue actionValue) {
        this.f36352d = actionValue;
        return this;
    }

    @NonNull
    public static ActionRunRequest createRequest(@NonNull String str, @Nullable ActionRegistry actionRegistry) {
        return new ActionRunRequest(str, actionRegistry);
    }

    public void run(@Nullable ActionCompletionCallback actionCompletionCallback) {
        run((Looper) null, actionCompletionCallback);
    }

    @NonNull
    public ActionRunRequest setValue(@Nullable Object obj) {
        try {
            this.f36352d = ActionValue.wrap(obj);
            return this;
        } catch (ActionValueException e10) {
            throw new IllegalArgumentException("Unable to wrap object: " + obj + " as an ActionValue.", e10);
        }
    }

    @NonNull
    public static ActionRunRequest createRequest(@NonNull Action action) {
        if (action != null) {
            return new ActionRunRequest(action);
        }
        throw new IllegalArgumentException("Unable to run null action");
    }

    public void run(@Nullable Looper looper, @Nullable ActionCompletionCallback actionCompletionCallback) {
        if (looper == null && (looper = Looper.myLooper()) == null) {
            looper = Looper.getMainLooper();
        }
        ActionArguments b10 = b();
        b bVar = new b(b10, actionCompletionCallback, new Handler(looper));
        if (!e(b10)) {
            this.f36354f.execute(bVar);
        } else if (Looper.myLooper() == Looper.getMainLooper()) {
            bVar.run();
        } else {
            new Handler(Looper.getMainLooper()).post(bVar);
        }
    }

    @VisibleForTesting
    public ActionRunRequest(@NonNull Action action) {
        this.f36351c = action;
    }
}

package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.c1;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.x;
import androidx.savedstate.a;
import b3.c;
import b3.d;
import b3.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public class h extends Dialog implements v, o, d {
    private x _lifecycleRegistry;
    @NotNull
    private final OnBackPressedDispatcher onBackPressedDispatcher;
    @NotNull
    private final c savedStateRegistryController;

    public h(@NotNull Context context) {
        this(context, 0, 2, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(Context context, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? 0 : i10);
    }

    private final x getLifecycleRegistry() {
        x xVar = this._lifecycleRegistry;
        if (xVar != null) {
            return xVar;
        }
        x xVar2 = new x(this);
        this._lifecycleRegistry = xVar2;
        return xVar2;
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    private final void initViewTreeOwners() {
        c1.a(getWindow().getDecorView(), this);
        r.a(getWindow().getDecorView(), this);
        e.a(getWindow().getDecorView(), this);
    }

    /* access modifiers changed from: private */
    public static final void onBackPressedDispatcher$lambda$1(h hVar) {
        super.onBackPressed();
    }

    public void addContentView(@NotNull View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        super.addContentView(view, layoutParams);
    }

    @NotNull
    public m getLifecycle() {
        return getLifecycleRegistry();
    }

    @NotNull
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.onBackPressedDispatcher;
    }

    @NotNull
    public a getSavedStateRegistry() {
        return this.savedStateRegistryController.b();
    }

    public void onBackPressed() {
        this.onBackPressedDispatcher.f();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            this.onBackPressedDispatcher.g(getOnBackInvokedDispatcher());
        }
        this.savedStateRegistryController.d(bundle);
        getLifecycleRegistry().i(m.a.ON_CREATE);
    }

    @NotNull
    public Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        this.savedStateRegistryController.e(onSaveInstanceState);
        return onSaveInstanceState;
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        getLifecycleRegistry().i(m.a.ON_RESUME);
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        getLifecycleRegistry().i(m.a.ON_DESTROY);
        this._lifecycleRegistry = null;
        super.onStop();
    }

    public void setContentView(int i10) {
        initViewTreeOwners();
        super.setContentView(i10);
    }

    public h(@NotNull Context context, int i10) {
        super(context, i10);
        this.savedStateRegistryController = c.f7985d.a(this);
        this.onBackPressedDispatcher = new OnBackPressedDispatcher(new g(this));
    }

    public void setContentView(@NotNull View view) {
        initViewTreeOwners();
        super.setContentView(view);
    }

    public void setContentView(@NotNull View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        super.setContentView(view, layoutParams);
    }
}

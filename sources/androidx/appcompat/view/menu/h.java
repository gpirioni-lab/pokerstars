package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.appcompat.app.c;
import androidx.appcompat.view.menu.m;
import c0.g;

class h implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, m.a {

    /* renamed from: a  reason: collision with root package name */
    private g f932a;

    /* renamed from: b  reason: collision with root package name */
    private c f933b;

    /* renamed from: c  reason: collision with root package name */
    e f934c;

    /* renamed from: d  reason: collision with root package name */
    private m.a f935d;

    public h(g gVar) {
        this.f932a = gVar;
    }

    public boolean a(@NonNull g gVar) {
        m.a aVar = this.f935d;
        if (aVar != null) {
            return aVar.a(gVar);
        }
        return false;
    }

    public void b() {
        c cVar = this.f933b;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    public void c(IBinder iBinder) {
        g gVar = this.f932a;
        c.a aVar = new c.a(gVar.getContext());
        e eVar = new e(aVar.getContext(), g.f8320j);
        this.f934c = eVar;
        eVar.setCallback(this);
        this.f932a.addMenuPresenter(this.f934c);
        aVar.setAdapter(this.f934c.a(), this);
        View headerView = gVar.getHeaderView();
        if (headerView != null) {
            aVar.setCustomTitle(headerView);
        } else {
            aVar.setIcon(gVar.getHeaderIcon()).setTitle(gVar.getHeaderTitle());
        }
        aVar.setOnKeyListener(this);
        c create = aVar.create();
        this.f933b = create;
        create.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f933b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f933b.show();
    }

    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f932a.performItemAction((i) this.f934c.a().getItem(i10), 0);
    }

    public void onCloseMenu(@NonNull g gVar, boolean z10) {
        if (z10 || gVar == this.f932a) {
            b();
        }
        m.a aVar = this.f935d;
        if (aVar != null) {
            aVar.onCloseMenu(gVar, z10);
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        this.f934c.onCloseMenu(this.f932a, true);
    }

    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f933b.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f933b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f932a.close(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f932a.performShortcut(i10, keyEvent, 0);
    }
}

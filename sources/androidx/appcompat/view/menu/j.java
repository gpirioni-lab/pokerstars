package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import androidx.core.view.b;
import java.lang.reflect.Method;

public class j extends c implements MenuItem {

    /* renamed from: d  reason: collision with root package name */
    private final u1.b f963d;

    /* renamed from: e  reason: collision with root package name */
    private Method f964e;

    private class a extends androidx.core.view.b {

        /* renamed from: d  reason: collision with root package name */
        final ActionProvider f965d;

        a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f965d = actionProvider;
        }

        public boolean a() {
            return this.f965d.hasSubMenu();
        }

        public View c() {
            return this.f965d.onCreateActionView();
        }

        public boolean e() {
            return this.f965d.onPerformDefaultAction();
        }

        public void f(SubMenu subMenu) {
            this.f965d.onPrepareSubMenu(j.this.d(subMenu));
        }
    }

    @RequiresApi
    private class b extends a implements ActionProvider.VisibilityListener {

        /* renamed from: f  reason: collision with root package name */
        private b.C0054b f967f;

        b(Context context, ActionProvider actionProvider) {
            super(context, actionProvider);
        }

        public boolean b() {
            return this.f965d.isVisible();
        }

        public View d(MenuItem menuItem) {
            return this.f965d.onCreateActionView(menuItem);
        }

        public boolean g() {
            return this.f965d.overridesItemVisibility();
        }

        public void j(b.C0054b bVar) {
            b bVar2;
            this.f967f = bVar;
            ActionProvider actionProvider = this.f965d;
            if (bVar != null) {
                bVar2 = this;
            } else {
                bVar2 = null;
            }
            actionProvider.setVisibilityListener(bVar2);
        }

        public void onActionProviderVisibilityChanged(boolean z10) {
            b.C0054b bVar = this.f967f;
            if (bVar != null) {
                bVar.onActionProviderVisibilityChanged(z10);
            }
        }
    }

    static class c extends FrameLayout implements androidx.appcompat.view.c {

        /* renamed from: a  reason: collision with root package name */
        final CollapsibleActionView f969a;

        c(View view) {
            super(view.getContext());
            this.f969a = (CollapsibleActionView) view;
            addView(view);
        }

        /* access modifiers changed from: package-private */
        public View a() {
            return (View) this.f969a;
        }

        public void onActionViewCollapsed() {
            this.f969a.onActionViewCollapsed();
        }

        public void onActionViewExpanded() {
            this.f969a.onActionViewExpanded();
        }
    }

    private class d implements MenuItem.OnActionExpandListener {

        /* renamed from: a  reason: collision with root package name */
        private final MenuItem.OnActionExpandListener f970a;

        d(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f970a = onActionExpandListener;
        }

        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f970a.onMenuItemActionCollapse(j.this.c(menuItem));
        }

        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f970a.onMenuItemActionExpand(j.this.c(menuItem));
        }
    }

    private class e implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a  reason: collision with root package name */
        private final MenuItem.OnMenuItemClickListener f972a;

        e(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f972a = onMenuItemClickListener;
        }

        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f972a.onMenuItemClick(j.this.c(menuItem));
        }
    }

    public j(Context context, u1.b bVar) {
        super(context);
        if (bVar != null) {
            this.f963d = bVar;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    public boolean collapseActionView() {
        return this.f963d.collapseActionView();
    }

    public boolean expandActionView() {
        return this.f963d.expandActionView();
    }

    public ActionProvider getActionProvider() {
        androidx.core.view.b a10 = this.f963d.a();
        if (a10 instanceof a) {
            return ((a) a10).f965d;
        }
        return null;
    }

    public View getActionView() {
        View actionView = this.f963d.getActionView();
        if (actionView instanceof c) {
            return ((c) actionView).a();
        }
        return actionView;
    }

    public int getAlphabeticModifiers() {
        return this.f963d.getAlphabeticModifiers();
    }

    public char getAlphabeticShortcut() {
        return this.f963d.getAlphabeticShortcut();
    }

    public CharSequence getContentDescription() {
        return this.f963d.getContentDescription();
    }

    public int getGroupId() {
        return this.f963d.getGroupId();
    }

    public Drawable getIcon() {
        return this.f963d.getIcon();
    }

    public ColorStateList getIconTintList() {
        return this.f963d.getIconTintList();
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f963d.getIconTintMode();
    }

    public Intent getIntent() {
        return this.f963d.getIntent();
    }

    public int getItemId() {
        return this.f963d.getItemId();
    }

    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f963d.getMenuInfo();
    }

    public int getNumericModifiers() {
        return this.f963d.getNumericModifiers();
    }

    public char getNumericShortcut() {
        return this.f963d.getNumericShortcut();
    }

    public int getOrder() {
        return this.f963d.getOrder();
    }

    public SubMenu getSubMenu() {
        return d(this.f963d.getSubMenu());
    }

    public CharSequence getTitle() {
        return this.f963d.getTitle();
    }

    public CharSequence getTitleCondensed() {
        return this.f963d.getTitleCondensed();
    }

    public CharSequence getTooltipText() {
        return this.f963d.getTooltipText();
    }

    public void h(boolean z10) {
        try {
            if (this.f964e == null) {
                this.f964e = this.f963d.getClass().getDeclaredMethod("setExclusiveCheckable", new Class[]{Boolean.TYPE});
            }
            this.f964e.invoke(this.f963d, new Object[]{Boolean.valueOf(z10)});
        } catch (Exception e10) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e10);
        }
    }

    public boolean hasSubMenu() {
        return this.f963d.hasSubMenu();
    }

    public boolean isActionViewExpanded() {
        return this.f963d.isActionViewExpanded();
    }

    public boolean isCheckable() {
        return this.f963d.isCheckable();
    }

    public boolean isChecked() {
        return this.f963d.isChecked();
    }

    public boolean isEnabled() {
        return this.f963d.isEnabled();
    }

    public boolean isVisible() {
        return this.f963d.isVisible();
    }

    public MenuItem setActionProvider(ActionProvider actionProvider) {
        b bVar = new b(this.f876a, actionProvider);
        u1.b bVar2 = this.f963d;
        if (actionProvider == null) {
            bVar = null;
        }
        bVar2.b(bVar);
        return this;
    }

    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new c(view);
        }
        this.f963d.setActionView(view);
        return this;
    }

    public MenuItem setAlphabeticShortcut(char c10) {
        this.f963d.setAlphabeticShortcut(c10);
        return this;
    }

    public MenuItem setCheckable(boolean z10) {
        this.f963d.setCheckable(z10);
        return this;
    }

    public MenuItem setChecked(boolean z10) {
        this.f963d.setChecked(z10);
        return this;
    }

    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f963d.setContentDescription(charSequence);
        return this;
    }

    public MenuItem setEnabled(boolean z10) {
        this.f963d.setEnabled(z10);
        return this;
    }

    public MenuItem setIcon(Drawable drawable) {
        this.f963d.setIcon(drawable);
        return this;
    }

    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f963d.setIconTintList(colorStateList);
        return this;
    }

    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f963d.setIconTintMode(mode);
        return this;
    }

    public MenuItem setIntent(Intent intent) {
        this.f963d.setIntent(intent);
        return this;
    }

    public MenuItem setNumericShortcut(char c10) {
        this.f963d.setNumericShortcut(c10);
        return this;
    }

    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        d dVar;
        u1.b bVar = this.f963d;
        if (onActionExpandListener != null) {
            dVar = new d(onActionExpandListener);
        } else {
            dVar = null;
        }
        bVar.setOnActionExpandListener(dVar);
        return this;
    }

    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        e eVar;
        u1.b bVar = this.f963d;
        if (onMenuItemClickListener != null) {
            eVar = new e(onMenuItemClickListener);
        } else {
            eVar = null;
        }
        bVar.setOnMenuItemClickListener(eVar);
        return this;
    }

    public MenuItem setShortcut(char c10, char c11) {
        this.f963d.setShortcut(c10, c11);
        return this;
    }

    public void setShowAsAction(int i10) {
        this.f963d.setShowAsAction(i10);
    }

    public MenuItem setShowAsActionFlags(int i10) {
        this.f963d.setShowAsActionFlags(i10);
        return this;
    }

    public MenuItem setTitle(CharSequence charSequence) {
        this.f963d.setTitle(charSequence);
        return this;
    }

    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f963d.setTitleCondensed(charSequence);
        return this;
    }

    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f963d.setTooltipText(charSequence);
        return this;
    }

    public MenuItem setVisible(boolean z10) {
        return this.f963d.setVisible(z10);
    }

    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f963d.setAlphabeticShortcut(c10, i10);
        return this;
    }

    public MenuItem setIcon(int i10) {
        this.f963d.setIcon(i10);
        return this;
    }

    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f963d.setNumericShortcut(c10, i10);
        return this;
    }

    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f963d.setShortcut(c10, c11, i10, i11);
        return this;
    }

    public MenuItem setTitle(int i10) {
        this.f963d.setTitle(i10);
        return this;
    }

    public MenuItem setActionView(int i10) {
        this.f963d.setActionView(i10);
        View actionView = this.f963d.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f963d.setActionView((View) new c(actionView));
        }
        return this;
    }
}

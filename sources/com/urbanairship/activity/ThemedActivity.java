package com.urbanairship.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.g;
import androidx.fragment.app.s;

public abstract class ThemedActivity extends s {

    /* renamed from: g  reason: collision with root package name */
    private static Boolean f36395g;

    /* renamed from: f  reason: collision with root package name */
    private a f36396f;

    static boolean s(@NonNull Activity activity) {
        int identifier;
        if (f36395g == null) {
            try {
                int i10 = g.f585j;
                f36395g = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f36395g = Boolean.FALSE;
            }
        }
        if (!f36395g.booleanValue() || (identifier = activity.getResources().getIdentifier("colorPrimary", "attr", activity.getPackageName())) == 0) {
            return false;
        }
        TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(new int[]{identifier});
        boolean hasValue = obtainStyledAttributes.hasValue(0);
        obtainStyledAttributes.recycle();
        return hasValue;
    }

    @SuppressLint({"UnknownNullness"})
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a aVar = this.f36396f;
        if (aVar != null) {
            aVar.a(view, layoutParams);
        } else {
            super.addContentView(view, layoutParams);
        }
    }

    @NonNull
    public MenuInflater getMenuInflater() {
        a aVar = this.f36396f;
        if (aVar != null) {
            return aVar.c();
        }
        return super.getMenuInflater();
    }

    public void invalidateOptionsMenu() {
        a aVar = this.f36396f;
        if (aVar != null) {
            aVar.d();
        } else {
            super.invalidateOptionsMenu();
        }
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a aVar = this.f36396f;
        if (aVar != null) {
            aVar.e(configuration);
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        if (s(this)) {
            this.f36396f = a.b(this);
        }
        a aVar = this.f36396f;
        if (aVar != null) {
            aVar.f(bundle);
        }
        super.onCreate(bundle);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        a aVar = this.f36396f;
        if (aVar != null) {
            aVar.g();
        }
    }

    /* access modifiers changed from: protected */
    public void onPostCreate(@Nullable Bundle bundle) {
        super.onPostCreate(bundle);
        a aVar = this.f36396f;
        if (aVar != null) {
            aVar.h(bundle);
        }
    }

    /* access modifiers changed from: protected */
    public void onPostResume() {
        super.onPostResume();
        a aVar = this.f36396f;
        if (aVar != null) {
            aVar.i();
        }
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        a aVar = this.f36396f;
        if (aVar != null) {
            aVar.j();
        }
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"UnknownNullness"})
    public void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        a aVar = this.f36396f;
        if (aVar != null) {
            aVar.n(charSequence);
        }
    }

    public void setContentView(int i10) {
        a aVar = this.f36396f;
        if (aVar != null) {
            aVar.k(i10);
        } else {
            super.setContentView(i10);
        }
    }

    @SuppressLint({"UnknownNullness"})
    public void setContentView(View view) {
        a aVar = this.f36396f;
        if (aVar != null) {
            aVar.l(view);
        } else {
            super.setContentView(view);
        }
    }

    @SuppressLint({"UnknownNullness"})
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a aVar = this.f36396f;
        if (aVar != null) {
            aVar.m(view, layoutParams);
        } else {
            super.setContentView(view, layoutParams);
        }
    }
}

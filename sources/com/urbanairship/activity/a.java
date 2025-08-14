package com.urbanairship.activity;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.e;
import androidx.appcompat.app.g;

class a {

    /* renamed from: a  reason: collision with root package name */
    private g f36397a;

    a() {
    }

    @NonNull
    static a b(@NonNull Activity activity) {
        a aVar = new a();
        aVar.f36397a = g.f(activity, (e) null);
        return aVar;
    }

    /* access modifiers changed from: package-private */
    public void a(View view, ViewGroup.LayoutParams layoutParams) {
        this.f36397a.c(view, layoutParams);
    }

    /* access modifiers changed from: package-private */
    public MenuInflater c() {
        return this.f36397a.o();
    }

    /* access modifiers changed from: package-private */
    public void d() {
        this.f36397a.s();
    }

    /* access modifiers changed from: package-private */
    public void e(Configuration configuration) {
        this.f36397a.v(configuration);
    }

    /* access modifiers changed from: package-private */
    public void f(Bundle bundle) {
        g gVar = this.f36397a;
        if (gVar != null) {
            gVar.r();
            this.f36397a.w(bundle);
        }
    }

    /* access modifiers changed from: package-private */
    public void g() {
        this.f36397a.x();
    }

    /* access modifiers changed from: package-private */
    public void h(Bundle bundle) {
        this.f36397a.y(bundle);
    }

    /* access modifiers changed from: package-private */
    public void i() {
        this.f36397a.z();
    }

    /* access modifiers changed from: package-private */
    public void j() {
        this.f36397a.C();
    }

    /* access modifiers changed from: package-private */
    public void k(int i10) {
        this.f36397a.H(i10);
    }

    /* access modifiers changed from: package-private */
    public void l(View view) {
        this.f36397a.I(view);
    }

    /* access modifiers changed from: package-private */
    public void m(View view, ViewGroup.LayoutParams layoutParams) {
        this.f36397a.J(view, layoutParams);
    }

    /* access modifiers changed from: package-private */
    public void n(CharSequence charSequence) {
        this.f36397a.N(charSequence);
    }
}

package com.liveperson.infra;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import l7.c;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private String f10769a;

    /* renamed from: b  reason: collision with root package name */
    private c f10770b;

    /* renamed from: c  reason: collision with root package name */
    private String f10771c;

    /* renamed from: d  reason: collision with root package name */
    private p f10772d;

    public j(String str, String str2, c cVar) {
        this.f10769a = str;
        this.f10770b = cVar;
        this.f10771c = str2;
        this.f10772d = null;
    }

    public static boolean g(j jVar) {
        return jVar != null && !TextUtils.isEmpty(jVar.b()) && !TextUtils.isEmpty(jVar.a());
    }

    public String a() {
        return this.f10771c;
    }

    public String b() {
        return this.f10769a;
    }

    public c c() {
        return this.f10770b;
    }

    @Nullable
    public k d() {
        return null;
    }

    public p e() {
        return this.f10772d;
    }

    public boolean f() {
        return this.f10772d != null && !TextUtils.isEmpty(e().a());
    }

    public void h(c cVar) {
        this.f10770b = cVar;
    }

    public j(String str, String str2, p pVar, c cVar) {
        this(str, str2, cVar);
        this.f10772d = pVar;
    }
}

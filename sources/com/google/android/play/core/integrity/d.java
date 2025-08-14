package com.google.android.play.core.integrity;

final class d extends w {

    /* renamed from: a  reason: collision with root package name */
    private String f17550a;

    d() {
    }

    /* access modifiers changed from: package-private */
    public final w a(String str) {
        this.f17550a = str;
        return this;
    }

    /* access modifiers changed from: package-private */
    public final IntegrityTokenResponse b() {
        String str = this.f17550a;
        if (str != null) {
            return new f(str, (e) null);
        }
        throw new IllegalStateException("Missing required properties: token");
    }
}

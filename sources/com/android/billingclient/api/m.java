package com.android.billingclient.api;

import com.android.billingclient.api.e;

final class m {
    static final e A;
    static final e B;
    static final e C;

    /* renamed from: a  reason: collision with root package name */
    static final e f8718a;

    /* renamed from: b  reason: collision with root package name */
    static final e f8719b;

    /* renamed from: c  reason: collision with root package name */
    static final e f8720c;

    /* renamed from: d  reason: collision with root package name */
    static final e f8721d;

    /* renamed from: e  reason: collision with root package name */
    static final e f8722e;

    /* renamed from: f  reason: collision with root package name */
    static final e f8723f;

    /* renamed from: g  reason: collision with root package name */
    static final e f8724g;

    /* renamed from: h  reason: collision with root package name */
    static final e f8725h;

    /* renamed from: i  reason: collision with root package name */
    static final e f8726i;

    /* renamed from: j  reason: collision with root package name */
    static final e f8727j;

    /* renamed from: k  reason: collision with root package name */
    static final e f8728k;

    /* renamed from: l  reason: collision with root package name */
    static final e f8729l;

    /* renamed from: m  reason: collision with root package name */
    static final e f8730m;

    /* renamed from: n  reason: collision with root package name */
    static final e f8731n;

    /* renamed from: o  reason: collision with root package name */
    static final e f8732o;

    /* renamed from: p  reason: collision with root package name */
    static final e f8733p;

    /* renamed from: q  reason: collision with root package name */
    static final e f8734q;

    /* renamed from: r  reason: collision with root package name */
    static final e f8735r;

    /* renamed from: s  reason: collision with root package name */
    static final e f8736s;

    /* renamed from: t  reason: collision with root package name */
    static final e f8737t;

    /* renamed from: u  reason: collision with root package name */
    static final e f8738u;

    /* renamed from: v  reason: collision with root package name */
    static final e f8739v;

    /* renamed from: w  reason: collision with root package name */
    static final e f8740w;

    /* renamed from: x  reason: collision with root package name */
    static final e f8741x;

    /* renamed from: y  reason: collision with root package name */
    static final e f8742y;

    /* renamed from: z  reason: collision with root package name */
    static final e f8743z;

    static {
        e.a c10 = e.c();
        c10.c(3);
        c10.b("Google Play In-app Billing API version is less than 3");
        f8718a = c10.a();
        e.a c11 = e.c();
        c11.c(3);
        c11.b("Google Play In-app Billing API version is less than 9");
        f8719b = c11.a();
        e.a c12 = e.c();
        c12.c(3);
        c12.b("Billing service unavailable on device.");
        f8720c = c12.a();
        e.a c13 = e.c();
        c13.c(5);
        c13.b("Client is already in the process of connecting to billing service.");
        f8721d = c13.a();
        e.a c14 = e.c();
        c14.c(5);
        c14.b("The list of SKUs can't be empty.");
        f8722e = c14.a();
        e.a c15 = e.c();
        c15.c(5);
        c15.b("SKU type can't be empty.");
        f8723f = c15.a();
        e.a c16 = e.c();
        c16.c(5);
        c16.b("Product type can't be empty.");
        f8724g = c16.a();
        e.a c17 = e.c();
        c17.c(-2);
        c17.b("Client does not support extra params.");
        f8725h = c17.a();
        e.a c18 = e.c();
        c18.c(5);
        c18.b("Invalid purchase token.");
        f8726i = c18.a();
        e.a c19 = e.c();
        c19.c(6);
        c19.b("An internal error occurred.");
        f8727j = c19.a();
        e.a c20 = e.c();
        c20.c(5);
        c20.b("SKU can't be null.");
        f8728k = c20.a();
        e.a c21 = e.c();
        c21.c(0);
        f8729l = c21.a();
        e.a c22 = e.c();
        c22.c(-1);
        c22.b("Service connection is disconnected.");
        f8730m = c22.a();
        e.a c23 = e.c();
        c23.c(2);
        c23.b("Timeout communicating with service.");
        f8731n = c23.a();
        e.a c24 = e.c();
        c24.c(-2);
        c24.b("Client does not support subscriptions.");
        f8732o = c24.a();
        e.a c25 = e.c();
        c25.c(-2);
        c25.b("Client does not support subscriptions update.");
        f8733p = c25.a();
        e.a c26 = e.c();
        c26.c(-2);
        c26.b("Client does not support get purchase history.");
        f8734q = c26.a();
        e.a c27 = e.c();
        c27.c(-2);
        c27.b("Client does not support price change confirmation.");
        f8735r = c27.a();
        e.a c28 = e.c();
        c28.c(-2);
        c28.b("Play Store version installed does not support cross selling products.");
        f8736s = c28.a();
        e.a c29 = e.c();
        c29.c(-2);
        c29.b("Client does not support multi-item purchases.");
        f8737t = c29.a();
        e.a c30 = e.c();
        c30.c(-2);
        c30.b("Client does not support offer_id_token.");
        f8738u = c30.a();
        e.a c31 = e.c();
        c31.c(-2);
        c31.b("Client does not support ProductDetails.");
        f8739v = c31.a();
        e.a c32 = e.c();
        c32.c(-2);
        c32.b("Client does not support in-app messages.");
        f8740w = c32.a();
        e.a c33 = e.c();
        c33.c(-2);
        c33.b("Client does not support alternative billing.");
        f8741x = c33.a();
        e.a c34 = e.c();
        c34.c(5);
        c34.b("Unknown feature");
        f8742y = c34.a();
        e.a c35 = e.c();
        c35.c(-2);
        c35.b("Play Store version installed does not support get billing config.");
        f8743z = c35.a();
        e.a c36 = e.c();
        c36.c(-2);
        c36.b("Query product details with serialized docid is not supported.");
        A = c36.a();
        e.a c37 = e.c();
        c37.c(4);
        c37.b("Item is unavailable for purchase.");
        B = c37.a();
        e.a c38 = e.c();
        c38.c(-2);
        c38.b("Query product details with developer specified account is not supported.");
        C = c38.a();
    }

    static e a(int i10, String str) {
        e.a c10 = e.c();
        c10.c(i10);
        c10.b(str);
        return c10.a();
    }
}

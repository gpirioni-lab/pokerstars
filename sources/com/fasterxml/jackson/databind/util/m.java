package com.fasterxml.jackson.databind.util;

import java.io.Serializable;

public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    public static final m f10636a = new e();

    static class a extends m {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f10637b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f10638c;

        a(String str, String str2) {
            this.f10637b = str;
            this.f10638c = str2;
        }

        public String c(String str) {
            return this.f10637b + str + this.f10638c;
        }

        public String toString() {
            return "[PreAndSuffixTransformer('" + this.f10637b + "','" + this.f10638c + "')]";
        }
    }

    static class b extends m {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f10639b;

        b(String str) {
            this.f10639b = str;
        }

        public String c(String str) {
            return this.f10639b + str;
        }

        public String toString() {
            return "[PrefixTransformer('" + this.f10639b + "')]";
        }
    }

    static class c extends m {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f10640b;

        c(String str) {
            this.f10640b = str;
        }

        public String c(String str) {
            return str + this.f10640b;
        }

        public String toString() {
            return "[SuffixTransformer('" + this.f10640b + "')]";
        }
    }

    public static class d extends m implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: b  reason: collision with root package name */
        protected final m f10641b;

        /* renamed from: c  reason: collision with root package name */
        protected final m f10642c;

        public d(m mVar, m mVar2) {
            this.f10641b = mVar;
            this.f10642c = mVar2;
        }

        public String c(String str) {
            return this.f10641b.c(this.f10642c.c(str));
        }

        public String toString() {
            return "[ChainedTransformer(" + this.f10641b + ", " + this.f10642c + ")]";
        }
    }

    protected static final class e extends m implements Serializable {
        private static final long serialVersionUID = 1;

        protected e() {
        }

        public String c(String str) {
            return str;
        }
    }

    protected m() {
    }

    public static m a(m mVar, m mVar2) {
        return new d(mVar, mVar2);
    }

    public static m b(String str, String str2) {
        boolean z10;
        boolean z11 = true;
        if (str == null || str.length() <= 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (str2 == null || str2.length() <= 0) {
            z11 = false;
        }
        if (z10) {
            if (z11) {
                return new a(str, str2);
            }
            return new b(str);
        } else if (z11) {
            return new c(str2);
        } else {
            return f10636a;
        }
    }

    public abstract String c(String str);
}

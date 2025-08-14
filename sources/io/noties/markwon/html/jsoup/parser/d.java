package io.noties.markwon.html.jsoup.parser;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public final i f38883a;

    public static final class a extends b {
        a(String str) {
            c(str);
        }

        public String toString() {
            return "<![CDATA[" + d() + "]]>";
        }
    }

    public static class b extends d {

        /* renamed from: b  reason: collision with root package name */
        private String f38884b;

        b() {
            super(i.Character);
        }

        public d a() {
            this.f38884b = null;
            return this;
        }

        /* access modifiers changed from: package-private */
        public b c(String str) {
            this.f38884b = str;
            return this;
        }

        public String d() {
            return this.f38884b;
        }

        public String toString() {
            return d();
        }
    }

    public static final class c extends d {

        /* renamed from: b  reason: collision with root package name */
        final StringBuilder f38885b = new StringBuilder();

        /* renamed from: c  reason: collision with root package name */
        boolean f38886c = false;

        c() {
            super(i.Comment);
        }

        public d a() {
            d.b(this.f38885b);
            this.f38886c = false;
            return this;
        }

        /* access modifiers changed from: package-private */
        public String c() {
            return this.f38885b.toString();
        }

        public String toString() {
            return "<!--" + c() + "-->";
        }
    }

    /* renamed from: io.noties.markwon.html.jsoup.parser.d$d  reason: collision with other inner class name */
    public static final class C0672d extends d {

        /* renamed from: b  reason: collision with root package name */
        final StringBuilder f38887b = new StringBuilder();

        /* renamed from: c  reason: collision with root package name */
        String f38888c = null;

        /* renamed from: d  reason: collision with root package name */
        final StringBuilder f38889d = new StringBuilder();

        /* renamed from: e  reason: collision with root package name */
        final StringBuilder f38890e = new StringBuilder();

        /* renamed from: f  reason: collision with root package name */
        boolean f38891f = false;

        C0672d() {
            super(i.Doctype);
        }

        public d a() {
            d.b(this.f38887b);
            this.f38888c = null;
            d.b(this.f38889d);
            d.b(this.f38890e);
            this.f38891f = false;
            return this;
        }
    }

    public static final class e extends d {
        e() {
            super(i.EOF);
        }

        public d a() {
            return this;
        }
    }

    public static final class f extends h {
        f() {
            super(i.EndTag);
        }

        public String toString() {
            return "</" + m() + ">";
        }
    }

    public static final class g extends h {
        public g() {
            super(i.StartTag);
            this.f38900j = new ij.b();
        }

        /* renamed from: o */
        public h a() {
            super.a();
            this.f38900j = new ij.b();
            return this;
        }

        public String toString() {
            ij.b bVar = this.f38900j;
            if (bVar == null || bVar.size() <= 0) {
                return "<" + m() + ">";
            }
            return "<" + m() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f38900j.toString() + ">";
        }
    }

    public static abstract class h extends d {

        /* renamed from: b  reason: collision with root package name */
        public String f38892b;

        /* renamed from: c  reason: collision with root package name */
        public String f38893c;

        /* renamed from: d  reason: collision with root package name */
        private String f38894d;

        /* renamed from: e  reason: collision with root package name */
        private StringBuilder f38895e = new StringBuilder();

        /* renamed from: f  reason: collision with root package name */
        private String f38896f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f38897g = false;

        /* renamed from: h  reason: collision with root package name */
        private boolean f38898h = false;

        /* renamed from: i  reason: collision with root package name */
        public boolean f38899i = false;

        /* renamed from: j  reason: collision with root package name */
        public ij.b f38900j;

        protected h(@NonNull i iVar) {
            super(iVar);
        }

        private void j() {
            this.f38898h = true;
            String str = this.f38896f;
            if (str != null) {
                this.f38895e.append(str);
                this.f38896f = null;
            }
        }

        /* access modifiers changed from: package-private */
        public final void c(char c10) {
            d(String.valueOf(c10));
        }

        /* access modifiers changed from: package-private */
        public final void d(String str) {
            String str2 = this.f38894d;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.f38894d = str;
        }

        /* access modifiers changed from: package-private */
        public final void e(char c10) {
            j();
            this.f38895e.append(c10);
        }

        /* access modifiers changed from: package-private */
        public final void f(String str) {
            j();
            if (this.f38895e.length() == 0) {
                this.f38896f = str;
            } else {
                this.f38895e.append(str);
            }
        }

        /* access modifiers changed from: package-private */
        public final void g(int[] iArr) {
            j();
            for (int appendCodePoint : iArr) {
                this.f38895e.appendCodePoint(appendCodePoint);
            }
        }

        /* access modifiers changed from: package-private */
        public final void h(char c10) {
            i(String.valueOf(c10));
        }

        /* access modifiers changed from: package-private */
        public final void i(String str) {
            String str2 = this.f38892b;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.f38892b = str;
            this.f38893c = hj.a.a(str);
        }

        /* access modifiers changed from: package-private */
        public final void k() {
            if (this.f38894d != null) {
                n();
            }
        }

        /* access modifiers changed from: package-private */
        public final h l(String str) {
            this.f38892b = str;
            this.f38893c = hj.a.a(str);
            return this;
        }

        /* access modifiers changed from: package-private */
        public final String m() {
            boolean z10;
            String str = this.f38892b;
            if (str == null || str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            hj.b.b(z10);
            return this.f38892b;
        }

        /* access modifiers changed from: package-private */
        public final void n() {
            String str;
            if (this.f38900j == null) {
                this.f38900j = new ij.b();
            }
            String str2 = this.f38894d;
            if (str2 != null) {
                String trim = str2.trim();
                this.f38894d = trim;
                if (trim.length() > 0) {
                    if (this.f38898h) {
                        if (this.f38895e.length() > 0) {
                            str = this.f38895e.toString();
                        } else {
                            str = this.f38896f;
                        }
                    } else if (this.f38897g) {
                        str = "";
                    } else {
                        str = null;
                    }
                    this.f38900j.n(this.f38894d, str);
                }
            }
            this.f38894d = null;
            this.f38897g = false;
            this.f38898h = false;
            d.b(this.f38895e);
            this.f38896f = null;
        }

        /* renamed from: o */
        public h a() {
            this.f38892b = null;
            this.f38893c = null;
            this.f38894d = null;
            d.b(this.f38895e);
            this.f38896f = null;
            this.f38897g = false;
            this.f38898h = false;
            this.f38899i = false;
            this.f38900j = null;
            return this;
        }

        /* access modifiers changed from: package-private */
        public final void p() {
            this.f38897g = true;
        }
    }

    public enum i {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        EOF
    }

    protected d(@NonNull i iVar) {
        this.f38883a = iVar;
    }

    static void b(StringBuilder sb2) {
        if (sb2 != null) {
            sb2.delete(0, sb2.length());
        }
    }

    public abstract d a();
}

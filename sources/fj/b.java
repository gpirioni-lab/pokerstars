package fj;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class b {

    /* renamed from: fj.b$b  reason: collision with other inner class name */
    static class C0664b extends b {

        /* renamed from: fj.b$b$a */
        private static class a implements Iterable<c> {
            /* access modifiers changed from: private */

            /* renamed from: a  reason: collision with root package name */
            public final String f38414a;

            /* renamed from: fj.b$b$a$a  reason: collision with other inner class name */
            private class C0665a implements Iterator<c> {

                /* renamed from: a  reason: collision with root package name */
                private final c f38415a;

                /* renamed from: b  reason: collision with root package name */
                private final StringBuilder f38416b;

                /* renamed from: c  reason: collision with root package name */
                private final int f38417c;

                /* renamed from: d  reason: collision with root package name */
                private int f38418d;

                private C0665a() {
                    this.f38415a = new c();
                    this.f38416b = new StringBuilder();
                    this.f38417c = a.this.f38414a.length();
                }

                private boolean a() {
                    return b(this.f38415a.a(), this.f38415a.c());
                }

                private boolean b(@Nullable String str, @Nullable String str2) {
                    if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                        return false;
                    }
                    return true;
                }

                private void d() {
                    this.f38415a.b("", "");
                    this.f38416b.setLength(0);
                    String str = null;
                    String str2 = null;
                    boolean z10 = false;
                    for (int i10 = this.f38418d; i10 < this.f38417c; i10++) {
                        char charAt = a.this.f38414a.charAt(i10);
                        if (str == null) {
                            if (':' == charAt) {
                                if (this.f38416b.length() > 0) {
                                    str = this.f38416b.toString().trim();
                                }
                                this.f38416b.setLength(0);
                            } else if (';' == charAt) {
                                this.f38416b.setLength(0);
                            } else if (Character.isWhitespace(charAt)) {
                                if (this.f38416b.length() > 0) {
                                    z10 = true;
                                }
                            } else if (z10) {
                                this.f38416b.setLength(0);
                                this.f38416b.append(charAt);
                                z10 = false;
                            } else {
                                this.f38416b.append(charAt);
                            }
                        } else if (str2 != null) {
                            continue;
                        } else if (Character.isWhitespace(charAt)) {
                            if (this.f38416b.length() > 0) {
                                this.f38416b.append(charAt);
                            }
                        } else if (';' == charAt) {
                            str2 = this.f38416b.toString().trim();
                            this.f38416b.setLength(0);
                            if (b(str, str2)) {
                                this.f38418d = i10 + 1;
                                this.f38415a.b(str, str2);
                                return;
                            }
                        } else {
                            this.f38416b.append(charAt);
                        }
                    }
                    if (str != null && this.f38416b.length() > 0) {
                        this.f38415a.b(str, this.f38416b.toString().trim());
                        this.f38418d = this.f38417c;
                    }
                }

                /* renamed from: c */
                public c next() {
                    if (a()) {
                        return this.f38415a;
                    }
                    throw new NoSuchElementException();
                }

                public boolean hasNext() {
                    d();
                    return a();
                }
            }

            a(@NonNull String str) {
                this.f38414a = str;
            }

            @NonNull
            public Iterator<c> iterator() {
                return new C0665a();
            }
        }

        C0664b() {
        }

        @NonNull
        public Iterable<c> b(@NonNull String str) {
            return new a(str);
        }
    }

    @NonNull
    public static b a() {
        return new C0664b();
    }

    @NonNull
    public abstract Iterable<c> b(@NonNull String str);
}

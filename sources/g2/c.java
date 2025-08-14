package g2;

import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.g;
import g2.a;
import g2.g;
import java.util.Arrays;

@RequiresApi
final class c {

    /* renamed from: a  reason: collision with root package name */
    private final a.h f11458a;

    /* renamed from: b  reason: collision with root package name */
    private final g f11459b;

    /* renamed from: c  reason: collision with root package name */
    private b f11460c = new b();

    /* renamed from: d  reason: collision with root package name */
    private final boolean f11461d;

    /* renamed from: e  reason: collision with root package name */
    private final int[] f11462e;

    private static final class a {
        static int a(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    i10--;
                    if (i10 >= 0) {
                        char charAt = charSequence.charAt(i10);
                        if (z10) {
                            if (!Character.isHighSurrogate(charAt)) {
                                return -1;
                            }
                            i11--;
                        } else if (!Character.isSurrogate(charAt)) {
                            i11--;
                        } else if (Character.isHighSurrogate(charAt)) {
                            return -1;
                        } else {
                            z10 = true;
                        }
                    } else if (z10) {
                        return -1;
                    } else {
                        return 0;
                    }
                }
                return i10;
            }
        }

        static int b(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    if (r7 < length) {
                        char charAt = charSequence.charAt(r7);
                        if (z10) {
                            if (!Character.isLowSurrogate(charAt)) {
                                return -1;
                            }
                            i11--;
                            i10 = r7 + 1;
                        } else if (!Character.isSurrogate(charAt)) {
                            i11--;
                            r7++;
                        } else if (Character.isLowSurrogate(charAt)) {
                            return -1;
                        } else {
                            r7++;
                            z10 = true;
                        }
                    } else if (z10) {
                        return -1;
                    } else {
                        return length;
                    }
                }
                return r7;
            }
        }
    }

    public static class b {

        /* renamed from: b  reason: collision with root package name */
        private static final ThreadLocal<StringBuilder> f11463b = new ThreadLocal<>();

        /* renamed from: a  reason: collision with root package name */
        private final TextPaint f11464a;

        b() {
            TextPaint textPaint = new TextPaint();
            this.f11464a = textPaint;
            textPaint.setTextSize(10.0f);
        }

        private static StringBuilder a() {
            ThreadLocal<StringBuilder> threadLocal = f11463b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            return threadLocal.get();
        }

        public boolean b(CharSequence charSequence, int i10, int i11) {
            StringBuilder a10 = a();
            a10.setLength(0);
            while (i10 < i11) {
                a10.append(charSequence.charAt(i10));
                i10++;
            }
            return g.a(this.f11464a, a10.toString());
        }
    }

    /* renamed from: g2.c$c  reason: collision with other inner class name */
    static final class C0147c {

        /* renamed from: a  reason: collision with root package name */
        private int f11465a = 1;

        /* renamed from: b  reason: collision with root package name */
        private final g.a f11466b;

        /* renamed from: c  reason: collision with root package name */
        private g.a f11467c;

        /* renamed from: d  reason: collision with root package name */
        private g.a f11468d;

        /* renamed from: e  reason: collision with root package name */
        private int f11469e;

        /* renamed from: f  reason: collision with root package name */
        private int f11470f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f11471g;

        /* renamed from: h  reason: collision with root package name */
        private final int[] f11472h;

        C0147c(g.a aVar, boolean z10, int[] iArr) {
            this.f11466b = aVar;
            this.f11467c = aVar;
            this.f11471g = z10;
            this.f11472h = iArr;
        }

        private static boolean d(int i10) {
            return i10 == 65039;
        }

        private static boolean f(int i10) {
            return i10 == 65038;
        }

        private int g() {
            this.f11465a = 1;
            this.f11467c = this.f11466b;
            this.f11470f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f11467c.b().j() || d(this.f11469e)) {
                return true;
            }
            if (this.f11471g) {
                if (this.f11472h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f11472h, this.f11467c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        public int a(int i10) {
            g.a a10 = this.f11467c.a(i10);
            int i11 = 3;
            if (this.f11465a != 2) {
                if (a10 == null) {
                    i11 = g();
                    this.f11469e = i10;
                    return i11;
                }
                this.f11465a = 2;
                this.f11467c = a10;
                this.f11470f = 1;
            } else if (a10 != null) {
                this.f11467c = a10;
                this.f11470f++;
            } else {
                if (f(i10)) {
                    i11 = g();
                } else if (!d(i10)) {
                    if (this.f11467c.b() == null) {
                        i11 = g();
                    } else if (this.f11470f != 1) {
                        this.f11468d = this.f11467c;
                        g();
                    } else if (h()) {
                        this.f11468d = this.f11467c;
                        g();
                    } else {
                        i11 = g();
                    }
                }
                this.f11469e = i10;
                return i11;
            }
            i11 = 2;
            this.f11469e = i10;
            return i11;
        }

        /* access modifiers changed from: package-private */
        public b b() {
            return this.f11467c.b();
        }

        /* access modifiers changed from: package-private */
        public b c() {
            return this.f11468d.b();
        }

        /* access modifiers changed from: package-private */
        public boolean e() {
            if (this.f11465a != 2 || this.f11467c.b() == null || (this.f11470f <= 1 && !h())) {
                return false;
            }
            return true;
        }
    }

    c(@NonNull g gVar, @NonNull a.h hVar, boolean z10, @Nullable int[] iArr) {
        this.f11458a = hVar;
        this.f11459b = gVar;
        this.f11461d = z10;
        this.f11462e = iArr;
    }

    private void a(@NonNull Spannable spannable, b bVar, int i10, int i11) {
        spannable.setSpan(this.f11458a.a(bVar), i10, i11, 33);
    }

    private static boolean b(Editable editable, KeyEvent keyEvent, boolean z10) {
        d[] dVarArr;
        if (g(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!f(selectionStart, selectionEnd) && (dVarArr = (d[]) editable.getSpans(selectionStart, selectionEnd, d.class)) != null && dVarArr.length > 0) {
            int length = dVarArr.length;
            int i10 = 0;
            while (i10 < length) {
                d dVar = dVarArr[i10];
                int spanStart = editable.getSpanStart(dVar);
                int spanEnd = editable.getSpanEnd(dVar);
                if ((!z10 || spanStart != selectionStart) && ((z10 || spanEnd != selectionStart) && (selectionStart <= spanStart || selectionStart >= spanEnd))) {
                    i10++;
                } else {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean c(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i10, int i11, boolean z10) {
        int i12;
        int i13;
        if (editable != null && inputConnection != null && i10 >= 0 && i11 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (f(selectionStart, selectionEnd)) {
                return false;
            }
            if (z10) {
                i13 = a.a(editable, selectionStart, Math.max(i10, 0));
                i12 = a.b(editable, selectionEnd, Math.max(i11, 0));
                if (i13 == -1 || i12 == -1) {
                    return false;
                }
            } else {
                i13 = Math.max(selectionStart - i10, 0);
                i12 = Math.min(selectionEnd + i11, editable.length());
            }
            d[] dVarArr = (d[]) editable.getSpans(i13, i12, d.class);
            if (dVarArr != null && dVarArr.length > 0) {
                for (d dVar : dVarArr) {
                    int spanStart = editable.getSpanStart(dVar);
                    int spanEnd = editable.getSpanEnd(dVar);
                    i13 = Math.min(spanStart, i13);
                    i12 = Math.max(spanEnd, i12);
                }
                int max = Math.max(i13, 0);
                int min = Math.min(i12, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(max, min);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    static boolean d(@NonNull Editable editable, int i10, KeyEvent keyEvent) {
        boolean z10;
        if (i10 == 67) {
            z10 = b(editable, keyEvent, false);
        } else if (i10 != 112) {
            z10 = false;
        } else {
            z10 = b(editable, keyEvent, true);
        }
        if (!z10) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean e(CharSequence charSequence, int i10, int i11, b bVar) {
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 23 && bVar.h() > i12) {
            return false;
        }
        if (bVar.d() == 0) {
            bVar.k(this.f11460c.b(charSequence, i10, i11));
        }
        if (bVar.d() == 2) {
            return true;
        }
        return false;
    }

    private static boolean f(int i10, int i11) {
        return i10 == -1 || i11 == -1 || i10 != i11;
    }

    private static boolean g(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: android.text.Spannable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: android.text.Spannable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: android.text.Spannable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.CharSequence} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: android.text.Spannable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: android.text.Spannable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: android.text.Spannable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: android.text.Spannable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: android.text.Spannable} */
    /* JADX WARNING: type inference failed for: r2v4, types: [java.lang.CharSequence] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0042 A[Catch:{ all -> 0x0116 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x005e A[Catch:{ all -> 0x0116 }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x010f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.CharSequence h(@androidx.annotation.NonNull java.lang.CharSequence r10, int r11, int r12, int r13, boolean r14) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof androidx.emoji.widget.i
            if (r0 == 0) goto L_0x000a
            r1 = r10
            androidx.emoji.widget.i r1 = (androidx.emoji.widget.i) r1
            r1.a()
        L_0x000a:
            r1 = 0
            if (r0 != 0) goto L_0x002b
            boolean r2 = r10 instanceof android.text.Spannable     // Catch:{ all -> 0x0116 }
            if (r2 == 0) goto L_0x0012
            goto L_0x002b
        L_0x0012:
            boolean r2 = r10 instanceof android.text.Spanned     // Catch:{ all -> 0x0116 }
            if (r2 == 0) goto L_0x002e
            r2 = r10
            android.text.Spanned r2 = (android.text.Spanned) r2     // Catch:{ all -> 0x0116 }
            int r3 = r11 + -1
            int r4 = r12 + 1
            java.lang.Class<g2.d> r5 = g2.d.class
            int r2 = r2.nextSpanTransition(r3, r4, r5)     // Catch:{ all -> 0x0116 }
            if (r2 > r12) goto L_0x002e
            android.text.SpannableString r1 = new android.text.SpannableString     // Catch:{ all -> 0x0116 }
            r1.<init>(r10)     // Catch:{ all -> 0x0116 }
            goto L_0x002e
        L_0x002b:
            r1 = r10
            android.text.Spannable r1 = (android.text.Spannable) r1     // Catch:{ all -> 0x0116 }
        L_0x002e:
            r2 = 0
            if (r1 == 0) goto L_0x005c
            java.lang.Class<g2.d> r3 = g2.d.class
            java.lang.Object[] r3 = r1.getSpans(r11, r12, r3)     // Catch:{ all -> 0x0116 }
            g2.d[] r3 = (g2.d[]) r3     // Catch:{ all -> 0x0116 }
            if (r3 == 0) goto L_0x005c
            int r4 = r3.length     // Catch:{ all -> 0x0116 }
            if (r4 <= 0) goto L_0x005c
            int r4 = r3.length     // Catch:{ all -> 0x0116 }
            r5 = 0
        L_0x0040:
            if (r5 >= r4) goto L_0x005c
            r6 = r3[r5]     // Catch:{ all -> 0x0116 }
            int r7 = r1.getSpanStart(r6)     // Catch:{ all -> 0x0116 }
            int r8 = r1.getSpanEnd(r6)     // Catch:{ all -> 0x0116 }
            if (r7 == r12) goto L_0x0051
            r1.removeSpan(r6)     // Catch:{ all -> 0x0116 }
        L_0x0051:
            int r11 = java.lang.Math.min(r7, r11)     // Catch:{ all -> 0x0116 }
            int r12 = java.lang.Math.max(r8, r12)     // Catch:{ all -> 0x0116 }
            int r5 = r5 + 1
            goto L_0x0040
        L_0x005c:
            if (r11 == r12) goto L_0x010d
            int r3 = r10.length()     // Catch:{ all -> 0x0116 }
            if (r11 < r3) goto L_0x0066
            goto L_0x010d
        L_0x0066:
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r13 == r3) goto L_0x007b
            if (r1 == 0) goto L_0x007b
            int r3 = r1.length()     // Catch:{ all -> 0x0116 }
            java.lang.Class<g2.d> r4 = g2.d.class
            java.lang.Object[] r3 = r1.getSpans(r2, r3, r4)     // Catch:{ all -> 0x0116 }
            g2.d[] r3 = (g2.d[]) r3     // Catch:{ all -> 0x0116 }
            int r3 = r3.length     // Catch:{ all -> 0x0116 }
            int r13 = r13 - r3
        L_0x007b:
            g2.c$c r3 = new g2.c$c     // Catch:{ all -> 0x0116 }
            g2.g r4 = r9.f11459b     // Catch:{ all -> 0x0116 }
            g2.g$a r4 = r4.f()     // Catch:{ all -> 0x0116 }
            boolean r5 = r9.f11461d     // Catch:{ all -> 0x0116 }
            int[] r6 = r9.f11462e     // Catch:{ all -> 0x0116 }
            r3.<init>(r4, r5, r6)     // Catch:{ all -> 0x0116 }
            int r4 = java.lang.Character.codePointAt(r10, r11)     // Catch:{ all -> 0x0116 }
            r2 = r1
            r5 = r4
            r4 = 0
        L_0x0091:
            r1 = r11
        L_0x0092:
            if (r11 >= r12) goto L_0x00df
            if (r4 >= r13) goto L_0x00df
            int r6 = r3.a(r5)     // Catch:{ all -> 0x0116 }
            r7 = 1
            if (r6 == r7) goto L_0x00cd
            r7 = 2
            if (r6 == r7) goto L_0x00c1
            r7 = 3
            if (r6 == r7) goto L_0x00a4
            goto L_0x0092
        L_0x00a4:
            if (r14 != 0) goto L_0x00b0
            g2.b r6 = r3.c()     // Catch:{ all -> 0x0116 }
            boolean r6 = r9.e(r10, r1, r11, r6)     // Catch:{ all -> 0x0116 }
            if (r6 != 0) goto L_0x0091
        L_0x00b0:
            if (r2 != 0) goto L_0x00b7
            android.text.SpannableString r2 = new android.text.SpannableString     // Catch:{ all -> 0x0116 }
            r2.<init>(r10)     // Catch:{ all -> 0x0116 }
        L_0x00b7:
            g2.b r6 = r3.c()     // Catch:{ all -> 0x0116 }
            r9.a(r2, r6, r1, r11)     // Catch:{ all -> 0x0116 }
            int r4 = r4 + 1
            goto L_0x0091
        L_0x00c1:
            int r6 = java.lang.Character.charCount(r5)     // Catch:{ all -> 0x0116 }
            int r11 = r11 + r6
            if (r11 >= r12) goto L_0x0092
            int r5 = java.lang.Character.codePointAt(r10, r11)     // Catch:{ all -> 0x0116 }
            goto L_0x0092
        L_0x00cd:
            int r11 = java.lang.Character.codePointAt(r10, r1)     // Catch:{ all -> 0x0116 }
            int r11 = java.lang.Character.charCount(r11)     // Catch:{ all -> 0x0116 }
            int r1 = r1 + r11
            if (r1 >= r12) goto L_0x00dd
            int r11 = java.lang.Character.codePointAt(r10, r1)     // Catch:{ all -> 0x0116 }
            r5 = r11
        L_0x00dd:
            r11 = r1
            goto L_0x0092
        L_0x00df:
            boolean r12 = r3.e()     // Catch:{ all -> 0x0116 }
            if (r12 == 0) goto L_0x0102
            if (r4 >= r13) goto L_0x0102
            if (r14 != 0) goto L_0x00f3
            g2.b r12 = r3.b()     // Catch:{ all -> 0x0116 }
            boolean r12 = r9.e(r10, r1, r11, r12)     // Catch:{ all -> 0x0116 }
            if (r12 != 0) goto L_0x0102
        L_0x00f3:
            if (r2 != 0) goto L_0x00fb
            android.text.SpannableString r12 = new android.text.SpannableString     // Catch:{ all -> 0x0116 }
            r12.<init>(r10)     // Catch:{ all -> 0x0116 }
            r2 = r12
        L_0x00fb:
            g2.b r12 = r3.b()     // Catch:{ all -> 0x0116 }
            r9.a(r2, r12, r1, r11)     // Catch:{ all -> 0x0116 }
        L_0x0102:
            if (r2 != 0) goto L_0x0105
            r2 = r10
        L_0x0105:
            if (r0 == 0) goto L_0x010c
            androidx.emoji.widget.i r10 = (androidx.emoji.widget.i) r10
            r10.d()
        L_0x010c:
            return r2
        L_0x010d:
            if (r0 == 0) goto L_0x0115
            r11 = r10
            androidx.emoji.widget.i r11 = (androidx.emoji.widget.i) r11
            r11.d()
        L_0x0115:
            return r10
        L_0x0116:
            r11 = move-exception
            if (r0 == 0) goto L_0x011e
            androidx.emoji.widget.i r10 = (androidx.emoji.widget.i) r10
            r10.d()
        L_0x011e:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: g2.c.h(java.lang.CharSequence, int, int, int, boolean):java.lang.CharSequence");
    }
}

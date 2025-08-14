package we;

import android.widget.TextView;
import com.pokerstars.casinog.views.AspectRatioImageView;
import com.squareup.picasso.e;
import le.d0;
import org.jetbrains.annotations.NotNull;

public final class l1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final l1 f28720a = new l1();

    public static final class a extends e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28721a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AspectRatioImageView f28722b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f28723c;

        a(String str, AspectRatioImageView aspectRatioImageView, int i10) {
            this.f28721a = str;
            this.f28722b = aspectRatioImageView;
            this.f28723c = i10;
        }

        public void onError(Exception exc) {
            o0.k(exc, this.f28721a);
            this.f28722b.setImageResource(this.f28723c);
        }
    }

    private l1() {
    }

    public final void a(TextView textView, d0 d0Var) {
        String str;
        if (textView != null) {
            String str2 = "---";
            if (d0Var != null) {
                long c10 = d0Var.c();
                if (c10 > 0) {
                    str = w1.J(c10 / ((long) 1000));
                } else {
                    str = str2;
                }
                if (str != null) {
                    str2 = str;
                }
            }
            textView.setText(str2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000d, code lost:
        if (r2 == false) goto L_0x0011;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.pokerstars.casinog.views.AspectRatioImageView r4, java.lang.String r5, @org.jetbrains.annotations.NotNull java.lang.String r6, int r7, int r8, int r9, float r10) {
        /*
            r3 = this;
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L_0x0010
            int r2 = r5.length()
            if (r2 != 0) goto L_0x000c
            r2 = 1
            goto L_0x000d
        L_0x000c:
            r2 = 0
        L_0x000d:
            if (r2 != 0) goto L_0x0010
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            if (r0 == 0) goto L_0x0028
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r5 = "ng/"
            r0.append(r5)
            r0.append(r6)
            java.lang.String r5 = r0.toString()
            goto L_0x0029
        L_0x0028:
            r5 = 0
        L_0x0029:
            if (r4 == 0) goto L_0x0069
            if (r5 == 0) goto L_0x0037
            java.lang.Object r6 = r4.getTag()
            boolean r6 = kotlin.jvm.internal.Intrinsics.a(r5, r6)
            if (r6 != 0) goto L_0x0069
        L_0x0037:
            boolean r6 = we.p1.u(r5)
            if (r6 == 0) goto L_0x0066
            com.squareup.picasso.y r6 = we.o0.h(r5)
            r0 = 17
            com.squareup.picasso.y r6 = r6.b(r0)
            float r0 = (float) r9
            float r0 = r0 * r10
            int r10 = (int) r0
            if (r10 <= 0) goto L_0x0053
            if (r9 <= 0) goto L_0x0053
            r6.t(r10, r9)
            goto L_0x0056
        L_0x0053:
            r6.g()
        L_0x0056:
            com.squareup.picasso.y r6 = r6.r(r8)
            we.l1$a r8 = new we.l1$a
            r8.<init>(r5, r4, r7)
            r6.l(r4, r8)
            r4.setTag(r5)
            goto L_0x0069
        L_0x0066:
            r4.setImageResource(r7)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: we.l1.b(com.pokerstars.casinog.views.AspectRatioImageView, java.lang.String, java.lang.String, int, int, int, float):void");
    }
}

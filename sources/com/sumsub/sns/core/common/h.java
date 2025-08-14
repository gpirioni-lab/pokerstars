package com.sumsub.sns.core.common;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import android.os.Build;
import android.os.LocaleList;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AlignmentSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.s;
import bj.e;
import bj.i;
import bj.q;
import com.sumsub.sns.core.common.c0;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.remote.n;
import java.io.File;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.g;
import ln.c1;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002\u001a\u0012\u0010\u0004\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006\u001a\b\u0010\n\u001a\u00020\tH\u0007\u001a\u0006\u0010\u0004\u001a\u00020\u000b\u001a\n\u0010\u0004\u001a\u00020\t*\u00020\t\u001a\u0012\u0010\u0004\u001a\u00020\u000e*\u00020\u00062\u0006\u0010\r\u001a\u00020\f\u001a\n\u0010\u000f\u001a\u00020\t*\u00020\u0006\u001a\n\u0010\n\u001a\u00020\u0010*\u00020\u0006\u001a\u0014\u0010\u0004\u001a\u00020\u0010*\u00020\u00062\u0006\u0010\u0011\u001a\u00020\tH\u0007\u001a\u0014\u0010\u0004\u001a\u0004\u0018\u00010\t*\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006\u001a+\u0010\u0004\u001a\u0004\u0018\u00010\f*\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\fH@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0013\u001a!\u0010\u000f\u001a\u0004\u0018\u00010\f*\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0014\u001a#\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0014\u001a\n\u0010\u0004\u001a\u00020\u0016*\u00020\u0015\u001a\u0012\u0010\n\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000e\u001a\u0012\u0010\u0004\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000e\u001a\n\u0010\n\u001a\u00020\u0016*\u00020\u0017\u001a%\u0010\u000f\u001a\u00020\u00162\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00170\u001a\"\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u000f\u0010\u001c\u001a%\u0010\n\u001a\u00020\u00162\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00170\u001a\"\u0004\u0018\u00010\u0017¢\u0006\u0004\b\n\u0010\u001c\u001a%\u0010\u0004\u001a\u00020\u00162\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00170\u001a\"\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0004\u0010\u001c\u001aU\u0010\u0004\u001a\u00020\u00162\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00102\u0016\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00170\u001a\"\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0004\u0010!\u001a\n\u0010\u000f\u001a\u00020\u000e*\u00020\u0017\u001a\u000e\u0010\n\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010\u001a\u001a\u0010\u0004\u001a\u00020%*\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0010\u001a\n\u0010'\u001a\u00020&*\u00020\u0006\u001a\u0014\u0010\u0004\u001a\u00020\u0010*\u00020\u00062\b\b\u0001\u0010(\u001a\u00020\u0010\u001a\u0014\u0010\n\u001a\u00020\u0010*\u00020\u00062\b\b\u0001\u0010)\u001a\u00020\u0010\u001a$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020,0**\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020+0*H\u0000\u001a0\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010*\"\u0004\b\u0000\u0010-\"\u0004\b\u0001\u0010.*\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010*\u001a\u0014\u0010\n\u001a\u00020,*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030*H\u0000\u001aG\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010*\"\u0004\b\u0000\u0010/\"\u0004\b\u0001\u00100*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010*2\u0006\u00101\u001a\u00028\u00002\b\u0010\u0011\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0004\u00102\u001a\u0014\u0010\u0004\u001a\u00020\u0016*\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0005\"\u0018\u00107\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u00106\"\u0015\u00109\u001a\u00020\t*\u00020+8F¢\u0006\u0006\u001a\u0004\b\u0004\u00108\"\u0015\u0010;\u001a\u00020\u0010*\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0004\u0010:\"\u0015\u0010;\u001a\u00020<*\u00020<8F¢\u0006\u0006\u001a\u0004\b\u0004\u0010=\"\u0015\u0010@\u001a\u00020\u000e*\u00020>8F¢\u0006\u0006\u001a\u0004\b\u0004\u0010?\"\u0017\u0010C\u001a\u0004\u0018\u00010A*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0004\u0010B\u0002\u0004\n\u0002\b\u0019¨\u0006D"}, d2 = {"", "Lcom/sumsub/sns/core/data/model/Document;", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "a", "", "Landroid/content/Context;", "context", "Landroid/text/Spanned;", "", "b", "Ljava/util/Locale;", "Landroid/net/Uri;", "uri", "", "c", "", "value", "type", "(Landroid/content/Context;Ljava/lang/String;Landroid/net/Uri;Lkotlin/coroutines/d;)Ljava/lang/Object;", "(Landroid/net/Uri;Landroid/content/Context;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroid/app/Activity;", "", "Landroid/view/View;", "show", "gone", "", "views", "([Landroid/view/View;)V", "start", "end", "top", "bottom", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;[Landroid/view/View;)V", "degrees", "Landroid/content/res/TypedArray;", "index", "Landroid/content/res/ColorStateList;", "Lcom/sumsub/sns/core/common/c0;", "d", "attrColor", "attr", "", "", "Lcom/sumsub/sns/core/data/model/remote/n;", "A", "B", "K", "V", "key", "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;", "Landroid/widget/TextView;", "text", "Lbj/e;", "Lbj/e;", "markwon", "(Ljava/lang/Object;)Ljava/lang/String;", "instanceId", "(I)I", "px", "", "(F)F", "Landroid/content/res/Configuration;", "(Landroid/content/res/Configuration;)Z", "isDarkMode", "Landroidx/fragment/app/s;", "(Landroid/content/Context;)Landroidx/fragment/app/s;", "baseActivity", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private static e f33470a;

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.common.CommonExtensionsKt$copyContentsToCacheFile$2", f = "CommonExtensions.kt", l = {}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super String>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33472a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f33473b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f33474c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Uri f33475d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(Context context, Uri uri, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f33474c = context;
            this.f33475d = uri;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super String> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            b bVar = new b(this.f33474c, this.f33475d, dVar);
            bVar.f33473b = obj;
            return bVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:43:0x0093, code lost:
            if (r3 != null) goto L_0x0098;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object unused = vk.d.f()
                int r0 = r11.f33472a
                if (r0 != 0) goto L_0x00f8
                sk.u.b(r12)
                java.lang.Object r12 = r11.f33473b
                ln.m0 r12 = (ln.m0) r12
                android.content.Context r0 = r11.f33474c
                r1 = 0
                if (r0 == 0) goto L_0x0024
                android.content.ContentResolver r2 = r0.getContentResolver()
                if (r2 == 0) goto L_0x0024
                android.net.Uri r3 = r11.f33475d
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                android.database.Cursor r0 = r2.query(r3, r4, r5, r6, r7)
                goto L_0x0025
            L_0x0024:
                r0 = r1
            L_0x0025:
                r2 = -1
                if (r0 == 0) goto L_0x002f
                java.lang.String r3 = "_display_name"
                int r3 = r0.getColumnIndex(r3)
                goto L_0x0030
            L_0x002f:
                r3 = -1
            L_0x0030:
                if (r0 == 0) goto L_0x0039
                boolean r4 = r0.moveToFirst()
                kotlin.coroutines.jvm.internal.b.a(r4)
            L_0x0039:
                if (r3 != r2) goto L_0x0041
                if (r0 == 0) goto L_0x0040
                r0.close()
            L_0x0040:
                return r1
            L_0x0041:
                if (r0 == 0) goto L_0x0048
                java.lang.String r3 = r0.getString(r3)
                goto L_0x0049
            L_0x0048:
                r3 = r1
            L_0x0049:
                if (r0 == 0) goto L_0x004e
                r0.close()
            L_0x004e:
                r0 = 1
                r10 = 0
                if (r3 == 0) goto L_0x005b
                int r4 = r3.length()
                if (r4 != 0) goto L_0x0059
                goto L_0x005b
            L_0x0059:
                r4 = 0
                goto L_0x005c
            L_0x005b:
                r4 = 1
            L_0x005c:
                if (r4 == 0) goto L_0x005f
                return r1
            L_0x005f:
                r6 = 0
                r7 = 0
                r8 = 6
                r9 = 0
                java.lang.String r5 = "."
                r4 = r3
                int r4 = kotlin.text.s.q0(r4, r5, r6, r7, r8, r9)
                java.lang.Integer r4 = kotlin.coroutines.jvm.internal.b.c(r4)
                int r5 = r4.intValue()
                if (r5 <= r2) goto L_0x0076
                r5 = 1
                goto L_0x0077
            L_0x0076:
                r5 = 0
            L_0x0077:
                if (r5 == 0) goto L_0x007a
                goto L_0x007b
            L_0x007a:
                r4 = r1
            L_0x007b:
                if (r4 == 0) goto L_0x0096
                int r4 = r4.intValue()
                java.lang.String r3 = r3.substring(r4)
                if (r3 == 0) goto L_0x0096
                r4 = 47
                r5 = 2
                boolean r4 = kotlin.text.s.V(r3, r4, r10, r5, r1)
                r0 = r0 ^ r4
                if (r0 == 0) goto L_0x0092
                goto L_0x0093
            L_0x0092:
                r3 = r1
            L_0x0093:
                if (r3 == 0) goto L_0x0096
                goto L_0x0098
            L_0x0096:
                java.lang.String r3 = ""
            L_0x0098:
                java.lang.String r0 = "from_gallery"
                android.content.Context r4 = r11.f33474c     // Catch:{ Exception -> 0x00d9 }
                java.io.File r4 = r4.getCacheDir()     // Catch:{ Exception -> 0x00d9 }
                java.io.File r0 = java.io.File.createTempFile(r0, r3, r4)     // Catch:{ Exception -> 0x00d9 }
                android.content.Context r3 = r11.f33474c     // Catch:{ Exception -> 0x00d9 }
                android.content.ContentResolver r3 = r3.getContentResolver()     // Catch:{ Exception -> 0x00d9 }
                android.net.Uri r4 = r11.f33475d     // Catch:{ Exception -> 0x00d9 }
                java.io.InputStream r3 = r3.openInputStream(r4)     // Catch:{ Exception -> 0x00d9 }
                if (r3 != 0) goto L_0x00b3
                return r1
            L_0x00b3:
                java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00d9 }
                r4.<init>(r0)     // Catch:{ Exception -> 0x00d9 }
                r5 = 1048576(0x100000, float:1.469368E-39)
                int r6 = r3.available()     // Catch:{ Exception -> 0x00d9 }
                int r5 = hl.m.g(r6, r5)     // Catch:{ Exception -> 0x00d9 }
                byte[] r5 = new byte[r5]     // Catch:{ Exception -> 0x00d9 }
            L_0x00c4:
                int r6 = r3.read(r5)     // Catch:{ Exception -> 0x00d9 }
                if (r6 == r2) goto L_0x00ce
                r4.write(r5, r10, r6)     // Catch:{ Exception -> 0x00d9 }
                goto L_0x00c4
            L_0x00ce:
                r3.close()     // Catch:{ Exception -> 0x00d9 }
                r4.close()     // Catch:{ Exception -> 0x00d9 }
                java.lang.String r12 = r0.getPath()     // Catch:{ Exception -> 0x00d9 }
                return r12
            L_0x00d9:
                r0 = move-exception
                com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
                java.lang.String r3 = com.sumsub.log.c.a(r12)
                java.lang.StringBuilder r12 = new java.lang.StringBuilder
                r12.<init>()
                java.lang.String r4 = "Error copying content: "
                r12.append(r4)
                r12.append(r0)
                java.lang.String r4 = r12.toString()
                r5 = 0
                r6 = 4
                r7 = 0
                wg.a.b(r2, r3, r4, r5, r6, r7)
                return r1
            L_0x00f8:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.h.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.common.CommonExtensionsKt", f = "CommonExtensions.kt", l = {210, 214}, m = "copyFileFromActivityResultToCacheDir")
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f33476a;

        /* renamed from: b  reason: collision with root package name */
        int f33477b;

        c(kotlin.coroutines.d<? super c> dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33476a = obj;
            this.f33477b |= Integer.MIN_VALUE;
            return h.a((Context) null, (String) null, (Uri) null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.sumsub.sns.core.common.CommonExtensionsKt", f = "CommonExtensions.kt", l = {242, 249, 253}, m = "copyFromImageGalleryToCacheIfPossible")
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f33478a;

        /* renamed from: b  reason: collision with root package name */
        Object f33479b;

        /* renamed from: c  reason: collision with root package name */
        Object f33480c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f33481d;

        /* renamed from: e  reason: collision with root package name */
        int f33482e;

        d(kotlin.coroutines.d<? super d> dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33481d = obj;
            this.f33482e |= Integer.MIN_VALUE;
            return h.c((Uri) null, (Context) null, this);
        }
    }

    public static final int b(int i10) {
        if (i10 == 90) {
            return 6;
        }
        if (i10 != 180) {
            return i10 != 270 ? 1 : 8;
        }
        return 3;
    }

    @NotNull
    @SuppressLint({"DefaultLocale"})
    public static final String b() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        Locale locale = Locale.ROOT;
        if (r.R(str2.toLowerCase(locale), str.toLowerCase(locale), false, 2, (Object) null)) {
            if (!(str2.length() > 0)) {
                return str2;
            }
            StringBuilder sb2 = new StringBuilder();
            char charAt = str2.charAt(0);
            sb2.append(Character.isLowerCase(charAt) ? a.g(charAt) : String.valueOf(charAt));
            sb2.append(str2.substring(1));
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        if (str.length() > 0) {
            StringBuilder sb4 = new StringBuilder();
            char charAt2 = str.charAt(0);
            sb4.append(Character.isLowerCase(charAt2) ? a.g(charAt2) : String.valueOf(charAt2));
            sb4.append(str.substring(1));
            str = sb4.toString();
        }
        sb3.append(str);
        sb3.append(' ');
        sb3.append(str2);
        return sb3.toString();
    }

    @NotNull
    public static final String c(@NotNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return "<unknown>";
        }
    }

    /* access modifiers changed from: private */
    public static final void d(View view) {
        if (view.requestFocus()) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 1);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/sumsub/sns/core/common/h$a", "Lbj/a;", "", "markdown", "processMarkdown", "Lbj/i$b;", "registry", "", "configure", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends bj.a {

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/text/MatchResult;", "matchResult", "", "a", "(Lkotlin/text/MatchResult;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.common.h$a$a  reason: collision with other inner class name */
        static final class C0538a extends t implements Function1<MatchResult, CharSequence> {

            /* renamed from: a  reason: collision with root package name */
            public static final C0538a f33471a = new C0538a();

            C0538a() {
                super(1);
            }

            @NotNull
            /* renamed from: a */
            public final CharSequence invoke(@NotNull MatchResult matchResult) {
                return "@@" + matchResult.b().get(1) + "$$";
            }
        }

        a() {
        }

        /* access modifiers changed from: private */
        public static final void a(oj.d dVar) {
            dVar.a(2, '@', '$', new eh.d());
        }

        public void configure(@NotNull i.b bVar) {
            bVar.a(oj.d.class, new eh.c());
        }

        @NotNull
        public String processMarkdown(@NotNull String str) {
            return new Regex("^><\\s*(.+\\S)\\s*$", g.MULTILINE).h(str, C0538a.f33471a);
        }

        /* access modifiers changed from: private */
        public static final Object a(bj.g gVar, q qVar) {
            return new AlignmentSpan.Standard(Layout.Alignment.ALIGN_CENTER);
        }
    }

    @NotNull
    public static final String a(@NotNull Object obj) {
        return obj.getClass().getSimpleName() + '@' + System.identityHashCode(obj);
    }

    @NotNull
    public static final Spanned a(@NotNull CharSequence charSequence, @NotNull Context context) {
        try {
            e eVar = f33470a;
            if (eVar == null) {
                eVar = e.a(context).a(fj.e.b()).a(nj.a.c()).a(oj.d.b()).a(new a()).build();
                f33470a = eVar;
            }
            return eVar.b(charSequence.toString());
        } catch (Exception unused) {
            return new SpannableString(charSequence);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object c(android.net.Uri r23, android.content.Context r24, kotlin.coroutines.d<? super android.net.Uri> r25) {
        /*
            r0 = r24
            r1 = r25
            boolean r2 = r1 instanceof com.sumsub.sns.core.common.h.d
            if (r2 == 0) goto L_0x0017
            r2 = r1
            com.sumsub.sns.core.common.h$d r2 = (com.sumsub.sns.core.common.h.d) r2
            int r3 = r2.f33482e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f33482e = r3
            goto L_0x001c
        L_0x0017:
            com.sumsub.sns.core.common.h$d r2 = new com.sumsub.sns.core.common.h$d
            r2.<init>(r1)
        L_0x001c:
            java.lang.Object r1 = r2.f33481d
            java.lang.Object r3 = vk.d.f()
            int r4 = r2.f33482e
            r5 = 3
            r6 = 1
            r7 = 2
            r8 = 0
            if (r4 == 0) goto L_0x0065
            if (r4 == r6) goto L_0x0053
            if (r4 == r7) goto L_0x0041
            if (r4 != r5) goto L_0x0039
            java.lang.Object r0 = r2.f33478a
            android.net.Uri r0 = (android.net.Uri) r0
            sk.u.b(r1)
            goto L_0x0100
        L_0x0039:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0041:
            java.lang.Object r0 = r2.f33479b
            android.net.Uri r0 = (android.net.Uri) r0
            java.lang.Object r4 = r2.f33478a
            android.content.Context r4 = (android.content.Context) r4
            sk.u.b(r1)
            r22 = r4
            r4 = r0
            r0 = r22
            goto L_0x00e7
        L_0x0053:
            java.lang.Object r0 = r2.f33480c
            android.database.Cursor r0 = (android.database.Cursor) r0
            java.lang.Object r4 = r2.f33479b
            android.net.Uri r4 = (android.net.Uri) r4
            java.lang.Object r6 = r2.f33478a
            android.content.Context r6 = (android.content.Context) r6
            sk.u.b(r1)
            r9 = r0
            r0 = r6
            goto L_0x00ca
        L_0x0065:
            sk.u.b(r1)
            java.lang.String r1 = "_data"
            java.lang.String[] r11 = new java.lang.String[]{r1}
            java.lang.String r4 = r23.toString()
            java.lang.String r9 = "content://com.android.gallery3d.provider"
            r15 = 0
            boolean r4 = kotlin.text.r.R(r4, r9, r15, r7, r8)
            if (r4 == 0) goto L_0x0092
            java.lang.String r16 = r23.toString()
            r19 = 0
            r20 = 4
            r21 = 0
            java.lang.String r17 = "com.android.gallery3d"
            java.lang.String r18 = "com.google.android.gallery3d"
            java.lang.String r4 = kotlin.text.r.L(r16, r17, r18, r19, r20, r21)
            android.net.Uri r4 = android.net.Uri.parse(r4)
            goto L_0x0094
        L_0x0092:
            r4 = r23
        L_0x0094:
            android.content.ContentResolver r9 = r24.getContentResolver()
            r12 = 0
            r13 = 0
            r14 = 0
            r10 = r4
            android.database.Cursor r9 = r9.query(r10, r11, r12, r13, r14)
            if (r9 == 0) goto L_0x00da
            int r10 = r9.getCount()
            if (r10 <= 0) goto L_0x00da
            int r1 = r9.getColumnIndex(r1)
            r9.moveToFirst()
            java.lang.String r10 = r4.toString()
            java.lang.String r11 = "content://com.sec.android.gallery3d"
            boolean r7 = kotlin.text.r.R(r10, r11, r15, r7, r8)
            if (r7 == 0) goto L_0x00cd
            r2.f33478a = r0
            r2.f33479b = r4
            r2.f33480c = r9
            r2.f33482e = r6
            java.lang.Object r1 = b(r4, r0, r2)
            if (r1 != r3) goto L_0x00ca
            return r3
        L_0x00ca:
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x00d6
        L_0x00cd:
            r6 = -1
            if (r1 == r6) goto L_0x00d5
            java.lang.String r1 = r9.getString(r1)
            goto L_0x00d6
        L_0x00d5:
            r1 = r8
        L_0x00d6:
            r9.close()
            goto L_0x00e9
        L_0x00da:
            r2.f33478a = r0
            r2.f33479b = r4
            r2.f33482e = r7
            java.lang.Object r1 = b(r4, r0, r2)
            if (r1 != r3) goto L_0x00e7
            return r3
        L_0x00e7:
            java.lang.String r1 = (java.lang.String) r1
        L_0x00e9:
            r22 = r1
            r1 = r0
            r0 = r4
            r4 = r22
            if (r4 != 0) goto L_0x0103
            r2.f33478a = r0
            r2.f33479b = r8
            r2.f33480c = r8
            r2.f33482e = r5
            java.lang.Object r1 = b(r0, r1, r2)
            if (r1 != r3) goto L_0x0100
            return r3
        L_0x0100:
            r4 = r1
            java.lang.String r4 = (java.lang.String) r4
        L_0x0103:
            if (r4 == 0) goto L_0x010e
            java.io.File r0 = new java.io.File
            r0.<init>(r4)
            android.net.Uri r0 = android.net.Uri.fromFile(r0)
        L_0x010e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.h.c(android.net.Uri, android.content.Context, kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    public static final c0 d(@NotNull Context context) {
        try {
            Object systemService = context.getSystemService("nfc");
            NfcAdapter nfcAdapter = null;
            NfcManager nfcManager = systemService instanceof NfcManager ? (NfcManager) systemService : null;
            if (nfcManager != null) {
                nfcAdapter = nfcManager.getDefaultAdapter();
            }
            if (nfcAdapter != null && nfcAdapter.isEnabled()) {
                return c0.b.f33455b;
            }
            if (nfcAdapter != null) {
                return c0.a.f33454b;
            }
            return c0.d.f33457b;
        } catch (Exception e10) {
            return new c0.c(e10);
        }
    }

    public static final int b(@NotNull Context context) {
        try {
            return (int) androidx.core.content.pm.c.a(context.getPackageManager().getPackageInfo(context.getPackageName(), 0));
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final Object b(@NotNull Uri uri, Context context, @NotNull kotlin.coroutines.d<? super String> dVar) {
        return ln.i.g(c1.b(), new b(context, uri, (kotlin.coroutines.d<? super b>) null), dVar);
    }

    public static final void b(@NotNull View view, boolean z10) {
        view.setVisibility(z10 ? 0 : 4);
    }

    public static final void b(@NotNull View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static final int a(int i10) {
        return (int) (((float) i10) * Resources.getSystem().getDisplayMetrics().density);
    }

    public static final int b(@NotNull Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public static final float a(float f10) {
        return f10 * Resources.getSystem().getDisplayMetrics().density;
    }

    @NotNull
    public static final Locale a() {
        if (Build.VERSION.SDK_INT >= 24) {
            return LocaleList.getDefault().get(0);
        }
        return Locale.getDefault();
    }

    @NotNull
    public static final n b(@NotNull Map<?, ?> map) {
        Object obj = map.get("regex");
        List list = null;
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("placeholders");
        List list2 = obj2 instanceof List ? (List) obj2 : null;
        if (list2 != null) {
            list = new ArrayList();
            for (Object next : list2) {
                if (next instanceof String) {
                    list.add(next);
                }
            }
        } else {
            Object obj3 = map.get("placeholder");
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            if (str2 != null) {
                list = q.e(str2);
            }
        }
        return new n(list, str);
    }

    @NotNull
    public static final String a(@NotNull String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Base64.getEncoder().encodeToString(str.getBytes(StandardCharsets.UTF_8));
        }
        return android.util.Base64.encodeToString(str.getBytes(kotlin.text.b.f43366b), 10);
    }

    public static final boolean a(@NotNull Context context, @NotNull Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        if (intent.resolveActivity(context.getPackageManager()) == null) {
            return false;
        }
        context.startActivity(intent);
        return true;
    }

    public static final void b(@NotNull View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                view.setVisibility(4);
            }
        }
    }

    public static final boolean c(@NotNull View view) {
        return view.postDelayed(new eh.b(view), (long) view.getResources().getInteger(17694720));
    }

    @SuppressLint({"DiscouragedApi"})
    public static final int a(@NotNull Context context, @NotNull String str) {
        return context.getResources().getIdentifier(str, "drawable", context.getPackageName());
    }

    public static final String a(@NotNull Uri uri, @NotNull Context context) {
        String path = uri.getPath();
        if (path == null || path.length() == 0) {
            return null;
        }
        String type = context.getContentResolver().getType(uri);
        if (type != null) {
            return type;
        }
        try {
            return URLConnection.guessContentTypeFromName(new File(uri.getPath()).getName());
        } catch (Exception unused) {
            return type;
        }
    }

    public static final void c(@NotNull View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(@org.jetbrains.annotations.NotNull android.content.Context r6, java.lang.String r7, @org.jetbrains.annotations.NotNull android.net.Uri r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super android.net.Uri> r9) {
        /*
            boolean r0 = r9 instanceof com.sumsub.sns.core.common.h.c
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.sumsub.sns.core.common.h$c r0 = (com.sumsub.sns.core.common.h.c) r0
            int r1 = r0.f33477b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f33477b = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.common.h$c r0 = new com.sumsub.sns.core.common.h$c
            r0.<init>(r9)
        L_0x0018:
            java.lang.Object r9 = r0.f33476a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f33477b
            r3 = 1
            r4 = 0
            r5 = 2
            if (r2 == 0) goto L_0x0039
            if (r2 == r3) goto L_0x0035
            if (r2 != r5) goto L_0x002d
            sk.u.b(r9)
            goto L_0x0083
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            sk.u.b(r9)
            goto L_0x009c
        L_0x0039:
            sk.u.b(r9)
            if (r7 != 0) goto L_0x0042
            java.lang.String r7 = a((android.net.Uri) r8, (android.content.Context) r6)
        L_0x0042:
            r9 = 0
            if (r7 == 0) goto L_0x004e
            int r2 = r7.length()
            if (r2 != 0) goto L_0x004c
            goto L_0x004e
        L_0x004c:
            r2 = 0
            goto L_0x004f
        L_0x004e:
            r2 = 1
        L_0x004f:
            if (r2 != 0) goto L_0x0093
            java.lang.String r2 = "image"
            boolean r2 = kotlin.text.r.R(r7, r2, r9, r5, r4)
            if (r2 != 0) goto L_0x0093
            java.lang.String r2 = "/image"
            boolean r7 = kotlin.text.r.A(r7, r2, r9, r5, r4)
            if (r7 == 0) goto L_0x0062
            goto L_0x0093
        L_0x0062:
            java.lang.String r7 = r8.toString()
            java.lang.String r2 = "content://"
            boolean r7 = kotlin.text.r.R(r7, r2, r9, r5, r4)
            if (r7 != 0) goto L_0x007a
            java.lang.String r7 = r8.toString()
            java.lang.String r2 = "file://"
            boolean r7 = kotlin.text.r.R(r7, r2, r9, r5, r4)
            if (r7 == 0) goto L_0x009f
        L_0x007a:
            r0.f33477b = r5
            java.lang.Object r9 = b(r8, r6, r0)
            if (r9 != r1) goto L_0x0083
            return r1
        L_0x0083:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L_0x0089
            r8 = r4
            goto L_0x009f
        L_0x0089:
            java.io.File r6 = new java.io.File
            r6.<init>(r9)
            android.net.Uri r8 = android.net.Uri.fromFile(r6)
            goto L_0x009f
        L_0x0093:
            r0.f33477b = r3
            java.lang.Object r9 = c(r8, r6, r0)
            if (r9 != r1) goto L_0x009c
            return r1
        L_0x009c:
            r8 = r9
            android.net.Uri r8 = (android.net.Uri) r8
        L_0x009f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.h.a(android.content.Context, java.lang.String, android.net.Uri, kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    public static final Map<String, n> c(@NotNull Map<String, ? extends Object> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : map.entrySet()) {
            String str = (String) next.getKey();
            Object value = next.getValue();
            Pair pair = null;
            Map map2 = value instanceof Map ? (Map) value : null;
            n b10 = map2 != null ? b((Map<?, ?>) map2) : null;
            if (b10 != null) {
                pair = y.a(str, b10);
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return n0.t(arrayList);
    }

    public static final void a(@NotNull Activity activity) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", activity.getPackageName(), (String) null));
        activity.startActivity(intent);
    }

    public static final void a(@NotNull View view, boolean z10) {
        view.setVisibility(z10 ? 8 : 0);
    }

    @NotNull
    public static final ColorStateList a(@NotNull TypedArray typedArray, @NotNull Context context, int i10) {
        switch (typedArray.getType(i10)) {
            case 28:
            case 29:
            case 30:
            case 31:
                return ColorStateList.valueOf(typedArray.getColor(i10, 0));
            default:
                int resourceId = typedArray.getResourceId(i10, -1);
                if (resourceId != -1) {
                    return d0.a.a(context, resourceId);
                }
                return ColorStateList.valueOf(0);
        }
    }

    public static final boolean a(@NotNull Configuration configuration) {
        return (configuration.uiMode & 48) == 32;
    }

    public static final int a(@NotNull Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.data;
    }

    @NotNull
    public static final <K, V> Map<K, V> a(@NotNull Map<K, ? extends V> map, K k10, V v10) {
        if (v10 == null && !map.containsKey(k10)) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        if (v10 == null) {
            linkedHashMap.remove(k10);
        } else {
            linkedHashMap.put(k10, v10);
        }
        return linkedHashMap;
    }

    public static final s a(@NotNull Context context) {
        if (context instanceof s) {
            return (s) context;
        }
        if (context instanceof androidx.appcompat.view.d) {
            Context baseContext = ((androidx.appcompat.view.d) context).getBaseContext();
            if (baseContext instanceof s) {
                return (s) baseContext;
            }
        }
        return null;
    }

    public static final void a(@NotNull TextView textView, CharSequence charSequence) {
        if (charSequence == null || r.E(charSequence)) {
            textView.setVisibility(8);
            return;
        }
        textView.setText(charSequence);
        textView.setVisibility(0);
    }

    @NotNull
    public static final List<Document> a(@NotNull List<Document> list, @NotNull com.sumsub.sns.core.data.model.g gVar) {
        ArrayList arrayList = new ArrayList();
        for (T next : list) {
            Document document = (Document) next;
            boolean z10 = false;
            if (gVar.G().k()) {
                List<String> j10 = gVar.G().j();
                if (!(j10 != null && j10.contains(document.getType().c()))) {
                    z10 = true;
                }
            }
            if (z10) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static final void a(@NotNull View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    public static final void a(Integer num, Integer num2, Integer num3, Integer num4, @NotNull View... viewArr) {
        int length = viewArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            View view = viewArr[i10];
            ViewGroup.MarginLayoutParams marginLayoutParams = null;
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            }
            if (marginLayoutParams != null) {
                if (num != null) {
                    marginLayoutParams.setMarginStart(num.intValue());
                }
                if (num2 != null) {
                    marginLayoutParams.setMarginEnd(num2.intValue());
                }
                if (num3 != null) {
                    marginLayoutParams.topMargin = num3.intValue();
                }
                if (num4 != null) {
                    marginLayoutParams.bottomMargin = num4.intValue();
                }
            }
        }
    }

    @NotNull
    public static final <A, B> Map<A, B> a(@NotNull Map<A, ? extends B> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : map.entrySet()) {
            if (next.getValue() != null) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        return linkedHashMap;
    }
}

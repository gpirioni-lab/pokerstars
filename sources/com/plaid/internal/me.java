package com.plaid.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAsset;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

public final class me {

    @f(c = "com.plaid.internal.workflow.extensions.RenderedAssetAppearanceExtensionsKt", f = "RenderedAssetAppearanceExtensions.kt", l = {36}, m = "toDrawable")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f22860a;

        /* renamed from: b  reason: collision with root package name */
        public int f22861b;

        public a(kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22860a = obj;
            this.f22861b |= Integer.MIN_VALUE;
            return me.a((Common$RenderedAsset) null, (Context) null, (kotlin.coroutines.d<? super Drawable>) this);
        }
    }

    public static final Object a(@NotNull Common$RenderedAssetAppearance common$RenderedAssetAppearance, @NotNull Context context, @NotNull kotlin.coroutines.d<? super Drawable> dVar) {
        Common$RenderedAsset common$RenderedAsset;
        if (common$RenderedAssetAppearance.hasLightAppearance()) {
            common$RenderedAsset = common$RenderedAssetAppearance.getLightAppearance();
        } else {
            common$RenderedAsset = common$RenderedAssetAppearance.hasDarkAppearance() ? common$RenderedAssetAppearance.getDarkAppearance() : null;
        }
        if (common$RenderedAsset == null) {
            return null;
        }
        return a(common$RenderedAsset, context, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(@org.jetbrains.annotations.NotNull com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAsset r4, @org.jetbrains.annotations.NotNull android.content.Context r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super android.graphics.drawable.Drawable> r6) {
        /*
            boolean r0 = r6 instanceof com.plaid.internal.me.a
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.plaid.internal.me$a r0 = (com.plaid.internal.me.a) r0
            int r1 = r0.f22861b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22861b = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.me$a r0 = new com.plaid.internal.me$a
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.f22860a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22861b
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r6)
            goto L_0x0058
        L_0x0029:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0031:
            sk.u.b(r6)
            boolean r6 = r4.hasUrl()
            if (r6 == 0) goto L_0x005f
            f4.h$a r6 = new f4.h$a
            r6.<init>(r5)
            java.lang.String r4 = r4.getUrl()
            f4.h$a r4 = r6.b(r4)
            f4.h r4 = r4.a()
            v3.d r5 = v3.a.a(r5)
            r0.f22861b = r3
            java.lang.Object r6 = r5.a(r4, r0)
            if (r6 != r1) goto L_0x0058
            return r1
        L_0x0058:
            f4.i r6 = (f4.i) r6
            android.graphics.drawable.Drawable r4 = r6.a()
            return r4
        L_0x005f:
            boolean r6 = r4.hasBytes()
            if (r6 == 0) goto L_0x007d
            com.google.protobuf.ByteString r4 = r4.getBytes()
            byte[] r4 = r4.toByteArray()
            android.graphics.drawable.BitmapDrawable r6 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r5 = r5.getResources()
            int r0 = r4.length
            r1 = 0
            android.graphics.Bitmap r4 = android.graphics.BitmapFactory.decodeByteArray(r4, r1, r0)
            r6.<init>(r5, r4)
            return r6
        L_0x007d:
            boolean r6 = r4.hasAsset()
            if (r6 == 0) goto L_0x009b
            com.plaid.internal.f r4 = r4.getAsset()
            if (r4 != 0) goto L_0x008a
            goto L_0x009b
        L_0x008a:
            int r4 = com.plaid.internal.p5.a(r4)
            android.content.res.Resources r6 = r5.getResources()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            android.graphics.drawable.Drawable r4 = androidx.core.content.res.h.f(r6, r4, r5)
            return r4
        L_0x009b:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.me.a(com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAsset, android.content.Context, kotlin.coroutines.d):java.lang.Object");
    }
}

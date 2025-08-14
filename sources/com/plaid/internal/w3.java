package com.plaid.internal;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.plaid.internal.core.crashreporting.internal.models.Crash;
import java.lang.reflect.Type;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class w3 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f23516e = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final sd f23517a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final v3 f23518b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Gson f23519c = new Gson();

    /* renamed from: d  reason: collision with root package name */
    public final Type f23520d = new b().getType();

    public static final class a {
        @NotNull
        public final w3 a(@NotNull Context context, @NotNull v3 v3Var) {
            return new w3(new ec(context.getFilesDir(), "plaid-sdk/crashes"), v3Var);
        }
    }

    public static final class b extends TypeToken<List<? extends Crash>> {
    }

    @VisibleForTesting
    public w3(@NotNull sd sdVar, @NotNull v3 v3Var) {
        this.f23517a = sdVar;
        this.f23518b = v3Var;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.lang.reflect.Type} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.plaid.internal.w3 r4, java.lang.String r5, java.lang.reflect.Type r6, kotlin.coroutines.d r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof com.plaid.internal.z3
            if (r0 == 0) goto L_0x0016
            r0 = r7
            com.plaid.internal.z3 r0 = (com.plaid.internal.z3) r0
            int r1 = r0.f23675e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f23675e = r1
            goto L_0x001b
        L_0x0016:
            com.plaid.internal.z3 r0 = new com.plaid.internal.z3
            r0.<init>(r4, r7)
        L_0x001b:
            java.lang.Object r7 = r0.f23673c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23675e
            r3 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 != r3) goto L_0x0035
            java.lang.Object r4 = r0.f23672b
            r6 = r4
            java.lang.reflect.Type r6 = (java.lang.reflect.Type) r6
            java.lang.Object r4 = r0.f23671a
            com.plaid.internal.w3 r4 = (com.plaid.internal.w3) r4
            sk.u.b(r7)
            goto L_0x004f
        L_0x0035:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x003d:
            sk.u.b(r7)
            com.plaid.internal.sd r7 = r4.f23517a
            r0.f23671a = r4
            r0.f23672b = r6
            r0.f23675e = r3
            java.lang.Object r7 = r7.a(r5, r0)
            if (r7 != r1) goto L_0x004f
            goto L_0x0057
        L_0x004f:
            java.lang.String r7 = (java.lang.String) r7
            com.google.gson.Gson r4 = r4.f23519c
            java.lang.Object r1 = r4.fromJson((java.lang.String) r7, (java.lang.reflect.Type) r6)
        L_0x0057:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.w3.a(com.plaid.internal.w3, java.lang.String, java.lang.reflect.Type, kotlin.coroutines.d):java.lang.Object");
    }
}

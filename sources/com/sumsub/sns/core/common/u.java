package com.sumsub.sns.core.common;

import bo.e;
import com.sumsub.sns.core.data.serializer.b;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import zn.d;
import zn.i;
import zn.n;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0006\u0010\u0001\u001a\u00020\u0000\u001a\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0000\u001a\f\u0010\u0001\u001a\u00020\u0005*\u00020\u0002H\u0000¨\u0006\u0006"}, d2 = {"Lzn/a;", "a", "Lkotlinx/serialization/json/JsonElement;", "", "b", "", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class u {

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzn/d;", "", "a", "(Lzn/d;)V"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function1<d, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f33528a = new a();

        a() {
            super(1);
        }

        public final void a(@NotNull d dVar) {
            dVar.e(true);
            dVar.d(true);
            e eVar = new e();
            eVar.b(n0.b(Object.class), b.f34141a);
            eVar.b(n0.b(Date.class), com.sumsub.sns.core.data.serializer.a.f34138a);
            dVar.f(eVar.f());
            dVar.c(true);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((d) obj);
            return Unit.f39065a;
        }
    }

    @NotNull
    public static final zn.a a() {
        return n.b((zn.a) null, a.f33528a, 1, (Object) null);
    }

    public static final boolean b(@NotNull JsonElement jsonElement) {
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return jsonPrimitive.c();
        }
        return false;
    }

    @NotNull
    public static final String a(@NotNull JsonElement jsonElement) {
        String f10;
        if (!b(jsonElement)) {
            return jsonElement.toString();
        }
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null || (f10 = i.f(jsonPrimitive)) == null) {
            return jsonElement.toString();
        }
        return f10;
    }
}

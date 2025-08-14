package ao;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.descriptors.d;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.internal.s0;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import wn.b;
import wn.h;
import wn.l;
import zn.a;
import zn.g;

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0007\u001a\u00020\u00062\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u001a\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000\u001a'\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b*\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0001\u001a\u0014\u0010\u0019\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¨\u0006\u001a"}, d2 = {"Lwn/l;", "serializer", "", "actualSerializer", "", "classDiscriminator", "", "f", "Lkotlinx/serialization/descriptors/i;", "kind", "b", "T", "Lzn/g;", "Lwn/b;", "deserializer", "d", "(Lzn/g;Lwn/b;)Ljava/lang/Object;", "type", "Lkotlinx/serialization/json/JsonObject;", "jsonTree", "", "e", "Lkotlinx/serialization/descriptors/f;", "Lzn/a;", "json", "c", "kotlinx-serialization-json"}, k = 2, mv = {1, 7, 1})
public final class q0 {
    public static final void b(@NotNull i iVar) {
        if (iVar instanceof i.b) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
        } else if (iVar instanceof e) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead".toString());
        } else if (iVar instanceof d) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself".toString());
        }
    }

    @NotNull
    public static final String c(@NotNull f fVar, @NotNull a aVar) {
        for (Annotation next : fVar.getAnnotations()) {
            if (next instanceof zn.e) {
                return ((zn.e) next).discriminator();
            }
        }
        return aVar.f().c();
    }

    public static final <T> T d(@NotNull g gVar, @NotNull b<T> bVar) {
        String str;
        JsonPrimitive l10;
        if (!(bVar instanceof kotlinx.serialization.internal.b) || gVar.d().f().k()) {
            return bVar.deserialize(gVar);
        }
        String c10 = c(bVar.getDescriptor(), gVar.d());
        JsonElement g10 = gVar.g();
        f descriptor = bVar.getDescriptor();
        if (g10 instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) g10;
            JsonElement jsonElement = (JsonElement) jsonObject.get(c10);
            if (jsonElement == null || (l10 = zn.i.l(jsonElement)) == null) {
                str = null;
            } else {
                str = l10.b();
            }
            b c11 = ((kotlinx.serialization.internal.b) bVar).c(gVar, str);
            if (c11 != null) {
                return x0.b(gVar.d(), c10, jsonObject, c11);
            }
            e(str, jsonObject);
            throw new sk.i();
        }
        throw b0.e(-1, "Expected " + n0.b(JsonObject.class) + " as the serialized body of " + descriptor.h() + ", but had " + n0.b(g10.getClass()));
    }

    @NotNull
    public static final Void e(String str, @NotNull JsonObject jsonObject) {
        String str2;
        if (str == null) {
            str2 = "missing class discriminator ('null')";
        } else {
            str2 = "class discriminator '" + str + '\'';
        }
        throw b0.f(-1, "Polymorphic serializer was not found for " + str2, jsonObject.toString());
    }

    /* access modifiers changed from: private */
    public static final void f(l<?> lVar, l<Object> lVar2, String str) {
        if ((lVar instanceof h) && s0.a(lVar2.getDescriptor()).contains(str)) {
            String h10 = lVar.getDescriptor().h();
            String h11 = lVar2.getDescriptor().h();
            throw new IllegalStateException(("Sealed class '" + h11 + "' cannot be serialized as base class '" + h10 + "' because it has property name that conflicts with JSON class discriminator '" + str + "'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism").toString());
        }
    }
}

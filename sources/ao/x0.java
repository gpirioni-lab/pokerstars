package ao;

import kotlin.Metadata;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import wn.b;
import zn.a;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a7\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"T", "Lzn/a;", "Lkotlinx/serialization/json/JsonElement;", "element", "Lwn/b;", "deserializer", "a", "(Lzn/a;Lkotlinx/serialization/json/JsonElement;Lwn/b;)Ljava/lang/Object;", "", "discriminator", "Lkotlinx/serialization/json/JsonObject;", "b", "(Lzn/a;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lwn/b;)Ljava/lang/Object;", "kotlinx-serialization-json"}, k = 2, mv = {1, 7, 1})
public final class x0 {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: ao.i0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: ao.e0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: ao.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: ao.i0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: ao.i0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: ao.i0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <T> T a(@org.jetbrains.annotations.NotNull zn.a r8, @org.jetbrains.annotations.NotNull kotlinx.serialization.json.JsonElement r9, @org.jetbrains.annotations.NotNull wn.b<T> r10) {
        /*
            boolean r0 = r9 instanceof kotlinx.serialization.json.JsonObject
            if (r0 == 0) goto L_0x0014
            ao.i0 r0 = new ao.i0
            r3 = r9
            kotlinx.serialization.json.JsonObject r3 = (kotlinx.serialization.json.JsonObject) r3
            r4 = 0
            r5 = 0
            r6 = 12
            r7 = 0
            r1 = r0
            r2 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            goto L_0x0035
        L_0x0014:
            boolean r0 = r9 instanceof kotlinx.serialization.json.JsonArray
            if (r0 == 0) goto L_0x0020
            ao.k0 r0 = new ao.k0
            kotlinx.serialization.json.JsonArray r9 = (kotlinx.serialization.json.JsonArray) r9
            r0.<init>(r8, r9)
            goto L_0x0035
        L_0x0020:
            boolean r0 = r9 instanceof zn.o
            if (r0 == 0) goto L_0x0026
            r0 = 1
            goto L_0x002c
        L_0x0026:
            kotlinx.serialization.json.JsonNull r0 = kotlinx.serialization.json.JsonNull.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r9, r0)
        L_0x002c:
            if (r0 == 0) goto L_0x003a
            ao.e0 r0 = new ao.e0
            kotlinx.serialization.json.JsonPrimitive r9 = (kotlinx.serialization.json.JsonPrimitive) r9
            r0.<init>(r8, r9)
        L_0x0035:
            java.lang.Object r8 = r0.s(r10)
            return r8
        L_0x003a:
            sk.r r8 = new sk.r
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ao.x0.a(zn.a, kotlinx.serialization.json.JsonElement, wn.b):java.lang.Object");
    }

    public static final <T> T b(@NotNull a aVar, @NotNull String str, @NotNull JsonObject jsonObject, @NotNull b<T> bVar) {
        return new i0(aVar, jsonObject, str, bVar.getDescriptor()).s(bVar);
    }
}

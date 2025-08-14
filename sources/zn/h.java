package zn;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b\u0007\u001a(\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003\u001a(\u0010\t\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0003\u001a%\u0010\f\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r\u001a\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u000e\u001a\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u001a\u001b\u0010\u0011\u001a\u00020\n*\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0014\u0010\u0013\u001a\u00020\n*\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000e\u001a\u0014\u0010\u0014\u001a\u00020\n*\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001¨\u0006\u0015"}, d2 = {"Lzn/s;", "", "key", "Lkotlin/Function1;", "", "builderAction", "Lkotlinx/serialization/json/JsonElement;", "h", "Lzn/b;", "g", "", "value", "d", "(Lzn/s;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlinx/serialization/json/JsonElement;", "", "e", "f", "a", "(Lzn/b;Ljava/lang/Boolean;)Z", "b", "c", "kotlinx-serialization-json"}, k = 2, mv = {1, 7, 1})
public final class h {
    public static final boolean a(@NotNull b bVar, Boolean bool) {
        return bVar.a(i.a(bool));
    }

    public static final boolean b(@NotNull b bVar, Number number) {
        return bVar.a(i.b(number));
    }

    public static final boolean c(@NotNull b bVar, String str) {
        return bVar.a(i.c(str));
    }

    public static final JsonElement d(@NotNull s sVar, @NotNull String str, Boolean bool) {
        return sVar.b(str, i.a(bool));
    }

    public static final JsonElement e(@NotNull s sVar, @NotNull String str, Number number) {
        return sVar.b(str, i.b(number));
    }

    public static final JsonElement f(@NotNull s sVar, @NotNull String str, String str2) {
        return sVar.b(str, i.c(str2));
    }

    public static final JsonElement g(@NotNull s sVar, @NotNull String str, @NotNull Function1<? super b, Unit> function1) {
        b bVar = new b();
        function1.invoke(bVar);
        return sVar.b(str, bVar.b());
    }

    public static final JsonElement h(@NotNull s sVar, @NotNull String str, @NotNull Function1<? super s, Unit> function1) {
        s sVar2 = new s();
        function1.invoke(sVar2);
        return sVar.b(str, sVar2.a());
    }
}

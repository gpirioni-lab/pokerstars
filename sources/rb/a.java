package rb;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001e\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"T", "", "", "delimiter", "", "a", "messaging_release"}, k = 2, mv = {1, 6, 0})
public final class a {

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "it", "", "a", "(Ljava/lang/Object;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 6, 0})
    /* renamed from: rb.a$a  reason: collision with other inner class name */
    static final class C0417a extends t implements Function1<T, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final C0417a f27794l = new C0417a();

        C0417a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final CharSequence invoke(T t10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('\"');
            sb2.append(t10);
            sb2.append('\"');
            return sb2.toString();
        }
    }

    @NotNull
    public static final <T> String a(@NotNull Collection<? extends T> collection, @NotNull CharSequence charSequence) {
        return z.r0(collection, charSequence, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, C0417a.f27794l, 30, (Object) null);
    }
}

package ne;

import org.jetbrains.annotations.NotNull;

public interface a {

    /* renamed from: ne.a$a  reason: collision with other inner class name */
    public static final class C0404a {
        public static boolean a(@NotNull a aVar) {
            return r.B(aVar.getType(), "Address", true);
        }

        public static boolean b(@NotNull a aVar) {
            return r.B(aVar.getType(), "Container", true);
        }
    }

    @NotNull
    String getType();
}

package kotlin.text;

import java.util.List;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

public interface MatchResult {

    public static final class a {
        @NotNull
        public static b a(@NotNull MatchResult matchResult) {
            return new b(matchResult);
        }
    }

    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final MatchResult f43355a;

        public b(@NotNull MatchResult matchResult) {
            this.f43355a = matchResult;
        }

        @NotNull
        public final MatchResult a() {
            return this.f43355a;
        }
    }

    @NotNull
    b a();

    @NotNull
    List<String> b();

    @NotNull
    d c();

    @NotNull
    IntRange getRange();

    @NotNull
    String getValue();

    MatchResult next();
}

package kotlin.text;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.ranges.IntRange;

public final class f {
    /* access modifiers changed from: private */
    public static final MatchResult e(Matcher matcher, int i10, CharSequence charSequence) {
        if (!matcher.find(i10)) {
            return null;
        }
        return new e(matcher, charSequence);
    }

    /* access modifiers changed from: private */
    public static final MatchResult f(Matcher matcher, CharSequence charSequence) {
        if (!matcher.matches()) {
            return null;
        }
        return new e(matcher, charSequence);
    }

    /* access modifiers changed from: private */
    public static final IntRange g(MatchResult matchResult) {
        return m.r(matchResult.start(), matchResult.end());
    }

    /* access modifiers changed from: private */
    public static final IntRange h(MatchResult matchResult, int i10) {
        return m.r(matchResult.start(i10), matchResult.end(i10));
    }
}

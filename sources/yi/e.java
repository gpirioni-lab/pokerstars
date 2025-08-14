package yi;

import com.urbanairship.Predicate;
import com.urbanairship.util.IvyVersionMatcher;

public final /* synthetic */ class e implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f40831a;

    public /* synthetic */ e(String str) {
        this.f40831a = str;
    }

    public final boolean apply(Object obj) {
        return this.f40831a.equals(IvyVersionMatcher.i((String) obj));
    }
}

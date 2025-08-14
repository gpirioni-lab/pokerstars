package yi;

import com.urbanairship.Predicate;
import com.urbanairship.util.IvyVersionMatcher;

public final /* synthetic */ class g implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f40832a;

    public /* synthetic */ g(String str) {
        this.f40832a = str;
    }

    public final boolean apply(Object obj) {
        return IvyVersionMatcher.g(this.f40832a, (String) obj);
    }
}

package li;

import com.urbanairship.contacts.Contact;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class f implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Contact f39279a;

    public /* synthetic */ f(Contact contact) {
        this.f39279a = contact;
    }

    public final Object invoke(Object obj) {
        return this.f39279a.getStableContactId((d) obj);
    }
}

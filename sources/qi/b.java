package qi;

import com.urbanairship.base.Extender;
import com.urbanairship.channel.ChannelRegistrationPayload;
import com.urbanairship.contacts.Contact;

public final /* synthetic */ class b implements Extender {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Contact f39657a;

    public /* synthetic */ b(Contact contact) {
        this.f39657a = contact;
    }

    public final Object extend(Object obj) {
        return Contact.m75_init_$lambda1(this.f39657a, (ChannelRegistrationPayload.Builder) obj);
    }
}

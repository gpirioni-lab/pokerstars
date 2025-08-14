package qi;

import com.urbanairship.channel.AirshipChannelListener;
import com.urbanairship.contacts.Contact;

public final /* synthetic */ class a implements AirshipChannelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Contact f39656a;

    public /* synthetic */ a(Contact contact) {
        this.f39656a = contact;
    }

    public final void onChannelCreated(String str) {
        Contact.m74_init_$lambda0(this.f39656a, str);
    }
}

package qi;

import com.urbanairship.PrivacyManager;
import com.urbanairship.contacts.Contact;

public final /* synthetic */ class c implements PrivacyManager.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Contact f39658a;

    public /* synthetic */ c(Contact contact) {
        this.f39658a = contact;
    }

    public final void onEnabledFeaturesChanged() {
        Contact.m76_init_$lambda2(this.f39658a);
    }
}

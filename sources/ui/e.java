package ui;

import com.urbanairship.base.Extender;
import com.urbanairship.channel.ChannelRegistrationPayload;
import com.urbanairship.push.PushManager;

public final /* synthetic */ class e implements Extender {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PushManager f40073a;

    public /* synthetic */ e(PushManager pushManager) {
        this.f40073a = pushManager;
    }

    public final Object extend(Object obj) {
        return this.f40073a.t((ChannelRegistrationPayload.Builder) obj);
    }
}

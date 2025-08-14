package pi;

import com.urbanairship.base.Extender;
import com.urbanairship.channel.AirshipChannel;
import com.urbanairship.channel.ChannelRegistrationPayload;

public final /* synthetic */ class a implements Extender {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AirshipChannel f39456a;

    public /* synthetic */ a(AirshipChannel airshipChannel) {
        this.f39456a = airshipChannel;
    }

    public final Object extend(Object obj) {
        return AirshipChannel.m67_init_$lambda1(this.f39456a, (ChannelRegistrationPayload.Builder) obj);
    }
}

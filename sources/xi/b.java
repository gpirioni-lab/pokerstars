package xi;

import com.urbanairship.push.PushListener;
import com.urbanairship.push.PushMessage;
import com.urbanairship.remotedata.RemoteData;

public final /* synthetic */ class b implements PushListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RemoteData f40803a;

    public /* synthetic */ b(RemoteData remoteData) {
        this.f40803a = remoteData;
    }

    public final void onPushReceived(PushMessage pushMessage, boolean z10) {
        RemoteData.m(this.f40803a, pushMessage, z10);
    }
}

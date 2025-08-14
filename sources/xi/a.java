package xi;

import com.urbanairship.locale.LocaleChangedListener;
import com.urbanairship.remotedata.RemoteData;
import java.util.Locale;

public final /* synthetic */ class a implements LocaleChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RemoteData f40802a;

    public /* synthetic */ a(RemoteData remoteData) {
        this.f40802a = remoteData;
    }

    public final void onLocaleChanged(Locale locale) {
        RemoteData.k(this.f40802a, locale);
    }
}

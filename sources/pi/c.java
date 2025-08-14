package pi;

import com.urbanairship.channel.AirshipChannel;
import com.urbanairship.locale.LocaleChangedListener;
import java.util.Locale;

public final /* synthetic */ class c implements LocaleChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AirshipChannel f39459a;

    public /* synthetic */ c(AirshipChannel airshipChannel) {
        this.f39459a = airshipChannel;
    }

    public final void onLocaleChanged(Locale locale) {
        AirshipChannel.m69_init_$lambda4(this.f39459a, locale);
    }
}

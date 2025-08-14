package ui;

import com.urbanairship.channel.AirshipChannel;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AirshipChannel f40070a;

    public /* synthetic */ b(AirshipChannel airshipChannel) {
        this.f40070a = airshipChannel;
    }

    public final void run() {
        this.f40070a.updateRegistration();
    }
}

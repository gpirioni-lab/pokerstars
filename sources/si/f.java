package si;

import androidx.core.util.a;
import com.urbanairship.AirshipComponent;
import com.urbanairship.UAirship;
import com.urbanairship.job.JobInfo;
import com.urbanairship.job.JobRunner;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AirshipComponent f39745a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UAirship f39746b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ JobInfo f39747c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a f39748d;

    public /* synthetic */ f(AirshipComponent airshipComponent, UAirship uAirship, JobInfo jobInfo, a aVar) {
        this.f39745a = airshipComponent;
        this.f39746b = uAirship;
        this.f39747c = jobInfo;
        this.f39748d = aVar;
    }

    public final void run() {
        JobRunner.DefaultRunner.d(this.f39745a, this.f39746b, this.f39747c, this.f39748d);
    }
}

package com.urbanairship.job;

import androidx.annotation.NonNull;
import androidx.work.e;
import com.urbanairship.job.JobInfo;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonValue;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

abstract class b {
    @NonNull
    static e a(@NonNull JobInfo jobInfo) {
        return new e.a().h("action", jobInfo.getAction()).h("extras", jobInfo.getExtras().toString()).h("component", jobInfo.getAirshipComponentName()).e("network_required", jobInfo.isNetworkAccessRequired()).g("min_delay", jobInfo.getMinDelayMs()).g("initial_backoff", jobInfo.getInitialBackOffMs()).f("conflict_strategy", jobInfo.getConflictStrategy()).h("rate_limit_ids", JsonValue.wrapOpt(jobInfo.getRateLimitIds()).toString()).a();
    }

    @NonNull
    static JobInfo b(@NonNull e eVar) throws JsonException {
        JobInfo.Builder extras = JobInfo.newBuilder().setAction(eVar.l("action")).setExtras(JsonValue.parseString(eVar.l("extras")).optMap());
        long k10 = eVar.k("min_delay", 0);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        JobInfo.Builder conflictStrategy = extras.setMinDelay(k10, timeUnit).setInitialBackOff(eVar.k("initial_backoff", 0), timeUnit).setNetworkAccessRequired(eVar.h("network_required", false)).i(eVar.l("component")).setConflictStrategy(eVar.i("conflict_strategy", 0));
        Iterator<JsonValue> it = JsonValue.parseString(eVar.l("rate_limit_ids")).optList().iterator();
        while (it.hasNext()) {
            conflictStrategy.addRateLimit(it.next().requireString());
        }
        return conflictStrategy.build();
    }
}

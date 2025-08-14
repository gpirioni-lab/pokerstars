package com.urbanairship.analytics.data;

import com.urbanairship.UALog;
import com.urbanairship.analytics.data.EventEntity;
import com.urbanairship.util.UAStringUtil;
import java.util.List;

public abstract class EventDao {
    /* access modifiers changed from: package-private */
    public abstract void a(String str);

    /* access modifiers changed from: package-private */
    public abstract int b(String str);

    /* access modifiers changed from: package-private */
    public abstract String c();

    public abstract int count();

    public abstract int databaseSize();

    public abstract void delete(EventEntity... eventEntityArr);

    public abstract void deleteAll();

    public void deleteBatch(List<EventEntity.EventIdAndData> list) {
        for (EventEntity.EventIdAndData eventIdAndData : list) {
            a(eventIdAndData.eventId);
        }
    }

    public abstract List<EventEntity> get();

    public abstract List<EventEntity.EventIdAndData> getBatch(int i10);

    public abstract void insert(EventEntity eventEntity);

    public void trimDatabase(int i10) {
        while (databaseSize() > i10) {
            String c10 = c();
            if (!UAStringUtil.isEmpty(c10)) {
                UALog.d("Event database size exceeded. Deleting oldest session: %s", c10);
                int b10 = b(c10);
                UALog.d("Deleted %d rows with session ID %s", Integer.valueOf(b10), c10);
                if (b10 == 0) {
                    return;
                }
            } else {
                return;
            }
        }
    }
}

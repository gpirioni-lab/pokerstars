package com.urbanairship.channel;

import androidx.annotation.NonNull;
import com.urbanairship.UALog;
import com.urbanairship.util.Clock;
import com.urbanairship.util.UAStringUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public abstract class SubscriptionListEditor {

    /* renamed from: a  reason: collision with root package name */
    private final List<SubscriptionListMutation> f36936a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final Clock f36937b;

    protected SubscriptionListEditor(Clock clock) {
        this.f36937b = clock;
    }

    /* access modifiers changed from: protected */
    public abstract void a(@NonNull List<SubscriptionListMutation> list);

    public void apply() {
        a(SubscriptionListMutation.collapseMutations(this.f36936a));
    }

    @NonNull
    public SubscriptionListEditor mutate(String str, boolean z10) {
        return z10 ? subscribe(str) : unsubscribe(str);
    }

    @NonNull
    public SubscriptionListEditor subscribe(@NonNull String str) {
        String trim = str.trim();
        if (UAStringUtil.isEmpty(trim)) {
            UALog.e("The subscription list ID must not be null or empty.", new Object[0]);
            return this;
        }
        this.f36936a.add(SubscriptionListMutation.newSubscribeMutation(trim, this.f36937b.currentTimeMillis()));
        return this;
    }

    @NonNull
    public SubscriptionListEditor unsubscribe(String str) {
        String trim = str.trim();
        if (UAStringUtil.isEmpty(trim)) {
            UALog.e("The subscription list ID must not be null or empty.", new Object[0]);
            return this;
        }
        this.f36936a.add(SubscriptionListMutation.newUnsubscribeMutation(trim, this.f36937b.currentTimeMillis()));
        return this;
    }

    @NonNull
    public SubscriptionListEditor subscribe(Set<String> set) {
        for (String subscribe : set) {
            subscribe(subscribe);
        }
        return this;
    }

    @NonNull
    public SubscriptionListEditor unsubscribe(Set<String> set) {
        for (String unsubscribe : set) {
            unsubscribe(unsubscribe);
        }
        return this;
    }
}

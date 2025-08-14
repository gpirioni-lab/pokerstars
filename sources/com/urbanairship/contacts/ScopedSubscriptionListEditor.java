package com.urbanairship.contacts;

import androidx.annotation.NonNull;
import com.urbanairship.UALog;
import com.urbanairship.util.Clock;
import com.urbanairship.util.UAStringUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public abstract class ScopedSubscriptionListEditor {

    /* renamed from: a  reason: collision with root package name */
    private final List<ScopedSubscriptionListMutation> f37210a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final Clock f37211b;

    protected ScopedSubscriptionListEditor(Clock clock) {
        this.f37211b = clock;
    }

    /* access modifiers changed from: protected */
    public abstract void a(@NonNull List<ScopedSubscriptionListMutation> list);

    public void apply() {
        a(ScopedSubscriptionListMutation.collapseMutations(this.f37210a));
    }

    @NonNull
    public ScopedSubscriptionListEditor mutate(@NonNull String str, @NonNull Set<Scope> set, boolean z10) {
        for (Scope next : set) {
            if (z10) {
                subscribe(str, next);
            } else {
                unsubscribe(str, next);
            }
        }
        return this;
    }

    @NonNull
    public ScopedSubscriptionListEditor subscribe(@NonNull String str, @NonNull Scope scope) {
        String trim = str.trim();
        if (UAStringUtil.isEmpty(trim)) {
            UALog.e("The subscription list ID must not be null or empty.", new Object[0]);
            return this;
        }
        this.f37210a.add(ScopedSubscriptionListMutation.newSubscribeMutation(trim, scope, this.f37211b.currentTimeMillis()));
        return this;
    }

    @NonNull
    public ScopedSubscriptionListEditor unsubscribe(String str, @NonNull Scope scope) {
        String trim = str.trim();
        if (UAStringUtil.isEmpty(trim)) {
            UALog.e("The subscription list ID must not be null or empty.", new Object[0]);
            return this;
        }
        this.f37210a.add(ScopedSubscriptionListMutation.newUnsubscribeMutation(trim, scope, this.f37211b.currentTimeMillis()));
        return this;
    }

    @NonNull
    public ScopedSubscriptionListEditor subscribe(Set<String> set, @NonNull Scope scope) {
        for (String subscribe : set) {
            subscribe(subscribe, scope);
        }
        return this;
    }

    @NonNull
    public ScopedSubscriptionListEditor unsubscribe(Set<String> set, @NonNull Scope scope) {
        for (String unsubscribe : set) {
            unsubscribe(unsubscribe, scope);
        }
        return this;
    }
}

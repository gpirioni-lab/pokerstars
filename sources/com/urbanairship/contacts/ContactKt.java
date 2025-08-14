package com.urbanairship.contacts;

import com.urbanairship.PrivacyManager;
import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008BX\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0006\u001a\u00020\u0001*\u00020\u00008BX\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/PrivacyManager;", "", "b", "(Lcom/urbanairship/PrivacyManager;)Z", "isContactsEnabled", "a", "isContactsAudienceEnabled", "urbanairship-core_release"}, k = 2, mv = {1, 7, 1})
public final class ContactKt {
    /* access modifiers changed from: private */
    public static final boolean a(PrivacyManager privacyManager) {
        return privacyManager.isEnabled(64, 32);
    }

    /* access modifiers changed from: private */
    public static final boolean b(PrivacyManager privacyManager) {
        return privacyManager.isEnabled(64);
    }
}

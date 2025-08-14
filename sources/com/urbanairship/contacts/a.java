package com.urbanairship.contacts;

import androidx.core.util.j;
import com.urbanairship.contacts.ContactManager;
import com.urbanairship.http.AuthToken;

public final /* synthetic */ class a implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f37228a;

    public /* synthetic */ a(String str) {
        this.f37228a = str;
    }

    public final boolean test(Object obj) {
        return ContactManager.f.n(this.f37228a, (AuthToken) obj);
    }
}

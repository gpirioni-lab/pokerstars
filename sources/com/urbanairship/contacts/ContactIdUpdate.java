package com.urbanairship.contacts;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0007\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/urbanairship/contacts/ContactIdUpdate;", "", "", "component1", "", "component2", "contactId", "isStable", "copy", "toString", "", "hashCode", "other", "equals", "a", "Ljava/lang/String;", "getContactId", "()Ljava/lang/String;", "b", "Z", "()Z", "<init>", "(Ljava/lang/String;Z)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class ContactIdUpdate {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f37095a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f37096b;

    public ContactIdUpdate(@NotNull String str, boolean z10) {
        this.f37095a = str;
        this.f37096b = z10;
    }

    public static /* synthetic */ ContactIdUpdate copy$default(ContactIdUpdate contactIdUpdate, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = contactIdUpdate.f37095a;
        }
        if ((i10 & 2) != 0) {
            z10 = contactIdUpdate.f37096b;
        }
        return contactIdUpdate.copy(str, z10);
    }

    @NotNull
    public final String component1() {
        return this.f37095a;
    }

    public final boolean component2() {
        return this.f37096b;
    }

    @NotNull
    public final ContactIdUpdate copy(@NotNull String str, boolean z10) {
        return new ContactIdUpdate(str, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContactIdUpdate)) {
            return false;
        }
        ContactIdUpdate contactIdUpdate = (ContactIdUpdate) obj;
        return Intrinsics.a(this.f37095a, contactIdUpdate.f37095a) && this.f37096b == contactIdUpdate.f37096b;
    }

    @NotNull
    public final String getContactId() {
        return this.f37095a;
    }

    public int hashCode() {
        int hashCode = this.f37095a.hashCode() * 31;
        boolean z10 = this.f37096b;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    public final boolean isStable() {
        return this.f37096b;
    }

    @NotNull
    public String toString() {
        return "ContactIdUpdate(contactId=" + this.f37095a + ", isStable=" + this.f37096b + ')';
    }
}

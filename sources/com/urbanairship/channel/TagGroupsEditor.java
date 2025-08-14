package com.urbanairship.channel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import com.urbanairship.util.UAStringUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TagGroupsEditor {

    /* renamed from: a  reason: collision with root package name */
    private final List<TagGroupsMutation> f36944a = new ArrayList();

    /* access modifiers changed from: protected */
    public boolean a(@NonNull String str) {
        return true;
    }

    @NonNull
    public TagGroupsEditor addTag(@NonNull String str, @NonNull String str2) {
        return addTags(str, Collections.singleton(str2));
    }

    @NonNull
    public TagGroupsEditor addTags(@NonNull String str, @NonNull Set<String> set) {
        String trim = str.trim();
        if (UAStringUtil.isEmpty(trim)) {
            UALog.e("The tag group ID string cannot be null.", new Object[0]);
            return this;
        } else if (!a(trim)) {
            return this;
        } else {
            Set<String> b10 = d.b(set);
            if (b10.isEmpty()) {
                return this;
            }
            this.f36944a.add(TagGroupsMutation.newAddTagsMutation(trim, b10));
            return this;
        }
    }

    public void apply() {
        b(TagGroupsMutation.collapseMutations(this.f36944a));
    }

    /* access modifiers changed from: protected */
    public void b(@NonNull List<TagGroupsMutation> list) {
    }

    @NonNull
    public TagGroupsEditor removeTag(@NonNull String str, @NonNull String str2) {
        return removeTags(str, Collections.singleton(str2));
    }

    @NonNull
    public TagGroupsEditor removeTags(@NonNull String str, @NonNull Set<String> set) {
        String trim = str.trim();
        if (UAStringUtil.isEmpty(trim)) {
            UALog.e("The tag group ID string cannot be null.", new Object[0]);
            return this;
        } else if (!a(trim)) {
            return this;
        } else {
            Set<String> b10 = d.b(set);
            if (b10.isEmpty()) {
                return this;
            }
            this.f36944a.add(TagGroupsMutation.newRemoveTagsMutation(trim, b10));
            return this;
        }
    }

    @NonNull
    public TagGroupsEditor setTag(@NonNull String str, @NonNull String str2) {
        return setTags(str, Collections.singleton(str2));
    }

    @NonNull
    public TagGroupsEditor setTags(@NonNull String str, @Nullable Set<String> set) {
        Set<String> set2;
        String trim = str.trim();
        if (UAStringUtil.isEmpty(trim)) {
            UALog.e("The tag group ID string cannot be null.", new Object[0]);
            return this;
        } else if (!a(trim)) {
            return this;
        } else {
            if (set == null) {
                set2 = new HashSet<>();
            } else {
                set2 = d.b(set);
            }
            this.f36944a.add(TagGroupsMutation.newSetTagsMutation(trim, set2));
            return this;
        }
    }
}

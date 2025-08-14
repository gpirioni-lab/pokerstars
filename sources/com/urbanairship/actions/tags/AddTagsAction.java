package com.urbanairship.actions.tags;

import androidx.annotation.NonNull;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.actions.ActionArguments;
import com.urbanairship.actions.ActionRegistry;
import com.urbanairship.actions.ActionResult;
import com.urbanairship.channel.TagGroupsEditor;
import java.util.Map;
import java.util.Set;

public class AddTagsAction extends a {
    @NonNull
    public static final String DEFAULT_REGISTRY_NAME = "add_tags_action";
    @NonNull
    public static final String DEFAULT_REGISTRY_SHORT_NAME = "^+t";

    public static class AddTagsPredicate implements ActionRegistry.Predicate {
        public boolean apply(@NonNull ActionArguments actionArguments) {
            return 1 != actionArguments.getSituation();
        }
    }

    public /* bridge */ /* synthetic */ boolean acceptsArguments(@NonNull ActionArguments actionArguments) {
        return super.acceptsArguments(actionArguments);
    }

    /* access modifiers changed from: package-private */
    public void b(@NonNull Map<String, Set<String>> map) {
        UALog.i("AddTagsAction - Adding channel tag groups: %s", map);
        TagGroupsEditor editTagGroups = e().editTagGroups();
        for (Map.Entry next : map.entrySet()) {
            editTagGroups.addTags((String) next.getKey(), (Set) next.getValue());
        }
        editTagGroups.apply();
    }

    /* access modifiers changed from: package-private */
    public void c(@NonNull Set<String> set) {
        UALog.i("AddTagsAction - Adding tags: %s", set);
        e().editTags().addTags(set).apply();
    }

    /* access modifiers changed from: package-private */
    public void d(@NonNull Map<String, Set<String>> map) {
        UALog.i("AddTagsAction - Adding named user tag groups: %s", map);
        TagGroupsEditor editTagGroups = UAirship.shared().getContact().editTagGroups();
        for (Map.Entry next : map.entrySet()) {
            editTagGroups.addTags((String) next.getKey(), (Set) next.getValue());
        }
        editTagGroups.apply();
    }

    @NonNull
    public /* bridge */ /* synthetic */ ActionResult perform(@NonNull ActionArguments actionArguments) {
        return super.perform(actionArguments);
    }
}

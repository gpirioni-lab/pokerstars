package com.urbanairship.modules;

import android.content.Context;
import androidx.annotation.NonNull;
import com.urbanairship.AirshipComponent;
import com.urbanairship.actions.ActionRegistry;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Module {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Set<? extends AirshipComponent> f37473a;

    /* renamed from: b  reason: collision with root package name */
    private final int f37474b;

    protected Module(@NonNull Set<? extends AirshipComponent> set) {
        this(set, 0);
    }

    @NonNull
    public static Module multipleComponents(@NonNull Collection<AirshipComponent> collection, int i10) {
        return new Module(new HashSet(collection), i10);
    }

    @NonNull
    public static Module singleComponent(@NonNull AirshipComponent airshipComponent, int i10) {
        return new Module(Collections.singleton(airshipComponent), i10);
    }

    @NonNull
    public Set<? extends AirshipComponent> getComponents() {
        return this.f37473a;
    }

    public void registerActions(@NonNull Context context, @NonNull ActionRegistry actionRegistry) {
        int i10 = this.f37474b;
        if (i10 != 0) {
            actionRegistry.registerActions(context, i10);
        }
    }

    protected Module(@NonNull Set<? extends AirshipComponent> set, int i10) {
        this.f37473a = set;
        this.f37474b = i10;
    }
}

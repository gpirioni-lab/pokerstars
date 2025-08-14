package com.urbanairship.channel;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;

public abstract class TagEditor {

    /* renamed from: a  reason: collision with root package name */
    private boolean f36941a = false;

    /* renamed from: b  reason: collision with root package name */
    private final Set<String> f36942b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private final Set<String> f36943c = new HashSet();

    protected TagEditor() {
    }

    /* access modifiers changed from: protected */
    public abstract void a(boolean z10, @NonNull Set<String> set, @NonNull Set<String> set2);

    @NonNull
    public TagEditor addTag(@NonNull String str) {
        this.f36943c.remove(str);
        this.f36942b.add(str);
        return this;
    }

    @NonNull
    public TagEditor addTags(@NonNull Set<String> set) {
        this.f36943c.removeAll(set);
        this.f36942b.addAll(set);
        return this;
    }

    public void apply() {
        a(this.f36941a, this.f36942b, this.f36943c);
    }

    @NonNull
    public TagEditor clear() {
        this.f36941a = true;
        return this;
    }

    @NonNull
    public TagEditor removeTag(@NonNull String str) {
        this.f36942b.remove(str);
        this.f36943c.add(str);
        return this;
    }

    @NonNull
    public TagEditor removeTags(@NonNull Set<String> set) {
        this.f36942b.removeAll(set);
        this.f36943c.addAll(set);
        return this;
    }
}

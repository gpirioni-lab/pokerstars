package com.urbanairship.actions;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.R;
import com.urbanairship.util.UAStringUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ActionRegistry {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Entry> f36340a = new HashMap();

    public interface Predicate {
        boolean apply(@NonNull ActionArguments actionArguments);
    }

    @NonNull
    private Entry a(@NonNull Entry entry) {
        List<String> names = entry.getNames();
        for (String isEmpty : names) {
            if (UAStringUtil.isEmpty(isEmpty)) {
                throw new IllegalArgumentException("Unable to register action because one or more of the names was null or empty.");
            }
        }
        synchronized (this.f36340a) {
            for (String next : names) {
                if (!UAStringUtil.isEmpty(next)) {
                    Entry remove = this.f36340a.remove(next);
                    if (remove != null) {
                        remove.b(next);
                    }
                    this.f36340a.put(next, entry);
                }
            }
        }
        return entry;
    }

    @NonNull
    public Set<Entry> getEntries() {
        HashSet hashSet;
        synchronized (this.f36340a) {
            hashSet = new HashSet(this.f36340a.values());
        }
        return hashSet;
    }

    @Nullable
    public Entry getEntry(@NonNull String str) {
        Entry entry;
        if (UAStringUtil.isEmpty(str)) {
            return null;
        }
        synchronized (this.f36340a) {
            entry = this.f36340a.get(str);
        }
        return entry;
    }

    @NonNull
    public Entry registerAction(@NonNull Action action, @NonNull String... strArr) {
        if (strArr.length != 0) {
            return a(new Entry(action, (List<String>) new ArrayList(Arrays.asList(strArr))));
        }
        throw new IllegalArgumentException("Unable to register an action without a name.");
    }

    public void registerActions(@NonNull Context context, int i10) {
        for (Entry a10 : a.a(context, i10)) {
            a(a10);
        }
    }

    public void registerDefaultActions(@NonNull Context context) {
        registerActions(context, R.xml.ua_default_actions);
    }

    public void unregisterAction(@NonNull String str) {
        if (!UAStringUtil.isEmpty(str)) {
            synchronized (this.f36340a) {
                Entry entry = getEntry(str);
                if (entry != null) {
                    for (String remove : entry.getNames()) {
                        this.f36340a.remove(remove);
                    }
                }
            }
        }
    }

    public static final class Entry {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f36341a;

        /* renamed from: b  reason: collision with root package name */
        private Action f36342b;

        /* renamed from: c  reason: collision with root package name */
        private Class f36343c;

        /* renamed from: d  reason: collision with root package name */
        private Predicate f36344d;

        /* renamed from: e  reason: collision with root package name */
        private final SparseArray<Action> f36345e = new SparseArray<>();

        Entry(@NonNull Action action, @NonNull List<String> list) {
            this.f36342b = action;
            this.f36341a = list;
        }

        /* access modifiers changed from: private */
        public void b(@NonNull String str) {
            synchronized (this.f36341a) {
                this.f36341a.remove(str);
            }
        }

        @NonNull
        public Action getActionForSituation(int i10) {
            Action action = this.f36345e.get(i10);
            if (action != null) {
                return action;
            }
            return getDefaultAction();
        }

        @NonNull
        public Action getDefaultAction() {
            if (this.f36342b == null) {
                try {
                    this.f36342b = (Action) this.f36343c.newInstance();
                } catch (Exception unused) {
                    throw new IllegalArgumentException("Unable to instantiate action class.");
                }
            }
            return this.f36342b;
        }

        @NonNull
        public List<String> getNames() {
            ArrayList arrayList;
            synchronized (this.f36341a) {
                arrayList = new ArrayList(this.f36341a);
            }
            return arrayList;
        }

        @Nullable
        public Predicate getPredicate() {
            return this.f36344d;
        }

        public void setDefaultAction(@NonNull Action action) {
            this.f36342b = action;
        }

        public void setPredicate(@Nullable Predicate predicate) {
            this.f36344d = predicate;
        }

        public void setSituationOverride(int i10, @Nullable Action action) {
            if (action == null) {
                this.f36345e.remove(i10);
            } else {
                this.f36345e.put(i10, action);
            }
        }

        @NonNull
        public String toString() {
            return "Action Entry: " + this.f36341a;
        }

        Entry(@NonNull Class cls, @NonNull List<String> list) {
            this.f36343c = cls;
            this.f36341a = list;
        }
    }

    @NonNull
    public Entry registerAction(@NonNull Class<? extends Action> cls, @NonNull String... strArr) {
        if (strArr.length != 0) {
            return a(new Entry((Class) cls, (List<String>) new ArrayList(Arrays.asList(strArr))));
        }
        throw new IllegalArgumentException("Unable to register an action without a name.");
    }
}

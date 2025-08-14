package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MapStringString extends AbstractMap<String, String> {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected static class Iterator {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Iterator(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Iterator iterator) {
            if (iterator == null) {
                return 0;
            }
            return iterator.swigCPtr;
        }

        /* access modifiers changed from: private */
        public String getKey() {
            return mpsrvJNI.MapStringString_Iterator_getKey(this.swigCPtr, this);
        }

        /* access modifiers changed from: private */
        public Iterator getNextUnchecked() {
            return new Iterator(mpsrvJNI.MapStringString_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        /* access modifiers changed from: private */
        public String getValue() {
            return mpsrvJNI.MapStringString_Iterator_getValue(this.swigCPtr, this);
        }

        /* access modifiers changed from: private */
        public boolean isNot(Iterator iterator) {
            return mpsrvJNI.MapStringString_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
        }

        /* access modifiers changed from: private */
        public void setValue(@NonNull String str) {
            mpsrvJNI.MapStringString_Iterator_setValue(this.swigCPtr, this, str);
        }

        protected static long swigRelease(Iterator iterator) {
            if (iterator == null) {
                return 0;
            }
            if (iterator.swigCMemOwn) {
                long j10 = iterator.swigCPtr;
                iterator.swigCMemOwn = false;
                iterator.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mpsrvJNI.delete_MapStringString_Iterator(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }
    }

    protected MapStringString(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private Iterator begin() {
        return new Iterator(mpsrvJNI.MapStringString_begin(this.swigCPtr, this), true);
    }

    private boolean containsImpl(@NonNull String str) {
        return mpsrvJNI.MapStringString_containsImpl(this.swigCPtr, this, str);
    }

    private Iterator end() {
        return new Iterator(mpsrvJNI.MapStringString_end(this.swigCPtr, this), true);
    }

    private Iterator find(@NonNull String str) {
        return new Iterator(mpsrvJNI.MapStringString_find(this.swigCPtr, this, str), true);
    }

    protected static long getCPtr(MapStringString mapStringString) {
        if (mapStringString == null) {
            return 0;
        }
        return mapStringString.swigCPtr;
    }

    private void putUnchecked(@NonNull String str, @NonNull String str2) {
        mpsrvJNI.MapStringString_putUnchecked(this.swigCPtr, this, str, str2);
    }

    private void removeUnchecked(Iterator iterator) {
        mpsrvJNI.MapStringString_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    private int sizeImpl() {
        return mpsrvJNI.MapStringString_sizeImpl(this.swigCPtr, this);
    }

    protected static long swigRelease(MapStringString mapStringString) {
        if (mapStringString == null) {
            return 0;
        }
        if (mapStringString.swigCMemOwn) {
            long j10 = mapStringString.swigCPtr;
            mapStringString.swigCMemOwn = false;
            mapStringString.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public void clear() {
        mpsrvJNI.MapStringString_clear(this.swigCPtr, this);
    }

    public boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsImpl((String) obj);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_MapStringString(j10);
            }
            this.swigCPtr = 0;
        }
    }

    public Set<Map.Entry<String, String>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator end = end();
        for (Iterator begin = begin(); begin.isNot(end); begin = begin.getNextUnchecked()) {
            hashSet.add(new Map.Entry<String, String>() {
                private Iterator iterator;

                /* access modifiers changed from: private */
                public Map.Entry<String, String> init(Iterator iterator2) {
                    this.iterator = iterator2;
                    return this;
                }

                public String getKey() {
                    return this.iterator.getKey();
                }

                public String getValue() {
                    return this.iterator.getValue();
                }

                public String setValue(String str) {
                    String c10 = this.iterator.getValue();
                    this.iterator.setValue(str);
                    return c10;
                }
            }.init(begin));
        }
        return hashSet;
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public boolean isEmpty() {
        return mpsrvJNI.MapStringString_isEmpty(this.swigCPtr, this);
    }

    public int size() {
        return sizeImpl();
    }

    public String get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator find = find((String) obj);
        if (find.isNot(end())) {
            return find.getValue();
        }
        return null;
    }

    public String put(String str, String str2) {
        Iterator find = find(str);
        if (find.isNot(end())) {
            String c10 = find.getValue();
            find.setValue(str2);
            return c10;
        }
        putUnchecked(str, str2);
        return null;
    }

    public String remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        Iterator find = find((String) obj);
        if (!find.isNot(end())) {
            return null;
        }
        String c10 = find.getValue();
        removeUnchecked(find);
        return c10;
    }

    public MapStringString() {
        this(mpsrvJNI.new_MapStringString__SWIG_0(), true);
    }

    public MapStringString(MapStringString mapStringString) {
        this(mpsrvJNI.new_MapStringString__SWIG_1(getCPtr(mapStringString), mapStringString), true);
    }
}

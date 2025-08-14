package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MapUserDataUpdateToString extends AbstractMap<PYRUserDataUpdateType, String> {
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
        public PYRUserDataUpdateType getKey() {
            return PYRUserDataUpdateType.swigToEnum(mpsrvJNI.MapUserDataUpdateToString_Iterator_getKey(this.swigCPtr, this));
        }

        /* access modifiers changed from: private */
        public Iterator getNextUnchecked() {
            return new Iterator(mpsrvJNI.MapUserDataUpdateToString_Iterator_getNextUnchecked(this.swigCPtr, this), true);
        }

        /* access modifiers changed from: private */
        public String getValue() {
            return mpsrvJNI.MapUserDataUpdateToString_Iterator_getValue(this.swigCPtr, this);
        }

        /* access modifiers changed from: private */
        public boolean isNot(Iterator iterator) {
            return mpsrvJNI.MapUserDataUpdateToString_Iterator_isNot(this.swigCPtr, this, getCPtr(iterator), iterator);
        }

        /* access modifiers changed from: private */
        public void setValue(@NonNull String str) {
            mpsrvJNI.MapUserDataUpdateToString_Iterator_setValue(this.swigCPtr, this, str);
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
                    mpsrvJNI.delete_MapUserDataUpdateToString_Iterator(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }
    }

    protected MapUserDataUpdateToString(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    private Iterator begin() {
        return new Iterator(mpsrvJNI.MapUserDataUpdateToString_begin(this.swigCPtr, this), true);
    }

    private boolean containsImpl(PYRUserDataUpdateType pYRUserDataUpdateType) {
        return mpsrvJNI.MapUserDataUpdateToString_containsImpl(this.swigCPtr, this, pYRUserDataUpdateType.swigValue());
    }

    private Iterator end() {
        return new Iterator(mpsrvJNI.MapUserDataUpdateToString_end(this.swigCPtr, this), true);
    }

    private Iterator find(PYRUserDataUpdateType pYRUserDataUpdateType) {
        return new Iterator(mpsrvJNI.MapUserDataUpdateToString_find(this.swigCPtr, this, pYRUserDataUpdateType.swigValue()), true);
    }

    protected static long getCPtr(MapUserDataUpdateToString mapUserDataUpdateToString) {
        if (mapUserDataUpdateToString == null) {
            return 0;
        }
        return mapUserDataUpdateToString.swigCPtr;
    }

    private void putUnchecked(PYRUserDataUpdateType pYRUserDataUpdateType, @NonNull String str) {
        mpsrvJNI.MapUserDataUpdateToString_putUnchecked(this.swigCPtr, this, pYRUserDataUpdateType.swigValue(), str);
    }

    private void removeUnchecked(Iterator iterator) {
        mpsrvJNI.MapUserDataUpdateToString_removeUnchecked(this.swigCPtr, this, Iterator.getCPtr(iterator), iterator);
    }

    private int sizeImpl() {
        return mpsrvJNI.MapUserDataUpdateToString_sizeImpl(this.swigCPtr, this);
    }

    protected static long swigRelease(MapUserDataUpdateToString mapUserDataUpdateToString) {
        if (mapUserDataUpdateToString == null) {
            return 0;
        }
        if (mapUserDataUpdateToString.swigCMemOwn) {
            long j10 = mapUserDataUpdateToString.swigCPtr;
            mapUserDataUpdateToString.swigCMemOwn = false;
            mapUserDataUpdateToString.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public void clear() {
        mpsrvJNI.MapUserDataUpdateToString_clear(this.swigCPtr, this);
    }

    public boolean containsKey(Object obj) {
        if (!(obj instanceof PYRUserDataUpdateType)) {
            return false;
        }
        return containsImpl((PYRUserDataUpdateType) obj);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_MapUserDataUpdateToString(j10);
            }
            this.swigCPtr = 0;
        }
    }

    public Set<Map.Entry<PYRUserDataUpdateType, String>> entrySet() {
        HashSet hashSet = new HashSet();
        Iterator end = end();
        for (Iterator begin = begin(); begin.isNot(end); begin = begin.getNextUnchecked()) {
            hashSet.add(new Map.Entry<PYRUserDataUpdateType, String>() {
                private Iterator iterator;

                /* access modifiers changed from: private */
                public Map.Entry<PYRUserDataUpdateType, String> init(Iterator iterator2) {
                    this.iterator = iterator2;
                    return this;
                }

                public PYRUserDataUpdateType getKey() {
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
        return mpsrvJNI.MapUserDataUpdateToString_isEmpty(this.swigCPtr, this);
    }

    public int size() {
        return sizeImpl();
    }

    public String get(Object obj) {
        if (!(obj instanceof PYRUserDataUpdateType)) {
            return null;
        }
        Iterator find = find((PYRUserDataUpdateType) obj);
        if (find.isNot(end())) {
            return find.getValue();
        }
        return null;
    }

    public String put(PYRUserDataUpdateType pYRUserDataUpdateType, String str) {
        Iterator find = find(pYRUserDataUpdateType);
        if (find.isNot(end())) {
            String c10 = find.getValue();
            find.setValue(str);
            return c10;
        }
        putUnchecked(pYRUserDataUpdateType, str);
        return null;
    }

    public String remove(Object obj) {
        if (!(obj instanceof PYRUserDataUpdateType)) {
            return null;
        }
        Iterator find = find((PYRUserDataUpdateType) obj);
        if (!find.isNot(end())) {
            return null;
        }
        String c10 = find.getValue();
        removeUnchecked(find);
        return c10;
    }

    public MapUserDataUpdateToString() {
        this(mpsrvJNI.new_MapUserDataUpdateToString__SWIG_0(), true);
    }

    public MapUserDataUpdateToString(@NonNull MapUserDataUpdateToString mapUserDataUpdateToString) {
        this(mpsrvJNI.new_MapUserDataUpdateToString__SWIG_1(getCPtr(mapUserDataUpdateToString), mapUserDataUpdateToString), true);
    }
}

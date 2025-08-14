package org.jmrtd.lds;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class AbstractListInfo<R extends Serializable> extends AbstractLDSInfo {
    private static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    private static final long serialVersionUID = 2970076896364365191L;
    private List<R> subRecords;

    /* access modifiers changed from: protected */
    public void add(R r10) {
        if (this.subRecords == null) {
            this.subRecords = new ArrayList();
        }
        this.subRecords.add(r10);
    }

    /* access modifiers changed from: protected */
    public void addAll(List<R> list) {
        if (this.subRecords == null) {
            this.subRecords = new ArrayList();
        }
        this.subRecords.addAll(list);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractListInfo)) {
            return false;
        }
        try {
            List subRecords2 = getSubRecords();
            List subRecords3 = ((AbstractListInfo) obj).getSubRecords();
            int size = subRecords2.size();
            if (size != subRecords3.size()) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                Serializable serializable = (Serializable) subRecords2.get(i10);
                Serializable serializable2 = (Serializable) subRecords3.get(i10);
                if (serializable == null) {
                    if (serializable2 != null) {
                        return false;
                    }
                } else if (!serializable.equals(serializable2)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException e10) {
            LOGGER.log(Level.WARNING, "Wrong class", e10);
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public List<R> getSubRecords() {
        if (this.subRecords == null) {
            this.subRecords = new ArrayList();
        }
        return new ArrayList(this.subRecords);
    }

    public int hashCode() {
        int i10 = 1234567891;
        for (Serializable serializable : getSubRecords()) {
            if (serializable == null) {
                i10 = (i10 * 3) + 5;
            } else {
                i10 = ((i10 + serializable.hashCode()) * 5) + 7;
            }
        }
        return (i10 * 7) + 11;
    }

    public abstract void readObject(InputStream inputStream) throws IOException;

    /* access modifiers changed from: protected */
    public void remove(int i10) {
        if (this.subRecords == null) {
            this.subRecords = new ArrayList();
        }
        this.subRecords.remove(i10);
    }

    public abstract void writeObject(OutputStream outputStream) throws IOException;
}

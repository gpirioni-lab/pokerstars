package org.jmrtd.lds;

import java.io.IOException;
import java.io.InputStream;

public abstract class DataGroup extends AbstractTaggedLDSFile {
    private static final long serialVersionUID = -4761360877353069639L;

    protected DataGroup(int i10) {
        super(i10);
    }

    public String toString() {
        return "DataGroup [" + Integer.toHexString(getTag()) + " (" + getLength() + ")]";
    }

    protected DataGroup(int i10, InputStream inputStream) throws IOException {
        super(i10, inputStream);
    }
}

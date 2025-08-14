package org.jmrtd.lds;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.sf.scuba.tlv.TLVOutputStream;
import org.jmrtd.cbeff.BiometricDataBlock;

public abstract class CBEFFDataGroup<R extends BiometricDataBlock> extends DataGroup {
    protected static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    private static final long serialVersionUID = 2702959939408371946L;
    private Random random;
    private List<R> subRecords;

    protected CBEFFDataGroup(int i10, List<R> list) {
        super(i10);
        addAll(list);
        this.random = new SecureRandom();
    }

    public void add(R r10) {
        if (this.subRecords == null) {
            this.subRecords = new ArrayList();
        }
        this.subRecords.add(r10);
    }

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
        if (!(obj instanceof CBEFFDataGroup)) {
            return false;
        }
        try {
            List subRecords2 = getSubRecords();
            List subRecords3 = ((CBEFFDataGroup) obj).getSubRecords();
            int size = subRecords2.size();
            if (size != subRecords3.size()) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                BiometricDataBlock biometricDataBlock = (BiometricDataBlock) subRecords2.get(i10);
                BiometricDataBlock biometricDataBlock2 = (BiometricDataBlock) subRecords3.get(i10);
                if (biometricDataBlock == null) {
                    if (biometricDataBlock2 != null) {
                        return false;
                    }
                } else if (!biometricDataBlock.equals(biometricDataBlock2)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException e10) {
            LOGGER.log(Level.WARNING, "Wrong class", e10);
            return false;
        }
    }

    public List<R> getSubRecords() {
        if (this.subRecords == null) {
            this.subRecords = new ArrayList();
        }
        return new ArrayList(this.subRecords);
    }

    public int hashCode() {
        int i10 = 1234567891;
        for (BiometricDataBlock biometricDataBlock : getSubRecords()) {
            if (biometricDataBlock == null) {
                i10 = (i10 * 3) + 5;
            } else {
                i10 = ((i10 + biometricDataBlock.hashCode()) * 5) + 7;
            }
        }
        return (i10 * 7) + 11;
    }

    public void remove(int i10) {
        if (this.subRecords == null) {
            this.subRecords = new ArrayList();
        }
        this.subRecords.remove(i10);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CBEFFDataGroup [");
        List<R> list = this.subRecords;
        if (list == null) {
            sb2.append("null");
        } else {
            boolean z10 = true;
            for (R r10 : list) {
                if (!z10) {
                    sb2.append(", ");
                } else {
                    z10 = false;
                }
                if (r10 == null) {
                    str = "null";
                } else {
                    str = r10.toString();
                }
                sb2.append(str);
            }
        }
        sb2.append(']');
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    public void writeOptionalRandomData(OutputStream outputStream) throws IOException {
        TLVOutputStream tLVOutputStream;
        if (this.subRecords.isEmpty()) {
            if (outputStream instanceof TLVOutputStream) {
                tLVOutputStream = (TLVOutputStream) outputStream;
            } else {
                tLVOutputStream = new TLVOutputStream(outputStream);
            }
            tLVOutputStream.writeTag(83);
            byte[] bArr = new byte[8];
            this.random.nextBytes(bArr);
            tLVOutputStream.writeValue(bArr);
        }
    }

    protected CBEFFDataGroup(int i10, InputStream inputStream) throws IOException {
        super(i10, inputStream);
        this.random = new Random();
    }
}

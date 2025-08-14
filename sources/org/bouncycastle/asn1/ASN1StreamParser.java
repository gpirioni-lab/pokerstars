package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ASN1StreamParser {
    private final InputStream _in;
    private final int _limit;
    private final byte[][] tmpBuffers;

    public ASN1StreamParser(InputStream inputStream) {
        this(inputStream, StreamUtil.findLimit(inputStream));
    }

    public ASN1StreamParser(InputStream inputStream, int i10) {
        this(inputStream, i10, new byte[11][]);
    }

    ASN1StreamParser(InputStream inputStream, int i10, byte[][] bArr) {
        this._in = inputStream;
        this._limit = i10;
        this.tmpBuffers = bArr;
    }

    public ASN1StreamParser(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    private void set00Check(boolean z10) {
        InputStream inputStream = this._in;
        if (inputStream instanceof IndefiniteLengthInputStream) {
            ((IndefiniteLengthInputStream) inputStream).setEofOn00(z10);
        }
    }

    /* access modifiers changed from: package-private */
    public ASN1Encodable implParseObject(int i10) throws IOException {
        boolean z10 = false;
        set00Check(false);
        int readTagNumber = ASN1InputStream.readTagNumber(this._in, i10);
        int readLength = ASN1InputStream.readLength(this._in, this._limit, readTagNumber == 3 || readTagNumber == 4 || readTagNumber == 16 || readTagNumber == 17 || readTagNumber == 8);
        if (readLength >= 0) {
            DefiniteLengthInputStream definiteLengthInputStream = new DefiniteLengthInputStream(this._in, readLength, this._limit);
            if ((i10 & 224) == 0) {
                return parseImplicitPrimitive(readTagNumber, definiteLengthInputStream);
            }
            ASN1StreamParser aSN1StreamParser = new ASN1StreamParser(definiteLengthInputStream, definiteLengthInputStream.getLimit(), this.tmpBuffers);
            int i11 = i10 & 192;
            if (i11 == 0) {
                return aSN1StreamParser.parseImplicitConstructedDL(readTagNumber);
            }
            if ((i10 & 32) != 0) {
                z10 = true;
            }
            return 64 == i11 ? (DLApplicationSpecific) aSN1StreamParser.loadTaggedDL(i11, readTagNumber, z10) : new DLTaggedObjectParser(i11, readTagNumber, z10, aSN1StreamParser);
        } else if ((i10 & 32) != 0) {
            ASN1StreamParser aSN1StreamParser2 = new ASN1StreamParser(new IndefiniteLengthInputStream(this._in, this._limit), this._limit, this.tmpBuffers);
            int i12 = i10 & 192;
            return i12 != 0 ? 64 == i12 ? new BERApplicationSpecificParser(readTagNumber, aSN1StreamParser2) : new BERTaggedObjectParser(i12, readTagNumber, aSN1StreamParser2) : aSN1StreamParser2.parseImplicitConstructedIL(readTagNumber);
        } else {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
    }

    /* access modifiers changed from: package-private */
    public ASN1Primitive loadTaggedDL(int i10, int i11, boolean z10) throws IOException {
        return !z10 ? ASN1TaggedObject.createPrimitive(i10, i11, ((DefiniteLengthInputStream) this._in).toByteArray()) : ASN1TaggedObject.createConstructedDL(i10, i11, readVector());
    }

    /* access modifiers changed from: package-private */
    public ASN1Primitive loadTaggedIL(int i10, int i11) throws IOException {
        return ASN1TaggedObject.createConstructedIL(i10, i11, readVector());
    }

    /* access modifiers changed from: package-private */
    public ASN1Encodable parseImplicitConstructedDL(int i10) throws IOException {
        if (i10 == 3) {
            return new BERBitStringParser(this);
        }
        if (i10 == 4) {
            return new BEROctetStringParser(this);
        }
        if (i10 == 8) {
            return new DERExternalParser(this);
        }
        if (i10 == 16) {
            return new DLSequenceParser(this);
        }
        if (i10 == 17) {
            return new DLSetParser(this);
        }
        throw new ASN1Exception("unknown DL object encountered: 0x" + Integer.toHexString(i10));
    }

    /* access modifiers changed from: package-private */
    public ASN1Encodable parseImplicitConstructedIL(int i10) throws IOException {
        if (i10 == 3) {
            return new BERBitStringParser(this);
        }
        if (i10 == 4) {
            return new BEROctetStringParser(this);
        }
        if (i10 == 8) {
            return new DERExternalParser(this);
        }
        if (i10 == 16) {
            return new BERSequenceParser(this);
        }
        if (i10 == 17) {
            return new BERSetParser(this);
        }
        throw new ASN1Exception("unknown BER object encountered: 0x" + Integer.toHexString(i10));
    }

    /* access modifiers changed from: package-private */
    public ASN1Encodable parseImplicitPrimitive(int i10) throws IOException {
        return parseImplicitPrimitive(i10, (DefiniteLengthInputStream) this._in);
    }

    /* access modifiers changed from: package-private */
    public ASN1Encodable parseImplicitPrimitive(int i10, DefiniteLengthInputStream definiteLengthInputStream) throws IOException {
        if (i10 == 3) {
            return new DLBitStringParser(definiteLengthInputStream);
        }
        if (i10 == 4) {
            return new DEROctetStringParser(definiteLengthInputStream);
        }
        if (i10 == 8) {
            throw new ASN1Exception("externals must use constructed encoding (see X.690 8.18)");
        } else if (i10 == 16) {
            throw new ASN1Exception("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
        } else if (i10 != 17) {
            try {
                return ASN1InputStream.createPrimitiveDERObject(i10, definiteLengthInputStream, this.tmpBuffers);
            } catch (IllegalArgumentException e10) {
                throw new ASN1Exception("corrupted stream detected", e10);
            }
        } else {
            throw new ASN1Exception("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
        }
    }

    /* access modifiers changed from: package-private */
    public ASN1Encodable parseObject(int i10) throws IOException {
        if (i10 < 0 || i10 > 30) {
            throw new IllegalArgumentException("invalid universal tag number: " + i10);
        }
        int read = this._in.read();
        if (read < 0) {
            return null;
        }
        if ((read & -33) == i10) {
            return implParseObject(read);
        }
        throw new IOException("unexpected identifier encountered: " + read);
    }

    /* access modifiers changed from: package-private */
    public ASN1TaggedObjectParser parseTaggedObject() throws IOException {
        int read = this._in.read();
        if (read < 0) {
            return null;
        }
        if ((read & 192) != 0) {
            return (ASN1TaggedObjectParser) implParseObject(read);
        }
        throw new ASN1Exception("no tagged object found");
    }

    public ASN1Encodable readObject() throws IOException {
        int read = this._in.read();
        if (read < 0) {
            return null;
        }
        return implParseObject(read);
    }

    /* access modifiers changed from: package-private */
    public ASN1EncodableVector readVector() throws IOException {
        int read = this._in.read();
        if (read < 0) {
            return new ASN1EncodableVector(0);
        }
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        do {
            ASN1Encodable implParseObject = implParseObject(read);
            aSN1EncodableVector.add(implParseObject instanceof InMemoryRepresentable ? ((InMemoryRepresentable) implParseObject).getLoadedObject() : implParseObject.toASN1Primitive());
            read = this._in.read();
        } while (read >= 0);
        return aSN1EncodableVector;
    }
}

package org.bouncycastle.asn1;

import com.google.common.primitives.UnsignedBytes;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.io.Streams;

public class ASN1InputStream extends FilterInputStream implements BERTags {
    private final boolean lazyEvaluate;
    private final int limit;
    private final byte[][] tmpBuffers;

    public ASN1InputStream(InputStream inputStream) {
        this(inputStream, StreamUtil.findLimit(inputStream));
    }

    public ASN1InputStream(InputStream inputStream, int i10) {
        this(inputStream, i10, false);
    }

    public ASN1InputStream(InputStream inputStream, int i10, boolean z10) {
        this(inputStream, i10, z10, new byte[11][]);
    }

    private ASN1InputStream(InputStream inputStream, int i10, boolean z10, byte[][] bArr) {
        super(inputStream);
        this.limit = i10;
        this.lazyEvaluate = z10;
        this.tmpBuffers = bArr;
    }

    public ASN1InputStream(InputStream inputStream, boolean z10) {
        this(inputStream, StreamUtil.findLimit(inputStream), z10);
    }

    public ASN1InputStream(byte[] bArr) {
        this((InputStream) new ByteArrayInputStream(bArr), bArr.length);
    }

    public ASN1InputStream(byte[] bArr, boolean z10) {
        this(new ByteArrayInputStream(bArr), bArr.length, z10);
    }

    static ASN1Primitive createPrimitiveDERObject(int i10, DefiniteLengthInputStream definiteLengthInputStream, byte[][] bArr) throws IOException {
        switch (i10) {
            case 1:
                return ASN1Boolean.createPrimitive(getBuffer(definiteLengthInputStream, bArr));
            case 2:
                return ASN1Integer.createPrimitive(definiteLengthInputStream.toByteArray());
            case 3:
                return ASN1BitString.createPrimitive(definiteLengthInputStream.toByteArray());
            case 4:
                return ASN1OctetString.createPrimitive(definiteLengthInputStream.toByteArray());
            case 5:
                return ASN1Null.createPrimitive(definiteLengthInputStream.toByteArray());
            case 6:
                return ASN1ObjectIdentifier.createPrimitive(getBuffer(definiteLengthInputStream, bArr), true);
            case 7:
                return ASN1ObjectDescriptor.createPrimitive(definiteLengthInputStream.toByteArray());
            case 10:
                return ASN1Enumerated.createPrimitive(getBuffer(definiteLengthInputStream, bArr), true);
            case 12:
                return ASN1UTF8String.createPrimitive(definiteLengthInputStream.toByteArray());
            case 13:
                return ASN1RelativeOID.createPrimitive(definiteLengthInputStream.toByteArray(), false);
            case 18:
                return ASN1NumericString.createPrimitive(definiteLengthInputStream.toByteArray());
            case 19:
                return ASN1PrintableString.createPrimitive(definiteLengthInputStream.toByteArray());
            case 20:
                return ASN1T61String.createPrimitive(definiteLengthInputStream.toByteArray());
            case 21:
                return ASN1VideotexString.createPrimitive(definiteLengthInputStream.toByteArray());
            case 22:
                return ASN1IA5String.createPrimitive(definiteLengthInputStream.toByteArray());
            case 23:
                return ASN1UTCTime.createPrimitive(definiteLengthInputStream.toByteArray());
            case 24:
                return ASN1GeneralizedTime.createPrimitive(definiteLengthInputStream.toByteArray());
            case 25:
                return ASN1GraphicString.createPrimitive(definiteLengthInputStream.toByteArray());
            case 26:
                return ASN1VisibleString.createPrimitive(definiteLengthInputStream.toByteArray());
            case 27:
                return ASN1GeneralString.createPrimitive(definiteLengthInputStream.toByteArray());
            case 28:
                return ASN1UniversalString.createPrimitive(definiteLengthInputStream.toByteArray());
            case 30:
                return ASN1BMPString.createPrimitive(getBMPCharBuffer(definiteLengthInputStream));
            default:
                throw new IOException("unknown tag " + i10 + " encountered");
        }
    }

    private static char[] getBMPCharBuffer(DefiniteLengthInputStream definiteLengthInputStream) throws IOException {
        int i10;
        int remaining = definiteLengthInputStream.getRemaining();
        if ((remaining & 1) == 0) {
            int i11 = remaining / 2;
            char[] cArr = new char[i11];
            byte[] bArr = new byte[8];
            int i12 = 0;
            int i13 = 0;
            while (remaining >= 8) {
                if (Streams.readFully(definiteLengthInputStream, bArr, 0, 8) == 8) {
                    cArr[i13] = (char) ((bArr[0] << 8) | (bArr[1] & UnsignedBytes.MAX_VALUE));
                    cArr[i13 + 1] = (char) ((bArr[2] << 8) | (bArr[3] & UnsignedBytes.MAX_VALUE));
                    cArr[i13 + 2] = (char) ((bArr[4] << 8) | (bArr[5] & UnsignedBytes.MAX_VALUE));
                    cArr[i13 + 3] = (char) ((bArr[6] << 8) | (bArr[7] & UnsignedBytes.MAX_VALUE));
                    i13 += 4;
                    remaining -= 8;
                } else {
                    throw new EOFException("EOF encountered in middle of BMPString");
                }
            }
            if (remaining > 0) {
                if (Streams.readFully(definiteLengthInputStream, bArr, 0, remaining) == remaining) {
                    while (true) {
                        int i14 = i12 + 1;
                        int i15 = i14 + 1;
                        i10 = i13 + 1;
                        cArr[i13] = (char) ((bArr[i12] << 8) | (bArr[i14] & UnsignedBytes.MAX_VALUE));
                        if (i15 >= remaining) {
                            break;
                        }
                        i12 = i15;
                        i13 = i10;
                    }
                    i13 = i10;
                } else {
                    throw new EOFException("EOF encountered in middle of BMPString");
                }
            }
            if (definiteLengthInputStream.getRemaining() == 0 && i11 == i13) {
                return cArr;
            }
            throw new IllegalStateException();
        }
        throw new IOException("malformed BMPString encoding encountered");
    }

    private static byte[] getBuffer(DefiniteLengthInputStream definiteLengthInputStream, byte[][] bArr) throws IOException {
        int remaining = definiteLengthInputStream.getRemaining();
        if (remaining >= bArr.length) {
            return definiteLengthInputStream.toByteArray();
        }
        byte[] bArr2 = bArr[remaining];
        if (bArr2 == null) {
            bArr2 = new byte[remaining];
            bArr[remaining] = bArr2;
        }
        definiteLengthInputStream.readAllIntoByteArray(bArr2);
        return bArr2;
    }

    static int readLength(InputStream inputStream, int i10, boolean z10) throws IOException {
        int read = inputStream.read();
        if ((read >>> 7) == 0) {
            return read;
        }
        if (128 == read) {
            return -1;
        }
        if (read < 0) {
            throw new EOFException("EOF found when length expected");
        } else if (255 != read) {
            int i11 = read & 127;
            int i12 = 0;
            int i13 = 0;
            do {
                int read2 = inputStream.read();
                if (read2 < 0) {
                    throw new EOFException("EOF found reading length");
                } else if ((i12 >>> 23) == 0) {
                    i12 = (i12 << 8) + read2;
                    i13++;
                } else {
                    throw new IOException("long form definite-length more than 31 bits");
                }
            } while (i13 < i11);
            if (i12 < i10 || z10) {
                return i12;
            }
            throw new IOException("corrupted stream - out of bounds length found: " + i12 + " >= " + i10);
        } else {
            throw new IOException("invalid long form definite-length 0xFF");
        }
    }

    static int readTagNumber(InputStream inputStream, int i10) throws IOException {
        int i11 = i10 & 31;
        if (i11 != 31) {
            return i11;
        }
        int read = inputStream.read();
        if (read >= 31) {
            int i12 = read & 127;
            if (i12 != 0) {
                while ((read & 128) != 0) {
                    if ((i12 >>> 24) == 0) {
                        int i13 = i12 << 7;
                        int read2 = inputStream.read();
                        if (read2 >= 0) {
                            int i14 = read2;
                            i12 = i13 | (read2 & 127);
                            read = i14;
                        } else {
                            throw new EOFException("EOF found inside tag value.");
                        }
                    } else {
                        throw new IOException("Tag number more than 31 bits");
                    }
                }
                return i12;
            }
            throw new IOException("corrupted stream - invalid high tag number found");
        } else if (read < 0) {
            throw new EOFException("EOF found inside tag value.");
        } else {
            throw new IOException("corrupted stream - high tag number < 31 found");
        }
    }

    /* access modifiers changed from: package-private */
    public ASN1BitString buildConstructedBitString(ASN1EncodableVector aSN1EncodableVector) throws IOException {
        int size = aSN1EncodableVector.size();
        ASN1BitString[] aSN1BitStringArr = new ASN1BitString[size];
        int i10 = 0;
        while (i10 != size) {
            ASN1Encodable aSN1Encodable = aSN1EncodableVector.get(i10);
            if (aSN1Encodable instanceof ASN1BitString) {
                aSN1BitStringArr[i10] = (ASN1BitString) aSN1Encodable;
                i10++;
            } else {
                throw new ASN1Exception("unknown object encountered in constructed BIT STRING: " + aSN1Encodable.getClass());
            }
        }
        return new BERBitString(aSN1BitStringArr);
    }

    /* access modifiers changed from: package-private */
    public ASN1OctetString buildConstructedOctetString(ASN1EncodableVector aSN1EncodableVector) throws IOException {
        int size = aSN1EncodableVector.size();
        ASN1OctetString[] aSN1OctetStringArr = new ASN1OctetString[size];
        int i10 = 0;
        while (i10 != size) {
            ASN1Encodable aSN1Encodable = aSN1EncodableVector.get(i10);
            if (aSN1Encodable instanceof ASN1OctetString) {
                aSN1OctetStringArr[i10] = (ASN1OctetString) aSN1Encodable;
                i10++;
            } else {
                throw new ASN1Exception("unknown object encountered in constructed OCTET STRING: " + aSN1Encodable.getClass());
            }
        }
        return new BEROctetString(aSN1OctetStringArr);
    }

    /* access modifiers changed from: protected */
    public ASN1Primitive buildObject(int i10, int i11, int i12) throws IOException {
        DefiniteLengthInputStream definiteLengthInputStream = new DefiniteLengthInputStream(this, i12, this.limit);
        if ((i10 & 224) == 0) {
            return createPrimitiveDERObject(i11, definiteLengthInputStream, this.tmpBuffers);
        }
        int i13 = i10 & 192;
        boolean z10 = true;
        if (i13 != 0) {
            if ((i10 & 32) == 0) {
                z10 = false;
            }
            return readTaggedObjectDL(i13, i11, z10, definiteLengthInputStream);
        } else if (i11 == 3) {
            return buildConstructedBitString(readVector(definiteLengthInputStream));
        } else {
            if (i11 == 4) {
                return buildConstructedOctetString(readVector(definiteLengthInputStream));
            }
            if (i11 == 8) {
                return DLFactory.createSequence(readVector(definiteLengthInputStream)).toASN1External();
            }
            if (i11 == 16) {
                return definiteLengthInputStream.getRemaining() < 1 ? DLFactory.EMPTY_SEQUENCE : this.lazyEvaluate ? new LazyEncodedSequence(definiteLengthInputStream.toByteArray()) : DLFactory.createSequence(readVector(definiteLengthInputStream));
            }
            if (i11 == 17) {
                return DLFactory.createSet(readVector(definiteLengthInputStream));
            }
            throw new IOException("unknown tag " + i11 + " encountered");
        }
    }

    /* access modifiers changed from: package-private */
    public int getLimit() {
        return this.limit;
    }

    /* access modifiers changed from: protected */
    public void readFully(byte[] bArr) throws IOException {
        if (Streams.readFully(this, bArr, 0, bArr.length) != bArr.length) {
            throw new EOFException("EOF encountered in middle of object");
        }
    }

    /* access modifiers changed from: protected */
    public int readLength() throws IOException {
        return readLength(this, this.limit, false);
    }

    public ASN1Primitive readObject() throws IOException {
        int read = read();
        if (read > 0) {
            int readTagNumber = readTagNumber(this, read);
            int readLength = readLength();
            if (readLength >= 0) {
                try {
                    return buildObject(read, readTagNumber, readLength);
                } catch (IllegalArgumentException e10) {
                    throw new ASN1Exception("corrupted stream detected", e10);
                }
            } else if ((read & 32) != 0) {
                ASN1StreamParser aSN1StreamParser = new ASN1StreamParser(new IndefiniteLengthInputStream(this, this.limit), this.limit, this.tmpBuffers);
                int i10 = read & 192;
                if (i10 != 0) {
                    return aSN1StreamParser.loadTaggedIL(i10, readTagNumber);
                }
                if (readTagNumber == 3) {
                    return BERBitStringParser.parse(aSN1StreamParser);
                }
                if (readTagNumber == 4) {
                    return BEROctetStringParser.parse(aSN1StreamParser);
                }
                if (readTagNumber == 8) {
                    return DERExternalParser.parse(aSN1StreamParser);
                }
                if (readTagNumber == 16) {
                    return BERSequenceParser.parse(aSN1StreamParser);
                }
                if (readTagNumber == 17) {
                    return BERSetParser.parse(aSN1StreamParser);
                }
                throw new IOException("unknown BER object encountered");
            } else {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
        } else if (read != 0) {
            return null;
        } else {
            throw new IOException("unexpected end-of-contents marker");
        }
    }

    /* access modifiers changed from: package-private */
    public ASN1Primitive readTaggedObjectDL(int i10, int i11, boolean z10, DefiniteLengthInputStream definiteLengthInputStream) throws IOException {
        return !z10 ? ASN1TaggedObject.createPrimitive(i10, i11, definiteLengthInputStream.toByteArray()) : ASN1TaggedObject.createConstructedDL(i10, i11, readVector(definiteLengthInputStream));
    }

    /* access modifiers changed from: package-private */
    public ASN1EncodableVector readVector() throws IOException {
        ASN1Primitive readObject = readObject();
        if (readObject == null) {
            return new ASN1EncodableVector(0);
        }
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        do {
            aSN1EncodableVector.add(readObject);
            readObject = readObject();
        } while (readObject != null);
        return aSN1EncodableVector;
    }

    /* access modifiers changed from: package-private */
    public ASN1EncodableVector readVector(DefiniteLengthInputStream definiteLengthInputStream) throws IOException {
        int remaining = definiteLengthInputStream.getRemaining();
        return remaining < 1 ? new ASN1EncodableVector(0) : new ASN1InputStream(definiteLengthInputStream, remaining, this.lazyEvaluate, this.tmpBuffers).readVector();
    }
}

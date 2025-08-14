package com.fasterxml.jackson.core.json.async;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.base.ParserBase;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.io.a;
import com.fasterxml.jackson.core.util.VersionUtil;
import com.fasterxml.jackson.core.util.l;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.primitives.UnsignedBytes;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.io.IOException;

public class NonBlockingJsonParser extends NonBlockingJsonParserBase {

    /* renamed from: r0  reason: collision with root package name */
    private static final int[] f9254r0 = a.i();

    /* renamed from: s0  reason: collision with root package name */
    protected static final int[] f9255s0 = a.g();

    /* renamed from: q0  reason: collision with root package name */
    protected byte[] f9256q0;

    private final int _decodeCharEscape() throws IOException {
        if (this.f9056q - this.f9055p < 5) {
            return _decodeSplitEscaped(0, -1);
        }
        return _decodeFastCharEscape();
    }

    private final int _decodeFastCharEscape() throws IOException {
        byte[] bArr = this.f9256q0;
        int i10 = this.f9055p;
        int i11 = i10 + 1;
        this.f9055p = i11;
        byte b10 = bArr[i10];
        if (b10 == 34 || b10 == 47 || b10 == 92) {
            return (char) b10;
        }
        if (b10 == 98) {
            return 8;
        }
        if (b10 == 102) {
            return 12;
        }
        if (b10 == 110) {
            return 10;
        }
        if (b10 == 114) {
            return 13;
        }
        if (b10 == 116) {
            return 9;
        }
        if (b10 != 117) {
            return _handleUnrecognizedCharacterEscape((char) b10);
        }
        this.f9055p = i11 + 1;
        byte b11 = bArr[i11];
        int b12 = a.b(b11);
        if (b12 >= 0) {
            byte[] bArr2 = this.f9256q0;
            int i12 = this.f9055p;
            this.f9055p = i12 + 1;
            b11 = bArr2[i12];
            int b13 = a.b(b11);
            if (b13 >= 0) {
                int i13 = (b12 << 4) | b13;
                byte[] bArr3 = this.f9256q0;
                int i14 = this.f9055p;
                this.f9055p = i14 + 1;
                byte b14 = bArr3[i14];
                int b15 = a.b(b14);
                if (b15 >= 0) {
                    int i15 = (i13 << 4) | b15;
                    byte[] bArr4 = this.f9256q0;
                    int i16 = this.f9055p;
                    this.f9055p = i16 + 1;
                    b14 = bArr4[i16];
                    int b16 = a.b(b14);
                    if (b16 >= 0) {
                        return (i15 << 4) | b16;
                    }
                }
                b11 = b14;
            }
        }
        _reportUnexpectedChar(b11 & UnsignedBytes.MAX_VALUE, "expected a hex-digit for character escape sequence");
        return -1;
    }

    private int _decodeSplitEscaped(int i10, int i11) throws IOException {
        int i12 = this.f9055p;
        int i13 = this.f9056q;
        if (i12 >= i13) {
            this.f9259a0 = i10;
            this.f9260f0 = i11;
            return -1;
        }
        byte[] bArr = this.f9256q0;
        int i14 = i12 + 1;
        this.f9055p = i14;
        byte b10 = bArr[i12];
        if (i11 == -1) {
            if (b10 == 34 || b10 == 47 || b10 == 92) {
                return b10;
            }
            if (b10 == 98) {
                return 8;
            }
            if (b10 == 102) {
                return 12;
            }
            if (b10 == 110) {
                return 10;
            }
            if (b10 == 114) {
                return 13;
            }
            if (b10 == 116) {
                return 9;
            }
            if (b10 != 117) {
                return _handleUnrecognizedCharacterEscape((char) b10);
            }
            if (i14 >= i13) {
                this.f9260f0 = 0;
                this.f9259a0 = 0;
                return -1;
            }
            this.f9055p = i14 + 1;
            b10 = bArr[i14];
            i11 = 0;
        }
        while (true) {
            byte b11 = b10 & UnsignedBytes.MAX_VALUE;
            int b12 = a.b(b11);
            if (b12 < 0) {
                _reportUnexpectedChar(b11, "expected a hex-digit for character escape sequence");
            }
            i10 = (i10 << 4) | b12;
            i11++;
            if (i11 == 4) {
                return i10;
            }
            int i15 = this.f9055p;
            if (i15 >= this.f9056q) {
                this.f9260f0 = i11;
                this.f9259a0 = i10;
                return -1;
            }
            byte[] bArr2 = this.f9256q0;
            this.f9055p = i15 + 1;
            b10 = bArr2[i15];
        }
    }

    private final boolean _decodeSplitMultiByte(int i10, int i11, boolean z10) throws IOException {
        if (i11 == 1) {
            int _decodeSplitEscaped = _decodeSplitEscaped(0, -1);
            if (_decodeSplitEscaped < 0) {
                this.f9263i0 = 41;
                return false;
            }
            this.f9065z.a((char) _decodeSplitEscaped);
            return true;
        } else if (i11 != 2) {
            if (i11 == 3) {
                int i12 = i10 & 15;
                if (z10) {
                    byte[] bArr = this.f9256q0;
                    int i13 = this.f9055p;
                    this.f9055p = i13 + 1;
                    return _decodeSplitUTF8_3(i12, 1, bArr[i13]);
                }
                this.f9263i0 = 43;
                this.Y = i12;
                this.Z = 1;
                return false;
            } else if (i11 != 4) {
                if (i10 < 32) {
                    _throwUnquotedSpace(i10, "string value");
                } else {
                    _reportInvalidChar(i10);
                }
                this.f9065z.a((char) i10);
                return true;
            } else {
                int i14 = i10 & 7;
                if (z10) {
                    byte[] bArr2 = this.f9256q0;
                    int i15 = this.f9055p;
                    this.f9055p = i15 + 1;
                    return _decodeSplitUTF8_4(i14, 1, bArr2[i15]);
                }
                this.Y = i14;
                this.Z = 1;
                this.f9263i0 = 44;
                return false;
            }
        } else if (z10) {
            byte[] bArr3 = this.f9256q0;
            int i16 = this.f9055p;
            this.f9055p = i16 + 1;
            this.f9065z.a((char) _decodeUTF8_2(i10, bArr3[i16]));
            return true;
        } else {
            this.f9263i0 = 42;
            this.Y = i10;
            return false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, byte], vars: [r6v0 ?, r6v1 ?, r6v5 ?]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    private final boolean _decodeSplitUTF8_3(int r4, int r5, 
/*
Method generation error in method: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._decodeSplitUTF8_3(int, int, int):boolean, dex: classes.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v0 ?
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:157)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:129)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:313)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
    	at java.util.ArrayList.forEach(ArrayList.java:1259)
    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
    
*/

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, byte], vars: [r9v0 ?, r9v1 ?, r9v2 ?, r9v8 ?, r9v11 ?]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    private final boolean _decodeSplitUTF8_4(int r7, int r8, 
/*
Method generation error in method: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._decodeSplitUTF8_4(int, int, int):boolean, dex: classes.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ?
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:157)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:129)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:313)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
    	at java.util.ArrayList.forEach(ArrayList.java:1259)
    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
    
*/

    private final int _decodeUTF8_2(int i10, int i11) throws IOException {
        if ((i11 & 192) != 128) {
            _reportInvalidOther(i11 & 255, this.f9055p);
        }
        return ((i10 & 31) << 6) | (i11 & 63);
    }

    private final int _decodeUTF8_3(int i10, int i11, int i12) throws IOException {
        int i13 = i10 & 15;
        if ((i11 & 192) != 128) {
            _reportInvalidOther(i11 & 255, this.f9055p);
        }
        int i14 = (i13 << 6) | (i11 & 63);
        if ((i12 & 192) != 128) {
            _reportInvalidOther(i12 & 255, this.f9055p);
        }
        return (i14 << 6) | (i12 & 63);
    }

    private final int _decodeUTF8_4(int i10, int i11, int i12, int i13) throws IOException {
        if ((i11 & 192) != 128) {
            _reportInvalidOther(i11 & 255, this.f9055p);
        }
        int i14 = ((i10 & 7) << 6) | (i11 & 63);
        if ((i12 & 192) != 128) {
            _reportInvalidOther(i12 & 255, this.f9055p);
        }
        int i15 = (i14 << 6) | (i12 & 63);
        if ((i13 & 192) != 128) {
            _reportInvalidOther(i13 & 255, this.f9055p);
        }
        return ((i15 << 6) | (i13 & 63)) - 65536;
    }

    private final String _fastParseName() throws IOException {
        byte[] bArr = this.f9256q0;
        int[] iArr = f9255s0;
        int i10 = this.f9055p;
        int i11 = i10 + 1;
        byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
        if (iArr[b10] == 0) {
            int i12 = i11 + 1;
            byte b11 = bArr[i11] & UnsignedBytes.MAX_VALUE;
            if (iArr[b11] == 0) {
                byte b12 = (b10 << 8) | b11;
                int i13 = i12 + 1;
                byte b13 = bArr[i12] & UnsignedBytes.MAX_VALUE;
                if (iArr[b13] == 0) {
                    byte b14 = (b12 << 8) | b13;
                    int i14 = i13 + 1;
                    byte b15 = bArr[i13] & UnsignedBytes.MAX_VALUE;
                    if (iArr[b15] == 0) {
                        byte b16 = (b14 << 8) | b15;
                        int i15 = i14 + 1;
                        byte b17 = bArr[i14] & UnsignedBytes.MAX_VALUE;
                        if (iArr[b17] == 0) {
                            this.X = b16;
                            return _parseMediumName(i15, b17);
                        } else if (b17 != 34) {
                            return null;
                        } else {
                            this.f9055p = i15;
                            return _findName(b16, 4);
                        }
                    } else if (b15 != 34) {
                        return null;
                    } else {
                        this.f9055p = i14;
                        return _findName(b14, 3);
                    }
                } else if (b13 != 34) {
                    return null;
                } else {
                    this.f9055p = i13;
                    return _findName(b12, 2);
                }
            } else if (b11 != 34) {
                return null;
            } else {
                this.f9055p = i12;
                return _findName(b10, 1);
            }
        } else if (b10 != 34) {
            return null;
        } else {
            this.f9055p = i11;
            return "";
        }
    }

    private h _finishAposName(int i10, int i11, int i12) throws IOException {
        int[] iArr = this.S;
        int[] iArr2 = f9255s0;
        while (true) {
            int i13 = this.f9055p;
            if (i13 >= this.f9056q) {
                this.T = i10;
                this.Y = r10;
                this.Z = r11;
                this.f9263i0 = 9;
                h hVar = h.NOT_AVAILABLE;
                this.f9076b = hVar;
                return hVar;
            }
            byte[] bArr = this.f9256q0;
            this.f9055p = i13 + 1;
            int i14 = bArr[i13] & UnsignedBytes.MAX_VALUE;
            if (i14 == 39) {
                if (r11 > 0) {
                    if (i10 >= iArr.length) {
                        iArr = ParserBase.Q1(iArr, iArr.length);
                        this.S = iArr;
                    }
                    iArr[i10] = NonBlockingJsonParserBase._padLastQuad(r10, r11);
                    i10++;
                } else if (i10 == 0) {
                    return _fieldComplete("");
                }
                String r10 = this.R.r(iArr, i10);
                if (r10 == null) {
                    r10 = _addName(iArr, i10, r11);
                }
                return _fieldComplete(r10);
            }
            if (!(i14 == 34 || iArr2[i14] == 0)) {
                if (i14 != 92) {
                    _throwUnquotedSpace(i14, AppMeasurementSdk.ConditionalUserProperty.NAME);
                } else {
                    i14 = _decodeCharEscape();
                    if (i14 < 0) {
                        this.f9263i0 = 8;
                        this.f9264j0 = 9;
                        this.T = i10;
                        this.Y = r10;
                        this.Z = r11;
                        h hVar2 = h.NOT_AVAILABLE;
                        this.f9076b = hVar2;
                        return hVar2;
                    }
                }
                if (i14 > 127) {
                    int i15 = 0;
                    if (r11 >= 4) {
                        if (i10 >= iArr.length) {
                            int[] Q1 = ParserBase.Q1(iArr, iArr.length);
                            this.S = Q1;
                            iArr = Q1;
                        }
                        iArr[i10] = r10;
                        i10++;
                        r10 = 0;
                        r11 = 0;
                    }
                    if (i14 < 2048) {
                        r10 = (r10 << 8) | (i14 >> 6) | 192;
                        r11++;
                    } else {
                        int i16 = (r10 << 8) | (i14 >> 12) | 224;
                        int i17 = r11 + 1;
                        if (i17 >= 4) {
                            if (i10 >= iArr.length) {
                                int[] Q12 = ParserBase.Q1(iArr, iArr.length);
                                this.S = Q12;
                                iArr = Q12;
                            }
                            iArr[i10] = i16;
                            i10++;
                            i17 = 0;
                        } else {
                            i15 = i16;
                        }
                        r10 = (i15 << 8) | ((i14 >> 6) & 63) | 128;
                        r11 = i17 + 1;
                    }
                    i14 = (i14 & 63) | 128;
                }
            }
            if (r11 < 4) {
                i12 = r11 + 1;
                i11 = (r10 << 8) | i14;
            } else {
                if (i10 >= iArr.length) {
                    iArr = ParserBase.Q1(iArr, iArr.length);
                    this.S = iArr;
                }
                iArr[i10] = r10;
                i10++;
                i11 = i14;
                i12 = 1;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r8v0 */
    /* JADX WARNING: type inference failed for: r8v1, types: [int] */
    /* JADX WARNING: type inference failed for: r8v2 */
    /* JADX WARNING: type inference failed for: r8v4 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.fasterxml.jackson.core.h _finishAposString() throws java.io.IOException {
        /*
            r12 = this;
            int[] r0 = f9254r0
            byte[] r1 = r12.f9256q0
            com.fasterxml.jackson.core.util.l r2 = r12.f9065z
            char[] r2 = r2.q()
            com.fasterxml.jackson.core.util.l r3 = r12.f9065z
            int r3 = r3.s()
            int r4 = r12.f9055p
            int r5 = r12.f9056q
            int r5 = r5 + -5
        L_0x0016:
            int r6 = r12.f9056q
            r7 = 45
            if (r4 < r6) goto L_0x002a
            r12.f9055p = r4
            r12.f9263i0 = r7
            com.fasterxml.jackson.core.util.l r0 = r12.f9065z
            r0.E(r3)
            com.fasterxml.jackson.core.h r0 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            r12.f9076b = r0
            return r0
        L_0x002a:
            int r6 = r2.length
            r8 = 0
            if (r3 < r6) goto L_0x0035
            com.fasterxml.jackson.core.util.l r2 = r12.f9065z
            char[] r2 = r2.p()
            r3 = 0
        L_0x0035:
            int r6 = r12.f9056q
            int r9 = r2.length
            int r9 = r9 - r3
            int r9 = r9 + r4
            int r6 = java.lang.Math.min(r6, r9)
        L_0x003e:
            if (r4 >= r6) goto L_0x0016
            int r9 = r4 + 1
            byte r4 = r1[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r10 = r0[r4]
            if (r10 == 0) goto L_0x00fd
            r11 = 34
            if (r4 == r11) goto L_0x00fd
            r6 = 1
            if (r9 < r5) goto L_0x007b
            r12.f9055p = r9
            com.fasterxml.jackson.core.util.l r2 = r12.f9065z
            r2.E(r3)
            r2 = r0[r4]
            int r3 = r12.f9056q
            if (r9 >= r3) goto L_0x005f
            r8 = 1
        L_0x005f:
            boolean r2 = r12._decodeSplitMultiByte(r4, r2, r8)
            if (r2 != 0) goto L_0x006c
            r12.f9264j0 = r7
            com.fasterxml.jackson.core.h r0 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            r12.f9076b = r0
            return r0
        L_0x006c:
            com.fasterxml.jackson.core.util.l r2 = r12.f9065z
            char[] r2 = r2.q()
            com.fasterxml.jackson.core.util.l r3 = r12.f9065z
            int r3 = r3.s()
            int r4 = r12.f9055p
            goto L_0x0016
        L_0x007b:
            if (r10 == r6) goto L_0x00e2
            r6 = 2
            if (r10 == r6) goto L_0x00d6
            r6 = 3
            if (r10 == r6) goto L_0x00c6
            r6 = 4
            if (r10 == r6) goto L_0x0095
            r6 = 32
            if (r4 >= r6) goto L_0x0090
            java.lang.String r6 = "string value"
            r12._throwUnquotedSpace(r4, r6)
            goto L_0x0093
        L_0x0090:
            r12._reportInvalidChar(r4)
        L_0x0093:
            r6 = r9
            goto L_0x00ea
        L_0x0095:
            byte[] r6 = r12.f9256q0
            int r7 = r9 + 1
            byte r9 = r6[r9]
            int r10 = r7 + 1
            byte r7 = r6[r7]
            int r11 = r10 + 1
            byte r6 = r6[r10]
            int r4 = r12._decodeUTF8_4(r4, r9, r7, r6)
            int r6 = r3 + 1
            r7 = 55296(0xd800, float:7.7486E-41)
            int r9 = r4 >> 10
            r7 = r7 | r9
            char r7 = (char) r7
            r2[r3] = r7
            int r3 = r2.length
            if (r6 < r3) goto L_0x00bd
            com.fasterxml.jackson.core.util.l r2 = r12.f9065z
            char[] r2 = r2.p()
            r3 = 0
            goto L_0x00be
        L_0x00bd:
            r3 = r6
        L_0x00be:
            r6 = 56320(0xdc00, float:7.8921E-41)
            r4 = r4 & 1023(0x3ff, float:1.434E-42)
            r4 = r4 | r6
            r6 = r11
            goto L_0x00ea
        L_0x00c6:
            byte[] r6 = r12.f9256q0
            int r7 = r9 + 1
            byte r9 = r6[r9]
            int r10 = r7 + 1
            byte r6 = r6[r7]
            int r4 = r12._decodeUTF8_3(r4, r9, r6)
            r6 = r10
            goto L_0x00ea
        L_0x00d6:
            byte[] r6 = r12.f9256q0
            int r7 = r9 + 1
            byte r6 = r6[r9]
            int r4 = r12._decodeUTF8_2(r4, r6)
            r6 = r7
            goto L_0x00ea
        L_0x00e2:
            r12.f9055p = r9
            int r4 = r12._decodeFastCharEscape()
            int r6 = r12.f9055p
        L_0x00ea:
            int r7 = r2.length
            if (r3 < r7) goto L_0x00f4
            com.fasterxml.jackson.core.util.l r2 = r12.f9065z
            char[] r2 = r2.p()
            goto L_0x00f5
        L_0x00f4:
            r8 = r3
        L_0x00f5:
            int r3 = r8 + 1
            char r4 = (char) r4
            r2[r8] = r4
            r4 = r6
            goto L_0x0016
        L_0x00fd:
            r10 = 39
            if (r4 != r10) goto L_0x010f
            r12.f9055p = r9
            com.fasterxml.jackson.core.util.l r0 = r12.f9065z
            r0.E(r3)
            com.fasterxml.jackson.core.h r0 = com.fasterxml.jackson.core.h.VALUE_STRING
            com.fasterxml.jackson.core.h r0 = r12._valueComplete(r0)
            return r0
        L_0x010f:
            int r10 = r3 + 1
            char r4 = (char) r4
            r2[r3] = r4
            r4 = r9
            r3 = r10
            goto L_0x003e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishAposString():com.fasterxml.jackson.core.h");
    }

    private final h _finishBOM(int i10) throws IOException {
        while (true) {
            int i11 = this.f9055p;
            if (i11 < this.f9056q) {
                byte[] bArr = this.f9256q0;
                this.f9055p = i11 + 1;
                byte b10 = bArr[i11] & UnsignedBytes.MAX_VALUE;
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            this.f9057r -= 3;
                            return _startDocument(b10);
                        }
                    } else if (b10 != 191) {
                        _reportError("Unexpected byte 0x%02x following 0xEF 0xBB; should get 0xBF as third byte of UTF-8 BOM", Integer.valueOf(b10));
                    }
                } else if (b10 != 187) {
                    _reportError("Unexpected byte 0x%02x following 0xEF; should get 0xBB as second byte UTF-8 BOM", Integer.valueOf(b10));
                }
                i10++;
            } else {
                this.Y = i10;
                this.f9263i0 = 1;
                h hVar = h.NOT_AVAILABLE;
                this.f9076b = hVar;
                return hVar;
            }
        }
    }

    private final h _finishCComment(int i10, boolean z10) throws IOException {
        int i11;
        while (true) {
            int i12 = this.f9055p;
            if (i12 >= this.f9056q) {
                if (z10) {
                    i11 = 52;
                } else {
                    i11 = 53;
                }
                this.f9263i0 = i11;
                this.Y = i10;
                h hVar = h.NOT_AVAILABLE;
                this.f9076b = hVar;
                return hVar;
            }
            byte[] bArr = this.f9256q0;
            int i13 = i12 + 1;
            this.f9055p = i13;
            byte b10 = bArr[i12] & UnsignedBytes.MAX_VALUE;
            if (b10 < 32) {
                if (b10 == 10) {
                    this.f9058s++;
                    this.f9059t = i13;
                } else if (b10 == 13) {
                    this.f9268n0++;
                    this.f9059t = i13;
                } else if (b10 != 9) {
                    _throwInvalidSpace(b10);
                }
            } else if (b10 == 42) {
                z10 = true;
            } else if (b10 == 47 && z10) {
                return _startAfterComment(i10);
            }
            z10 = false;
        }
    }

    private final h _finishCppComment(int i10) throws IOException {
        while (true) {
            int i11 = this.f9055p;
            if (i11 >= this.f9056q) {
                this.f9263i0 = 54;
                this.Y = i10;
                h hVar = h.NOT_AVAILABLE;
                this.f9076b = hVar;
                return hVar;
            }
            byte[] bArr = this.f9256q0;
            int i12 = i11 + 1;
            this.f9055p = i12;
            byte b10 = bArr[i11] & UnsignedBytes.MAX_VALUE;
            if (b10 < 32) {
                if (b10 == 10) {
                    this.f9058s++;
                    this.f9059t = i12;
                    break;
                } else if (b10 == 13) {
                    this.f9268n0++;
                    this.f9059t = i12;
                    break;
                } else if (b10 != 9) {
                    _throwInvalidSpace(b10);
                }
            }
        }
        return _startAfterComment(i10);
    }

    private final h _finishHashComment(int i10) throws IOException {
        if (!JsonParser.a.ALLOW_YAML_COMMENTS.enabledIn(this.f9037a)) {
            _reportUnexpectedChar(35, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_YAML_COMMENTS' not enabled for parser)");
        }
        while (true) {
            int i11 = this.f9055p;
            if (i11 >= this.f9056q) {
                this.f9263i0 = 55;
                this.Y = i10;
                h hVar = h.NOT_AVAILABLE;
                this.f9076b = hVar;
                return hVar;
            }
            byte[] bArr = this.f9256q0;
            int i12 = i11 + 1;
            this.f9055p = i12;
            byte b10 = bArr[i11] & UnsignedBytes.MAX_VALUE;
            if (b10 < 32) {
                if (b10 == 10) {
                    this.f9058s++;
                    this.f9059t = i12;
                    break;
                } else if (b10 == 13) {
                    this.f9268n0++;
                    this.f9059t = i12;
                    break;
                } else if (b10 != 9) {
                    _throwInvalidSpace(b10);
                }
            }
        }
        return _startAfterComment(i10);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r8v0 */
    /* JADX WARNING: type inference failed for: r8v1, types: [int] */
    /* JADX WARNING: type inference failed for: r8v2 */
    /* JADX WARNING: type inference failed for: r8v4 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.fasterxml.jackson.core.h _finishRegularString() throws java.io.IOException {
        /*
            r12 = this;
            int[] r0 = f9254r0
            byte[] r1 = r12.f9256q0
            com.fasterxml.jackson.core.util.l r2 = r12.f9065z
            char[] r2 = r2.q()
            com.fasterxml.jackson.core.util.l r3 = r12.f9065z
            int r3 = r3.s()
            int r4 = r12.f9055p
            int r5 = r12.f9056q
            int r5 = r5 + -5
        L_0x0016:
            int r6 = r12.f9056q
            r7 = 40
            if (r4 < r6) goto L_0x002a
            r12.f9055p = r4
            r12.f9263i0 = r7
            com.fasterxml.jackson.core.util.l r0 = r12.f9065z
            r0.E(r3)
            com.fasterxml.jackson.core.h r0 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            r12.f9076b = r0
            return r0
        L_0x002a:
            int r6 = r2.length
            r8 = 0
            if (r3 < r6) goto L_0x0035
            com.fasterxml.jackson.core.util.l r2 = r12.f9065z
            char[] r2 = r2.p()
            r3 = 0
        L_0x0035:
            int r6 = r12.f9056q
            int r9 = r2.length
            int r9 = r9 - r3
            int r9 = r9 + r4
            int r6 = java.lang.Math.min(r6, r9)
        L_0x003e:
            if (r4 >= r6) goto L_0x0016
            int r9 = r4 + 1
            byte r4 = r1[r4]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r10 = r0[r4]
            if (r10 == 0) goto L_0x010b
            r6 = 34
            if (r4 != r6) goto L_0x005c
            r12.f9055p = r9
            com.fasterxml.jackson.core.util.l r0 = r12.f9065z
            r0.E(r3)
            com.fasterxml.jackson.core.h r0 = com.fasterxml.jackson.core.h.VALUE_STRING
            com.fasterxml.jackson.core.h r0 = r12._valueComplete(r0)
            return r0
        L_0x005c:
            r6 = 1
            if (r9 < r5) goto L_0x0089
            r12.f9055p = r9
            com.fasterxml.jackson.core.util.l r2 = r12.f9065z
            r2.E(r3)
            r2 = r0[r4]
            int r3 = r12.f9056q
            if (r9 >= r3) goto L_0x006d
            r8 = 1
        L_0x006d:
            boolean r2 = r12._decodeSplitMultiByte(r4, r2, r8)
            if (r2 != 0) goto L_0x007a
            r12.f9264j0 = r7
            com.fasterxml.jackson.core.h r0 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            r12.f9076b = r0
            return r0
        L_0x007a:
            com.fasterxml.jackson.core.util.l r2 = r12.f9065z
            char[] r2 = r2.q()
            com.fasterxml.jackson.core.util.l r3 = r12.f9065z
            int r3 = r3.s()
            int r4 = r12.f9055p
            goto L_0x0016
        L_0x0089:
            if (r10 == r6) goto L_0x00f0
            r6 = 2
            if (r10 == r6) goto L_0x00e4
            r6 = 3
            if (r10 == r6) goto L_0x00d4
            r6 = 4
            if (r10 == r6) goto L_0x00a3
            r6 = 32
            if (r4 >= r6) goto L_0x009e
            java.lang.String r6 = "string value"
            r12._throwUnquotedSpace(r4, r6)
            goto L_0x00a1
        L_0x009e:
            r12._reportInvalidChar(r4)
        L_0x00a1:
            r6 = r9
            goto L_0x00f8
        L_0x00a3:
            byte[] r6 = r12.f9256q0
            int r7 = r9 + 1
            byte r9 = r6[r9]
            int r10 = r7 + 1
            byte r7 = r6[r7]
            int r11 = r10 + 1
            byte r6 = r6[r10]
            int r4 = r12._decodeUTF8_4(r4, r9, r7, r6)
            int r6 = r3 + 1
            r7 = 55296(0xd800, float:7.7486E-41)
            int r9 = r4 >> 10
            r7 = r7 | r9
            char r7 = (char) r7
            r2[r3] = r7
            int r3 = r2.length
            if (r6 < r3) goto L_0x00cb
            com.fasterxml.jackson.core.util.l r2 = r12.f9065z
            char[] r2 = r2.p()
            r3 = 0
            goto L_0x00cc
        L_0x00cb:
            r3 = r6
        L_0x00cc:
            r6 = 56320(0xdc00, float:7.8921E-41)
            r4 = r4 & 1023(0x3ff, float:1.434E-42)
            r4 = r4 | r6
            r6 = r11
            goto L_0x00f8
        L_0x00d4:
            byte[] r6 = r12.f9256q0
            int r7 = r9 + 1
            byte r9 = r6[r9]
            int r10 = r7 + 1
            byte r6 = r6[r7]
            int r4 = r12._decodeUTF8_3(r4, r9, r6)
            r6 = r10
            goto L_0x00f8
        L_0x00e4:
            byte[] r6 = r12.f9256q0
            int r7 = r9 + 1
            byte r6 = r6[r9]
            int r4 = r12._decodeUTF8_2(r4, r6)
            r6 = r7
            goto L_0x00f8
        L_0x00f0:
            r12.f9055p = r9
            int r4 = r12._decodeFastCharEscape()
            int r6 = r12.f9055p
        L_0x00f8:
            int r7 = r2.length
            if (r3 < r7) goto L_0x0102
            com.fasterxml.jackson.core.util.l r2 = r12.f9065z
            char[] r2 = r2.p()
            goto L_0x0103
        L_0x0102:
            r8 = r3
        L_0x0103:
            int r3 = r8 + 1
            char r4 = (char) r4
            r2[r8] = r4
            r4 = r6
            goto L_0x0016
        L_0x010b:
            int r10 = r3 + 1
            char r4 = (char) r4
            r2[r3] = r4
            r4 = r9
            r3 = r10
            goto L_0x003e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishRegularString():com.fasterxml.jackson.core.h");
    }

    private h _finishUnquotedName(int i10, int i11, int i12) throws IOException {
        int[] iArr = this.S;
        int[] j10 = a.j();
        while (true) {
            int i13 = this.f9055p;
            if (i13 >= this.f9056q) {
                this.T = i10;
                this.Y = i11;
                this.Z = i12;
                this.f9263i0 = 10;
                h hVar = h.NOT_AVAILABLE;
                this.f9076b = hVar;
                return hVar;
            }
            byte b10 = this.f9256q0[i13] & UnsignedBytes.MAX_VALUE;
            if (j10[b10] != 0) {
                if (i12 > 0) {
                    if (i10 >= iArr.length) {
                        iArr = ParserBase.Q1(iArr, iArr.length);
                        this.S = iArr;
                    }
                    iArr[i10] = i11;
                    i10++;
                }
                String r10 = this.R.r(iArr, i10);
                if (r10 == null) {
                    r10 = _addName(iArr, i10, i12);
                }
                return _fieldComplete(r10);
            }
            this.f9055p = i13 + 1;
            if (i12 < 4) {
                i12++;
                i11 = (i11 << 8) | b10;
            } else {
                if (i10 >= iArr.length) {
                    iArr = ParserBase.Q1(iArr, iArr.length);
                    this.S = iArr;
                }
                iArr[i10] = i11;
                i10++;
                i11 = b10;
                i12 = 1;
            }
        }
    }

    private h _handleOddName(int i10) throws IOException {
        if (i10 != 35) {
            if (i10 != 39) {
                if (i10 == 47) {
                    return _startSlashComment(4);
                }
                if (i10 == 93) {
                    return _closeArrayScope();
                }
            } else if (n1(JsonParser.a.ALLOW_SINGLE_QUOTES)) {
                return _finishAposName(0, 0, 0);
            }
        } else if (JsonParser.a.ALLOW_YAML_COMMENTS.enabledIn(this.f9037a)) {
            return _finishHashComment(4);
        }
        if (!n1(JsonParser.a.ALLOW_UNQUOTED_FIELD_NAMES)) {
            _reportUnexpectedChar((char) i10, "was expecting double-quote to start field name");
        }
        if (a.j()[i10] != 0) {
            _reportUnexpectedChar(i10, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        return _finishUnquotedName(0, i10, 1);
    }

    private final h _parseEscapedName(int i10, int i11, int i12) throws IOException {
        int i13;
        int[] iArr = this.S;
        int[] iArr2 = f9255s0;
        while (true) {
            int i14 = this.f9055p;
            if (i14 >= this.f9056q) {
                this.T = i10;
                this.Y = i11;
                this.Z = i12;
                this.f9263i0 = 7;
                h hVar = h.NOT_AVAILABLE;
                this.f9076b = hVar;
                return hVar;
            }
            byte[] bArr = this.f9256q0;
            this.f9055p = i14 + 1;
            int i15 = bArr[i14] & UnsignedBytes.MAX_VALUE;
            if (iArr2[i15] == 0) {
                if (i12 >= 4) {
                    if (i10 >= iArr.length) {
                        int[] Q1 = ParserBase.Q1(iArr, iArr.length);
                        this.S = Q1;
                        iArr = Q1;
                    }
                    i13 = i10 + 1;
                    iArr[i10] = i11;
                    i10 = i13;
                    i11 = i15;
                    i12 = 1;
                }
            } else if (i15 == 34) {
                if (i12 > 0) {
                    if (i10 >= iArr.length) {
                        iArr = ParserBase.Q1(iArr, iArr.length);
                        this.S = iArr;
                    }
                    iArr[i10] = NonBlockingJsonParserBase._padLastQuad(i11, i12);
                    i10++;
                } else if (i10 == 0) {
                    return _fieldComplete("");
                }
                String r10 = this.R.r(iArr, i10);
                if (r10 == null) {
                    r10 = _addName(iArr, i10, i12);
                }
                return _fieldComplete(r10);
            } else {
                if (i15 != 92) {
                    _throwUnquotedSpace(i15, AppMeasurementSdk.ConditionalUserProperty.NAME);
                } else {
                    i15 = _decodeCharEscape();
                    if (i15 < 0) {
                        this.f9263i0 = 8;
                        this.f9264j0 = 7;
                        this.T = i10;
                        this.Y = i11;
                        this.Z = i12;
                        h hVar2 = h.NOT_AVAILABLE;
                        this.f9076b = hVar2;
                        return hVar2;
                    }
                }
                if (i10 >= iArr.length) {
                    iArr = ParserBase.Q1(iArr, iArr.length);
                    this.S = iArr;
                }
                if (i15 > 127) {
                    int i16 = 0;
                    if (i12 >= 4) {
                        iArr[i10] = i11;
                        i10++;
                        i11 = 0;
                        i12 = 0;
                    }
                    if (i15 < 2048) {
                        r10 = (i11 << 8) | (i15 >> 6) | 192;
                        r11 = i12 + 1;
                    } else {
                        int i17 = (i11 << 8) | (i15 >> 12) | 224;
                        int i18 = i12 + 1;
                        if (i18 >= 4) {
                            iArr[i10] = i17;
                            i10++;
                            i18 = 0;
                        } else {
                            i16 = i17;
                        }
                        r10 = (i16 << 8) | ((i15 >> 6) & 63) | 128;
                        r11 = i18 + 1;
                    }
                    i15 = (i15 & 63) | 128;
                }
                if (i12 >= 4) {
                    i13 = i10 + 1;
                    iArr[i10] = i11;
                    i10 = i13;
                    i11 = i15;
                    i12 = 1;
                }
            }
            i12++;
            i11 = (i11 << 8) | i15;
        }
    }

    private final String _parseMediumName(int i10, int i11) throws IOException {
        byte[] bArr = this.f9256q0;
        int[] iArr = f9255s0;
        int i12 = i10 + 1;
        byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
        if (iArr[b10] == 0) {
            byte b11 = b10 | (i11 << 8);
            int i13 = i12 + 1;
            byte b12 = bArr[i12] & UnsignedBytes.MAX_VALUE;
            if (iArr[b12] == 0) {
                byte b13 = (b11 << 8) | b12;
                int i14 = i13 + 1;
                byte b14 = bArr[i13] & UnsignedBytes.MAX_VALUE;
                if (iArr[b14] == 0) {
                    byte b15 = (b13 << 8) | b14;
                    int i15 = i14 + 1;
                    byte b16 = bArr[i14] & UnsignedBytes.MAX_VALUE;
                    if (iArr[b16] == 0) {
                        return _parseMediumName2(i15, b16, b15);
                    }
                    if (b16 != 34) {
                        return null;
                    }
                    this.f9055p = i15;
                    return _findName(this.X, b15, 4);
                } else if (b14 != 34) {
                    return null;
                } else {
                    this.f9055p = i14;
                    return _findName(this.X, b13, 3);
                }
            } else if (b12 != 34) {
                return null;
            } else {
                this.f9055p = i13;
                return _findName(this.X, b11, 2);
            }
        } else if (b10 != 34) {
            return null;
        } else {
            this.f9055p = i12;
            return _findName(this.X, i11, 1);
        }
    }

    private final String _parseMediumName2(int i10, int i11, int i12) throws IOException {
        byte[] bArr = this.f9256q0;
        int[] iArr = f9255s0;
        int i13 = i10 + 1;
        byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
        if (iArr[b10] == 0) {
            byte b11 = b10 | (i11 << 8);
            int i14 = i13 + 1;
            byte b12 = bArr[i13] & UnsignedBytes.MAX_VALUE;
            if (iArr[b12] == 0) {
                byte b13 = (b11 << 8) | b12;
                int i15 = i14 + 1;
                byte b14 = bArr[i14] & UnsignedBytes.MAX_VALUE;
                if (iArr[b14] == 0) {
                    byte b15 = (b13 << 8) | b14;
                    int i16 = i15 + 1;
                    if ((bArr[i15] & UnsignedBytes.MAX_VALUE) != 34) {
                        return null;
                    }
                    this.f9055p = i16;
                    return _findName(this.X, i12, b15, 4);
                } else if (b14 != 34) {
                    return null;
                } else {
                    this.f9055p = i15;
                    return _findName(this.X, i12, b13, 3);
                }
            } else if (b12 != 34) {
                return null;
            } else {
                this.f9055p = i14;
                return _findName(this.X, i12, b11, 2);
            }
        } else if (b10 != 34) {
            return null;
        } else {
            this.f9055p = i13;
            return _findName(this.X, i12, i11, 1);
        }
    }

    private final int _skipWS(int i10) throws IOException {
        do {
            if (i10 != 32) {
                if (i10 == 10) {
                    this.f9058s++;
                    this.f9059t = this.f9055p;
                } else if (i10 == 13) {
                    this.f9268n0++;
                    this.f9059t = this.f9055p;
                } else if (i10 != 9) {
                    _throwInvalidSpace(i10);
                }
            }
            int i11 = this.f9055p;
            if (i11 >= this.f9056q) {
                this.f9076b = h.NOT_AVAILABLE;
                return 0;
            }
            byte[] bArr = this.f9256q0;
            this.f9055p = i11 + 1;
            i10 = bArr[i11] & UnsignedBytes.MAX_VALUE;
        } while (i10 <= 32);
        return i10;
    }

    private final h _startAfterComment(int i10) throws IOException {
        int i11 = this.f9055p;
        if (i11 >= this.f9056q) {
            this.f9263i0 = i10;
            h hVar = h.NOT_AVAILABLE;
            this.f9076b = hVar;
            return hVar;
        }
        byte[] bArr = this.f9256q0;
        this.f9055p = i11 + 1;
        byte b10 = bArr[i11] & UnsignedBytes.MAX_VALUE;
        if (i10 == 4) {
            return _startFieldName(b10);
        }
        if (i10 == 5) {
            return _startFieldNameAfterComma(b10);
        }
        switch (i10) {
            case 12:
                return _startValue(b10);
            case 13:
                return _startValueExpectComma(b10);
            case 14:
                return _startValueExpectColon(b10);
            case 15:
                return _startValueAfterComma(b10);
            default:
                VersionUtil.c();
                return null;
        }
    }

    private final h _startDocument(int i10) throws IOException {
        byte b10 = i10 & UnsignedBytes.MAX_VALUE;
        if (b10 == 239 && this.f9263i0 != 1) {
            return _finishBOM(1);
        }
        while (b10 <= 32) {
            if (b10 != 32) {
                if (b10 == 10) {
                    this.f9058s++;
                    this.f9059t = this.f9055p;
                } else if (b10 == 13) {
                    this.f9268n0++;
                    this.f9059t = this.f9055p;
                } else if (b10 != 9) {
                    _throwInvalidSpace(b10);
                }
            }
            int i11 = this.f9055p;
            if (i11 >= this.f9056q) {
                this.f9263i0 = 3;
                if (this.f9054o) {
                    return null;
                }
                if (this.f9265k0) {
                    return _eofAsNextToken();
                }
                return h.NOT_AVAILABLE;
            }
            byte[] bArr = this.f9256q0;
            this.f9055p = i11 + 1;
            b10 = bArr[i11] & UnsignedBytes.MAX_VALUE;
        }
        return _startValue(b10);
    }

    private final h _startFieldName(int i10) throws IOException {
        String _fastParseName;
        if (i10 > 32 || (i10 = _skipWS(i10)) > 0) {
            _updateTokenLocation();
            if (i10 != 34) {
                if (i10 == 125) {
                    return _closeObjectScope();
                }
                return _handleOddName(i10);
            } else if (this.f9055p + 13 > this.f9056q || (_fastParseName = _fastParseName()) == null) {
                return _parseEscapedName(0, 0, 0);
            } else {
                return _fieldComplete(_fastParseName);
            }
        } else {
            this.f9263i0 = 4;
            return this.f9076b;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.fasterxml.jackson.core.h _startFieldNameAfterComma(int r5) throws java.io.IOException {
        /*
            r4 = this;
            r0 = 32
            r1 = 5
            if (r5 > r0) goto L_0x0010
            int r5 = r4._skipWS(r5)
            if (r5 > 0) goto L_0x0010
            r4.f9263i0 = r1
            com.fasterxml.jackson.core.h r5 = r4.f9076b
            return r5
        L_0x0010:
            r2 = 44
            r3 = 125(0x7d, float:1.75E-43)
            if (r5 == r2) goto L_0x004e
            if (r5 != r3) goto L_0x001d
            com.fasterxml.jackson.core.h r5 = r4._closeObjectScope()
            return r5
        L_0x001d:
            r2 = 35
            if (r5 != r2) goto L_0x0026
            com.fasterxml.jackson.core.h r5 = r4._finishHashComment(r1)
            return r5
        L_0x0026:
            r2 = 47
            if (r5 != r2) goto L_0x002f
            com.fasterxml.jackson.core.h r5 = r4._startSlashComment(r1)
            return r5
        L_0x002f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "was expecting comma to separate "
            r1.append(r2)
            com.fasterxml.jackson.core.json.JsonReadContext r2 = r4.f9063x
            java.lang.String r2 = r2.j()
            r1.append(r2)
            java.lang.String r2 = " entries"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r4._reportUnexpectedChar(r5, r1)
        L_0x004e:
            int r5 = r4.f9055p
            int r1 = r4.f9056q
            r2 = 4
            if (r5 < r1) goto L_0x005c
            r4.f9263i0 = r2
            com.fasterxml.jackson.core.h r5 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            r4.f9076b = r5
            return r5
        L_0x005c:
            byte[] r1 = r4.f9256q0
            byte r1 = r1[r5]
            int r5 = r5 + 1
            r4.f9055p = r5
            if (r1 > r0) goto L_0x0071
            int r1 = r4._skipWS(r1)
            if (r1 > 0) goto L_0x0071
            r4.f9263i0 = r2
            com.fasterxml.jackson.core.h r5 = r4.f9076b
            return r5
        L_0x0071:
            r4._updateTokenLocation()
            r5 = 34
            if (r1 == r5) goto L_0x008e
            if (r1 != r3) goto L_0x0089
            com.fasterxml.jackson.core.JsonParser$a r5 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_TRAILING_COMMA
            int r0 = r4.f9037a
            boolean r5 = r5.enabledIn(r0)
            if (r5 == 0) goto L_0x0089
            com.fasterxml.jackson.core.h r5 = r4._closeObjectScope()
            return r5
        L_0x0089:
            com.fasterxml.jackson.core.h r5 = r4._handleOddName(r1)
            return r5
        L_0x008e:
            int r5 = r4.f9055p
            int r5 = r5 + 13
            int r0 = r4.f9056q
            if (r5 > r0) goto L_0x00a1
            java.lang.String r5 = r4._fastParseName()
            if (r5 == 0) goto L_0x00a1
            com.fasterxml.jackson.core.h r5 = r4._fieldComplete(r5)
            return r5
        L_0x00a1:
            r5 = 0
            com.fasterxml.jackson.core.h r5 = r4._parseEscapedName(r5, r5, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._startFieldNameAfterComma(int):com.fasterxml.jackson.core.h");
    }

    private final h _startSlashComment(int i10) throws IOException {
        if (!JsonParser.a.ALLOW_COMMENTS.enabledIn(this.f9037a)) {
            _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        int i11 = this.f9055p;
        if (i11 >= this.f9056q) {
            this.Y = i10;
            this.f9263i0 = 51;
            h hVar = h.NOT_AVAILABLE;
            this.f9076b = hVar;
            return hVar;
        }
        byte[] bArr = this.f9256q0;
        this.f9055p = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 == 42) {
            return _finishCComment(i10, false);
        }
        if (b10 == 47) {
            return _finishCppComment(i10);
        }
        _reportUnexpectedChar(b10 & UnsignedBytes.MAX_VALUE, "was expecting either '*' or '/' for a comment");
        return null;
    }

    private final h _startValue(int i10) throws IOException {
        if (i10 > 32 || (i10 = _skipWS(i10)) > 0) {
            _updateTokenLocation();
            if (i10 == 34) {
                return _startString();
            }
            if (i10 == 35) {
                return _finishHashComment(12);
            }
            if (i10 == 45) {
                return _startNegativeNumber();
            }
            if (i10 == 91) {
                return _startArrayScope();
            }
            if (i10 == 93) {
                return _closeArrayScope();
            }
            if (i10 == 102) {
                return _startFalseToken();
            }
            if (i10 == 110) {
                return _startNullToken();
            }
            if (i10 == 116) {
                return _startTrueToken();
            }
            if (i10 == 123) {
                return _startObjectScope();
            }
            if (i10 == 125) {
                return _closeObjectScope();
            }
            switch (i10) {
                case 47:
                    return _startSlashComment(12);
                case 48:
                    return _startNumberLeadingZero();
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    return _startPositiveNumber(i10);
                default:
                    return _startUnexpectedValue(false, i10);
            }
        } else {
            this.f9263i0 = 12;
            return this.f9076b;
        }
    }

    private final h _startValueAfterComma(int i10) throws IOException {
        if (i10 > 32 || (i10 = _skipWS(i10)) > 0) {
            _updateTokenLocation();
            if (i10 == 34) {
                return _startString();
            }
            if (i10 == 35) {
                return _finishHashComment(15);
            }
            if (i10 == 45) {
                return _startNegativeNumber();
            }
            if (i10 == 91) {
                return _startArrayScope();
            }
            if (i10 != 93) {
                if (i10 == 102) {
                    return _startFalseToken();
                }
                if (i10 == 110) {
                    return _startNullToken();
                }
                if (i10 == 116) {
                    return _startTrueToken();
                }
                if (i10 == 123) {
                    return _startObjectScope();
                }
                if (i10 != 125) {
                    switch (i10) {
                        case 47:
                            return _startSlashComment(15);
                        case 48:
                            return _startNumberLeadingZero();
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                            return _startPositiveNumber(i10);
                    }
                } else if (n1(JsonParser.a.ALLOW_TRAILING_COMMA)) {
                    return _closeObjectScope();
                }
            } else if (n1(JsonParser.a.ALLOW_TRAILING_COMMA)) {
                return _closeArrayScope();
            }
            return _startUnexpectedValue(true, i10);
        }
        this.f9263i0 = 15;
        return this.f9076b;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.fasterxml.jackson.core.h _startValueExpectColon(int r5) throws java.io.IOException {
        /*
            r4 = this;
            r0 = 32
            r1 = 14
            if (r5 > r0) goto L_0x0011
            int r5 = r4._skipWS(r5)
            if (r5 > 0) goto L_0x0011
            r4.f9263i0 = r1
            com.fasterxml.jackson.core.h r5 = r4.f9076b
            return r5
        L_0x0011:
            r2 = 58
            r3 = 35
            if (r5 == r2) goto L_0x002c
            r2 = 47
            if (r5 != r2) goto L_0x0020
            com.fasterxml.jackson.core.h r5 = r4._startSlashComment(r1)
            return r5
        L_0x0020:
            if (r5 != r3) goto L_0x0027
            com.fasterxml.jackson.core.h r5 = r4._finishHashComment(r1)
            return r5
        L_0x0027:
            java.lang.String r1 = "was expecting a colon to separate field name and value"
            r4._reportUnexpectedChar(r5, r1)
        L_0x002c:
            int r5 = r4.f9055p
            int r1 = r4.f9056q
            r2 = 12
            if (r5 < r1) goto L_0x003b
            r4.f9263i0 = r2
            com.fasterxml.jackson.core.h r5 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            r4.f9076b = r5
            return r5
        L_0x003b:
            byte[] r1 = r4.f9256q0
            byte r1 = r1[r5]
            int r5 = r5 + 1
            r4.f9055p = r5
            if (r1 > r0) goto L_0x0050
            int r1 = r4._skipWS(r1)
            if (r1 > 0) goto L_0x0050
            r4.f9263i0 = r2
            com.fasterxml.jackson.core.h r5 = r4.f9076b
            return r5
        L_0x0050:
            r4._updateTokenLocation()
            r5 = 34
            if (r1 != r5) goto L_0x005c
            com.fasterxml.jackson.core.h r5 = r4._startString()
            return r5
        L_0x005c:
            if (r1 == r3) goto L_0x00ac
            r5 = 45
            if (r1 == r5) goto L_0x00a7
            r5 = 91
            if (r1 == r5) goto L_0x00a2
            r5 = 102(0x66, float:1.43E-43)
            if (r1 == r5) goto L_0x009d
            r5 = 110(0x6e, float:1.54E-43)
            if (r1 == r5) goto L_0x0098
            r5 = 116(0x74, float:1.63E-43)
            if (r1 == r5) goto L_0x0093
            r5 = 123(0x7b, float:1.72E-43)
            if (r1 == r5) goto L_0x008e
            switch(r1) {
                case 47: goto L_0x0089;
                case 48: goto L_0x0084;
                case 49: goto L_0x007f;
                case 50: goto L_0x007f;
                case 51: goto L_0x007f;
                case 52: goto L_0x007f;
                case 53: goto L_0x007f;
                case 54: goto L_0x007f;
                case 55: goto L_0x007f;
                case 56: goto L_0x007f;
                case 57: goto L_0x007f;
                default: goto L_0x0079;
            }
        L_0x0079:
            r5 = 0
            com.fasterxml.jackson.core.h r5 = r4._startUnexpectedValue(r5, r1)
            return r5
        L_0x007f:
            com.fasterxml.jackson.core.h r5 = r4._startPositiveNumber(r1)
            return r5
        L_0x0084:
            com.fasterxml.jackson.core.h r5 = r4._startNumberLeadingZero()
            return r5
        L_0x0089:
            com.fasterxml.jackson.core.h r5 = r4._startSlashComment(r2)
            return r5
        L_0x008e:
            com.fasterxml.jackson.core.h r5 = r4._startObjectScope()
            return r5
        L_0x0093:
            com.fasterxml.jackson.core.h r5 = r4._startTrueToken()
            return r5
        L_0x0098:
            com.fasterxml.jackson.core.h r5 = r4._startNullToken()
            return r5
        L_0x009d:
            com.fasterxml.jackson.core.h r5 = r4._startFalseToken()
            return r5
        L_0x00a2:
            com.fasterxml.jackson.core.h r5 = r4._startArrayScope()
            return r5
        L_0x00a7:
            com.fasterxml.jackson.core.h r5 = r4._startNegativeNumber()
            return r5
        L_0x00ac:
            com.fasterxml.jackson.core.h r5 = r4._finishHashComment(r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._startValueExpectColon(int):com.fasterxml.jackson.core.h");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.fasterxml.jackson.core.h _startValueExpectComma(int r8) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 32
            r1 = 13
            if (r8 > r0) goto L_0x0011
            int r8 = r7._skipWS(r8)
            if (r8 > 0) goto L_0x0011
            r7.f9263i0 = r1
            com.fasterxml.jackson.core.h r8 = r7.f9076b
            return r8
        L_0x0011:
            r2 = 44
            r3 = 35
            r4 = 125(0x7d, float:1.75E-43)
            r5 = 93
            if (r8 == r2) goto L_0x0058
            if (r8 != r5) goto L_0x0022
            com.fasterxml.jackson.core.h r8 = r7._closeArrayScope()
            return r8
        L_0x0022:
            if (r8 != r4) goto L_0x0029
            com.fasterxml.jackson.core.h r8 = r7._closeObjectScope()
            return r8
        L_0x0029:
            r2 = 47
            if (r8 != r2) goto L_0x0032
            com.fasterxml.jackson.core.h r8 = r7._startSlashComment(r1)
            return r8
        L_0x0032:
            if (r8 != r3) goto L_0x0039
            com.fasterxml.jackson.core.h r8 = r7._finishHashComment(r1)
            return r8
        L_0x0039:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "was expecting comma to separate "
            r1.append(r2)
            com.fasterxml.jackson.core.json.JsonReadContext r2 = r7.f9063x
            java.lang.String r2 = r2.j()
            r1.append(r2)
            java.lang.String r2 = " entries"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r7._reportUnexpectedChar(r8, r1)
        L_0x0058:
            int r8 = r7.f9055p
            int r1 = r7.f9056q
            r2 = 15
            if (r8 < r1) goto L_0x0067
            r7.f9263i0 = r2
            com.fasterxml.jackson.core.h r8 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            r7.f9076b = r8
            return r8
        L_0x0067:
            byte[] r1 = r7.f9256q0
            byte r1 = r1[r8]
            r6 = 1
            int r8 = r8 + r6
            r7.f9055p = r8
            if (r1 > r0) goto L_0x007c
            int r1 = r7._skipWS(r1)
            if (r1 > 0) goto L_0x007c
            r7.f9263i0 = r2
            com.fasterxml.jackson.core.h r8 = r7.f9076b
            return r8
        L_0x007c:
            r7._updateTokenLocation()
            r8 = 34
            if (r1 != r8) goto L_0x0088
            com.fasterxml.jackson.core.h r8 = r7._startString()
            return r8
        L_0x0088:
            if (r1 == r3) goto L_0x00f6
            r8 = 45
            if (r1 == r8) goto L_0x00f1
            r8 = 91
            if (r1 == r8) goto L_0x00ec
            if (r1 == r5) goto L_0x00da
            r8 = 102(0x66, float:1.43E-43)
            if (r1 == r8) goto L_0x00d5
            r8 = 110(0x6e, float:1.54E-43)
            if (r1 == r8) goto L_0x00d0
            r8 = 116(0x74, float:1.63E-43)
            if (r1 == r8) goto L_0x00cb
            r8 = 123(0x7b, float:1.72E-43)
            if (r1 == r8) goto L_0x00c6
            if (r1 == r4) goto L_0x00b9
            switch(r1) {
                case 47: goto L_0x00b4;
                case 48: goto L_0x00af;
                case 49: goto L_0x00aa;
                case 50: goto L_0x00aa;
                case 51: goto L_0x00aa;
                case 52: goto L_0x00aa;
                case 53: goto L_0x00aa;
                case 54: goto L_0x00aa;
                case 55: goto L_0x00aa;
                case 56: goto L_0x00aa;
                case 57: goto L_0x00aa;
                default: goto L_0x00a9;
            }
        L_0x00a9:
            goto L_0x00e7
        L_0x00aa:
            com.fasterxml.jackson.core.h r8 = r7._startPositiveNumber(r1)
            return r8
        L_0x00af:
            com.fasterxml.jackson.core.h r8 = r7._startNumberLeadingZero()
            return r8
        L_0x00b4:
            com.fasterxml.jackson.core.h r8 = r7._startSlashComment(r2)
            return r8
        L_0x00b9:
            com.fasterxml.jackson.core.JsonParser$a r8 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_TRAILING_COMMA
            boolean r8 = r7.n1(r8)
            if (r8 == 0) goto L_0x00e7
            com.fasterxml.jackson.core.h r8 = r7._closeObjectScope()
            return r8
        L_0x00c6:
            com.fasterxml.jackson.core.h r8 = r7._startObjectScope()
            return r8
        L_0x00cb:
            com.fasterxml.jackson.core.h r8 = r7._startTrueToken()
            return r8
        L_0x00d0:
            com.fasterxml.jackson.core.h r8 = r7._startNullToken()
            return r8
        L_0x00d5:
            com.fasterxml.jackson.core.h r8 = r7._startFalseToken()
            return r8
        L_0x00da:
            com.fasterxml.jackson.core.JsonParser$a r8 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_TRAILING_COMMA
            boolean r8 = r7.n1(r8)
            if (r8 == 0) goto L_0x00e7
            com.fasterxml.jackson.core.h r8 = r7._closeArrayScope()
            return r8
        L_0x00e7:
            com.fasterxml.jackson.core.h r8 = r7._startUnexpectedValue(r6, r1)
            return r8
        L_0x00ec:
            com.fasterxml.jackson.core.h r8 = r7._startArrayScope()
            return r8
        L_0x00f1:
            com.fasterxml.jackson.core.h r8 = r7._startNegativeNumber()
            return r8
        L_0x00f6:
            com.fasterxml.jackson.core.h r8 = r7._finishHashComment(r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._startValueExpectComma(int):com.fasterxml.jackson.core.h");
    }

    /* access modifiers changed from: protected */
    public char _decodeEscaped() throws IOException {
        VersionUtil.c();
        return ' ';
    }

    /* access modifiers changed from: protected */
    public h _finishErrorToken() throws IOException {
        do {
            int i10 = this.f9055p;
            if (i10 < this.f9056q) {
                byte[] bArr = this.f9256q0;
                this.f9055p = i10 + 1;
                char c10 = (char) bArr[i10];
                if (!Character.isJavaIdentifierPart(c10)) {
                    break;
                }
                this.f9065z.a(c10);
            } else {
                h hVar = h.NOT_AVAILABLE;
                this.f9076b = hVar;
                return hVar;
            }
        } while (this.f9065z.F() < 256);
        return _reportErrorToken(this.f9065z.l());
    }

    /* access modifiers changed from: protected */
    public h _finishErrorTokenWithEOF() throws IOException {
        return _reportErrorToken(this.f9065z.l());
    }

    /* access modifiers changed from: protected */
    public final h _finishFieldWithEscape() throws IOException {
        int i10;
        int i11;
        int i12;
        int _decodeSplitEscaped = _decodeSplitEscaped(this.f9259a0, this.f9260f0);
        if (_decodeSplitEscaped < 0) {
            this.f9263i0 = 8;
            return h.NOT_AVAILABLE;
        }
        int i13 = this.T;
        int[] iArr = this.S;
        if (i13 >= iArr.length) {
            this.S = ParserBase.Q1(iArr, 32);
        }
        int i14 = this.Y;
        int i15 = this.Z;
        int i16 = 1;
        if (_decodeSplitEscaped > 127) {
            int i17 = 0;
            if (i15 >= 4) {
                int[] iArr2 = this.S;
                int i18 = this.T;
                this.T = i18 + 1;
                iArr2[i18] = i14;
                i14 = 0;
                i15 = 0;
            }
            if (_decodeSplitEscaped < 2048) {
                i11 = i14 << 8;
                i12 = (_decodeSplitEscaped >> 6) | 192;
            } else {
                int i19 = (i14 << 8) | (_decodeSplitEscaped >> 12) | 224;
                i10++;
                if (i10 >= 4) {
                    int[] iArr3 = this.S;
                    int i20 = this.T;
                    this.T = i20 + 1;
                    iArr3[i20] = i19;
                    i10 = 0;
                } else {
                    i17 = i19;
                }
                i11 = i17 << 8;
                i12 = ((_decodeSplitEscaped >> 6) & 63) | 128;
            }
            i14 = i11 | i12;
            i15 = i10 + 1;
            _decodeSplitEscaped = (_decodeSplitEscaped & 63) | 128;
        }
        if (i15 < 4) {
            i16 = 1 + i15;
            _decodeSplitEscaped |= i14 << 8;
        } else {
            int[] iArr4 = this.S;
            int i21 = this.T;
            this.T = i21 + 1;
            iArr4[i21] = i14;
        }
        if (this.f9264j0 == 9) {
            return _finishAposName(this.T, _decodeSplitEscaped, i16);
        }
        return _parseEscapedName(this.T, _decodeSplitEscaped, i16);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, byte], vars: [r6v0 ?, r6v1 ?, r6v2 ?, r6v6 ?, r6v9 ?]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:102)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:78)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:69)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:32)
        */
    protected com.fasterxml.jackson.core.h _finishFloatExponent(boolean r5, 
/*
Method generation error in method: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishFloatExponent(boolean, int):com.fasterxml.jackson.core.h, dex: classes.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v0 ?
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:157)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:129)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:313)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
    	at java.util.ArrayList.forEach(ArrayList.java:1259)
    	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
    	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
    	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
    	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
    	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
    	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
    	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
    
*/

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.core.h _finishFloatFraction() throws java.io.IOException {
        /*
            r6 = this;
            int r0 = r6.P
            com.fasterxml.jackson.core.util.l r1 = r6.f9065z
            char[] r1 = r1.q()
            com.fasterxml.jackson.core.util.l r2 = r6.f9065z
            int r2 = r2.s()
        L_0x000e:
            byte[] r3 = r6.f9256q0
            int r4 = r6.f9055p
            int r5 = r4 + 1
            r6.f9055p = r5
            byte r3 = r3[r4]
            r4 = 48
            if (r3 < r4) goto L_0x0042
            r4 = 57
            if (r3 > r4) goto L_0x0042
            int r0 = r0 + 1
            int r4 = r1.length
            if (r2 < r4) goto L_0x002b
            com.fasterxml.jackson.core.util.l r1 = r6.f9065z
            char[] r1 = r1.o()
        L_0x002b:
            int r4 = r2 + 1
            char r3 = (char) r3
            r1[r2] = r3
            int r2 = r6.f9055p
            int r3 = r6.f9056q
            if (r2 < r3) goto L_0x0040
            com.fasterxml.jackson.core.util.l r1 = r6.f9065z
            r1.E(r4)
            r6.P = r0
            com.fasterxml.jackson.core.h r0 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            return r0
        L_0x0040:
            r2 = r4
            goto L_0x000e
        L_0x0042:
            if (r0 != 0) goto L_0x0049
            java.lang.String r1 = "Decimal point not followed by a digit"
            r6.G1(r3, r1)
        L_0x0049:
            r6.P = r0
            com.fasterxml.jackson.core.util.l r0 = r6.f9065z
            r0.E(r2)
            r0 = 101(0x65, float:1.42E-43)
            r1 = 0
            r4 = 1
            if (r3 == r0) goto L_0x006e
            r0 = 69
            if (r3 != r0) goto L_0x005b
            goto L_0x006e
        L_0x005b:
            int r0 = r6.f9055p
            int r0 = r0 - r4
            r6.f9055p = r0
            com.fasterxml.jackson.core.util.l r0 = r6.f9065z
            r0.E(r2)
            r6.Q = r1
            com.fasterxml.jackson.core.h r0 = com.fasterxml.jackson.core.h.VALUE_NUMBER_FLOAT
            com.fasterxml.jackson.core.h r0 = r6._valueComplete(r0)
            return r0
        L_0x006e:
            com.fasterxml.jackson.core.util.l r0 = r6.f9065z
            char r2 = (char) r3
            r0.a(r2)
            r6.Q = r1
            int r0 = r6.f9055p
            int r1 = r6.f9056q
            if (r0 < r1) goto L_0x0083
            r0 = 31
            r6.f9263i0 = r0
            com.fasterxml.jackson.core.h r0 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            return r0
        L_0x0083:
            r1 = 32
            r6.f9263i0 = r1
            byte[] r1 = r6.f9256q0
            int r2 = r0 + 1
            r6.f9055p = r2
            byte r0 = r1[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            com.fasterxml.jackson.core.h r0 = r6._finishFloatExponent(r4, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishFloatFraction():com.fasterxml.jackson.core.h");
    }

    /* access modifiers changed from: protected */
    public h _finishKeywordToken(String str, int i10, h hVar) throws IOException {
        int length = str.length();
        while (true) {
            int i11 = this.f9055p;
            if (i11 >= this.f9056q) {
                this.Y = i10;
                h hVar2 = h.NOT_AVAILABLE;
                this.f9076b = hVar2;
                return hVar2;
            }
            byte b10 = this.f9256q0[i11];
            if (i10 == length) {
                if (b10 < 48 || b10 == 93 || b10 == 125) {
                    return _valueComplete(hVar);
                }
            } else if (b10 != str.charAt(i10)) {
                break;
            } else {
                i10++;
                this.f9055p++;
            }
        }
        this.f9263i0 = 50;
        this.f9065z.x(str, 0, i10);
        return _finishErrorToken();
    }

    /* access modifiers changed from: protected */
    public h _finishKeywordTokenWithEOF(String str, int i10, h hVar) throws IOException {
        if (i10 == str.length()) {
            this.f9076b = hVar;
            return hVar;
        }
        this.f9065z.x(str, 0, i10);
        return _finishErrorTokenWithEOF();
    }

    /* access modifiers changed from: protected */
    public h _finishNonStdToken(int i10, int i11) throws IOException {
        String _nonStdToken = _nonStdToken(i10);
        int length = _nonStdToken.length();
        while (true) {
            int i12 = this.f9055p;
            if (i12 >= this.f9056q) {
                this.f9266l0 = i10;
                this.Y = i11;
                this.f9263i0 = 19;
                h hVar = h.NOT_AVAILABLE;
                this.f9076b = hVar;
                return hVar;
            }
            byte b10 = this.f9256q0[i12];
            if (i11 == length) {
                if (b10 < 48 || b10 == 93 || b10 == 125) {
                    return _valueNonStdNumberComplete(i10);
                }
            } else if (b10 != _nonStdToken.charAt(i11)) {
                break;
            } else {
                i11++;
                this.f9055p++;
            }
        }
        this.f9263i0 = 50;
        this.f9065z.x(_nonStdToken, 0, i11);
        return _finishErrorToken();
    }

    /* access modifiers changed from: protected */
    public h _finishNonStdTokenWithEOF(int i10, int i11) throws IOException {
        String _nonStdToken = _nonStdToken(i10);
        if (i11 == _nonStdToken.length()) {
            return _valueNonStdNumberComplete(i10);
        }
        this.f9065z.x(_nonStdToken, 0, i11);
        return _finishErrorTokenWithEOF();
    }

    /* access modifiers changed from: protected */
    public h _finishNumberIntegralPart(char[] cArr, int i10) throws IOException {
        int i11;
        if (this.L) {
            i11 = -1;
        } else {
            i11 = 0;
        }
        while (true) {
            int i12 = this.f9055p;
            if (i12 >= this.f9056q) {
                this.f9263i0 = 26;
                this.f9065z.E(i10);
                h hVar = h.NOT_AVAILABLE;
                this.f9076b = hVar;
                return hVar;
            }
            byte b10 = this.f9256q0[i12] & UnsignedBytes.MAX_VALUE;
            if (b10 < 48) {
                if (b10 == 46) {
                    this.O = i11 + i10;
                    this.f9055p = i12 + 1;
                    return _startFloat(cArr, i10, b10);
                }
            } else if (b10 <= 57) {
                this.f9055p = i12 + 1;
                if (i10 >= cArr.length) {
                    cArr = this.f9065z.o();
                }
                cArr[i10] = (char) b10;
                i10++;
            } else if (b10 == 101 || b10 == 69) {
                this.O = i11 + i10;
                this.f9055p = i12 + 1;
                return _startFloat(cArr, i10, b10);
            }
        }
        this.O = i11 + i10;
        this.f9065z.E(i10);
        return _valueComplete(h.VALUE_NUMBER_INT);
    }

    /* access modifiers changed from: protected */
    public h _finishNumberLeadingNegZeroes() throws IOException {
        byte b10;
        do {
            int i10 = this.f9055p;
            if (i10 >= this.f9056q) {
                this.f9263i0 = 25;
                h hVar = h.NOT_AVAILABLE;
                this.f9076b = hVar;
                return hVar;
            }
            byte[] bArr = this.f9256q0;
            this.f9055p = i10 + 1;
            b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
            if (b10 < 48) {
                if (b10 == 46) {
                    char[] m10 = this.f9065z.m();
                    m10[0] = '-';
                    m10[1] = '0';
                    this.O = 1;
                    return _startFloat(m10, 2, b10);
                }
            } else if (b10 > 57) {
                if (b10 == 101 || b10 == 69) {
                    char[] m11 = this.f9065z.m();
                    m11[0] = '-';
                    m11[1] = '0';
                    this.O = 1;
                    return _startFloat(m11, 2, b10);
                } else if (!(b10 == 93 || b10 == 125)) {
                    G1(b10, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                }
            } else if (!n1(JsonParser.a.ALLOW_NUMERIC_LEADING_ZEROS)) {
                D1("Leading zeroes not allowed");
                continue;
            }
            this.f9055p--;
            return _valueCompleteInt(0, SessionDescription.SUPPORTED_SDP_VERSION);
        } while (b10 == 48);
        char[] m12 = this.f9065z.m();
        m12[0] = '-';
        m12[1] = (char) b10;
        this.O = 1;
        return _finishNumberIntegralPart(m12, 2);
    }

    /* access modifiers changed from: protected */
    public h _finishNumberLeadingZeroes() throws IOException {
        byte b10;
        do {
            int i10 = this.f9055p;
            if (i10 >= this.f9056q) {
                this.f9263i0 = 24;
                h hVar = h.NOT_AVAILABLE;
                this.f9076b = hVar;
                return hVar;
            }
            byte[] bArr = this.f9256q0;
            this.f9055p = i10 + 1;
            b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
            if (b10 < 48) {
                if (b10 == 46) {
                    char[] m10 = this.f9065z.m();
                    m10[0] = '0';
                    this.O = 1;
                    return _startFloat(m10, 1, b10);
                }
            } else if (b10 > 57) {
                if (b10 == 101 || b10 == 69) {
                    char[] m11 = this.f9065z.m();
                    m11[0] = '0';
                    this.O = 1;
                    return _startFloat(m11, 1, b10);
                } else if (!(b10 == 93 || b10 == 125)) {
                    G1(b10, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
                }
            } else if (!n1(JsonParser.a.ALLOW_NUMERIC_LEADING_ZEROS)) {
                D1("Leading zeroes not allowed");
                continue;
            }
            this.f9055p--;
            return _valueCompleteInt(0, SessionDescription.SUPPORTED_SDP_VERSION);
        } while (b10 == 48);
        char[] m12 = this.f9065z.m();
        m12[0] = (char) b10;
        this.O = 1;
        return _finishNumberIntegralPart(m12, 1);
    }

    /* access modifiers changed from: protected */
    public h _finishNumberMinus(int i10) throws IOException {
        if (i10 <= 48) {
            if (i10 == 48) {
                return _finishNumberLeadingNegZeroes();
            }
            G1(i10, "expected digit (0-9) to follow minus sign, for valid numeric value");
        } else if (i10 > 57) {
            if (i10 == 73) {
                return _finishNonStdToken(3, 2);
            }
            G1(i10, "expected digit (0-9) to follow minus sign, for valid numeric value");
        }
        char[] m10 = this.f9065z.m();
        m10[0] = '-';
        m10[1] = (char) i10;
        this.O = 1;
        return _finishNumberIntegralPart(m10, 2);
    }

    /* access modifiers changed from: protected */
    public final h _finishToken() throws IOException {
        int i10 = this.f9263i0;
        if (i10 == 1) {
            return _finishBOM(this.Y);
        }
        if (i10 == 4) {
            byte[] bArr = this.f9256q0;
            int i11 = this.f9055p;
            this.f9055p = i11 + 1;
            return _startFieldName(bArr[i11] & UnsignedBytes.MAX_VALUE);
        } else if (i10 != 5) {
            switch (i10) {
                case 7:
                    return _parseEscapedName(this.T, this.Y, this.Z);
                case 8:
                    return _finishFieldWithEscape();
                case 9:
                    return _finishAposName(this.T, this.Y, this.Z);
                case 10:
                    return _finishUnquotedName(this.T, this.Y, this.Z);
                default:
                    switch (i10) {
                        case 12:
                            byte[] bArr2 = this.f9256q0;
                            int i12 = this.f9055p;
                            this.f9055p = i12 + 1;
                            return _startValue(bArr2[i12] & UnsignedBytes.MAX_VALUE);
                        case 13:
                            byte[] bArr3 = this.f9256q0;
                            int i13 = this.f9055p;
                            this.f9055p = i13 + 1;
                            return _startValueExpectComma(bArr3[i13] & UnsignedBytes.MAX_VALUE);
                        case 14:
                            byte[] bArr4 = this.f9256q0;
                            int i14 = this.f9055p;
                            this.f9055p = i14 + 1;
                            return _startValueExpectColon(bArr4[i14] & UnsignedBytes.MAX_VALUE);
                        case 15:
                            byte[] bArr5 = this.f9256q0;
                            int i15 = this.f9055p;
                            this.f9055p = i15 + 1;
                            return _startValueAfterComma(bArr5[i15] & UnsignedBytes.MAX_VALUE);
                        case 16:
                            return _finishKeywordToken("null", this.Y, h.VALUE_NULL);
                        case 17:
                            return _finishKeywordToken(mpsrvConstants.PYRC2LTrue, this.Y, h.VALUE_TRUE);
                        case 18:
                            return _finishKeywordToken(mpsrvConstants.PYRC2LFalse, this.Y, h.VALUE_FALSE);
                        case 19:
                            return _finishNonStdToken(this.f9266l0, this.Y);
                        default:
                            switch (i10) {
                                case 23:
                                    byte[] bArr6 = this.f9256q0;
                                    int i16 = this.f9055p;
                                    this.f9055p = i16 + 1;
                                    return _finishNumberMinus(bArr6[i16] & UnsignedBytes.MAX_VALUE);
                                case 24:
                                    return _finishNumberLeadingZeroes();
                                case 25:
                                    return _finishNumberLeadingNegZeroes();
                                case 26:
                                    return _finishNumberIntegralPart(this.f9065z.q(), this.f9065z.s());
                                default:
                                    switch (i10) {
                                        case 30:
                                            return _finishFloatFraction();
                                        case 31:
                                            byte[] bArr7 = this.f9256q0;
                                            int i17 = this.f9055p;
                                            this.f9055p = i17 + 1;
                                            return _finishFloatExponent(true, bArr7[i17] & UnsignedBytes.MAX_VALUE);
                                        case 32:
                                            byte[] bArr8 = this.f9256q0;
                                            int i18 = this.f9055p;
                                            this.f9055p = i18 + 1;
                                            return _finishFloatExponent(false, bArr8[i18] & UnsignedBytes.MAX_VALUE);
                                        default:
                                            switch (i10) {
                                                case 40:
                                                    return _finishRegularString();
                                                case 41:
                                                    int _decodeSplitEscaped = _decodeSplitEscaped(this.f9259a0, this.f9260f0);
                                                    if (_decodeSplitEscaped < 0) {
                                                        return h.NOT_AVAILABLE;
                                                    }
                                                    this.f9065z.a((char) _decodeSplitEscaped);
                                                    if (this.f9264j0 == 45) {
                                                        return _finishAposString();
                                                    }
                                                    return _finishRegularString();
                                                case 42:
                                                    l lVar = this.f9065z;
                                                    int i19 = this.Y;
                                                    byte[] bArr9 = this.f9256q0;
                                                    int i20 = this.f9055p;
                                                    this.f9055p = i20 + 1;
                                                    lVar.a((char) _decodeUTF8_2(i19, bArr9[i20]));
                                                    if (this.f9264j0 == 45) {
                                                        return _finishAposString();
                                                    }
                                                    return _finishRegularString();
                                                case 43:
                                                    int i21 = this.Y;
                                                    int i22 = this.Z;
                                                    byte[] bArr10 = this.f9256q0;
                                                    int i23 = this.f9055p;
                                                    this.f9055p = i23 + 1;
                                                    if (!_decodeSplitUTF8_3(i21, i22, bArr10[i23])) {
                                                        return h.NOT_AVAILABLE;
                                                    }
                                                    if (this.f9264j0 == 45) {
                                                        return _finishAposString();
                                                    }
                                                    return _finishRegularString();
                                                case 44:
                                                    int i24 = this.Y;
                                                    int i25 = this.Z;
                                                    byte[] bArr11 = this.f9256q0;
                                                    int i26 = this.f9055p;
                                                    this.f9055p = i26 + 1;
                                                    if (!_decodeSplitUTF8_4(i24, i25, bArr11[i26])) {
                                                        return h.NOT_AVAILABLE;
                                                    }
                                                    if (this.f9264j0 == 45) {
                                                        return _finishAposString();
                                                    }
                                                    return _finishRegularString();
                                                case 45:
                                                    return _finishAposString();
                                                default:
                                                    switch (i10) {
                                                        case 50:
                                                            return _finishErrorToken();
                                                        case 51:
                                                            return _startSlashComment(this.Y);
                                                        case 52:
                                                            return _finishCComment(this.Y, true);
                                                        case 53:
                                                            return _finishCComment(this.Y, false);
                                                        case 54:
                                                            return _finishCppComment(this.Y);
                                                        case 55:
                                                            return _finishHashComment(this.Y);
                                                        default:
                                                            VersionUtil.c();
                                                            return null;
                                                    }
                                            }
                                    }
                            }
                    }
            }
        } else {
            byte[] bArr12 = this.f9256q0;
            int i27 = this.f9055p;
            this.f9055p = i27 + 1;
            return _startFieldNameAfterComma(bArr12[i27] & UnsignedBytes.MAX_VALUE);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0041, code lost:
        _reportInvalidEOF(": was expecting closing '*/' for comment", com.fasterxml.jackson.core.h.NOT_AVAILABLE);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004c, code lost:
        return _eofAsNextToken();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0055, code lost:
        return _valueComplete(com.fasterxml.jackson.core.h.VALUE_NUMBER_FLOAT);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.fasterxml.jackson.core.h _finishTokenWithEOF() throws java.io.IOException {
        /*
            r3 = this;
            com.fasterxml.jackson.core.h r0 = r3.f9076b
            int r1 = r3.f9263i0
            r2 = 3
            if (r1 == r2) goto L_0x00a6
            r2 = 12
            if (r1 == r2) goto L_0x00a1
            r2 = 50
            if (r1 == r2) goto L_0x009c
            switch(r1) {
                case 16: goto L_0x0091;
                case 17: goto L_0x0086;
                case 18: goto L_0x007b;
                case 19: goto L_0x0072;
                default: goto L_0x0012;
            }
        L_0x0012:
            r2 = 0
            switch(r1) {
                case 24: goto L_0x006b;
                case 25: goto L_0x006b;
                case 26: goto L_0x0056;
                default: goto L_0x0016;
            }
        L_0x0016:
            switch(r1) {
                case 30: goto L_0x004d;
                case 31: goto L_0x003a;
                case 32: goto L_0x004f;
                default: goto L_0x0019;
            }
        L_0x0019:
            switch(r1) {
                case 52: goto L_0x0041;
                case 53: goto L_0x0041;
                case 54: goto L_0x0048;
                case 55: goto L_0x0048;
                default: goto L_0x001c;
            }
        L_0x001c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = ": was expecting rest of token (internal state: "
            r1.append(r2)
            int r2 = r3.f9263i0
            r1.append(r2)
            java.lang.String r2 = ")"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.fasterxml.jackson.core.h r2 = r3.f9076b
            r3._reportInvalidEOF(r1, r2)
            return r0
        L_0x003a:
            com.fasterxml.jackson.core.h r0 = com.fasterxml.jackson.core.h.VALUE_NUMBER_FLOAT
            java.lang.String r1 = ": was expecting fraction after exponent marker"
            r3._reportInvalidEOF(r1, r0)
        L_0x0041:
            com.fasterxml.jackson.core.h r0 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            java.lang.String r1 = ": was expecting closing '*/' for comment"
            r3._reportInvalidEOF(r1, r0)
        L_0x0048:
            com.fasterxml.jackson.core.h r0 = r3._eofAsNextToken()
            return r0
        L_0x004d:
            r3.Q = r2
        L_0x004f:
            com.fasterxml.jackson.core.h r0 = com.fasterxml.jackson.core.h.VALUE_NUMBER_FLOAT
            com.fasterxml.jackson.core.h r0 = r3._valueComplete(r0)
            return r0
        L_0x0056:
            com.fasterxml.jackson.core.util.l r0 = r3.f9065z
            int r0 = r0.s()
            boolean r1 = r3.L
            if (r1 == 0) goto L_0x0062
            int r0 = r0 + -1
        L_0x0062:
            r3.O = r0
            com.fasterxml.jackson.core.h r0 = com.fasterxml.jackson.core.h.VALUE_NUMBER_INT
            com.fasterxml.jackson.core.h r0 = r3._valueComplete(r0)
            return r0
        L_0x006b:
            java.lang.String r0 = "0"
            com.fasterxml.jackson.core.h r0 = r3._valueCompleteInt(r2, r0)
            return r0
        L_0x0072:
            int r0 = r3.f9266l0
            int r1 = r3.Y
            com.fasterxml.jackson.core.h r0 = r3._finishNonStdTokenWithEOF(r0, r1)
            return r0
        L_0x007b:
            int r0 = r3.Y
            com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_FALSE
            java.lang.String r2 = "false"
            com.fasterxml.jackson.core.h r0 = r3._finishKeywordTokenWithEOF(r2, r0, r1)
            return r0
        L_0x0086:
            int r0 = r3.Y
            com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_TRUE
            java.lang.String r2 = "true"
            com.fasterxml.jackson.core.h r0 = r3._finishKeywordTokenWithEOF(r2, r0, r1)
            return r0
        L_0x0091:
            int r0 = r3.Y
            com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NULL
            java.lang.String r2 = "null"
            com.fasterxml.jackson.core.h r0 = r3._finishKeywordTokenWithEOF(r2, r0, r1)
            return r0
        L_0x009c:
            com.fasterxml.jackson.core.h r0 = r3._finishErrorTokenWithEOF()
            return r0
        L_0x00a1:
            com.fasterxml.jackson.core.h r0 = r3._eofAsNextToken()
            return r0
        L_0x00a6:
            com.fasterxml.jackson.core.h r0 = r3._eofAsNextToken()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._finishTokenWithEOF():com.fasterxml.jackson.core.h");
    }

    /* access modifiers changed from: protected */
    public h _reportErrorToken(String str) throws IOException {
        _reportError("Unrecognized token '%s': was expecting %s", this.f9065z.l(), "'null', 'true' or 'false'");
        return h.NOT_AVAILABLE;
    }

    /* access modifiers changed from: protected */
    public h _startAposString() throws IOException {
        int i10 = this.f9055p;
        char[] m10 = this.f9065z.m();
        int[] iArr = f9254r0;
        int min = Math.min(this.f9056q, m10.length + i10);
        byte[] bArr = this.f9256q0;
        int i11 = 0;
        while (i10 < min) {
            byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
            if (b10 == 39) {
                this.f9055p = i10 + 1;
                this.f9065z.E(i11);
                return _valueComplete(h.VALUE_STRING);
            } else if (iArr[b10] != 0) {
                break;
            } else {
                i10++;
                m10[i11] = (char) b10;
                i11++;
            }
        }
        this.f9065z.E(i11);
        this.f9055p = i10;
        return _finishAposString();
    }

    /* access modifiers changed from: protected */
    public h _startFalseToken() throws IOException {
        byte b10;
        int i10 = this.f9055p;
        if (i10 + 4 < this.f9056q) {
            byte[] bArr = this.f9256q0;
            int i11 = i10 + 1;
            if (bArr[i10] == 97) {
                int i12 = i11 + 1;
                if (bArr[i11] == 108) {
                    int i13 = i12 + 1;
                    if (bArr[i12] == 115) {
                        int i14 = i13 + 1;
                        if (bArr[i13] == 101 && ((b10 = bArr[i14] & UnsignedBytes.MAX_VALUE) < 48 || b10 == 93 || b10 == 125)) {
                            this.f9055p = i14;
                            return _valueComplete(h.VALUE_FALSE);
                        }
                    }
                }
            }
        }
        this.f9263i0 = 18;
        return _finishKeywordToken(mpsrvConstants.PYRC2LFalse, 1, h.VALUE_FALSE);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00f9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.core.h _startFloat(char[] r7, int r8, int r9) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 57
            r1 = 48
            r2 = 46
            r3 = 0
            if (r9 != r2) goto L_0x0057
            int r9 = r7.length
            if (r8 < r9) goto L_0x0012
            com.fasterxml.jackson.core.util.l r7 = r6.f9065z
            char[] r7 = r7.o()
        L_0x0012:
            int r9 = r8 + 1
            r7[r8] = r2
            r8 = r9
            r9 = 0
        L_0x0018:
            int r2 = r6.f9055p
            int r4 = r6.f9056q
            if (r2 < r4) goto L_0x002e
            com.fasterxml.jackson.core.util.l r7 = r6.f9065z
            r7.E(r8)
            r7 = 30
            r6.f9263i0 = r7
            r6.P = r9
            com.fasterxml.jackson.core.h r7 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            r6.f9076b = r7
            return r7
        L_0x002e:
            byte[] r4 = r6.f9256q0
            int r5 = r2 + 1
            r6.f9055p = r5
            byte r2 = r4[r2]
            if (r2 < r1) goto L_0x004d
            if (r2 <= r0) goto L_0x003b
            goto L_0x004d
        L_0x003b:
            int r4 = r7.length
            if (r8 < r4) goto L_0x0044
            com.fasterxml.jackson.core.util.l r7 = r6.f9065z
            char[] r7 = r7.o()
        L_0x0044:
            int r4 = r8 + 1
            char r2 = (char) r2
            r7[r8] = r2
            int r9 = r9 + 1
            r8 = r4
            goto L_0x0018
        L_0x004d:
            r2 = r2 & 255(0xff, float:3.57E-43)
            if (r9 != 0) goto L_0x0059
            java.lang.String r4 = "Decimal point not followed by a digit"
            r6.G1(r2, r4)
            goto L_0x0059
        L_0x0057:
            r2 = r9
            r9 = 0
        L_0x0059:
            r6.P = r9
            r9 = 101(0x65, float:1.42E-43)
            if (r2 == r9) goto L_0x0063
            r9 = 69
            if (r2 != r9) goto L_0x00ff
        L_0x0063:
            int r9 = r7.length
            if (r8 < r9) goto L_0x006c
            com.fasterxml.jackson.core.util.l r7 = r6.f9065z
            char[] r7 = r7.o()
        L_0x006c:
            int r9 = r8 + 1
            char r2 = (char) r2
            r7[r8] = r2
            int r8 = r6.f9055p
            int r2 = r6.f9056q
            if (r8 < r2) goto L_0x0087
            com.fasterxml.jackson.core.util.l r7 = r6.f9065z
            r7.E(r9)
            r7 = 31
            r6.f9263i0 = r7
            r6.Q = r3
            com.fasterxml.jackson.core.h r7 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            r6.f9076b = r7
            return r7
        L_0x0087:
            byte[] r2 = r6.f9256q0
            int r4 = r8 + 1
            r6.f9055p = r4
            byte r8 = r2[r8]
            r2 = 45
            r4 = 32
            if (r8 == r2) goto L_0x0099
            r2 = 43
            if (r8 != r2) goto L_0x00c4
        L_0x0099:
            int r2 = r7.length
            if (r9 < r2) goto L_0x00a2
            com.fasterxml.jackson.core.util.l r7 = r6.f9065z
            char[] r7 = r7.o()
        L_0x00a2:
            int r2 = r9 + 1
            char r8 = (char) r8
            r7[r9] = r8
            int r8 = r6.f9055p
            int r9 = r6.f9056q
            if (r8 < r9) goto L_0x00bb
            com.fasterxml.jackson.core.util.l r7 = r6.f9065z
            r7.E(r2)
            r6.f9263i0 = r4
            r6.Q = r3
            com.fasterxml.jackson.core.h r7 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            r6.f9076b = r7
            return r7
        L_0x00bb:
            byte[] r9 = r6.f9256q0
            int r5 = r8 + 1
            r6.f9055p = r5
            byte r8 = r9[r8]
        L_0x00c3:
            r9 = r2
        L_0x00c4:
            if (r8 < r1) goto L_0x00f5
            if (r8 > r0) goto L_0x00f5
            int r3 = r3 + 1
            int r2 = r7.length
            if (r9 < r2) goto L_0x00d3
            com.fasterxml.jackson.core.util.l r7 = r6.f9065z
            char[] r7 = r7.o()
        L_0x00d3:
            int r2 = r9 + 1
            char r8 = (char) r8
            r7[r9] = r8
            int r8 = r6.f9055p
            int r9 = r6.f9056q
            if (r8 < r9) goto L_0x00ec
            com.fasterxml.jackson.core.util.l r7 = r6.f9065z
            r7.E(r2)
            r6.f9263i0 = r4
            r6.Q = r3
            com.fasterxml.jackson.core.h r7 = com.fasterxml.jackson.core.h.NOT_AVAILABLE
            r6.f9076b = r7
            return r7
        L_0x00ec:
            byte[] r9 = r6.f9256q0
            int r5 = r8 + 1
            r6.f9055p = r5
            byte r8 = r9[r8]
            goto L_0x00c3
        L_0x00f5:
            r7 = r8 & 255(0xff, float:3.57E-43)
            if (r3 != 0) goto L_0x00fe
            java.lang.String r8 = "Exponent indicator not followed by a digit"
            r6.G1(r7, r8)
        L_0x00fe:
            r8 = r9
        L_0x00ff:
            int r7 = r6.f9055p
            int r7 = r7 + -1
            r6.f9055p = r7
            com.fasterxml.jackson.core.util.l r7 = r6.f9065z
            r7.E(r8)
            r6.Q = r3
            com.fasterxml.jackson.core.h r7 = com.fasterxml.jackson.core.h.VALUE_NUMBER_FLOAT
            com.fasterxml.jackson.core.h r7 = r6._valueComplete(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._startFloat(char[], int, int):com.fasterxml.jackson.core.h");
    }

    /* access modifiers changed from: protected */
    public h _startNegativeNumber() throws IOException {
        this.L = true;
        int i10 = this.f9055p;
        if (i10 >= this.f9056q) {
            this.f9263i0 = 23;
            h hVar = h.NOT_AVAILABLE;
            this.f9076b = hVar;
            return hVar;
        }
        byte[] bArr = this.f9256q0;
        this.f9055p = i10 + 1;
        byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
        int i11 = 2;
        if (b10 <= 48) {
            if (b10 == 48) {
                return _finishNumberLeadingNegZeroes();
            }
            G1(b10, "expected digit (0-9) to follow minus sign, for valid numeric value");
        } else if (b10 > 57) {
            if (b10 == 73) {
                return _finishNonStdToken(3, 2);
            }
            G1(b10, "expected digit (0-9) to follow minus sign, for valid numeric value");
        }
        char[] m10 = this.f9065z.m();
        m10[0] = '-';
        m10[1] = (char) b10;
        int i12 = this.f9055p;
        if (i12 >= this.f9056q) {
            this.f9263i0 = 26;
            this.f9065z.E(2);
            this.O = 1;
            h hVar2 = h.NOT_AVAILABLE;
            this.f9076b = hVar2;
            return hVar2;
        }
        byte b11 = this.f9256q0[i12];
        while (true) {
            if (b11 < 48) {
                if (b11 == 46) {
                    this.O = i11 - 1;
                    this.f9055p++;
                    return _startFloat(m10, i11, b11);
                }
            } else if (b11 <= 57) {
                if (i11 >= m10.length) {
                    m10 = this.f9065z.o();
                }
                int i13 = i11 + 1;
                m10[i11] = (char) b11;
                int i14 = this.f9055p + 1;
                this.f9055p = i14;
                if (i14 >= this.f9056q) {
                    this.f9263i0 = 26;
                    this.f9065z.E(i13);
                    h hVar3 = h.NOT_AVAILABLE;
                    this.f9076b = hVar3;
                    return hVar3;
                }
                b11 = this.f9256q0[i14] & UnsignedBytes.MAX_VALUE;
                i11 = i13;
            } else if (b11 == 101 || b11 == 69) {
                this.O = i11 - 1;
                this.f9055p++;
                return _startFloat(m10, i11, b11);
            }
        }
        this.O = i11 - 1;
        this.f9065z.E(i11);
        return _valueComplete(h.VALUE_NUMBER_INT);
    }

    /* access modifiers changed from: protected */
    public h _startNullToken() throws IOException {
        byte b10;
        int i10 = this.f9055p;
        if (i10 + 3 < this.f9056q) {
            byte[] bArr = this.f9256q0;
            int i11 = i10 + 1;
            if (bArr[i10] == 117) {
                int i12 = i11 + 1;
                if (bArr[i11] == 108) {
                    int i13 = i12 + 1;
                    if (bArr[i12] == 108 && ((b10 = bArr[i13] & UnsignedBytes.MAX_VALUE) < 48 || b10 == 93 || b10 == 125)) {
                        this.f9055p = i13;
                        return _valueComplete(h.VALUE_NULL);
                    }
                }
            }
        }
        this.f9263i0 = 16;
        return _finishKeywordToken("null", 1, h.VALUE_NULL);
    }

    /* access modifiers changed from: protected */
    public h _startNumberLeadingZero() throws IOException {
        int i10 = this.f9055p;
        if (i10 >= this.f9056q) {
            this.f9263i0 = 24;
            h hVar = h.NOT_AVAILABLE;
            this.f9076b = hVar;
            return hVar;
        }
        int i11 = i10 + 1;
        byte b10 = this.f9256q0[i10] & UnsignedBytes.MAX_VALUE;
        if (b10 < 48) {
            if (b10 == 46) {
                this.f9055p = i11;
                this.O = 1;
                char[] m10 = this.f9065z.m();
                m10[0] = '0';
                return _startFloat(m10, 1, b10);
            }
        } else if (b10 <= 57) {
            return _finishNumberLeadingZeroes();
        } else {
            if (b10 == 101 || b10 == 69) {
                this.f9055p = i11;
                this.O = 1;
                char[] m11 = this.f9065z.m();
                m11[0] = '0';
                return _startFloat(m11, 1, b10);
            } else if (!(b10 == 93 || b10 == 125)) {
                G1(b10, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
            }
        }
        return _valueCompleteInt(0, SessionDescription.SUPPORTED_SDP_VERSION);
    }

    /* access modifiers changed from: protected */
    public h _startPositiveNumber(int i10) throws IOException {
        this.L = false;
        char[] m10 = this.f9065z.m();
        m10[0] = (char) i10;
        int i11 = this.f9055p;
        if (i11 >= this.f9056q) {
            this.f9263i0 = 26;
            this.f9065z.E(1);
            h hVar = h.NOT_AVAILABLE;
            this.f9076b = hVar;
            return hVar;
        }
        byte b10 = this.f9256q0[i11] & UnsignedBytes.MAX_VALUE;
        int i12 = 1;
        while (true) {
            if (b10 < 48) {
                if (b10 == 46) {
                    this.O = i12;
                    this.f9055p++;
                    return _startFloat(m10, i12, b10);
                }
            } else if (b10 <= 57) {
                if (i12 >= m10.length) {
                    m10 = this.f9065z.o();
                }
                int i13 = i12 + 1;
                m10[i12] = (char) b10;
                int i14 = this.f9055p + 1;
                this.f9055p = i14;
                if (i14 >= this.f9056q) {
                    this.f9263i0 = 26;
                    this.f9065z.E(i13);
                    h hVar2 = h.NOT_AVAILABLE;
                    this.f9076b = hVar2;
                    return hVar2;
                }
                b10 = this.f9256q0[i14] & UnsignedBytes.MAX_VALUE;
                i12 = i13;
            } else if (b10 == 101 || b10 == 69) {
                this.O = i12;
                this.f9055p++;
                return _startFloat(m10, i12, b10);
            }
        }
        this.O = i12;
        this.f9065z.E(i12);
        return _valueComplete(h.VALUE_NUMBER_INT);
    }

    /* access modifiers changed from: protected */
    public h _startString() throws IOException {
        int i10 = this.f9055p;
        char[] m10 = this.f9065z.m();
        int[] iArr = f9254r0;
        int min = Math.min(this.f9056q, m10.length + i10);
        byte[] bArr = this.f9256q0;
        int i11 = 0;
        while (true) {
            if (i10 >= min) {
                break;
            }
            byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
            if (iArr[b10] == 0) {
                i10++;
                m10[i11] = (char) b10;
                i11++;
            } else if (b10 == 34) {
                this.f9055p = i10 + 1;
                this.f9065z.E(i11);
                return _valueComplete(h.VALUE_STRING);
            }
        }
        this.f9065z.E(i11);
        this.f9055p = i10;
        return _finishRegularString();
    }

    /* access modifiers changed from: protected */
    public h _startTrueToken() throws IOException {
        byte b10;
        int i10 = this.f9055p;
        if (i10 + 3 < this.f9056q) {
            byte[] bArr = this.f9256q0;
            int i11 = i10 + 1;
            if (bArr[i10] == 114) {
                int i12 = i11 + 1;
                if (bArr[i11] == 117) {
                    int i13 = i12 + 1;
                    if (bArr[i12] == 101 && ((b10 = bArr[i13] & UnsignedBytes.MAX_VALUE) < 48 || b10 == 93 || b10 == 125)) {
                        this.f9055p = i13;
                        return _valueComplete(h.VALUE_TRUE);
                    }
                }
            }
        }
        this.f9263i0 = 17;
        return _finishKeywordToken(mpsrvConstants.PYRC2LTrue, 1, h.VALUE_TRUE);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001b, code lost:
        if (r3 != 44) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002a, code lost:
        if (r1.f9063x.f() == false) goto L_0x0059;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.core.h _startUnexpectedValue(boolean r2, int r3) throws java.io.IOException {
        /*
            r1 = this;
            r2 = 39
            if (r3 == r2) goto L_0x004c
            r2 = 73
            r0 = 1
            if (r3 == r2) goto L_0x0047
            r2 = 78
            if (r3 == r2) goto L_0x0041
            r2 = 93
            if (r3 == r2) goto L_0x0024
            r2 = 125(0x7d, float:1.75E-43)
            if (r3 == r2) goto L_0x0059
            r2 = 43
            if (r3 == r2) goto L_0x001e
            r2 = 44
            if (r3 == r2) goto L_0x002d
            goto L_0x0059
        L_0x001e:
            r2 = 2
            com.fasterxml.jackson.core.h r2 = r1._finishNonStdToken(r2, r0)
            return r2
        L_0x0024:
            com.fasterxml.jackson.core.json.JsonReadContext r2 = r1.f9063x
            boolean r2 = r2.f()
            if (r2 != 0) goto L_0x002d
            goto L_0x0059
        L_0x002d:
            com.fasterxml.jackson.core.JsonParser$a r2 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_MISSING_VALUES
            boolean r2 = r1.n1(r2)
            if (r2 == 0) goto L_0x0059
            int r2 = r1.f9055p
            int r2 = r2 - r0
            r1.f9055p = r2
            com.fasterxml.jackson.core.h r2 = com.fasterxml.jackson.core.h.VALUE_NULL
            com.fasterxml.jackson.core.h r2 = r1._valueComplete(r2)
            return r2
        L_0x0041:
            r2 = 0
            com.fasterxml.jackson.core.h r2 = r1._finishNonStdToken(r2, r0)
            return r2
        L_0x0047:
            com.fasterxml.jackson.core.h r2 = r1._finishNonStdToken(r0, r0)
            return r2
        L_0x004c:
            com.fasterxml.jackson.core.JsonParser$a r2 = com.fasterxml.jackson.core.JsonParser.a.ALLOW_SINGLE_QUOTES
            boolean r2 = r1.n1(r2)
            if (r2 == 0) goto L_0x0059
            com.fasterxml.jackson.core.h r2 = r1._startAposString()
            return r2
        L_0x0059:
            java.lang.String r2 = "expected a valid value (number, String, array, object, 'true', 'false' or 'null')"
            r1._reportUnexpectedChar(r3, r2)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.json.async.NonBlockingJsonParser._startUnexpectedValue(boolean, int):com.fasterxml.jackson.core.h");
    }

    public h t1() throws IOException {
        int i10 = this.f9055p;
        if (i10 >= this.f9056q) {
            if (this.f9054o) {
                return null;
            }
            if (!this.f9265k0) {
                return h.NOT_AVAILABLE;
            }
            if (this.f9076b == h.NOT_AVAILABLE) {
                return _finishTokenWithEOF();
            }
            return _eofAsNextToken();
        } else if (this.f9076b == h.NOT_AVAILABLE) {
            return _finishToken();
        } else {
            this.E = 0;
            this.f9060u = this.f9057r + ((long) i10);
            this.D = null;
            byte[] bArr = this.f9256q0;
            this.f9055p = i10 + 1;
            byte b10 = bArr[i10] & UnsignedBytes.MAX_VALUE;
            switch (this.f9261g0) {
                case 0:
                    return _startDocument(b10);
                case 1:
                    return _startValue(b10);
                case 2:
                    return _startFieldName(b10);
                case 3:
                    return _startFieldNameAfterComma(b10);
                case 4:
                    return _startValueExpectColon(b10);
                case 5:
                    return _startValue(b10);
                case 6:
                    return _startValueExpectComma(b10);
                default:
                    VersionUtil.c();
                    return null;
            }
        }
    }
}

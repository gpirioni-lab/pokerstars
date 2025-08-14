package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.sa;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Pane$PresentationMode extends GeneratedMessageLite<Pane$PresentationMode, a> implements MessageLiteOrBuilder {
    public static final int DEFAULT_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final Pane$PresentationMode DEFAULT_INSTANCE;
    public static final int EMBEDDED_FIELD_NUMBER = 3;
    public static final int HALF_PANE_FIELD_NUMBER = 2;
    private static volatile Parser<Pane$PresentationMode> PARSER;
    private int typeCase_ = 0;
    private Object type_;

    public static final class Default extends GeneratedMessageLite<Default, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Default DEFAULT_INSTANCE;
        private static volatile Parser<Default> PARSER;

        public static final class a extends GeneratedMessageLite.Builder<Default, a> implements MessageLiteOrBuilder {
            public a() {
                super(Default.DEFAULT_INSTANCE);
            }
        }

        static {
            Default defaultR = new Default();
            DEFAULT_INSTANCE = defaultR;
            GeneratedMessageLite.registerDefaultInstance(Default.class, defaultR);
        }

        private Default() {
        }

        public static Default getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static Default parseDelimitedFrom(InputStream inputStream) {
            return (Default) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Default parseFrom(ByteBuffer byteBuffer) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Default> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (sa.f23268a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Default();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Default> parser = PARSER;
                    if (parser == null) {
                        synchronized (Default.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(Default defaultR) {
            return (a) DEFAULT_INSTANCE.createBuilder(defaultR);
        }

        public static Default parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Default) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Default parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Default parseFrom(ByteString byteString) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Default parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Default parseFrom(byte[] bArr) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Default parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Default parseFrom(InputStream inputStream) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Default parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Default parseFrom(CodedInputStream codedInputStream) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Default parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Default) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class Embedded extends GeneratedMessageLite<Embedded, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Embedded DEFAULT_INSTANCE;
        private static volatile Parser<Embedded> PARSER;

        public static final class a extends GeneratedMessageLite.Builder<Embedded, a> implements MessageLiteOrBuilder {
            public a() {
                super(Embedded.DEFAULT_INSTANCE);
            }
        }

        static {
            Embedded embedded = new Embedded();
            DEFAULT_INSTANCE = embedded;
            GeneratedMessageLite.registerDefaultInstance(Embedded.class, embedded);
        }

        private Embedded() {
        }

        public static Embedded getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static Embedded parseDelimitedFrom(InputStream inputStream) {
            return (Embedded) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Embedded parseFrom(ByteBuffer byteBuffer) {
            return (Embedded) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Embedded> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (sa.f23268a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Embedded();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Embedded> parser = PARSER;
                    if (parser == null) {
                        synchronized (Embedded.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(Embedded embedded) {
            return (a) DEFAULT_INSTANCE.createBuilder(embedded);
        }

        public static Embedded parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Embedded) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Embedded parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (Embedded) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Embedded parseFrom(ByteString byteString) {
            return (Embedded) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Embedded parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (Embedded) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Embedded parseFrom(byte[] bArr) {
            return (Embedded) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Embedded parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (Embedded) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Embedded parseFrom(InputStream inputStream) {
            return (Embedded) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Embedded parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Embedded) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Embedded parseFrom(CodedInputStream codedInputStream) {
            return (Embedded) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Embedded parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Embedded) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class HalfPane extends GeneratedMessageLite<HalfPane, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final HalfPane DEFAULT_INSTANCE;
        private static volatile Parser<HalfPane> PARSER;

        public static final class a extends GeneratedMessageLite.Builder<HalfPane, a> implements MessageLiteOrBuilder {
            public a() {
                super(HalfPane.DEFAULT_INSTANCE);
            }
        }

        static {
            HalfPane halfPane = new HalfPane();
            DEFAULT_INSTANCE = halfPane;
            GeneratedMessageLite.registerDefaultInstance(HalfPane.class, halfPane);
        }

        private HalfPane() {
        }

        public static HalfPane getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static HalfPane parseDelimitedFrom(InputStream inputStream) {
            return (HalfPane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HalfPane parseFrom(ByteBuffer byteBuffer) {
            return (HalfPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<HalfPane> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (sa.f23268a[methodToInvoke.ordinal()]) {
                case 1:
                    return new HalfPane();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<HalfPane> parser = PARSER;
                    if (parser == null) {
                        synchronized (HalfPane.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static a newBuilder(HalfPane halfPane) {
            return (a) DEFAULT_INSTANCE.createBuilder(halfPane);
        }

        public static HalfPane parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (HalfPane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HalfPane parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (HalfPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static HalfPane parseFrom(ByteString byteString) {
            return (HalfPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static HalfPane parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (HalfPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static HalfPane parseFrom(byte[] bArr) {
            return (HalfPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static HalfPane parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (HalfPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static HalfPane parseFrom(InputStream inputStream) {
            return (HalfPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HalfPane parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (HalfPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HalfPane parseFrom(CodedInputStream codedInputStream) {
            return (HalfPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static HalfPane parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (HalfPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<Pane$PresentationMode, a> implements MessageLiteOrBuilder {
        public a() {
            super(Pane$PresentationMode.DEFAULT_INSTANCE);
        }
    }

    public enum b {
        DEFAULT(1),
        HALF_PANE(2),
        EMBEDDED(3),
        TYPE_NOT_SET(0);
        

        /* renamed from: a  reason: collision with root package name */
        public final int f21905a;

        /* access modifiers changed from: public */
        b(int i10) {
            this.f21905a = i10;
        }

        public static b forNumber(int i10) {
            if (i10 == 0) {
                return TYPE_NOT_SET;
            }
            if (i10 == 1) {
                return DEFAULT;
            }
            if (i10 == 2) {
                return HALF_PANE;
            }
            if (i10 != 3) {
                return null;
            }
            return EMBEDDED;
        }

        public int getNumber() {
            return this.f21905a;
        }

        @Deprecated
        public static b valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        Pane$PresentationMode pane$PresentationMode = new Pane$PresentationMode();
        DEFAULT_INSTANCE = pane$PresentationMode;
        GeneratedMessageLite.registerDefaultInstance(Pane$PresentationMode.class, pane$PresentationMode);
    }

    private Pane$PresentationMode() {
    }

    /* access modifiers changed from: private */
    public void clearDefault() {
        if (this.typeCase_ == 1) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearEmbedded() {
        if (this.typeCase_ == 3) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearHalfPane() {
        if (this.typeCase_ == 2) {
            this.typeCase_ = 0;
            this.type_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearType() {
        this.typeCase_ = 0;
        this.type_ = null;
    }

    public static Pane$PresentationMode getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeDefault(Default defaultR) {
        defaultR.getClass();
        if (this.typeCase_ != 1 || this.type_ == Default.getDefaultInstance()) {
            this.type_ = defaultR;
        } else {
            this.type_ = ((Default.a) Default.newBuilder((Default) this.type_).mergeFrom(defaultR)).buildPartial();
        }
        this.typeCase_ = 1;
    }

    /* access modifiers changed from: private */
    public void mergeEmbedded(Embedded embedded) {
        embedded.getClass();
        if (this.typeCase_ != 3 || this.type_ == Embedded.getDefaultInstance()) {
            this.type_ = embedded;
        } else {
            this.type_ = ((Embedded.a) Embedded.newBuilder((Embedded) this.type_).mergeFrom(embedded)).buildPartial();
        }
        this.typeCase_ = 3;
    }

    /* access modifiers changed from: private */
    public void mergeHalfPane(HalfPane halfPane) {
        halfPane.getClass();
        if (this.typeCase_ != 2 || this.type_ == HalfPane.getDefaultInstance()) {
            this.type_ = halfPane;
        } else {
            this.type_ = ((HalfPane.a) HalfPane.newBuilder((HalfPane) this.type_).mergeFrom(halfPane)).buildPartial();
        }
        this.typeCase_ = 2;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static Pane$PresentationMode parseDelimitedFrom(InputStream inputStream) {
        return (Pane$PresentationMode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Pane$PresentationMode parseFrom(ByteBuffer byteBuffer) {
        return (Pane$PresentationMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Pane$PresentationMode> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setDefault(Default defaultR) {
        defaultR.getClass();
        this.type_ = defaultR;
        this.typeCase_ = 1;
    }

    /* access modifiers changed from: private */
    public void setEmbedded(Embedded embedded) {
        embedded.getClass();
        this.type_ = embedded;
        this.typeCase_ = 3;
    }

    /* access modifiers changed from: private */
    public void setHalfPane(HalfPane halfPane) {
        halfPane.getClass();
        this.type_ = halfPane;
        this.typeCase_ = 2;
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (sa.f23268a[methodToInvoke.ordinal()]) {
            case 1:
                return new Pane$PresentationMode();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"type_", "typeCase_", Default.class, HalfPane.class, Embedded.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Pane$PresentationMode> parser = PARSER;
                if (parser == null) {
                    synchronized (Pane$PresentationMode.class) {
                        parser = PARSER;
                        if (parser == null) {
                            parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                            PARSER = parser;
                        }
                    }
                }
                return parser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public Default getDefault() {
        if (this.typeCase_ == 1) {
            return (Default) this.type_;
        }
        return Default.getDefaultInstance();
    }

    public Embedded getEmbedded() {
        if (this.typeCase_ == 3) {
            return (Embedded) this.type_;
        }
        return Embedded.getDefaultInstance();
    }

    public HalfPane getHalfPane() {
        if (this.typeCase_ == 2) {
            return (HalfPane) this.type_;
        }
        return HalfPane.getDefaultInstance();
    }

    public b getTypeCase() {
        return b.forNumber(this.typeCase_);
    }

    public boolean hasDefault() {
        return this.typeCase_ == 1;
    }

    public boolean hasEmbedded() {
        return this.typeCase_ == 3;
    }

    public boolean hasHalfPane() {
        return this.typeCase_ == 2;
    }

    public static a newBuilder(Pane$PresentationMode pane$PresentationMode) {
        return (a) DEFAULT_INSTANCE.createBuilder(pane$PresentationMode);
    }

    public static Pane$PresentationMode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PresentationMode) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Pane$PresentationMode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PresentationMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Pane$PresentationMode parseFrom(ByteString byteString) {
        return (Pane$PresentationMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Pane$PresentationMode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PresentationMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Pane$PresentationMode parseFrom(byte[] bArr) {
        return (Pane$PresentationMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Pane$PresentationMode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PresentationMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Pane$PresentationMode parseFrom(InputStream inputStream) {
        return (Pane$PresentationMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Pane$PresentationMode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PresentationMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Pane$PresentationMode parseFrom(CodedInputStream codedInputStream) {
        return (Pane$PresentationMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Pane$PresentationMode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (Pane$PresentationMode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

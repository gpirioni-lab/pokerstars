package com.plaid.internal.core.protos.link.workflow.primitives;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.pe;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class SdkIncrementalResult$SDKIncrementalResult extends GeneratedMessageLite<SdkIncrementalResult$SDKIncrementalResult, a> implements a {
    public static final int BANK_INCOME_COMPLETED_FIELD_NUMBER = 102;
    /* access modifiers changed from: private */
    public static final SdkIncrementalResult$SDKIncrementalResult DEFAULT_INSTANCE;
    public static final int ITEM_ADD_RESULT_FIELD_NUMBER = 101;
    private static volatile Parser<SdkIncrementalResult$SDKIncrementalResult> PARSER = null;
    public static final int RESULT_TYPE_FIELD_NUMBER = 100;
    private int resultCase_ = 0;
    private String resultType_ = "";
    private Object result_;

    public static final class BankIncomeCompleted extends GeneratedMessageLite<BankIncomeCompleted, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final BankIncomeCompleted DEFAULT_INSTANCE;
        public static final int METADATA_FIELD_NUMBER = 2;
        private static volatile Parser<BankIncomeCompleted> PARSER = null;
        public static final int USER_ID_FIELD_NUMBER = 1;
        private Metadata metadata_;
        private String userId_ = "";

        public static final class Metadata extends GeneratedMessageLite<Metadata, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final Metadata DEFAULT_INSTANCE;
            public static final int INSTITUTION_FIELD_NUMBER = 2;
            public static final int LINK_SESSION_ID_FIELD_NUMBER = 1;
            private static volatile Parser<Metadata> PARSER;
            private Institution institution_;
            private String linkSessionId_ = "";

            public static final class Institution extends GeneratedMessageLite<Institution, a> implements MessageLiteOrBuilder {
                /* access modifiers changed from: private */
                public static final Institution DEFAULT_INSTANCE;
                public static final int INSTITUTION_ID_FIELD_NUMBER = 2;
                public static final int NAME_FIELD_NUMBER = 1;
                private static volatile Parser<Institution> PARSER;
                private String institutionId_ = "";
                private String name_ = "";

                public static final class a extends GeneratedMessageLite.Builder<Institution, a> implements MessageLiteOrBuilder {
                    public a() {
                        super(Institution.DEFAULT_INSTANCE);
                    }
                }

                static {
                    Institution institution = new Institution();
                    DEFAULT_INSTANCE = institution;
                    GeneratedMessageLite.registerDefaultInstance(Institution.class, institution);
                }

                private Institution() {
                }

                /* access modifiers changed from: private */
                public void clearInstitutionId() {
                    this.institutionId_ = getDefaultInstance().getInstitutionId();
                }

                /* access modifiers changed from: private */
                public void clearName() {
                    this.name_ = getDefaultInstance().getName();
                }

                public static Institution getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static a newBuilder() {
                    return (a) DEFAULT_INSTANCE.createBuilder();
                }

                public static Institution parseDelimitedFrom(InputStream inputStream) {
                    return (Institution) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Institution parseFrom(ByteBuffer byteBuffer) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<Institution> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* access modifiers changed from: private */
                public void setInstitutionId(String str) {
                    str.getClass();
                    this.institutionId_ = str;
                }

                /* access modifiers changed from: private */
                public void setInstitutionIdBytes(ByteString byteString) {
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.institutionId_ = byteString.toStringUtf8();
                }

                /* access modifiers changed from: private */
                public void setName(String str) {
                    str.getClass();
                    this.name_ = str;
                }

                /* access modifiers changed from: private */
                public void setNameBytes(ByteString byteString) {
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.name_ = byteString.toStringUtf8();
                }

                public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (pe.f23114a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new Institution();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"name_", "institutionId_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<Institution> parser = PARSER;
                            if (parser == null) {
                                synchronized (Institution.class) {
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

                public String getInstitutionId() {
                    return this.institutionId_;
                }

                public ByteString getInstitutionIdBytes() {
                    return ByteString.copyFromUtf8(this.institutionId_);
                }

                public String getName() {
                    return this.name_;
                }

                public ByteString getNameBytes() {
                    return ByteString.copyFromUtf8(this.name_);
                }

                public static a newBuilder(Institution institution) {
                    return (a) DEFAULT_INSTANCE.createBuilder(institution);
                }

                public static Institution parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (Institution) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Institution parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static Institution parseFrom(ByteString byteString) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static Institution parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static Institution parseFrom(byte[] bArr) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static Institution parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static Institution parseFrom(InputStream inputStream) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Institution parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Institution parseFrom(CodedInputStream codedInputStream) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static Institution parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public static final class a extends GeneratedMessageLite.Builder<Metadata, a> implements MessageLiteOrBuilder {
                public a() {
                    super(Metadata.DEFAULT_INSTANCE);
                }
            }

            static {
                Metadata metadata = new Metadata();
                DEFAULT_INSTANCE = metadata;
                GeneratedMessageLite.registerDefaultInstance(Metadata.class, metadata);
            }

            private Metadata() {
            }

            /* access modifiers changed from: private */
            public void clearInstitution() {
                this.institution_ = null;
            }

            /* access modifiers changed from: private */
            public void clearLinkSessionId() {
                this.linkSessionId_ = getDefaultInstance().getLinkSessionId();
            }

            public static Metadata getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* access modifiers changed from: private */
            public void mergeInstitution(Institution institution) {
                institution.getClass();
                Institution institution2 = this.institution_;
                if (institution2 == null || institution2 == Institution.getDefaultInstance()) {
                    this.institution_ = institution;
                } else {
                    this.institution_ = (Institution) ((Institution.a) Institution.newBuilder(this.institution_).mergeFrom(institution)).buildPartial();
                }
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static Metadata parseDelimitedFrom(InputStream inputStream) {
                return (Metadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Metadata parseFrom(ByteBuffer byteBuffer) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Metadata> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setInstitution(Institution institution) {
                institution.getClass();
                this.institution_ = institution;
            }

            /* access modifiers changed from: private */
            public void setLinkSessionId(String str) {
                str.getClass();
                this.linkSessionId_ = str;
            }

            /* access modifiers changed from: private */
            public void setLinkSessionIdBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.linkSessionId_ = byteString.toStringUtf8();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (pe.f23114a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Metadata();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"linkSessionId_", "institution_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Metadata> parser = PARSER;
                        if (parser == null) {
                            synchronized (Metadata.class) {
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

            public Institution getInstitution() {
                Institution institution = this.institution_;
                return institution == null ? Institution.getDefaultInstance() : institution;
            }

            public String getLinkSessionId() {
                return this.linkSessionId_;
            }

            public ByteString getLinkSessionIdBytes() {
                return ByteString.copyFromUtf8(this.linkSessionId_);
            }

            public boolean hasInstitution() {
                return this.institution_ != null;
            }

            public static a newBuilder(Metadata metadata) {
                return (a) DEFAULT_INSTANCE.createBuilder(metadata);
            }

            public static Metadata parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Metadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Metadata parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Metadata parseFrom(ByteString byteString) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Metadata parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Metadata parseFrom(byte[] bArr) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Metadata parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Metadata parseFrom(InputStream inputStream) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Metadata parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Metadata parseFrom(CodedInputStream codedInputStream) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Metadata parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class a extends GeneratedMessageLite.Builder<BankIncomeCompleted, a> implements MessageLiteOrBuilder {
            public a() {
                super(BankIncomeCompleted.DEFAULT_INSTANCE);
            }
        }

        static {
            BankIncomeCompleted bankIncomeCompleted = new BankIncomeCompleted();
            DEFAULT_INSTANCE = bankIncomeCompleted;
            GeneratedMessageLite.registerDefaultInstance(BankIncomeCompleted.class, bankIncomeCompleted);
        }

        private BankIncomeCompleted() {
        }

        /* access modifiers changed from: private */
        public void clearMetadata() {
            this.metadata_ = null;
        }

        /* access modifiers changed from: private */
        public void clearUserId() {
            this.userId_ = getDefaultInstance().getUserId();
        }

        public static BankIncomeCompleted getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeMetadata(Metadata metadata) {
            metadata.getClass();
            Metadata metadata2 = this.metadata_;
            if (metadata2 == null || metadata2 == Metadata.getDefaultInstance()) {
                this.metadata_ = metadata;
            } else {
                this.metadata_ = (Metadata) ((Metadata.a) Metadata.newBuilder(this.metadata_).mergeFrom(metadata)).buildPartial();
            }
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static BankIncomeCompleted parseDelimitedFrom(InputStream inputStream) {
            return (BankIncomeCompleted) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static BankIncomeCompleted parseFrom(ByteBuffer byteBuffer) {
            return (BankIncomeCompleted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<BankIncomeCompleted> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setMetadata(Metadata metadata) {
            metadata.getClass();
            this.metadata_ = metadata;
        }

        /* access modifiers changed from: private */
        public void setUserId(String str) {
            str.getClass();
            this.userId_ = str;
        }

        /* access modifiers changed from: private */
        public void setUserIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.userId_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (pe.f23114a[methodToInvoke.ordinal()]) {
                case 1:
                    return new BankIncomeCompleted();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"userId_", "metadata_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<BankIncomeCompleted> parser = PARSER;
                    if (parser == null) {
                        synchronized (BankIncomeCompleted.class) {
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

        public Metadata getMetadata() {
            Metadata metadata = this.metadata_;
            return metadata == null ? Metadata.getDefaultInstance() : metadata;
        }

        public String getUserId() {
            return this.userId_;
        }

        public ByteString getUserIdBytes() {
            return ByteString.copyFromUtf8(this.userId_);
        }

        public boolean hasMetadata() {
            return this.metadata_ != null;
        }

        public static a newBuilder(BankIncomeCompleted bankIncomeCompleted) {
            return (a) DEFAULT_INSTANCE.createBuilder(bankIncomeCompleted);
        }

        public static BankIncomeCompleted parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (BankIncomeCompleted) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static BankIncomeCompleted parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (BankIncomeCompleted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static BankIncomeCompleted parseFrom(ByteString byteString) {
            return (BankIncomeCompleted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static BankIncomeCompleted parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (BankIncomeCompleted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static BankIncomeCompleted parseFrom(byte[] bArr) {
            return (BankIncomeCompleted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static BankIncomeCompleted parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (BankIncomeCompleted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static BankIncomeCompleted parseFrom(InputStream inputStream) {
            return (BankIncomeCompleted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static BankIncomeCompleted parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (BankIncomeCompleted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static BankIncomeCompleted parseFrom(CodedInputStream codedInputStream) {
            return (BankIncomeCompleted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static BankIncomeCompleted parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (BankIncomeCompleted) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class ItemAddResult extends GeneratedMessageLite<ItemAddResult, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final ItemAddResult DEFAULT_INSTANCE;
        public static final int METADATA_FIELD_NUMBER = 2;
        private static volatile Parser<ItemAddResult> PARSER = null;
        public static final int PUBLIC_TOKEN_FIELD_NUMBER = 1;
        private Metadata metadata_;
        private String publicToken_ = "";

        public static final class Metadata extends GeneratedMessageLite<Metadata, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final Metadata DEFAULT_INSTANCE;
            public static final int INSTITUTION_FIELD_NUMBER = 2;
            public static final int LINK_SESSION_ID_FIELD_NUMBER = 1;
            private static volatile Parser<Metadata> PARSER;
            private Institution institution_;
            private String linkSessionId_ = "";

            public static final class Institution extends GeneratedMessageLite<Institution, a> implements MessageLiteOrBuilder {
                /* access modifiers changed from: private */
                public static final Institution DEFAULT_INSTANCE;
                public static final int INSTITUTION_ID_FIELD_NUMBER = 2;
                public static final int NAME_FIELD_NUMBER = 1;
                private static volatile Parser<Institution> PARSER;
                private String institutionId_ = "";
                private String name_ = "";

                public static final class a extends GeneratedMessageLite.Builder<Institution, a> implements MessageLiteOrBuilder {
                    public a() {
                        super(Institution.DEFAULT_INSTANCE);
                    }
                }

                static {
                    Institution institution = new Institution();
                    DEFAULT_INSTANCE = institution;
                    GeneratedMessageLite.registerDefaultInstance(Institution.class, institution);
                }

                private Institution() {
                }

                /* access modifiers changed from: private */
                public void clearInstitutionId() {
                    this.institutionId_ = getDefaultInstance().getInstitutionId();
                }

                /* access modifiers changed from: private */
                public void clearName() {
                    this.name_ = getDefaultInstance().getName();
                }

                public static Institution getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static a newBuilder() {
                    return (a) DEFAULT_INSTANCE.createBuilder();
                }

                public static Institution parseDelimitedFrom(InputStream inputStream) {
                    return (Institution) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Institution parseFrom(ByteBuffer byteBuffer) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<Institution> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* access modifiers changed from: private */
                public void setInstitutionId(String str) {
                    str.getClass();
                    this.institutionId_ = str;
                }

                /* access modifiers changed from: private */
                public void setInstitutionIdBytes(ByteString byteString) {
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.institutionId_ = byteString.toStringUtf8();
                }

                /* access modifiers changed from: private */
                public void setName(String str) {
                    str.getClass();
                    this.name_ = str;
                }

                /* access modifiers changed from: private */
                public void setNameBytes(ByteString byteString) {
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.name_ = byteString.toStringUtf8();
                }

                public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (pe.f23114a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new Institution();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"name_", "institutionId_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<Institution> parser = PARSER;
                            if (parser == null) {
                                synchronized (Institution.class) {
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

                public String getInstitutionId() {
                    return this.institutionId_;
                }

                public ByteString getInstitutionIdBytes() {
                    return ByteString.copyFromUtf8(this.institutionId_);
                }

                public String getName() {
                    return this.name_;
                }

                public ByteString getNameBytes() {
                    return ByteString.copyFromUtf8(this.name_);
                }

                public static a newBuilder(Institution institution) {
                    return (a) DEFAULT_INSTANCE.createBuilder(institution);
                }

                public static Institution parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (Institution) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Institution parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static Institution parseFrom(ByteString byteString) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static Institution parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static Institution parseFrom(byte[] bArr) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static Institution parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static Institution parseFrom(InputStream inputStream) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Institution parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Institution parseFrom(CodedInputStream codedInputStream) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static Institution parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (Institution) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public static final class a extends GeneratedMessageLite.Builder<Metadata, a> implements MessageLiteOrBuilder {
                public a() {
                    super(Metadata.DEFAULT_INSTANCE);
                }
            }

            static {
                Metadata metadata = new Metadata();
                DEFAULT_INSTANCE = metadata;
                GeneratedMessageLite.registerDefaultInstance(Metadata.class, metadata);
            }

            private Metadata() {
            }

            /* access modifiers changed from: private */
            public void clearInstitution() {
                this.institution_ = null;
            }

            /* access modifiers changed from: private */
            public void clearLinkSessionId() {
                this.linkSessionId_ = getDefaultInstance().getLinkSessionId();
            }

            public static Metadata getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* access modifiers changed from: private */
            public void mergeInstitution(Institution institution) {
                institution.getClass();
                Institution institution2 = this.institution_;
                if (institution2 == null || institution2 == Institution.getDefaultInstance()) {
                    this.institution_ = institution;
                } else {
                    this.institution_ = (Institution) ((Institution.a) Institution.newBuilder(this.institution_).mergeFrom(institution)).buildPartial();
                }
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static Metadata parseDelimitedFrom(InputStream inputStream) {
                return (Metadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Metadata parseFrom(ByteBuffer byteBuffer) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Metadata> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setInstitution(Institution institution) {
                institution.getClass();
                this.institution_ = institution;
            }

            /* access modifiers changed from: private */
            public void setLinkSessionId(String str) {
                str.getClass();
                this.linkSessionId_ = str;
            }

            /* access modifiers changed from: private */
            public void setLinkSessionIdBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.linkSessionId_ = byteString.toStringUtf8();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (pe.f23114a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Metadata();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"linkSessionId_", "institution_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Metadata> parser = PARSER;
                        if (parser == null) {
                            synchronized (Metadata.class) {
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

            public Institution getInstitution() {
                Institution institution = this.institution_;
                return institution == null ? Institution.getDefaultInstance() : institution;
            }

            public String getLinkSessionId() {
                return this.linkSessionId_;
            }

            public ByteString getLinkSessionIdBytes() {
                return ByteString.copyFromUtf8(this.linkSessionId_);
            }

            public boolean hasInstitution() {
                return this.institution_ != null;
            }

            public static a newBuilder(Metadata metadata) {
                return (a) DEFAULT_INSTANCE.createBuilder(metadata);
            }

            public static Metadata parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Metadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Metadata parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Metadata parseFrom(ByteString byteString) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Metadata parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Metadata parseFrom(byte[] bArr) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Metadata parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Metadata parseFrom(InputStream inputStream) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Metadata parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Metadata parseFrom(CodedInputStream codedInputStream) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Metadata parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class a extends GeneratedMessageLite.Builder<ItemAddResult, a> implements MessageLiteOrBuilder {
            public a() {
                super(ItemAddResult.DEFAULT_INSTANCE);
            }
        }

        static {
            ItemAddResult itemAddResult = new ItemAddResult();
            DEFAULT_INSTANCE = itemAddResult;
            GeneratedMessageLite.registerDefaultInstance(ItemAddResult.class, itemAddResult);
        }

        private ItemAddResult() {
        }

        /* access modifiers changed from: private */
        public void clearMetadata() {
            this.metadata_ = null;
        }

        /* access modifiers changed from: private */
        public void clearPublicToken() {
            this.publicToken_ = getDefaultInstance().getPublicToken();
        }

        public static ItemAddResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeMetadata(Metadata metadata) {
            metadata.getClass();
            Metadata metadata2 = this.metadata_;
            if (metadata2 == null || metadata2 == Metadata.getDefaultInstance()) {
                this.metadata_ = metadata;
            } else {
                this.metadata_ = (Metadata) ((Metadata.a) Metadata.newBuilder(this.metadata_).mergeFrom(metadata)).buildPartial();
            }
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static ItemAddResult parseDelimitedFrom(InputStream inputStream) {
            return (ItemAddResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ItemAddResult parseFrom(ByteBuffer byteBuffer) {
            return (ItemAddResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ItemAddResult> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setMetadata(Metadata metadata) {
            metadata.getClass();
            this.metadata_ = metadata;
        }

        /* access modifiers changed from: private */
        public void setPublicToken(String str) {
            str.getClass();
            this.publicToken_ = str;
        }

        /* access modifiers changed from: private */
        public void setPublicTokenBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.publicToken_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (pe.f23114a[methodToInvoke.ordinal()]) {
                case 1:
                    return new ItemAddResult();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"publicToken_", "metadata_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ItemAddResult> parser = PARSER;
                    if (parser == null) {
                        synchronized (ItemAddResult.class) {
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

        public Metadata getMetadata() {
            Metadata metadata = this.metadata_;
            return metadata == null ? Metadata.getDefaultInstance() : metadata;
        }

        public String getPublicToken() {
            return this.publicToken_;
        }

        public ByteString getPublicTokenBytes() {
            return ByteString.copyFromUtf8(this.publicToken_);
        }

        public boolean hasMetadata() {
            return this.metadata_ != null;
        }

        public static a newBuilder(ItemAddResult itemAddResult) {
            return (a) DEFAULT_INSTANCE.createBuilder(itemAddResult);
        }

        public static ItemAddResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ItemAddResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ItemAddResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (ItemAddResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ItemAddResult parseFrom(ByteString byteString) {
            return (ItemAddResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ItemAddResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (ItemAddResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ItemAddResult parseFrom(byte[] bArr) {
            return (ItemAddResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ItemAddResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (ItemAddResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ItemAddResult parseFrom(InputStream inputStream) {
            return (ItemAddResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ItemAddResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ItemAddResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ItemAddResult parseFrom(CodedInputStream codedInputStream) {
            return (ItemAddResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ItemAddResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (ItemAddResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<SdkIncrementalResult$SDKIncrementalResult, a> implements a {
        public a() {
            super(SdkIncrementalResult$SDKIncrementalResult.DEFAULT_INSTANCE);
        }
    }

    public enum b {
        ITEM_ADD_RESULT(101),
        BANK_INCOME_COMPLETED(102),
        RESULT_NOT_SET(0);
        

        /* renamed from: a  reason: collision with root package name */
        public final int f21940a;

        /* access modifiers changed from: public */
        b(int i10) {
            this.f21940a = i10;
        }

        public static b forNumber(int i10) {
            if (i10 == 0) {
                return RESULT_NOT_SET;
            }
            if (i10 == 101) {
                return ITEM_ADD_RESULT;
            }
            if (i10 != 102) {
                return null;
            }
            return BANK_INCOME_COMPLETED;
        }

        public int getNumber() {
            return this.f21940a;
        }

        @Deprecated
        public static b valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        SdkIncrementalResult$SDKIncrementalResult sdkIncrementalResult$SDKIncrementalResult = new SdkIncrementalResult$SDKIncrementalResult();
        DEFAULT_INSTANCE = sdkIncrementalResult$SDKIncrementalResult;
        GeneratedMessageLite.registerDefaultInstance(SdkIncrementalResult$SDKIncrementalResult.class, sdkIncrementalResult$SDKIncrementalResult);
    }

    private SdkIncrementalResult$SDKIncrementalResult() {
    }

    /* access modifiers changed from: private */
    public void clearBankIncomeCompleted() {
        if (this.resultCase_ == 102) {
            this.resultCase_ = 0;
            this.result_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearItemAddResult() {
        if (this.resultCase_ == 101) {
            this.resultCase_ = 0;
            this.result_ = null;
        }
    }

    /* access modifiers changed from: private */
    public void clearResult() {
        this.resultCase_ = 0;
        this.result_ = null;
    }

    /* access modifiers changed from: private */
    public void clearResultType() {
        this.resultType_ = getDefaultInstance().getResultType();
    }

    public static SdkIncrementalResult$SDKIncrementalResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeBankIncomeCompleted(BankIncomeCompleted bankIncomeCompleted) {
        bankIncomeCompleted.getClass();
        if (this.resultCase_ != 102 || this.result_ == BankIncomeCompleted.getDefaultInstance()) {
            this.result_ = bankIncomeCompleted;
        } else {
            this.result_ = ((BankIncomeCompleted.a) BankIncomeCompleted.newBuilder((BankIncomeCompleted) this.result_).mergeFrom(bankIncomeCompleted)).buildPartial();
        }
        this.resultCase_ = 102;
    }

    /* access modifiers changed from: private */
    public void mergeItemAddResult(ItemAddResult itemAddResult) {
        itemAddResult.getClass();
        if (this.resultCase_ != 101 || this.result_ == ItemAddResult.getDefaultInstance()) {
            this.result_ = itemAddResult;
        } else {
            this.result_ = ((ItemAddResult.a) ItemAddResult.newBuilder((ItemAddResult) this.result_).mergeFrom(itemAddResult)).buildPartial();
        }
        this.resultCase_ = 101;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static SdkIncrementalResult$SDKIncrementalResult parseDelimitedFrom(InputStream inputStream) {
        return (SdkIncrementalResult$SDKIncrementalResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SdkIncrementalResult$SDKIncrementalResult parseFrom(ByteBuffer byteBuffer) {
        return (SdkIncrementalResult$SDKIncrementalResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<SdkIncrementalResult$SDKIncrementalResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setBankIncomeCompleted(BankIncomeCompleted bankIncomeCompleted) {
        bankIncomeCompleted.getClass();
        this.result_ = bankIncomeCompleted;
        this.resultCase_ = 102;
    }

    /* access modifiers changed from: private */
    public void setItemAddResult(ItemAddResult itemAddResult) {
        itemAddResult.getClass();
        this.result_ = itemAddResult;
        this.resultCase_ = 101;
    }

    /* access modifiers changed from: private */
    public void setResultType(String str) {
        str.getClass();
        this.resultType_ = str;
    }

    /* access modifiers changed from: private */
    public void setResultTypeBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.resultType_ = byteString.toStringUtf8();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (pe.f23114a[methodToInvoke.ordinal()]) {
            case 1:
                return new SdkIncrementalResult$SDKIncrementalResult();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000df\u0003\u0000\u0000\u0000dȈe<\u0000f<\u0000", new Object[]{"result_", "resultCase_", "resultType_", ItemAddResult.class, BankIncomeCompleted.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SdkIncrementalResult$SDKIncrementalResult> parser = PARSER;
                if (parser == null) {
                    synchronized (SdkIncrementalResult$SDKIncrementalResult.class) {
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

    public BankIncomeCompleted getBankIncomeCompleted() {
        if (this.resultCase_ == 102) {
            return (BankIncomeCompleted) this.result_;
        }
        return BankIncomeCompleted.getDefaultInstance();
    }

    public ItemAddResult getItemAddResult() {
        if (this.resultCase_ == 101) {
            return (ItemAddResult) this.result_;
        }
        return ItemAddResult.getDefaultInstance();
    }

    public b getResultCase() {
        return b.forNumber(this.resultCase_);
    }

    public String getResultType() {
        return this.resultType_;
    }

    public ByteString getResultTypeBytes() {
        return ByteString.copyFromUtf8(this.resultType_);
    }

    public boolean hasBankIncomeCompleted() {
        return this.resultCase_ == 102;
    }

    public boolean hasItemAddResult() {
        return this.resultCase_ == 101;
    }

    public static a newBuilder(SdkIncrementalResult$SDKIncrementalResult sdkIncrementalResult$SDKIncrementalResult) {
        return (a) DEFAULT_INSTANCE.createBuilder(sdkIncrementalResult$SDKIncrementalResult);
    }

    public static SdkIncrementalResult$SDKIncrementalResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (SdkIncrementalResult$SDKIncrementalResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SdkIncrementalResult$SDKIncrementalResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (SdkIncrementalResult$SDKIncrementalResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SdkIncrementalResult$SDKIncrementalResult parseFrom(ByteString byteString) {
        return (SdkIncrementalResult$SDKIncrementalResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static SdkIncrementalResult$SDKIncrementalResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (SdkIncrementalResult$SDKIncrementalResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SdkIncrementalResult$SDKIncrementalResult parseFrom(byte[] bArr) {
        return (SdkIncrementalResult$SDKIncrementalResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SdkIncrementalResult$SDKIncrementalResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (SdkIncrementalResult$SDKIncrementalResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SdkIncrementalResult$SDKIncrementalResult parseFrom(InputStream inputStream) {
        return (SdkIncrementalResult$SDKIncrementalResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SdkIncrementalResult$SDKIncrementalResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (SdkIncrementalResult$SDKIncrementalResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SdkIncrementalResult$SDKIncrementalResult parseFrom(CodedInputStream codedInputStream) {
        return (SdkIncrementalResult$SDKIncrementalResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SdkIncrementalResult$SDKIncrementalResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (SdkIncrementalResult$SDKIncrementalResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

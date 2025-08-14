package com.plaid.internal.core.protos.link.workflow.primitives;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.qe;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class SdkResult$SDKResult extends GeneratedMessageLite<SdkResult$SDKResult, a> implements MessageLiteOrBuilder {
    public static final int CALLBACK_FIELD_NUMBER = 1;
    /* access modifiers changed from: private */
    public static final SdkResult$SDKResult DEFAULT_INSTANCE;
    public static final int ERROR_FIELD_NUMBER = 3;
    public static final int METADATA_FIELD_NUMBER = 4;
    private static volatile Parser<SdkResult$SDKResult> PARSER = null;
    public static final int PUBLIC_TOKEN_FIELD_NUMBER = 2;
    private int callback_;
    private Error error_;
    private Metadata metadata_;
    private String publicToken_ = "";

    public static final class Error extends GeneratedMessageLite<Error, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Error DEFAULT_INSTANCE;
        public static final int DISPLAY_MESSAGE_FIELD_NUMBER = 4;
        public static final int ERROR_CODE_FIELD_NUMBER = 2;
        public static final int ERROR_MESSAGE_FIELD_NUMBER = 3;
        public static final int ERROR_TYPE_FIELD_NUMBER = 1;
        private static volatile Parser<Error> PARSER = null;
        public static final int REQUEST_ID_FIELD_NUMBER = 5;
        private String displayMessage_ = "";
        private String errorCode_ = "";
        private String errorMessage_ = "";
        private String errorType_ = "";
        private String requestId_ = "";

        public static final class a extends GeneratedMessageLite.Builder<Error, a> implements MessageLiteOrBuilder {
            public a() {
                super(Error.DEFAULT_INSTANCE);
            }
        }

        static {
            Error error = new Error();
            DEFAULT_INSTANCE = error;
            GeneratedMessageLite.registerDefaultInstance(Error.class, error);
        }

        private Error() {
        }

        /* access modifiers changed from: private */
        public void clearDisplayMessage() {
            this.displayMessage_ = getDefaultInstance().getDisplayMessage();
        }

        /* access modifiers changed from: private */
        public void clearErrorCode() {
            this.errorCode_ = getDefaultInstance().getErrorCode();
        }

        /* access modifiers changed from: private */
        public void clearErrorMessage() {
            this.errorMessage_ = getDefaultInstance().getErrorMessage();
        }

        /* access modifiers changed from: private */
        public void clearErrorType() {
            this.errorType_ = getDefaultInstance().getErrorType();
        }

        /* access modifiers changed from: private */
        public void clearRequestId() {
            this.requestId_ = getDefaultInstance().getRequestId();
        }

        public static Error getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static Error parseDelimitedFrom(InputStream inputStream) {
            return (Error) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Error parseFrom(ByteBuffer byteBuffer) {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Error> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setDisplayMessage(String str) {
            str.getClass();
            this.displayMessage_ = str;
        }

        /* access modifiers changed from: private */
        public void setDisplayMessageBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.displayMessage_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setErrorCode(String str) {
            str.getClass();
            this.errorCode_ = str;
        }

        /* access modifiers changed from: private */
        public void setErrorCodeBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.errorCode_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setErrorMessage(String str) {
            str.getClass();
            this.errorMessage_ = str;
        }

        /* access modifiers changed from: private */
        public void setErrorMessageBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.errorMessage_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setErrorType(String str) {
            str.getClass();
            this.errorType_ = str;
        }

        /* access modifiers changed from: private */
        public void setErrorTypeBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.errorType_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setRequestId(String str) {
            str.getClass();
            this.requestId_ = str;
        }

        /* access modifiers changed from: private */
        public void setRequestIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.requestId_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (qe.f23204a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Error();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ", new Object[]{"errorType_", "errorCode_", "errorMessage_", "displayMessage_", "requestId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Error> parser = PARSER;
                    if (parser == null) {
                        synchronized (Error.class) {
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

        public String getDisplayMessage() {
            return this.displayMessage_;
        }

        public ByteString getDisplayMessageBytes() {
            return ByteString.copyFromUtf8(this.displayMessage_);
        }

        public String getErrorCode() {
            return this.errorCode_;
        }

        public ByteString getErrorCodeBytes() {
            return ByteString.copyFromUtf8(this.errorCode_);
        }

        public String getErrorMessage() {
            return this.errorMessage_;
        }

        public ByteString getErrorMessageBytes() {
            return ByteString.copyFromUtf8(this.errorMessage_);
        }

        public String getErrorType() {
            return this.errorType_;
        }

        public ByteString getErrorTypeBytes() {
            return ByteString.copyFromUtf8(this.errorType_);
        }

        public String getRequestId() {
            return this.requestId_;
        }

        public ByteString getRequestIdBytes() {
            return ByteString.copyFromUtf8(this.requestId_);
        }

        public static a newBuilder(Error error) {
            return (a) DEFAULT_INSTANCE.createBuilder(error);
        }

        public static Error parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Error) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Error parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Error parseFrom(ByteString byteString) {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Error parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Error parseFrom(byte[] bArr) {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Error parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Error parseFrom(InputStream inputStream) {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Error parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Error parseFrom(CodedInputStream codedInputStream) {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Error parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class Metadata extends GeneratedMessageLite<Metadata, b> implements MessageLiteOrBuilder {
        public static final int ACCOUNTS_FIELD_NUMBER = 4;
        public static final int ACCOUNT_FIELD_NUMBER = 5;
        public static final int ACCOUNT_ID_FIELD_NUMBER = 6;
        /* access modifiers changed from: private */
        public static final Metadata DEFAULT_INSTANCE;
        public static final int INSTITUTION_FIELD_NUMBER = 3;
        public static final int LINK_SESSION_ID_FIELD_NUMBER = 2;
        private static volatile Parser<Metadata> PARSER = null;
        public static final int REQUEST_ID_FIELD_NUMBER = 8;
        public static final int STATUS_FIELD_NUMBER = 1;
        public static final int TRANSFER_STATUS_FIELD_NUMBER = 7;
        public static final int WALLET_FIELD_NUMBER = 9;
        private String accountId_ = "";
        private Account account_;
        private Internal.ProtobufList<Account> accounts_ = GeneratedMessageLite.emptyProtobufList();
        private Institution institution_;
        private String linkSessionId_ = "";
        private String requestId_ = "";
        private String status_ = "";
        private String transferStatus_ = "";
        private Wallet wallet_;

        public static final class Account extends GeneratedMessageLite<Account, a> implements a {
            public static final int CLASS_TYPE_FIELD_NUMBER = 7;
            /* access modifiers changed from: private */
            public static final Account DEFAULT_INSTANCE;
            public static final int ID_FIELD_NUMBER = 1;
            public static final int MASK_FIELD_NUMBER = 3;
            public static final int NAME_FIELD_NUMBER = 2;
            private static volatile Parser<Account> PARSER = null;
            public static final int SUBTYPE_FIELD_NUMBER = 5;
            public static final int TYPE_FIELD_NUMBER = 4;
            public static final int VERIFICATION_STATUS_FIELD_NUMBER = 6;
            private String classType_ = "";
            private String id_ = "";
            private String mask_ = "";
            private String name_ = "";
            private String subtype_ = "";
            private String type_ = "";
            private String verificationStatus_ = "";

            public static final class a extends GeneratedMessageLite.Builder<Account, a> implements a {
                public a() {
                    super(Account.DEFAULT_INSTANCE);
                }
            }

            static {
                Account account = new Account();
                DEFAULT_INSTANCE = account;
                GeneratedMessageLite.registerDefaultInstance(Account.class, account);
            }

            private Account() {
            }

            /* access modifiers changed from: private */
            public void clearClassType() {
                this.classType_ = getDefaultInstance().getClassType();
            }

            /* access modifiers changed from: private */
            public void clearId() {
                this.id_ = getDefaultInstance().getId();
            }

            /* access modifiers changed from: private */
            public void clearMask() {
                this.mask_ = getDefaultInstance().getMask();
            }

            /* access modifiers changed from: private */
            public void clearName() {
                this.name_ = getDefaultInstance().getName();
            }

            /* access modifiers changed from: private */
            public void clearSubtype() {
                this.subtype_ = getDefaultInstance().getSubtype();
            }

            /* access modifiers changed from: private */
            public void clearType() {
                this.type_ = getDefaultInstance().getType();
            }

            /* access modifiers changed from: private */
            public void clearVerificationStatus() {
                this.verificationStatus_ = getDefaultInstance().getVerificationStatus();
            }

            public static Account getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static Account parseDelimitedFrom(InputStream inputStream) {
                return (Account) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Account parseFrom(ByteBuffer byteBuffer) {
                return (Account) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Account> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setClassType(String str) {
                str.getClass();
                this.classType_ = str;
            }

            /* access modifiers changed from: private */
            public void setClassTypeBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.classType_ = byteString.toStringUtf8();
            }

            /* access modifiers changed from: private */
            public void setId(String str) {
                str.getClass();
                this.id_ = str;
            }

            /* access modifiers changed from: private */
            public void setIdBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.id_ = byteString.toStringUtf8();
            }

            /* access modifiers changed from: private */
            public void setMask(String str) {
                str.getClass();
                this.mask_ = str;
            }

            /* access modifiers changed from: private */
            public void setMaskBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.mask_ = byteString.toStringUtf8();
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

            /* access modifiers changed from: private */
            public void setSubtype(String str) {
                str.getClass();
                this.subtype_ = str;
            }

            /* access modifiers changed from: private */
            public void setSubtypeBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.subtype_ = byteString.toStringUtf8();
            }

            /* access modifiers changed from: private */
            public void setType(String str) {
                str.getClass();
                this.type_ = str;
            }

            /* access modifiers changed from: private */
            public void setTypeBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.type_ = byteString.toStringUtf8();
            }

            /* access modifiers changed from: private */
            public void setVerificationStatus(String str) {
                str.getClass();
                this.verificationStatus_ = str;
            }

            /* access modifiers changed from: private */
            public void setVerificationStatusBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.verificationStatus_ = byteString.toStringUtf8();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (qe.f23204a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Account();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ", new Object[]{"id_", "name_", "mask_", "type_", "subtype_", "verificationStatus_", "classType_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Account> parser = PARSER;
                        if (parser == null) {
                            synchronized (Account.class) {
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

            public String getClassType() {
                return this.classType_;
            }

            public ByteString getClassTypeBytes() {
                return ByteString.copyFromUtf8(this.classType_);
            }

            public String getId() {
                return this.id_;
            }

            public ByteString getIdBytes() {
                return ByteString.copyFromUtf8(this.id_);
            }

            public String getMask() {
                return this.mask_;
            }

            public ByteString getMaskBytes() {
                return ByteString.copyFromUtf8(this.mask_);
            }

            public String getName() {
                return this.name_;
            }

            public ByteString getNameBytes() {
                return ByteString.copyFromUtf8(this.name_);
            }

            public String getSubtype() {
                return this.subtype_;
            }

            public ByteString getSubtypeBytes() {
                return ByteString.copyFromUtf8(this.subtype_);
            }

            public String getType() {
                return this.type_;
            }

            public ByteString getTypeBytes() {
                return ByteString.copyFromUtf8(this.type_);
            }

            public String getVerificationStatus() {
                return this.verificationStatus_;
            }

            public ByteString getVerificationStatusBytes() {
                return ByteString.copyFromUtf8(this.verificationStatus_);
            }

            public static a newBuilder(Account account) {
                return (a) DEFAULT_INSTANCE.createBuilder(account);
            }

            public static Account parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Account) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Account parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (Account) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Account parseFrom(ByteString byteString) {
                return (Account) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Account parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (Account) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Account parseFrom(byte[] bArr) {
                return (Account) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Account parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (Account) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Account parseFrom(InputStream inputStream) {
                return (Account) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Account parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Account) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Account parseFrom(CodedInputStream codedInputStream) {
                return (Account) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Account parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Account) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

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
                switch (qe.f23204a[methodToInvoke.ordinal()]) {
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

        public static final class Wallet extends GeneratedMessageLite<Wallet, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final Wallet DEFAULT_INSTANCE;
            public static final int NAME_FIELD_NUMBER = 1;
            private static volatile Parser<Wallet> PARSER;
            private String name_ = "";

            public static final class a extends GeneratedMessageLite.Builder<Wallet, a> implements MessageLiteOrBuilder {
                public a() {
                    super(Wallet.DEFAULT_INSTANCE);
                }
            }

            static {
                Wallet wallet = new Wallet();
                DEFAULT_INSTANCE = wallet;
                GeneratedMessageLite.registerDefaultInstance(Wallet.class, wallet);
            }

            private Wallet() {
            }

            /* access modifiers changed from: private */
            public void clearName() {
                this.name_ = getDefaultInstance().getName();
            }

            public static Wallet getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static Wallet parseDelimitedFrom(InputStream inputStream) {
                return (Wallet) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Wallet parseFrom(ByteBuffer byteBuffer) {
                return (Wallet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Wallet> parser() {
                return DEFAULT_INSTANCE.getParserForType();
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
                switch (qe.f23204a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Wallet();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"name_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Wallet> parser = PARSER;
                        if (parser == null) {
                            synchronized (Wallet.class) {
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

            public String getName() {
                return this.name_;
            }

            public ByteString getNameBytes() {
                return ByteString.copyFromUtf8(this.name_);
            }

            public static a newBuilder(Wallet wallet) {
                return (a) DEFAULT_INSTANCE.createBuilder(wallet);
            }

            public static Wallet parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Wallet) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Wallet parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (Wallet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Wallet parseFrom(ByteString byteString) {
                return (Wallet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Wallet parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (Wallet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Wallet parseFrom(byte[] bArr) {
                return (Wallet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Wallet parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (Wallet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Wallet parseFrom(InputStream inputStream) {
                return (Wallet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Wallet parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Wallet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Wallet parseFrom(CodedInputStream codedInputStream) {
                return (Wallet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Wallet parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Wallet) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public interface a extends MessageLiteOrBuilder {
        }

        public static final class b extends GeneratedMessageLite.Builder<Metadata, b> implements MessageLiteOrBuilder {
            public b() {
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
        public void addAccounts(Account account) {
            account.getClass();
            ensureAccountsIsMutable();
            this.accounts_.add(account);
        }

        /* access modifiers changed from: private */
        public void addAllAccounts(Iterable<? extends Account> iterable) {
            ensureAccountsIsMutable();
            AbstractMessageLite.addAll(iterable, this.accounts_);
        }

        /* access modifiers changed from: private */
        public void clearAccount() {
            this.account_ = null;
        }

        /* access modifiers changed from: private */
        public void clearAccountId() {
            this.accountId_ = getDefaultInstance().getAccountId();
        }

        /* access modifiers changed from: private */
        public void clearAccounts() {
            this.accounts_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* access modifiers changed from: private */
        public void clearInstitution() {
            this.institution_ = null;
        }

        /* access modifiers changed from: private */
        public void clearLinkSessionId() {
            this.linkSessionId_ = getDefaultInstance().getLinkSessionId();
        }

        /* access modifiers changed from: private */
        public void clearRequestId() {
            this.requestId_ = getDefaultInstance().getRequestId();
        }

        /* access modifiers changed from: private */
        public void clearStatus() {
            this.status_ = getDefaultInstance().getStatus();
        }

        /* access modifiers changed from: private */
        public void clearTransferStatus() {
            this.transferStatus_ = getDefaultInstance().getTransferStatus();
        }

        /* access modifiers changed from: private */
        public void clearWallet() {
            this.wallet_ = null;
        }

        private void ensureAccountsIsMutable() {
            Internal.ProtobufList<Account> protobufList = this.accounts_;
            if (!protobufList.isModifiable()) {
                this.accounts_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        public static Metadata getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeAccount(Account account) {
            account.getClass();
            Account account2 = this.account_;
            if (account2 == null || account2 == Account.getDefaultInstance()) {
                this.account_ = account;
            } else {
                this.account_ = (Account) ((Account.a) Account.newBuilder(this.account_).mergeFrom(account)).buildPartial();
            }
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

        /* access modifiers changed from: private */
        public void mergeWallet(Wallet wallet) {
            wallet.getClass();
            Wallet wallet2 = this.wallet_;
            if (wallet2 == null || wallet2 == Wallet.getDefaultInstance()) {
                this.wallet_ = wallet;
            } else {
                this.wallet_ = (Wallet) ((Wallet.a) Wallet.newBuilder(this.wallet_).mergeFrom(wallet)).buildPartial();
            }
        }

        public static b newBuilder() {
            return (b) DEFAULT_INSTANCE.createBuilder();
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
        public void removeAccounts(int i10) {
            ensureAccountsIsMutable();
            this.accounts_.remove(i10);
        }

        /* access modifiers changed from: private */
        public void setAccount(Account account) {
            account.getClass();
            this.account_ = account;
        }

        /* access modifiers changed from: private */
        public void setAccountId(String str) {
            str.getClass();
            this.accountId_ = str;
        }

        /* access modifiers changed from: private */
        public void setAccountIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.accountId_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setAccounts(int i10, Account account) {
            account.getClass();
            ensureAccountsIsMutable();
            this.accounts_.set(i10, account);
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

        /* access modifiers changed from: private */
        public void setRequestId(String str) {
            str.getClass();
            this.requestId_ = str;
        }

        /* access modifiers changed from: private */
        public void setRequestIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.requestId_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setStatus(String str) {
            str.getClass();
            this.status_ = str;
        }

        /* access modifiers changed from: private */
        public void setStatusBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.status_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setTransferStatus(String str) {
            str.getClass();
            this.transferStatus_ = str;
        }

        /* access modifiers changed from: private */
        public void setTransferStatusBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.transferStatus_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setWallet(Wallet wallet) {
            wallet.getClass();
            this.wallet_ = wallet;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (qe.f23204a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Metadata();
                case 2:
                    return new b();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\t\t\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\t\u0004\u001b\u0005\t\u0006Ȉ\u0007Ȉ\bȈ\t\t", new Object[]{"status_", "linkSessionId_", "institution_", "accounts_", Account.class, "account_", "accountId_", "transferStatus_", "requestId_", "wallet_"});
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

        public Account getAccount() {
            Account account = this.account_;
            return account == null ? Account.getDefaultInstance() : account;
        }

        public String getAccountId() {
            return this.accountId_;
        }

        public ByteString getAccountIdBytes() {
            return ByteString.copyFromUtf8(this.accountId_);
        }

        public Account getAccounts(int i10) {
            return this.accounts_.get(i10);
        }

        public int getAccountsCount() {
            return this.accounts_.size();
        }

        public List<Account> getAccountsList() {
            return this.accounts_;
        }

        public a getAccountsOrBuilder(int i10) {
            return this.accounts_.get(i10);
        }

        public List<? extends a> getAccountsOrBuilderList() {
            return this.accounts_;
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

        public String getRequestId() {
            return this.requestId_;
        }

        public ByteString getRequestIdBytes() {
            return ByteString.copyFromUtf8(this.requestId_);
        }

        public String getStatus() {
            return this.status_;
        }

        public ByteString getStatusBytes() {
            return ByteString.copyFromUtf8(this.status_);
        }

        public String getTransferStatus() {
            return this.transferStatus_;
        }

        public ByteString getTransferStatusBytes() {
            return ByteString.copyFromUtf8(this.transferStatus_);
        }

        public Wallet getWallet() {
            Wallet wallet = this.wallet_;
            return wallet == null ? Wallet.getDefaultInstance() : wallet;
        }

        public boolean hasAccount() {
            return this.account_ != null;
        }

        public boolean hasInstitution() {
            return this.institution_ != null;
        }

        public boolean hasWallet() {
            return this.wallet_ != null;
        }

        public static b newBuilder(Metadata metadata) {
            return (b) DEFAULT_INSTANCE.createBuilder(metadata);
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

        /* access modifiers changed from: private */
        public void addAccounts(int i10, Account account) {
            account.getClass();
            ensureAccountsIsMutable();
            this.accounts_.add(i10, account);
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

    public static final class a extends GeneratedMessageLite.Builder<SdkResult$SDKResult, a> implements MessageLiteOrBuilder {
        public a() {
            super(SdkResult$SDKResult.DEFAULT_INSTANCE);
        }
    }

    public enum b implements Internal.EnumLite {
        SDK_RESULT_CALLBACK_UNKNOWN(0),
        SDK_RESULT_CALLBACK_SUCCESS(1),
        SDK_RESULT_CALLBACK_ERROR(2),
        SDK_RESULT_CALLBACK_HTA_REDIRECT(3),
        UNRECOGNIZED(-1);
        
        public static final int SDK_RESULT_CALLBACK_ERROR_VALUE = 2;
        public static final int SDK_RESULT_CALLBACK_HTA_REDIRECT_VALUE = 3;
        public static final int SDK_RESULT_CALLBACK_SUCCESS_VALUE = 1;
        public static final int SDK_RESULT_CALLBACK_UNKNOWN_VALUE = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final Internal.EnumLiteMap<b> f21941b = null;

        /* renamed from: a  reason: collision with root package name */
        public final int f21943a;

        public class a implements Internal.EnumLiteMap<b> {
            public Internal.EnumLite findValueByNumber(int i10) {
                return b.forNumber(i10);
            }
        }

        /* renamed from: com.plaid.internal.core.protos.link.workflow.primitives.SdkResult$SDKResult$b$b  reason: collision with other inner class name */
        public static final class C0324b implements Internal.EnumVerifier {

            /* renamed from: a  reason: collision with root package name */
            public static final Internal.EnumVerifier f21944a = null;

            static {
                f21944a = new C0324b();
            }

            public boolean isInRange(int i10) {
                return b.forNumber(i10) != null;
            }
        }

        /* access modifiers changed from: public */
        static {
            f21941b = new a();
        }

        /* access modifiers changed from: public */
        b(int i10) {
            this.f21943a = i10;
        }

        public static b forNumber(int i10) {
            if (i10 == 0) {
                return SDK_RESULT_CALLBACK_UNKNOWN;
            }
            if (i10 == 1) {
                return SDK_RESULT_CALLBACK_SUCCESS;
            }
            if (i10 == 2) {
                return SDK_RESULT_CALLBACK_ERROR;
            }
            if (i10 != 3) {
                return null;
            }
            return SDK_RESULT_CALLBACK_HTA_REDIRECT;
        }

        public static Internal.EnumLiteMap<b> internalGetValueMap() {
            return f21941b;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return C0324b.f21944a;
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f21943a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static b valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        SdkResult$SDKResult sdkResult$SDKResult = new SdkResult$SDKResult();
        DEFAULT_INSTANCE = sdkResult$SDKResult;
        GeneratedMessageLite.registerDefaultInstance(SdkResult$SDKResult.class, sdkResult$SDKResult);
    }

    private SdkResult$SDKResult() {
    }

    /* access modifiers changed from: private */
    public void clearCallback() {
        this.callback_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearError() {
        this.error_ = null;
    }

    /* access modifiers changed from: private */
    public void clearMetadata() {
        this.metadata_ = null;
    }

    /* access modifiers changed from: private */
    public void clearPublicToken() {
        this.publicToken_ = getDefaultInstance().getPublicToken();
    }

    public static SdkResult$SDKResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeError(Error error) {
        error.getClass();
        Error error2 = this.error_;
        if (error2 == null || error2 == Error.getDefaultInstance()) {
            this.error_ = error;
        } else {
            this.error_ = (Error) ((Error.a) Error.newBuilder(this.error_).mergeFrom(error)).buildPartial();
        }
    }

    /* access modifiers changed from: private */
    public void mergeMetadata(Metadata metadata) {
        metadata.getClass();
        Metadata metadata2 = this.metadata_;
        if (metadata2 == null || metadata2 == Metadata.getDefaultInstance()) {
            this.metadata_ = metadata;
        } else {
            this.metadata_ = (Metadata) ((Metadata.b) Metadata.newBuilder(this.metadata_).mergeFrom(metadata)).buildPartial();
        }
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static SdkResult$SDKResult parseDelimitedFrom(InputStream inputStream) {
        return (SdkResult$SDKResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SdkResult$SDKResult parseFrom(ByteBuffer byteBuffer) {
        return (SdkResult$SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<SdkResult$SDKResult> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setCallback(b bVar) {
        this.callback_ = bVar.getNumber();
    }

    /* access modifiers changed from: private */
    public void setCallbackValue(int i10) {
        this.callback_ = i10;
    }

    /* access modifiers changed from: private */
    public void setError(Error error) {
        error.getClass();
        this.error_ = error;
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
        switch (qe.f23204a[methodToInvoke.ordinal()]) {
            case 1:
                return new SdkResult$SDKResult();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\t\u0004\t", new Object[]{"callback_", "publicToken_", "error_", "metadata_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SdkResult$SDKResult> parser = PARSER;
                if (parser == null) {
                    synchronized (SdkResult$SDKResult.class) {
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

    public b getCallback() {
        b forNumber = b.forNumber(this.callback_);
        if (forNumber == null) {
            return b.UNRECOGNIZED;
        }
        return forNumber;
    }

    public int getCallbackValue() {
        return this.callback_;
    }

    public Error getError() {
        Error error = this.error_;
        return error == null ? Error.getDefaultInstance() : error;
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

    public boolean hasError() {
        return this.error_ != null;
    }

    public boolean hasMetadata() {
        return this.metadata_ != null;
    }

    public static a newBuilder(SdkResult$SDKResult sdkResult$SDKResult) {
        return (a) DEFAULT_INSTANCE.createBuilder(sdkResult$SDKResult);
    }

    public static SdkResult$SDKResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (SdkResult$SDKResult) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SdkResult$SDKResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (SdkResult$SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SdkResult$SDKResult parseFrom(ByteString byteString) {
        return (SdkResult$SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static SdkResult$SDKResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (SdkResult$SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SdkResult$SDKResult parseFrom(byte[] bArr) {
        return (SdkResult$SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SdkResult$SDKResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (SdkResult$SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SdkResult$SDKResult parseFrom(InputStream inputStream) {
        return (SdkResult$SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SdkResult$SDKResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (SdkResult$SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SdkResult$SDKResult parseFrom(CodedInputStream codedInputStream) {
        return (SdkResult$SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SdkResult$SDKResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (SdkResult$SDKResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

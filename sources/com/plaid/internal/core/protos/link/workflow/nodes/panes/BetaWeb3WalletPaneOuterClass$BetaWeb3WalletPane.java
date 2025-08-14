package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import com.plaid.internal.a0;
import com.plaid.internal.core.protos.link.workflow.primitives.Web3WalletDataOuterClass$Web3WalletData;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane extends GeneratedMessageLite<BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane DEFAULT_INSTANCE;
    private static volatile Parser<BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane> PARSER;

    public static final class Actions extends GeneratedMessageLite<Actions, b> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Actions DEFAULT_INSTANCE;
        public static final int EXIT_FIELD_NUMBER = 1;
        private static volatile Parser<Actions> PARSER = null;
        public static final int PROVIDER_CONNECTED_FIELD_NUMBER = 2;
        public static final int SUBMIT_FIELD_NUMBER = 3;
        private int actionCase_ = 0;
        private Object action_;

        public static final class ExitAction extends GeneratedMessageLite<ExitAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final ExitAction DEFAULT_INSTANCE;
            private static volatile Parser<ExitAction> PARSER;

            public static final class a extends GeneratedMessageLite.Builder<ExitAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(ExitAction.DEFAULT_INSTANCE);
                }
            }

            static {
                ExitAction exitAction = new ExitAction();
                DEFAULT_INSTANCE = exitAction;
                GeneratedMessageLite.registerDefaultInstance(ExitAction.class, exitAction);
            }

            private ExitAction() {
            }

            public static ExitAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static ExitAction parseDelimitedFrom(InputStream inputStream) {
                return (ExitAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ExitAction parseFrom(ByteBuffer byteBuffer) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ExitAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a0.f21448a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ExitAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ExitAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (ExitAction.class) {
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

            public static a newBuilder(ExitAction exitAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(exitAction);
            }

            public static ExitAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ExitAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ExitAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ExitAction parseFrom(ByteString byteString) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ExitAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ExitAction parseFrom(byte[] bArr) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ExitAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ExitAction parseFrom(InputStream inputStream) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ExitAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ExitAction parseFrom(CodedInputStream codedInputStream) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ExitAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ExitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class ProviderConnectedAction extends GeneratedMessageLite<ProviderConnectedAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final ProviderConnectedAction DEFAULT_INSTANCE;
            private static volatile Parser<ProviderConnectedAction> PARSER;

            public static final class a extends GeneratedMessageLite.Builder<ProviderConnectedAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(ProviderConnectedAction.DEFAULT_INSTANCE);
                }
            }

            static {
                ProviderConnectedAction providerConnectedAction = new ProviderConnectedAction();
                DEFAULT_INSTANCE = providerConnectedAction;
                GeneratedMessageLite.registerDefaultInstance(ProviderConnectedAction.class, providerConnectedAction);
            }

            private ProviderConnectedAction() {
            }

            public static ProviderConnectedAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static ProviderConnectedAction parseDelimitedFrom(InputStream inputStream) {
                return (ProviderConnectedAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ProviderConnectedAction parseFrom(ByteBuffer byteBuffer) {
                return (ProviderConnectedAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ProviderConnectedAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a0.f21448a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ProviderConnectedAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ProviderConnectedAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (ProviderConnectedAction.class) {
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

            public static a newBuilder(ProviderConnectedAction providerConnectedAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(providerConnectedAction);
            }

            public static ProviderConnectedAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ProviderConnectedAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ProviderConnectedAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (ProviderConnectedAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ProviderConnectedAction parseFrom(ByteString byteString) {
                return (ProviderConnectedAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ProviderConnectedAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (ProviderConnectedAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ProviderConnectedAction parseFrom(byte[] bArr) {
                return (ProviderConnectedAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ProviderConnectedAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (ProviderConnectedAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ProviderConnectedAction parseFrom(InputStream inputStream) {
                return (ProviderConnectedAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ProviderConnectedAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ProviderConnectedAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ProviderConnectedAction parseFrom(CodedInputStream codedInputStream) {
                return (ProviderConnectedAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ProviderConnectedAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ProviderConnectedAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class SubmitAction extends GeneratedMessageLite<SubmitAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final SubmitAction DEFAULT_INSTANCE;
            private static volatile Parser<SubmitAction> PARSER = null;
            public static final int PROVIDER_CONNECTION_DATA_FIELD_NUMBER = 2;
            public static final int RESPONSES_FIELD_NUMBER = 1;
            private ProviderConnectionData providerConnectionData_;
            private Internal.ProtobufList<Response> responses_ = GeneratedMessageLite.emptyProtobufList();

            public static final class ProviderConnectionData extends GeneratedMessageLite<ProviderConnectionData, a> implements MessageLiteOrBuilder {
                /* access modifiers changed from: private */
                public static final ProviderConnectionData DEFAULT_INSTANCE;
                private static volatile Parser<ProviderConnectionData> PARSER = null;
                public static final int WALLET_BRAND_NAME_FROM_CONNECTION_FIELD_NUMBER = 1;
                private String walletBrandNameFromConnection_ = "";

                public static final class a extends GeneratedMessageLite.Builder<ProviderConnectionData, a> implements MessageLiteOrBuilder {
                    public a() {
                        super(ProviderConnectionData.DEFAULT_INSTANCE);
                    }
                }

                static {
                    ProviderConnectionData providerConnectionData = new ProviderConnectionData();
                    DEFAULT_INSTANCE = providerConnectionData;
                    GeneratedMessageLite.registerDefaultInstance(ProviderConnectionData.class, providerConnectionData);
                }

                private ProviderConnectionData() {
                }

                /* access modifiers changed from: private */
                public void clearWalletBrandNameFromConnection() {
                    this.walletBrandNameFromConnection_ = getDefaultInstance().getWalletBrandNameFromConnection();
                }

                public static ProviderConnectionData getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static a newBuilder() {
                    return (a) DEFAULT_INSTANCE.createBuilder();
                }

                public static ProviderConnectionData parseDelimitedFrom(InputStream inputStream) {
                    return (ProviderConnectionData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static ProviderConnectionData parseFrom(ByteBuffer byteBuffer) {
                    return (ProviderConnectionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<ProviderConnectionData> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* access modifiers changed from: private */
                public void setWalletBrandNameFromConnection(String str) {
                    str.getClass();
                    this.walletBrandNameFromConnection_ = str;
                }

                /* access modifiers changed from: private */
                public void setWalletBrandNameFromConnectionBytes(ByteString byteString) {
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.walletBrandNameFromConnection_ = byteString.toStringUtf8();
                }

                public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a0.f21448a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new ProviderConnectionData();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"walletBrandNameFromConnection_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<ProviderConnectionData> parser = PARSER;
                            if (parser == null) {
                                synchronized (ProviderConnectionData.class) {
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

                public String getWalletBrandNameFromConnection() {
                    return this.walletBrandNameFromConnection_;
                }

                public ByteString getWalletBrandNameFromConnectionBytes() {
                    return ByteString.copyFromUtf8(this.walletBrandNameFromConnection_);
                }

                public static a newBuilder(ProviderConnectionData providerConnectionData) {
                    return (a) DEFAULT_INSTANCE.createBuilder(providerConnectionData);
                }

                public static ProviderConnectionData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (ProviderConnectionData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static ProviderConnectionData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                    return (ProviderConnectionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static ProviderConnectionData parseFrom(ByteString byteString) {
                    return (ProviderConnectionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static ProviderConnectionData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                    return (ProviderConnectionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static ProviderConnectionData parseFrom(byte[] bArr) {
                    return (ProviderConnectionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static ProviderConnectionData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                    return (ProviderConnectionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static ProviderConnectionData parseFrom(InputStream inputStream) {
                    return (ProviderConnectionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static ProviderConnectionData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (ProviderConnectionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static ProviderConnectionData parseFrom(CodedInputStream codedInputStream) {
                    return (ProviderConnectionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static ProviderConnectionData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (ProviderConnectionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public static final class Response extends GeneratedMessageLite<Response, a> implements b {
                public static final int ADDRESS_FIELD_NUMBER = 2;
                public static final int CHAIN_ID_FIELD_NUMBER = 1;
                /* access modifiers changed from: private */
                public static final Response DEFAULT_INSTANCE;
                private static volatile Parser<Response> PARSER;
                private String address_ = "";
                private String chainId_ = "";

                public static final class a extends GeneratedMessageLite.Builder<Response, a> implements b {
                    public a() {
                        super(Response.DEFAULT_INSTANCE);
                    }
                }

                static {
                    Response response = new Response();
                    DEFAULT_INSTANCE = response;
                    GeneratedMessageLite.registerDefaultInstance(Response.class, response);
                }

                private Response() {
                }

                /* access modifiers changed from: private */
                public void clearAddress() {
                    this.address_ = getDefaultInstance().getAddress();
                }

                /* access modifiers changed from: private */
                public void clearChainId() {
                    this.chainId_ = getDefaultInstance().getChainId();
                }

                public static Response getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static a newBuilder() {
                    return (a) DEFAULT_INSTANCE.createBuilder();
                }

                public static Response parseDelimitedFrom(InputStream inputStream) {
                    return (Response) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Response parseFrom(ByteBuffer byteBuffer) {
                    return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<Response> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* access modifiers changed from: private */
                public void setAddress(String str) {
                    str.getClass();
                    this.address_ = str;
                }

                /* access modifiers changed from: private */
                public void setAddressBytes(ByteString byteString) {
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.address_ = byteString.toStringUtf8();
                }

                /* access modifiers changed from: private */
                public void setChainId(String str) {
                    str.getClass();
                    this.chainId_ = str;
                }

                /* access modifiers changed from: private */
                public void setChainIdBytes(ByteString byteString) {
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.chainId_ = byteString.toStringUtf8();
                }

                public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a0.f21448a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new Response();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"chainId_", "address_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<Response> parser = PARSER;
                            if (parser == null) {
                                synchronized (Response.class) {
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

                public String getAddress() {
                    return this.address_;
                }

                public ByteString getAddressBytes() {
                    return ByteString.copyFromUtf8(this.address_);
                }

                public String getChainId() {
                    return this.chainId_;
                }

                public ByteString getChainIdBytes() {
                    return ByteString.copyFromUtf8(this.chainId_);
                }

                public static a newBuilder(Response response) {
                    return (a) DEFAULT_INSTANCE.createBuilder(response);
                }

                public static Response parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (Response) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Response parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                    return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static Response parseFrom(ByteString byteString) {
                    return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static Response parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                    return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static Response parseFrom(byte[] bArr) {
                    return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static Response parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                    return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static Response parseFrom(InputStream inputStream) {
                    return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static Response parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static Response parseFrom(CodedInputStream codedInputStream) {
                    return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static Response parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public static final class a extends GeneratedMessageLite.Builder<SubmitAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(SubmitAction.DEFAULT_INSTANCE);
                }
            }

            public interface b extends MessageLiteOrBuilder {
            }

            static {
                SubmitAction submitAction = new SubmitAction();
                DEFAULT_INSTANCE = submitAction;
                GeneratedMessageLite.registerDefaultInstance(SubmitAction.class, submitAction);
            }

            private SubmitAction() {
            }

            /* access modifiers changed from: private */
            public void addAllResponses(Iterable<? extends Response> iterable) {
                ensureResponsesIsMutable();
                AbstractMessageLite.addAll(iterable, this.responses_);
            }

            /* access modifiers changed from: private */
            public void addResponses(Response response) {
                response.getClass();
                ensureResponsesIsMutable();
                this.responses_.add(response);
            }

            /* access modifiers changed from: private */
            public void clearProviderConnectionData() {
                this.providerConnectionData_ = null;
            }

            /* access modifiers changed from: private */
            public void clearResponses() {
                this.responses_ = GeneratedMessageLite.emptyProtobufList();
            }

            private void ensureResponsesIsMutable() {
                Internal.ProtobufList<Response> protobufList = this.responses_;
                if (!protobufList.isModifiable()) {
                    this.responses_ = GeneratedMessageLite.mutableCopy(protobufList);
                }
            }

            public static SubmitAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* access modifiers changed from: private */
            public void mergeProviderConnectionData(ProviderConnectionData providerConnectionData) {
                providerConnectionData.getClass();
                ProviderConnectionData providerConnectionData2 = this.providerConnectionData_;
                if (providerConnectionData2 == null || providerConnectionData2 == ProviderConnectionData.getDefaultInstance()) {
                    this.providerConnectionData_ = providerConnectionData;
                } else {
                    this.providerConnectionData_ = (ProviderConnectionData) ((ProviderConnectionData.a) ProviderConnectionData.newBuilder(this.providerConnectionData_).mergeFrom(providerConnectionData)).buildPartial();
                }
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static SubmitAction parseDelimitedFrom(InputStream inputStream) {
                return (SubmitAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SubmitAction parseFrom(ByteBuffer byteBuffer) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<SubmitAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void removeResponses(int i10) {
                ensureResponsesIsMutable();
                this.responses_.remove(i10);
            }

            /* access modifiers changed from: private */
            public void setProviderConnectionData(ProviderConnectionData providerConnectionData) {
                providerConnectionData.getClass();
                this.providerConnectionData_ = providerConnectionData;
            }

            /* access modifiers changed from: private */
            public void setResponses(int i10, Response response) {
                response.getClass();
                ensureResponsesIsMutable();
                this.responses_.set(i10, response);
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a0.f21448a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new SubmitAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\t", new Object[]{"responses_", Response.class, "providerConnectionData_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<SubmitAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (SubmitAction.class) {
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

            public ProviderConnectionData getProviderConnectionData() {
                ProviderConnectionData providerConnectionData = this.providerConnectionData_;
                return providerConnectionData == null ? ProviderConnectionData.getDefaultInstance() : providerConnectionData;
            }

            public Response getResponses(int i10) {
                return this.responses_.get(i10);
            }

            public int getResponsesCount() {
                return this.responses_.size();
            }

            public List<Response> getResponsesList() {
                return this.responses_;
            }

            public b getResponsesOrBuilder(int i10) {
                return this.responses_.get(i10);
            }

            public List<? extends b> getResponsesOrBuilderList() {
                return this.responses_;
            }

            public boolean hasProviderConnectionData() {
                return this.providerConnectionData_ != null;
            }

            public static a newBuilder(SubmitAction submitAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(submitAction);
            }

            public static SubmitAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SubmitAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SubmitAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static SubmitAction parseFrom(ByteString byteString) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            /* access modifiers changed from: private */
            public void addResponses(int i10, Response response) {
                response.getClass();
                ensureResponsesIsMutable();
                this.responses_.add(i10, response);
            }

            public static SubmitAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static SubmitAction parseFrom(byte[] bArr) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static SubmitAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static SubmitAction parseFrom(InputStream inputStream) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SubmitAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SubmitAction parseFrom(CodedInputStream codedInputStream) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static SubmitAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SubmitAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public enum a {
            EXIT(1),
            PROVIDER_CONNECTED(2),
            SUBMIT(3),
            ACTION_NOT_SET(0);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f21760a;

            /* access modifiers changed from: public */
            a(int i10) {
                this.f21760a = i10;
            }

            public static a forNumber(int i10) {
                if (i10 == 0) {
                    return ACTION_NOT_SET;
                }
                if (i10 == 1) {
                    return EXIT;
                }
                if (i10 == 2) {
                    return PROVIDER_CONNECTED;
                }
                if (i10 != 3) {
                    return null;
                }
                return SUBMIT;
            }

            public int getNumber() {
                return this.f21760a;
            }

            @Deprecated
            public static a valueOf(int i10) {
                return forNumber(i10);
            }
        }

        public static final class b extends GeneratedMessageLite.Builder<Actions, b> implements MessageLiteOrBuilder {
            public b() {
                super(Actions.DEFAULT_INSTANCE);
            }
        }

        static {
            Actions actions = new Actions();
            DEFAULT_INSTANCE = actions;
            GeneratedMessageLite.registerDefaultInstance(Actions.class, actions);
        }

        private Actions() {
        }

        /* access modifiers changed from: private */
        public void clearAction() {
            this.actionCase_ = 0;
            this.action_ = null;
        }

        /* access modifiers changed from: private */
        public void clearExit() {
            if (this.actionCase_ == 1) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearProviderConnected() {
            if (this.actionCase_ == 2) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearSubmit() {
            if (this.actionCase_ == 3) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        public static Actions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeExit(ExitAction exitAction) {
            exitAction.getClass();
            if (this.actionCase_ != 1 || this.action_ == ExitAction.getDefaultInstance()) {
                this.action_ = exitAction;
            } else {
                this.action_ = ((ExitAction.a) ExitAction.newBuilder((ExitAction) this.action_).mergeFrom(exitAction)).buildPartial();
            }
            this.actionCase_ = 1;
        }

        /* access modifiers changed from: private */
        public void mergeProviderConnected(ProviderConnectedAction providerConnectedAction) {
            providerConnectedAction.getClass();
            if (this.actionCase_ != 2 || this.action_ == ProviderConnectedAction.getDefaultInstance()) {
                this.action_ = providerConnectedAction;
            } else {
                this.action_ = ((ProviderConnectedAction.a) ProviderConnectedAction.newBuilder((ProviderConnectedAction) this.action_).mergeFrom(providerConnectedAction)).buildPartial();
            }
            this.actionCase_ = 2;
        }

        /* access modifiers changed from: private */
        public void mergeSubmit(SubmitAction submitAction) {
            submitAction.getClass();
            if (this.actionCase_ != 3 || this.action_ == SubmitAction.getDefaultInstance()) {
                this.action_ = submitAction;
            } else {
                this.action_ = ((SubmitAction.a) SubmitAction.newBuilder((SubmitAction) this.action_).mergeFrom(submitAction)).buildPartial();
            }
            this.actionCase_ = 3;
        }

        public static b newBuilder() {
            return (b) DEFAULT_INSTANCE.createBuilder();
        }

        public static Actions parseDelimitedFrom(InputStream inputStream) {
            return (Actions) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Actions parseFrom(ByteBuffer byteBuffer) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Actions> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setExit(ExitAction exitAction) {
            exitAction.getClass();
            this.action_ = exitAction;
            this.actionCase_ = 1;
        }

        /* access modifiers changed from: private */
        public void setProviderConnected(ProviderConnectedAction providerConnectedAction) {
            providerConnectedAction.getClass();
            this.action_ = providerConnectedAction;
            this.actionCase_ = 2;
        }

        /* access modifiers changed from: private */
        public void setSubmit(SubmitAction submitAction) {
            submitAction.getClass();
            this.action_ = submitAction;
            this.actionCase_ = 3;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a0.f21448a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Actions();
                case 2:
                    return new b();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"action_", "actionCase_", ExitAction.class, ProviderConnectedAction.class, SubmitAction.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Actions> parser = PARSER;
                    if (parser == null) {
                        synchronized (Actions.class) {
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

        public a getActionCase() {
            return a.forNumber(this.actionCase_);
        }

        public ExitAction getExit() {
            if (this.actionCase_ == 1) {
                return (ExitAction) this.action_;
            }
            return ExitAction.getDefaultInstance();
        }

        public ProviderConnectedAction getProviderConnected() {
            if (this.actionCase_ == 2) {
                return (ProviderConnectedAction) this.action_;
            }
            return ProviderConnectedAction.getDefaultInstance();
        }

        public SubmitAction getSubmit() {
            if (this.actionCase_ == 3) {
                return (SubmitAction) this.action_;
            }
            return SubmitAction.getDefaultInstance();
        }

        public boolean hasExit() {
            return this.actionCase_ == 1;
        }

        public boolean hasProviderConnected() {
            return this.actionCase_ == 2;
        }

        public boolean hasSubmit() {
            return this.actionCase_ == 3;
        }

        public static b newBuilder(Actions actions) {
            return (b) DEFAULT_INSTANCE.createBuilder(actions);
        }

        public static Actions parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Actions) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Actions parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Actions parseFrom(ByteString byteString) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Actions parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Actions parseFrom(byte[] bArr) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Actions parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Actions parseFrom(InputStream inputStream) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Actions parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Actions parseFrom(CodedInputStream codedInputStream) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Actions parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Actions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class Rendering extends GeneratedMessageLite<Rendering, a> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Rendering DEFAULT_INSTANCE;
        public static final int EVENTS_FIELD_NUMBER = 2;
        private static volatile Parser<Rendering> PARSER = null;
        public static final int STRINGS_MAP_FIELD_NUMBER = 4;
        public static final int WEB3_WALLET_DATA_FIELD_NUMBER = 3;
        private Events events_;
        private MapFieldLite<String, Common$LocalizedString> stringsMap_ = MapFieldLite.emptyMapField();
        private Web3WalletDataOuterClass$Web3WalletData web3WalletData_;

        public static final class Events extends GeneratedMessageLite<Events, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final Events DEFAULT_INSTANCE;
            public static final int ON_APPEAR_FIELD_NUMBER = 1;
            private static volatile Parser<Events> PARSER;
            private Internal.ProtobufList<Common$SDKEvent> onAppear_ = GeneratedMessageLite.emptyProtobufList();

            public static final class a extends GeneratedMessageLite.Builder<Events, a> implements MessageLiteOrBuilder {
                public a() {
                    super(Events.DEFAULT_INSTANCE);
                }
            }

            static {
                Events events = new Events();
                DEFAULT_INSTANCE = events;
                GeneratedMessageLite.registerDefaultInstance(Events.class, events);
            }

            private Events() {
            }

            /* access modifiers changed from: private */
            public void addAllOnAppear(Iterable<? extends Common$SDKEvent> iterable) {
                ensureOnAppearIsMutable();
                AbstractMessageLite.addAll(iterable, this.onAppear_);
            }

            /* access modifiers changed from: private */
            public void addOnAppear(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnAppearIsMutable();
                this.onAppear_.add(common$SDKEvent);
            }

            /* access modifiers changed from: private */
            public void clearOnAppear() {
                this.onAppear_ = GeneratedMessageLite.emptyProtobufList();
            }

            private void ensureOnAppearIsMutable() {
                Internal.ProtobufList<Common$SDKEvent> protobufList = this.onAppear_;
                if (!protobufList.isModifiable()) {
                    this.onAppear_ = GeneratedMessageLite.mutableCopy(protobufList);
                }
            }

            public static Events getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static Events parseDelimitedFrom(InputStream inputStream) {
                return (Events) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Events parseFrom(ByteBuffer byteBuffer) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Events> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void removeOnAppear(int i10) {
                ensureOnAppearIsMutable();
                this.onAppear_.remove(i10);
            }

            /* access modifiers changed from: private */
            public void setOnAppear(int i10, Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnAppearIsMutable();
                this.onAppear_.set(i10, common$SDKEvent);
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a0.f21448a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Events();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"onAppear_", Common$SDKEvent.class});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Events> parser = PARSER;
                        if (parser == null) {
                            synchronized (Events.class) {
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

            public Common$SDKEvent getOnAppear(int i10) {
                return this.onAppear_.get(i10);
            }

            public int getOnAppearCount() {
                return this.onAppear_.size();
            }

            public List<Common$SDKEvent> getOnAppearList() {
                return this.onAppear_;
            }

            public c getOnAppearOrBuilder(int i10) {
                return this.onAppear_.get(i10);
            }

            public List<? extends c> getOnAppearOrBuilderList() {
                return this.onAppear_;
            }

            public static a newBuilder(Events events) {
                return (a) DEFAULT_INSTANCE.createBuilder(events);
            }

            public static Events parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Events) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Events parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Events parseFrom(ByteString byteString) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            /* access modifiers changed from: private */
            public void addOnAppear(int i10, Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnAppearIsMutable();
                this.onAppear_.add(i10, common$SDKEvent);
            }

            public static Events parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Events parseFrom(byte[] bArr) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Events parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Events parseFrom(InputStream inputStream) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Events parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Events parseFrom(CodedInputStream codedInputStream) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Events parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Events) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class a extends GeneratedMessageLite.Builder<Rendering, a> implements MessageLiteOrBuilder {
            public a() {
                super(Rendering.DEFAULT_INSTANCE);
            }
        }

        public static final class b {

            /* renamed from: a  reason: collision with root package name */
            public static final MapEntryLite<String, Common$LocalizedString> f21761a = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Common$LocalizedString.getDefaultInstance());
        }

        static {
            Rendering rendering = new Rendering();
            DEFAULT_INSTANCE = rendering;
            GeneratedMessageLite.registerDefaultInstance(Rendering.class, rendering);
        }

        private Rendering() {
        }

        /* access modifiers changed from: private */
        public void clearEvents() {
            this.events_ = null;
        }

        /* access modifiers changed from: private */
        public void clearWeb3WalletData() {
            this.web3WalletData_ = null;
        }

        public static Rendering getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public Map<String, Common$LocalizedString> getMutableStringsMapMap() {
            return internalGetMutableStringsMap();
        }

        private MapFieldLite<String, Common$LocalizedString> internalGetMutableStringsMap() {
            if (!this.stringsMap_.isMutable()) {
                this.stringsMap_ = this.stringsMap_.mutableCopy();
            }
            return this.stringsMap_;
        }

        private MapFieldLite<String, Common$LocalizedString> internalGetStringsMap() {
            return this.stringsMap_;
        }

        /* access modifiers changed from: private */
        public void mergeEvents(Events events) {
            events.getClass();
            Events events2 = this.events_;
            if (events2 == null || events2 == Events.getDefaultInstance()) {
                this.events_ = events;
            } else {
                this.events_ = (Events) ((Events.a) Events.newBuilder(this.events_).mergeFrom(events)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeWeb3WalletData(Web3WalletDataOuterClass$Web3WalletData web3WalletDataOuterClass$Web3WalletData) {
            web3WalletDataOuterClass$Web3WalletData.getClass();
            Web3WalletDataOuterClass$Web3WalletData web3WalletDataOuterClass$Web3WalletData2 = this.web3WalletData_;
            if (web3WalletDataOuterClass$Web3WalletData2 == null || web3WalletDataOuterClass$Web3WalletData2 == Web3WalletDataOuterClass$Web3WalletData.getDefaultInstance()) {
                this.web3WalletData_ = web3WalletDataOuterClass$Web3WalletData;
            } else {
                this.web3WalletData_ = (Web3WalletDataOuterClass$Web3WalletData) ((Web3WalletDataOuterClass$Web3WalletData.b) Web3WalletDataOuterClass$Web3WalletData.newBuilder(this.web3WalletData_).mergeFrom(web3WalletDataOuterClass$Web3WalletData)).buildPartial();
            }
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static Rendering parseDelimitedFrom(InputStream inputStream) {
            return (Rendering) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Rendering parseFrom(ByteBuffer byteBuffer) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Rendering> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setEvents(Events events) {
            events.getClass();
            this.events_ = events;
        }

        /* access modifiers changed from: private */
        public void setWeb3WalletData(Web3WalletDataOuterClass$Web3WalletData web3WalletDataOuterClass$Web3WalletData) {
            web3WalletDataOuterClass$Web3WalletData.getClass();
            this.web3WalletData_ = web3WalletDataOuterClass$Web3WalletData;
        }

        public boolean containsStringsMap(String str) {
            str.getClass();
            return internalGetStringsMap().containsKey(str);
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a0.f21448a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Rendering();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0002\u0004\u0003\u0001\u0000\u0000\u0002\t\u0003\t\u00042", new Object[]{"events_", "web3WalletData_", "stringsMap_", b.f21761a});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Rendering> parser = PARSER;
                    if (parser == null) {
                        synchronized (Rendering.class) {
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

        public Events getEvents() {
            Events events = this.events_;
            return events == null ? Events.getDefaultInstance() : events;
        }

        @Deprecated
        public Map<String, Common$LocalizedString> getStringsMap() {
            return getStringsMapMap();
        }

        public int getStringsMapCount() {
            return internalGetStringsMap().size();
        }

        public Map<String, Common$LocalizedString> getStringsMapMap() {
            return Collections.unmodifiableMap(internalGetStringsMap());
        }

        public Common$LocalizedString getStringsMapOrDefault(String str, Common$LocalizedString common$LocalizedString) {
            str.getClass();
            MapFieldLite<String, Common$LocalizedString> internalGetStringsMap = internalGetStringsMap();
            if (internalGetStringsMap.containsKey(str)) {
                return internalGetStringsMap.get(str);
            }
            return common$LocalizedString;
        }

        public Common$LocalizedString getStringsMapOrThrow(String str) {
            str.getClass();
            MapFieldLite<String, Common$LocalizedString> internalGetStringsMap = internalGetStringsMap();
            if (internalGetStringsMap.containsKey(str)) {
                return internalGetStringsMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        public Web3WalletDataOuterClass$Web3WalletData getWeb3WalletData() {
            Web3WalletDataOuterClass$Web3WalletData web3WalletDataOuterClass$Web3WalletData = this.web3WalletData_;
            return web3WalletDataOuterClass$Web3WalletData == null ? Web3WalletDataOuterClass$Web3WalletData.getDefaultInstance() : web3WalletDataOuterClass$Web3WalletData;
        }

        public boolean hasEvents() {
            return this.events_ != null;
        }

        public boolean hasWeb3WalletData() {
            return this.web3WalletData_ != null;
        }

        public static a newBuilder(Rendering rendering) {
            return (a) DEFAULT_INSTANCE.createBuilder(rendering);
        }

        public static Rendering parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Rendering) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Rendering parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Rendering parseFrom(ByteString byteString) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Rendering parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Rendering parseFrom(byte[] bArr) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Rendering parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Rendering parseFrom(InputStream inputStream) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Rendering parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Rendering parseFrom(CodedInputStream codedInputStream) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Rendering parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (Rendering) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane, a> implements MessageLiteOrBuilder {
        public a() {
            super(BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.DEFAULT_INSTANCE);
        }
    }

    static {
        BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane betaWeb3WalletPaneOuterClass$BetaWeb3WalletPane = new BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane();
        DEFAULT_INSTANCE = betaWeb3WalletPaneOuterClass$BetaWeb3WalletPane;
        GeneratedMessageLite.registerDefaultInstance(BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.class, betaWeb3WalletPaneOuterClass$BetaWeb3WalletPane);
    }

    private BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane() {
    }

    public static BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane parseDelimitedFrom(InputStream inputStream) {
        return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane parseFrom(ByteBuffer byteBuffer) {
        return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a0.f21448a[methodToInvoke.ordinal()]) {
            case 1:
                return new BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane> parser = PARSER;
                if (parser == null) {
                    synchronized (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane.class) {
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

    public static a newBuilder(BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane betaWeb3WalletPaneOuterClass$BetaWeb3WalletPane) {
        return (a) DEFAULT_INSTANCE.createBuilder(betaWeb3WalletPaneOuterClass$BetaWeb3WalletPane);
    }

    public static BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane parseFrom(ByteString byteString) {
        return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane parseFrom(byte[] bArr) {
        return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane parseFrom(InputStream inputStream) {
        return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane parseFrom(CodedInputStream codedInputStream) {
        return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaWeb3WalletPaneOuterClass$BetaWeb3WalletPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

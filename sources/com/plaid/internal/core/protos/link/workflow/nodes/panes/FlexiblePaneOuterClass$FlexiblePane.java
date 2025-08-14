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
import com.plaid.internal.a5;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$PaneHeader;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class FlexiblePaneOuterClass$FlexiblePane extends GeneratedMessageLite<FlexiblePaneOuterClass$FlexiblePane, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final FlexiblePaneOuterClass$FlexiblePane DEFAULT_INSTANCE;
    private static volatile Parser<FlexiblePaneOuterClass$FlexiblePane> PARSER;

    public static final class Actions extends GeneratedMessageLite<Actions, b> implements MessageLiteOrBuilder {
        public static final int BUTTON_ONE_TAP_FIELD_NUMBER = 1;
        public static final int BUTTON_THREE_TAP_FIELD_NUMBER = 3;
        public static final int BUTTON_TWO_TAP_FIELD_NUMBER = 2;
        /* access modifiers changed from: private */
        public static final Actions DEFAULT_INSTANCE;
        public static final int EXIT_FIELD_NUMBER = 4;
        private static volatile Parser<Actions> PARSER;
        private int actionCase_ = 0;
        private Object action_;

        public static final class ButtonOneTapAction extends GeneratedMessageLite<ButtonOneTapAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final ButtonOneTapAction DEFAULT_INSTANCE;
            private static volatile Parser<ButtonOneTapAction> PARSER = null;
            public static final int RESPONSE_FIELD_NUMBER = 1;
            private Response response_;

            public static final class a extends GeneratedMessageLite.Builder<ButtonOneTapAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(ButtonOneTapAction.DEFAULT_INSTANCE);
                }
            }

            static {
                ButtonOneTapAction buttonOneTapAction = new ButtonOneTapAction();
                DEFAULT_INSTANCE = buttonOneTapAction;
                GeneratedMessageLite.registerDefaultInstance(ButtonOneTapAction.class, buttonOneTapAction);
            }

            private ButtonOneTapAction() {
            }

            /* access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = null;
            }

            public static ButtonOneTapAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* access modifiers changed from: private */
            public void mergeResponse(Response response) {
                response.getClass();
                Response response2 = this.response_;
                if (response2 == null || response2 == Response.getDefaultInstance()) {
                    this.response_ = response;
                } else {
                    this.response_ = (Response) ((Response.a) Response.newBuilder(this.response_).mergeFrom(response)).buildPartial();
                }
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static ButtonOneTapAction parseDelimitedFrom(InputStream inputStream) {
                return (ButtonOneTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ButtonOneTapAction parseFrom(ByteBuffer byteBuffer) {
                return (ButtonOneTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ButtonOneTapAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setResponse(Response response) {
                response.getClass();
                this.response_ = response;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a5.f21473a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ButtonOneTapAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"response_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ButtonOneTapAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (ButtonOneTapAction.class) {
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

            public Response getResponse() {
                Response response = this.response_;
                return response == null ? Response.getDefaultInstance() : response;
            }

            public boolean hasResponse() {
                return this.response_ != null;
            }

            public static a newBuilder(ButtonOneTapAction buttonOneTapAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(buttonOneTapAction);
            }

            public static ButtonOneTapAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonOneTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ButtonOneTapAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonOneTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ButtonOneTapAction parseFrom(ByteString byteString) {
                return (ButtonOneTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ButtonOneTapAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonOneTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ButtonOneTapAction parseFrom(byte[] bArr) {
                return (ButtonOneTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ButtonOneTapAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonOneTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ButtonOneTapAction parseFrom(InputStream inputStream) {
                return (ButtonOneTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ButtonOneTapAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonOneTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ButtonOneTapAction parseFrom(CodedInputStream codedInputStream) {
                return (ButtonOneTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ButtonOneTapAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonOneTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class ButtonThreeTapAction extends GeneratedMessageLite<ButtonThreeTapAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final ButtonThreeTapAction DEFAULT_INSTANCE;
            private static volatile Parser<ButtonThreeTapAction> PARSER = null;
            public static final int RESPONSE_FIELD_NUMBER = 1;
            private Response response_;

            public static final class a extends GeneratedMessageLite.Builder<ButtonThreeTapAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(ButtonThreeTapAction.DEFAULT_INSTANCE);
                }
            }

            static {
                ButtonThreeTapAction buttonThreeTapAction = new ButtonThreeTapAction();
                DEFAULT_INSTANCE = buttonThreeTapAction;
                GeneratedMessageLite.registerDefaultInstance(ButtonThreeTapAction.class, buttonThreeTapAction);
            }

            private ButtonThreeTapAction() {
            }

            /* access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = null;
            }

            public static ButtonThreeTapAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* access modifiers changed from: private */
            public void mergeResponse(Response response) {
                response.getClass();
                Response response2 = this.response_;
                if (response2 == null || response2 == Response.getDefaultInstance()) {
                    this.response_ = response;
                } else {
                    this.response_ = (Response) ((Response.a) Response.newBuilder(this.response_).mergeFrom(response)).buildPartial();
                }
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static ButtonThreeTapAction parseDelimitedFrom(InputStream inputStream) {
                return (ButtonThreeTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ButtonThreeTapAction parseFrom(ByteBuffer byteBuffer) {
                return (ButtonThreeTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ButtonThreeTapAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setResponse(Response response) {
                response.getClass();
                this.response_ = response;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a5.f21473a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ButtonThreeTapAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"response_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ButtonThreeTapAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (ButtonThreeTapAction.class) {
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

            public Response getResponse() {
                Response response = this.response_;
                return response == null ? Response.getDefaultInstance() : response;
            }

            public boolean hasResponse() {
                return this.response_ != null;
            }

            public static a newBuilder(ButtonThreeTapAction buttonThreeTapAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(buttonThreeTapAction);
            }

            public static ButtonThreeTapAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonThreeTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ButtonThreeTapAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonThreeTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ButtonThreeTapAction parseFrom(ByteString byteString) {
                return (ButtonThreeTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ButtonThreeTapAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonThreeTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ButtonThreeTapAction parseFrom(byte[] bArr) {
                return (ButtonThreeTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ButtonThreeTapAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonThreeTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ButtonThreeTapAction parseFrom(InputStream inputStream) {
                return (ButtonThreeTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ButtonThreeTapAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonThreeTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ButtonThreeTapAction parseFrom(CodedInputStream codedInputStream) {
                return (ButtonThreeTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ButtonThreeTapAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonThreeTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class ButtonTwoTapAction extends GeneratedMessageLite<ButtonTwoTapAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final ButtonTwoTapAction DEFAULT_INSTANCE;
            private static volatile Parser<ButtonTwoTapAction> PARSER = null;
            public static final int RESPONSE_FIELD_NUMBER = 1;
            private Response response_;

            public static final class a extends GeneratedMessageLite.Builder<ButtonTwoTapAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(ButtonTwoTapAction.DEFAULT_INSTANCE);
                }
            }

            static {
                ButtonTwoTapAction buttonTwoTapAction = new ButtonTwoTapAction();
                DEFAULT_INSTANCE = buttonTwoTapAction;
                GeneratedMessageLite.registerDefaultInstance(ButtonTwoTapAction.class, buttonTwoTapAction);
            }

            private ButtonTwoTapAction() {
            }

            /* access modifiers changed from: private */
            public void clearResponse() {
                this.response_ = null;
            }

            public static ButtonTwoTapAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* access modifiers changed from: private */
            public void mergeResponse(Response response) {
                response.getClass();
                Response response2 = this.response_;
                if (response2 == null || response2 == Response.getDefaultInstance()) {
                    this.response_ = response;
                } else {
                    this.response_ = (Response) ((Response.a) Response.newBuilder(this.response_).mergeFrom(response)).buildPartial();
                }
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static ButtonTwoTapAction parseDelimitedFrom(InputStream inputStream) {
                return (ButtonTwoTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ButtonTwoTapAction parseFrom(ByteBuffer byteBuffer) {
                return (ButtonTwoTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ButtonTwoTapAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setResponse(Response response) {
                response.getClass();
                this.response_ = response;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a5.f21473a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ButtonTwoTapAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"response_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ButtonTwoTapAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (ButtonTwoTapAction.class) {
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

            public Response getResponse() {
                Response response = this.response_;
                return response == null ? Response.getDefaultInstance() : response;
            }

            public boolean hasResponse() {
                return this.response_ != null;
            }

            public static a newBuilder(ButtonTwoTapAction buttonTwoTapAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(buttonTwoTapAction);
            }

            public static ButtonTwoTapAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonTwoTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ButtonTwoTapAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonTwoTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ButtonTwoTapAction parseFrom(ByteString byteString) {
                return (ButtonTwoTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ButtonTwoTapAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonTwoTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ButtonTwoTapAction parseFrom(byte[] bArr) {
                return (ButtonTwoTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ButtonTwoTapAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonTwoTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ButtonTwoTapAction parseFrom(InputStream inputStream) {
                return (ButtonTwoTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ButtonTwoTapAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonTwoTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ButtonTwoTapAction parseFrom(CodedInputStream codedInputStream) {
                return (ButtonTwoTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ButtonTwoTapAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonTwoTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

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
                switch (a5.f21473a[methodToInvoke.ordinal()]) {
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

        public static final class Response extends GeneratedMessageLite<Response, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final Response DEFAULT_INSTANCE;
            private static volatile Parser<Response> PARSER = null;
            public static final int RAW_USER_INPUTS_FIELD_NUMBER = 1;
            private MapFieldLite<String, RawInput> rawUserInputs_ = MapFieldLite.emptyMapField();

            public static final class RawInput extends GeneratedMessageLite<RawInput, a> implements MessageLiteOrBuilder {
                /* access modifiers changed from: private */
                public static final RawInput DEFAULT_INSTANCE;
                private static volatile Parser<RawInput> PARSER = null;
                public static final int TEXT_FIELD_NUMBER = 2;
                private int valueCase_ = 0;
                private Object value_;

                public static final class a extends GeneratedMessageLite.Builder<RawInput, a> implements MessageLiteOrBuilder {
                    public a() {
                        super(RawInput.DEFAULT_INSTANCE);
                    }
                }

                public enum b {
                    TEXT(2),
                    VALUE_NOT_SET(0);
                    

                    /* renamed from: a  reason: collision with root package name */
                    public final int f21870a;

                    /* access modifiers changed from: public */
                    b(int i10) {
                        this.f21870a = i10;
                    }

                    public static b forNumber(int i10) {
                        if (i10 == 0) {
                            return VALUE_NOT_SET;
                        }
                        if (i10 != 2) {
                            return null;
                        }
                        return TEXT;
                    }

                    public int getNumber() {
                        return this.f21870a;
                    }

                    @Deprecated
                    public static b valueOf(int i10) {
                        return forNumber(i10);
                    }
                }

                static {
                    RawInput rawInput = new RawInput();
                    DEFAULT_INSTANCE = rawInput;
                    GeneratedMessageLite.registerDefaultInstance(RawInput.class, rawInput);
                }

                private RawInput() {
                }

                /* access modifiers changed from: private */
                public void clearText() {
                    if (this.valueCase_ == 2) {
                        this.valueCase_ = 0;
                        this.value_ = null;
                    }
                }

                /* access modifiers changed from: private */
                public void clearValue() {
                    this.valueCase_ = 0;
                    this.value_ = null;
                }

                public static RawInput getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static a newBuilder() {
                    return (a) DEFAULT_INSTANCE.createBuilder();
                }

                public static RawInput parseDelimitedFrom(InputStream inputStream) {
                    return (RawInput) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static RawInput parseFrom(ByteBuffer byteBuffer) {
                    return (RawInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<RawInput> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* access modifiers changed from: private */
                public void setText(String str) {
                    str.getClass();
                    this.valueCase_ = 2;
                    this.value_ = str;
                }

                /* access modifiers changed from: private */
                public void setTextBytes(ByteString byteString) {
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.value_ = byteString.toStringUtf8();
                    this.valueCase_ = 2;
                }

                public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a5.f21473a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new RawInput();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002Ȼ\u0000", new Object[]{"value_", "valueCase_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<RawInput> parser = PARSER;
                            if (parser == null) {
                                synchronized (RawInput.class) {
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

                public String getText() {
                    if (this.valueCase_ == 2) {
                        return (String) this.value_;
                    }
                    return "";
                }

                public ByteString getTextBytes() {
                    String str;
                    if (this.valueCase_ == 2) {
                        str = (String) this.value_;
                    } else {
                        str = "";
                    }
                    return ByteString.copyFromUtf8(str);
                }

                public b getValueCase() {
                    return b.forNumber(this.valueCase_);
                }

                public boolean hasText() {
                    return this.valueCase_ == 2;
                }

                public static a newBuilder(RawInput rawInput) {
                    return (a) DEFAULT_INSTANCE.createBuilder(rawInput);
                }

                public static RawInput parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (RawInput) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static RawInput parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                    return (RawInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static RawInput parseFrom(ByteString byteString) {
                    return (RawInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static RawInput parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                    return (RawInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static RawInput parseFrom(byte[] bArr) {
                    return (RawInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static RawInput parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                    return (RawInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static RawInput parseFrom(InputStream inputStream) {
                    return (RawInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static RawInput parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (RawInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static RawInput parseFrom(CodedInputStream codedInputStream) {
                    return (RawInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static RawInput parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (RawInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public static final class a extends GeneratedMessageLite.Builder<Response, a> implements MessageLiteOrBuilder {
                public a() {
                    super(Response.DEFAULT_INSTANCE);
                }
            }

            public static final class b {

                /* renamed from: a  reason: collision with root package name */
                public static final MapEntryLite<String, RawInput> f21871a = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, RawInput.getDefaultInstance());
            }

            static {
                Response response = new Response();
                DEFAULT_INSTANCE = response;
                GeneratedMessageLite.registerDefaultInstance(Response.class, response);
            }

            private Response() {
            }

            public static Response getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* access modifiers changed from: private */
            public Map<String, RawInput> getMutableRawUserInputsMap() {
                return internalGetMutableRawUserInputs();
            }

            private MapFieldLite<String, RawInput> internalGetMutableRawUserInputs() {
                if (!this.rawUserInputs_.isMutable()) {
                    this.rawUserInputs_ = this.rawUserInputs_.mutableCopy();
                }
                return this.rawUserInputs_;
            }

            private MapFieldLite<String, RawInput> internalGetRawUserInputs() {
                return this.rawUserInputs_;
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

            public boolean containsRawUserInputs(String str) {
                str.getClass();
                return internalGetRawUserInputs().containsKey(str);
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a5.f21473a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Response();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"rawUserInputs_", b.f21871a});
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

            @Deprecated
            public Map<String, RawInput> getRawUserInputs() {
                return getRawUserInputsMap();
            }

            public int getRawUserInputsCount() {
                return internalGetRawUserInputs().size();
            }

            public Map<String, RawInput> getRawUserInputsMap() {
                return Collections.unmodifiableMap(internalGetRawUserInputs());
            }

            public RawInput getRawUserInputsOrDefault(String str, RawInput rawInput) {
                str.getClass();
                MapFieldLite<String, RawInput> internalGetRawUserInputs = internalGetRawUserInputs();
                if (internalGetRawUserInputs.containsKey(str)) {
                    return internalGetRawUserInputs.get(str);
                }
                return rawInput;
            }

            public RawInput getRawUserInputsOrThrow(String str) {
                str.getClass();
                MapFieldLite<String, RawInput> internalGetRawUserInputs = internalGetRawUserInputs();
                if (internalGetRawUserInputs.containsKey(str)) {
                    return internalGetRawUserInputs.get(str);
                }
                throw new IllegalArgumentException();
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

        public enum a {
            BUTTON_ONE_TAP(1),
            BUTTON_TWO_TAP(2),
            BUTTON_THREE_TAP(3),
            EXIT(4),
            ACTION_NOT_SET(0);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f21873a;

            /* access modifiers changed from: public */
            a(int i10) {
                this.f21873a = i10;
            }

            public static a forNumber(int i10) {
                if (i10 == 0) {
                    return ACTION_NOT_SET;
                }
                if (i10 == 1) {
                    return BUTTON_ONE_TAP;
                }
                if (i10 == 2) {
                    return BUTTON_TWO_TAP;
                }
                if (i10 == 3) {
                    return BUTTON_THREE_TAP;
                }
                if (i10 != 4) {
                    return null;
                }
                return EXIT;
            }

            public int getNumber() {
                return this.f21873a;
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
        public void clearButtonOneTap() {
            if (this.actionCase_ == 1) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearButtonThreeTap() {
            if (this.actionCase_ == 3) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearButtonTwoTap() {
            if (this.actionCase_ == 2) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearExit() {
            if (this.actionCase_ == 4) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        public static Actions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeButtonOneTap(ButtonOneTapAction buttonOneTapAction) {
            buttonOneTapAction.getClass();
            if (this.actionCase_ != 1 || this.action_ == ButtonOneTapAction.getDefaultInstance()) {
                this.action_ = buttonOneTapAction;
            } else {
                this.action_ = ((ButtonOneTapAction.a) ButtonOneTapAction.newBuilder((ButtonOneTapAction) this.action_).mergeFrom(buttonOneTapAction)).buildPartial();
            }
            this.actionCase_ = 1;
        }

        /* access modifiers changed from: private */
        public void mergeButtonThreeTap(ButtonThreeTapAction buttonThreeTapAction) {
            buttonThreeTapAction.getClass();
            if (this.actionCase_ != 3 || this.action_ == ButtonThreeTapAction.getDefaultInstance()) {
                this.action_ = buttonThreeTapAction;
            } else {
                this.action_ = ((ButtonThreeTapAction.a) ButtonThreeTapAction.newBuilder((ButtonThreeTapAction) this.action_).mergeFrom(buttonThreeTapAction)).buildPartial();
            }
            this.actionCase_ = 3;
        }

        /* access modifiers changed from: private */
        public void mergeButtonTwoTap(ButtonTwoTapAction buttonTwoTapAction) {
            buttonTwoTapAction.getClass();
            if (this.actionCase_ != 2 || this.action_ == ButtonTwoTapAction.getDefaultInstance()) {
                this.action_ = buttonTwoTapAction;
            } else {
                this.action_ = ((ButtonTwoTapAction.a) ButtonTwoTapAction.newBuilder((ButtonTwoTapAction) this.action_).mergeFrom(buttonTwoTapAction)).buildPartial();
            }
            this.actionCase_ = 2;
        }

        /* access modifiers changed from: private */
        public void mergeExit(ExitAction exitAction) {
            exitAction.getClass();
            if (this.actionCase_ != 4 || this.action_ == ExitAction.getDefaultInstance()) {
                this.action_ = exitAction;
            } else {
                this.action_ = ((ExitAction.a) ExitAction.newBuilder((ExitAction) this.action_).mergeFrom(exitAction)).buildPartial();
            }
            this.actionCase_ = 4;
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
        public void setButtonOneTap(ButtonOneTapAction buttonOneTapAction) {
            buttonOneTapAction.getClass();
            this.action_ = buttonOneTapAction;
            this.actionCase_ = 1;
        }

        /* access modifiers changed from: private */
        public void setButtonThreeTap(ButtonThreeTapAction buttonThreeTapAction) {
            buttonThreeTapAction.getClass();
            this.action_ = buttonThreeTapAction;
            this.actionCase_ = 3;
        }

        /* access modifiers changed from: private */
        public void setButtonTwoTap(ButtonTwoTapAction buttonTwoTapAction) {
            buttonTwoTapAction.getClass();
            this.action_ = buttonTwoTapAction;
            this.actionCase_ = 2;
        }

        /* access modifiers changed from: private */
        public void setExit(ExitAction exitAction) {
            exitAction.getClass();
            this.action_ = exitAction;
            this.actionCase_ = 4;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a5.f21473a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Actions();
                case 2:
                    return new b();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"action_", "actionCase_", ButtonOneTapAction.class, ButtonTwoTapAction.class, ButtonThreeTapAction.class, ExitAction.class});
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

        public ButtonOneTapAction getButtonOneTap() {
            if (this.actionCase_ == 1) {
                return (ButtonOneTapAction) this.action_;
            }
            return ButtonOneTapAction.getDefaultInstance();
        }

        public ButtonThreeTapAction getButtonThreeTap() {
            if (this.actionCase_ == 3) {
                return (ButtonThreeTapAction) this.action_;
            }
            return ButtonThreeTapAction.getDefaultInstance();
        }

        public ButtonTwoTapAction getButtonTwoTap() {
            if (this.actionCase_ == 2) {
                return (ButtonTwoTapAction) this.action_;
            }
            return ButtonTwoTapAction.getDefaultInstance();
        }

        public ExitAction getExit() {
            if (this.actionCase_ == 4) {
                return (ExitAction) this.action_;
            }
            return ExitAction.getDefaultInstance();
        }

        public boolean hasButtonOneTap() {
            return this.actionCase_ == 1;
        }

        public boolean hasButtonThreeTap() {
            return this.actionCase_ == 3;
        }

        public boolean hasButtonTwoTap() {
            return this.actionCase_ == 2;
        }

        public boolean hasExit() {
            return this.actionCase_ == 4;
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
        public static final int DEFAULT_LAYOUT_FIELD_NUMBER = 1;
        public static final int EVENTS_FIELD_NUMBER = 2;
        private static volatile Parser<Rendering> PARSER;
        private Events events_;
        private int layoutCase_ = 0;
        private Object layout_;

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
                switch (a5.f21473a[methodToInvoke.ordinal()]) {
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

        public static final class Layout extends GeneratedMessageLite<Layout, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final Layout DEFAULT_INSTANCE;
            private static volatile Parser<Layout> PARSER;

            public static final class Default extends GeneratedMessageLite<Default, a> implements MessageLiteOrBuilder {
                /* access modifiers changed from: private */
                public static final Default DEFAULT_INSTANCE;
                public static final int PANE_BODY_FIELD_NUMBER = 5;
                public static final int PANE_FOOTER_FIELD_NUMBER = 6;
                public static final int PANE_HEADER_FIELD_NUMBER = 4;
                private static volatile Parser<Default> PARSER;
                private PaneBody paneBody_;
                private PaneFooter paneFooter_;
                private Common$PaneHeader paneHeader_;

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

                /* access modifiers changed from: private */
                public void clearPaneBody() {
                    this.paneBody_ = null;
                }

                /* access modifiers changed from: private */
                public void clearPaneFooter() {
                    this.paneFooter_ = null;
                }

                /* access modifiers changed from: private */
                public void clearPaneHeader() {
                    this.paneHeader_ = null;
                }

                public static Default getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                /* access modifiers changed from: private */
                public void mergePaneBody(PaneBody paneBody) {
                    paneBody.getClass();
                    PaneBody paneBody2 = this.paneBody_;
                    if (paneBody2 == null || paneBody2 == PaneBody.getDefaultInstance()) {
                        this.paneBody_ = paneBody;
                    } else {
                        this.paneBody_ = (PaneBody) ((PaneBody.a) PaneBody.newBuilder(this.paneBody_).mergeFrom(paneBody)).buildPartial();
                    }
                }

                /* access modifiers changed from: private */
                public void mergePaneFooter(PaneFooter paneFooter) {
                    paneFooter.getClass();
                    PaneFooter paneFooter2 = this.paneFooter_;
                    if (paneFooter2 == null || paneFooter2 == PaneFooter.getDefaultInstance()) {
                        this.paneFooter_ = paneFooter;
                    } else {
                        this.paneFooter_ = (PaneFooter) ((PaneFooter.a) PaneFooter.newBuilder(this.paneFooter_).mergeFrom(paneFooter)).buildPartial();
                    }
                }

                /* access modifiers changed from: private */
                public void mergePaneHeader(Common$PaneHeader common$PaneHeader) {
                    common$PaneHeader.getClass();
                    Common$PaneHeader common$PaneHeader2 = this.paneHeader_;
                    if (common$PaneHeader2 == null || common$PaneHeader2 == Common$PaneHeader.getDefaultInstance()) {
                        this.paneHeader_ = common$PaneHeader;
                    } else {
                        this.paneHeader_ = (Common$PaneHeader) ((Common$PaneHeader.a) Common$PaneHeader.newBuilder(this.paneHeader_).mergeFrom(common$PaneHeader)).buildPartial();
                    }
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

                /* access modifiers changed from: private */
                public void setPaneBody(PaneBody paneBody) {
                    paneBody.getClass();
                    this.paneBody_ = paneBody;
                }

                /* access modifiers changed from: private */
                public void setPaneFooter(PaneFooter paneFooter) {
                    paneFooter.getClass();
                    this.paneFooter_ = paneFooter;
                }

                /* access modifiers changed from: private */
                public void setPaneHeader(Common$PaneHeader common$PaneHeader) {
                    common$PaneHeader.getClass();
                    this.paneHeader_ = common$PaneHeader;
                }

                public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (a5.f21473a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new Default();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0004\u0006\u0003\u0000\u0000\u0000\u0004\t\u0005\t\u0006\t", new Object[]{"paneHeader_", "paneBody_", "paneFooter_"});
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

                public PaneBody getPaneBody() {
                    PaneBody paneBody = this.paneBody_;
                    return paneBody == null ? PaneBody.getDefaultInstance() : paneBody;
                }

                public PaneFooter getPaneFooter() {
                    PaneFooter paneFooter = this.paneFooter_;
                    return paneFooter == null ? PaneFooter.getDefaultInstance() : paneFooter;
                }

                public Common$PaneHeader getPaneHeader() {
                    Common$PaneHeader common$PaneHeader = this.paneHeader_;
                    return common$PaneHeader == null ? Common$PaneHeader.getDefaultInstance() : common$PaneHeader;
                }

                public boolean hasPaneBody() {
                    return this.paneBody_ != null;
                }

                public boolean hasPaneFooter() {
                    return this.paneFooter_ != null;
                }

                public boolean hasPaneHeader() {
                    return this.paneHeader_ != null;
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

            public static final class a extends GeneratedMessageLite.Builder<Layout, a> implements MessageLiteOrBuilder {
                public a() {
                    super(Layout.DEFAULT_INSTANCE);
                }
            }

            static {
                Layout layout = new Layout();
                DEFAULT_INSTANCE = layout;
                GeneratedMessageLite.registerDefaultInstance(Layout.class, layout);
            }

            private Layout() {
            }

            public static Layout getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static Layout parseDelimitedFrom(InputStream inputStream) {
                return (Layout) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Layout parseFrom(ByteBuffer byteBuffer) {
                return (Layout) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Layout> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a5.f21473a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Layout();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Layout> parser = PARSER;
                        if (parser == null) {
                            synchronized (Layout.class) {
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

            public static a newBuilder(Layout layout) {
                return (a) DEFAULT_INSTANCE.createBuilder(layout);
            }

            public static Layout parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Layout) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Layout parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (Layout) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Layout parseFrom(ByteString byteString) {
                return (Layout) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Layout parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (Layout) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Layout parseFrom(byte[] bArr) {
                return (Layout) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Layout parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (Layout) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Layout parseFrom(InputStream inputStream) {
                return (Layout) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Layout parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Layout) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Layout parseFrom(CodedInputStream codedInputStream) {
                return (Layout) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Layout parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Layout) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class PaneBody extends GeneratedMessageLite<PaneBody, a> implements MessageLiteOrBuilder {
            public static final int COMPONENTS_FIELD_NUMBER = 2;
            public static final int CONTAINER_TYPE_FIELD_NUMBER = 1;
            /* access modifiers changed from: private */
            public static final PaneBody DEFAULT_INSTANCE;
            private static volatile Parser<PaneBody> PARSER;
            private Internal.ProtobufList<Common$FlexibleComponent> components_ = GeneratedMessageLite.emptyProtobufList();
            private int containerType_;

            public static final class a extends GeneratedMessageLite.Builder<PaneBody, a> implements MessageLiteOrBuilder {
                public a() {
                    super(PaneBody.DEFAULT_INSTANCE);
                }
            }

            static {
                PaneBody paneBody = new PaneBody();
                DEFAULT_INSTANCE = paneBody;
                GeneratedMessageLite.registerDefaultInstance(PaneBody.class, paneBody);
            }

            private PaneBody() {
            }

            /* access modifiers changed from: private */
            public void addAllComponents(Iterable<? extends Common$FlexibleComponent> iterable) {
                ensureComponentsIsMutable();
                AbstractMessageLite.addAll(iterable, this.components_);
            }

            /* access modifiers changed from: private */
            public void addComponents(Common$FlexibleComponent common$FlexibleComponent) {
                common$FlexibleComponent.getClass();
                ensureComponentsIsMutable();
                this.components_.add(common$FlexibleComponent);
            }

            /* access modifiers changed from: private */
            public void clearComponents() {
                this.components_ = GeneratedMessageLite.emptyProtobufList();
            }

            /* access modifiers changed from: private */
            public void clearContainerType() {
                this.containerType_ = 0;
            }

            private void ensureComponentsIsMutable() {
                Internal.ProtobufList<Common$FlexibleComponent> protobufList = this.components_;
                if (!protobufList.isModifiable()) {
                    this.components_ = GeneratedMessageLite.mutableCopy(protobufList);
                }
            }

            public static PaneBody getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static PaneBody parseDelimitedFrom(InputStream inputStream) {
                return (PaneBody) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static PaneBody parseFrom(ByteBuffer byteBuffer) {
                return (PaneBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<PaneBody> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void removeComponents(int i10) {
                ensureComponentsIsMutable();
                this.components_.remove(i10);
            }

            /* access modifiers changed from: private */
            public void setComponents(int i10, Common$FlexibleComponent common$FlexibleComponent) {
                common$FlexibleComponent.getClass();
                ensureComponentsIsMutable();
                this.components_.set(i10, common$FlexibleComponent);
            }

            /* access modifiers changed from: private */
            public void setContainerType(b bVar) {
                this.containerType_ = bVar.getNumber();
            }

            /* access modifiers changed from: private */
            public void setContainerTypeValue(int i10) {
                this.containerType_ = i10;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a5.f21473a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new PaneBody();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"containerType_", "components_", Common$FlexibleComponent.class});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<PaneBody> parser = PARSER;
                        if (parser == null) {
                            synchronized (PaneBody.class) {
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

            public Common$FlexibleComponent getComponents(int i10) {
                return this.components_.get(i10);
            }

            public int getComponentsCount() {
                return this.components_.size();
            }

            public List<Common$FlexibleComponent> getComponentsList() {
                return this.components_;
            }

            public a getComponentsOrBuilder(int i10) {
                return this.components_.get(i10);
            }

            public List<? extends a> getComponentsOrBuilderList() {
                return this.components_;
            }

            public b getContainerType() {
                b forNumber = b.forNumber(this.containerType_);
                if (forNumber == null) {
                    return b.UNRECOGNIZED;
                }
                return forNumber;
            }

            public int getContainerTypeValue() {
                return this.containerType_;
            }

            public static a newBuilder(PaneBody paneBody) {
                return (a) DEFAULT_INSTANCE.createBuilder(paneBody);
            }

            public static PaneBody parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (PaneBody) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static PaneBody parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (PaneBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static PaneBody parseFrom(ByteString byteString) {
                return (PaneBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            /* access modifiers changed from: private */
            public void addComponents(int i10, Common$FlexibleComponent common$FlexibleComponent) {
                common$FlexibleComponent.getClass();
                ensureComponentsIsMutable();
                this.components_.add(i10, common$FlexibleComponent);
            }

            public static PaneBody parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (PaneBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static PaneBody parseFrom(byte[] bArr) {
                return (PaneBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static PaneBody parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (PaneBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static PaneBody parseFrom(InputStream inputStream) {
                return (PaneBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static PaneBody parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (PaneBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static PaneBody parseFrom(CodedInputStream codedInputStream) {
                return (PaneBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static PaneBody parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (PaneBody) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class PaneFooter extends GeneratedMessageLite<PaneFooter, a> implements MessageLiteOrBuilder {
            public static final int COMPONENTS_FIELD_NUMBER = 3;
            public static final int CONTAINER_TYPE_FIELD_NUMBER = 2;
            /* access modifiers changed from: private */
            public static final PaneFooter DEFAULT_INSTANCE;
            public static final int FADE_TYPE_FIELD_NUMBER = 1;
            private static volatile Parser<PaneFooter> PARSER = null;
            public static final int SHRINK_PADDING_BOTTOM_FIELD_NUMBER = 4;
            private Internal.ProtobufList<Common$FlexibleComponent> components_ = GeneratedMessageLite.emptyProtobufList();
            private int containerType_;
            private int fadeType_;
            private boolean shrinkPaddingBottom_;

            public static final class a extends GeneratedMessageLite.Builder<PaneFooter, a> implements MessageLiteOrBuilder {
                public a() {
                    super(PaneFooter.DEFAULT_INSTANCE);
                }
            }

            public enum b implements Internal.EnumLite {
                NONE(0),
                DEFAULT(1),
                DIVIDER(2),
                UNRECOGNIZED(-1);
                
                public static final int DEFAULT_VALUE = 1;
                public static final int DIVIDER_VALUE = 2;
                public static final int NONE_VALUE = 0;

                /* renamed from: b  reason: collision with root package name */
                public static final Internal.EnumLiteMap<b> f21874b = null;

                /* renamed from: a  reason: collision with root package name */
                public final int f21876a;

                public class a implements Internal.EnumLiteMap<b> {
                    public Internal.EnumLite findValueByNumber(int i10) {
                        return b.forNumber(i10);
                    }
                }

                /* renamed from: com.plaid.internal.core.protos.link.workflow.nodes.panes.FlexiblePaneOuterClass$FlexiblePane$Rendering$PaneFooter$b$b  reason: collision with other inner class name */
                public static final class C0320b implements Internal.EnumVerifier {

                    /* renamed from: a  reason: collision with root package name */
                    public static final Internal.EnumVerifier f21877a = null;

                    static {
                        f21877a = new C0320b();
                    }

                    public boolean isInRange(int i10) {
                        return b.forNumber(i10) != null;
                    }
                }

                /* access modifiers changed from: public */
                static {
                    f21874b = new a();
                }

                /* access modifiers changed from: public */
                b(int i10) {
                    this.f21876a = i10;
                }

                public static b forNumber(int i10) {
                    if (i10 == 0) {
                        return NONE;
                    }
                    if (i10 == 1) {
                        return DEFAULT;
                    }
                    if (i10 != 2) {
                        return null;
                    }
                    return DIVIDER;
                }

                public static Internal.EnumLiteMap<b> internalGetValueMap() {
                    return f21874b;
                }

                public static Internal.EnumVerifier internalGetVerifier() {
                    return C0320b.f21877a;
                }

                public final int getNumber() {
                    if (this != UNRECOGNIZED) {
                        return this.f21876a;
                    }
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }

                @Deprecated
                public static b valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            static {
                PaneFooter paneFooter = new PaneFooter();
                DEFAULT_INSTANCE = paneFooter;
                GeneratedMessageLite.registerDefaultInstance(PaneFooter.class, paneFooter);
            }

            private PaneFooter() {
            }

            /* access modifiers changed from: private */
            public void addAllComponents(Iterable<? extends Common$FlexibleComponent> iterable) {
                ensureComponentsIsMutable();
                AbstractMessageLite.addAll(iterable, this.components_);
            }

            /* access modifiers changed from: private */
            public void addComponents(Common$FlexibleComponent common$FlexibleComponent) {
                common$FlexibleComponent.getClass();
                ensureComponentsIsMutable();
                this.components_.add(common$FlexibleComponent);
            }

            /* access modifiers changed from: private */
            public void clearComponents() {
                this.components_ = GeneratedMessageLite.emptyProtobufList();
            }

            /* access modifiers changed from: private */
            public void clearContainerType() {
                this.containerType_ = 0;
            }

            /* access modifiers changed from: private */
            public void clearFadeType() {
                this.fadeType_ = 0;
            }

            /* access modifiers changed from: private */
            public void clearShrinkPaddingBottom() {
                this.shrinkPaddingBottom_ = false;
            }

            private void ensureComponentsIsMutable() {
                Internal.ProtobufList<Common$FlexibleComponent> protobufList = this.components_;
                if (!protobufList.isModifiable()) {
                    this.components_ = GeneratedMessageLite.mutableCopy(protobufList);
                }
            }

            public static PaneFooter getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static PaneFooter parseDelimitedFrom(InputStream inputStream) {
                return (PaneFooter) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static PaneFooter parseFrom(ByteBuffer byteBuffer) {
                return (PaneFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<PaneFooter> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void removeComponents(int i10) {
                ensureComponentsIsMutable();
                this.components_.remove(i10);
            }

            /* access modifiers changed from: private */
            public void setComponents(int i10, Common$FlexibleComponent common$FlexibleComponent) {
                common$FlexibleComponent.getClass();
                ensureComponentsIsMutable();
                this.components_.set(i10, common$FlexibleComponent);
            }

            /* access modifiers changed from: private */
            public void setContainerType(b bVar) {
                this.containerType_ = bVar.getNumber();
            }

            /* access modifiers changed from: private */
            public void setContainerTypeValue(int i10) {
                this.containerType_ = i10;
            }

            /* access modifiers changed from: private */
            public void setFadeType(b bVar) {
                this.fadeType_ = bVar.getNumber();
            }

            /* access modifiers changed from: private */
            public void setFadeTypeValue(int i10) {
                this.fadeType_ = i10;
            }

            /* access modifiers changed from: private */
            public void setShrinkPaddingBottom(boolean z10) {
                this.shrinkPaddingBottom_ = z10;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (a5.f21473a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new PaneFooter();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\f\u0002\f\u0003\u001b\u0004\u0007", new Object[]{"fadeType_", "containerType_", "components_", Common$FlexibleComponent.class, "shrinkPaddingBottom_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<PaneFooter> parser = PARSER;
                        if (parser == null) {
                            synchronized (PaneFooter.class) {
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

            public Common$FlexibleComponent getComponents(int i10) {
                return this.components_.get(i10);
            }

            public int getComponentsCount() {
                return this.components_.size();
            }

            public List<Common$FlexibleComponent> getComponentsList() {
                return this.components_;
            }

            public a getComponentsOrBuilder(int i10) {
                return this.components_.get(i10);
            }

            public List<? extends a> getComponentsOrBuilderList() {
                return this.components_;
            }

            public b getContainerType() {
                b forNumber = b.forNumber(this.containerType_);
                if (forNumber == null) {
                    return b.UNRECOGNIZED;
                }
                return forNumber;
            }

            public int getContainerTypeValue() {
                return this.containerType_;
            }

            public b getFadeType() {
                b forNumber = b.forNumber(this.fadeType_);
                if (forNumber == null) {
                    return b.UNRECOGNIZED;
                }
                return forNumber;
            }

            public int getFadeTypeValue() {
                return this.fadeType_;
            }

            public boolean getShrinkPaddingBottom() {
                return this.shrinkPaddingBottom_;
            }

            public static a newBuilder(PaneFooter paneFooter) {
                return (a) DEFAULT_INSTANCE.createBuilder(paneFooter);
            }

            public static PaneFooter parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (PaneFooter) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static PaneFooter parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (PaneFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static PaneFooter parseFrom(ByteString byteString) {
                return (PaneFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            /* access modifiers changed from: private */
            public void addComponents(int i10, Common$FlexibleComponent common$FlexibleComponent) {
                common$FlexibleComponent.getClass();
                ensureComponentsIsMutable();
                this.components_.add(i10, common$FlexibleComponent);
            }

            public static PaneFooter parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (PaneFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static PaneFooter parseFrom(byte[] bArr) {
                return (PaneFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static PaneFooter parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (PaneFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static PaneFooter parseFrom(InputStream inputStream) {
                return (PaneFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static PaneFooter parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (PaneFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static PaneFooter parseFrom(CodedInputStream codedInputStream) {
                return (PaneFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static PaneFooter parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (PaneFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class a extends GeneratedMessageLite.Builder<Rendering, a> implements MessageLiteOrBuilder {
            public a() {
                super(Rendering.DEFAULT_INSTANCE);
            }
        }

        public enum b implements Internal.EnumLite {
            DEFAULT(0),
            FULL_WIDTH(1),
            UNRECOGNIZED(-1);
            
            public static final int DEFAULT_VALUE = 0;
            public static final int FULL_WIDTH_VALUE = 1;

            /* renamed from: b  reason: collision with root package name */
            public static final Internal.EnumLiteMap<b> f21878b = null;

            /* renamed from: a  reason: collision with root package name */
            public final int f21880a;

            public class a implements Internal.EnumLiteMap<b> {
                public Internal.EnumLite findValueByNumber(int i10) {
                    return b.forNumber(i10);
                }
            }

            /* renamed from: com.plaid.internal.core.protos.link.workflow.nodes.panes.FlexiblePaneOuterClass$FlexiblePane$Rendering$b$b  reason: collision with other inner class name */
            public static final class C0321b implements Internal.EnumVerifier {

                /* renamed from: a  reason: collision with root package name */
                public static final Internal.EnumVerifier f21881a = null;

                static {
                    f21881a = new C0321b();
                }

                public boolean isInRange(int i10) {
                    return b.forNumber(i10) != null;
                }
            }

            /* access modifiers changed from: public */
            static {
                f21878b = new a();
            }

            /* access modifiers changed from: public */
            b(int i10) {
                this.f21880a = i10;
            }

            public static b forNumber(int i10) {
                if (i10 == 0) {
                    return DEFAULT;
                }
                if (i10 != 1) {
                    return null;
                }
                return FULL_WIDTH;
            }

            public static Internal.EnumLiteMap<b> internalGetValueMap() {
                return f21878b;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return C0321b.f21881a;
            }

            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.f21880a;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static b valueOf(int i10) {
                return forNumber(i10);
            }
        }

        public enum c {
            DEFAULT_LAYOUT(1),
            LAYOUT_NOT_SET(0);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f21883a;

            /* access modifiers changed from: public */
            c(int i10) {
                this.f21883a = i10;
            }

            public static c forNumber(int i10) {
                if (i10 == 0) {
                    return LAYOUT_NOT_SET;
                }
                if (i10 != 1) {
                    return null;
                }
                return DEFAULT_LAYOUT;
            }

            public int getNumber() {
                return this.f21883a;
            }

            @Deprecated
            public static c valueOf(int i10) {
                return forNumber(i10);
            }
        }

        static {
            Rendering rendering = new Rendering();
            DEFAULT_INSTANCE = rendering;
            GeneratedMessageLite.registerDefaultInstance(Rendering.class, rendering);
        }

        private Rendering() {
        }

        /* access modifiers changed from: private */
        public void clearDefaultLayout() {
            if (this.layoutCase_ == 1) {
                this.layoutCase_ = 0;
                this.layout_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearEvents() {
            this.events_ = null;
        }

        /* access modifiers changed from: private */
        public void clearLayout() {
            this.layoutCase_ = 0;
            this.layout_ = null;
        }

        public static Rendering getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeDefaultLayout(Layout.Default defaultR) {
            defaultR.getClass();
            if (this.layoutCase_ != 1 || this.layout_ == Layout.Default.getDefaultInstance()) {
                this.layout_ = defaultR;
            } else {
                this.layout_ = ((Layout.Default.a) Layout.Default.newBuilder((Layout.Default) this.layout_).mergeFrom(defaultR)).buildPartial();
            }
            this.layoutCase_ = 1;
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
        public void setDefaultLayout(Layout.Default defaultR) {
            defaultR.getClass();
            this.layout_ = defaultR;
            this.layoutCase_ = 1;
        }

        /* access modifiers changed from: private */
        public void setEvents(Events events) {
            events.getClass();
            this.events_ = events;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (a5.f21473a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Rendering();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002\t", new Object[]{"layout_", "layoutCase_", Layout.Default.class, "events_"});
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

        public Layout.Default getDefaultLayout() {
            if (this.layoutCase_ == 1) {
                return (Layout.Default) this.layout_;
            }
            return Layout.Default.getDefaultInstance();
        }

        public Events getEvents() {
            Events events = this.events_;
            return events == null ? Events.getDefaultInstance() : events;
        }

        public c getLayoutCase() {
            return c.forNumber(this.layoutCase_);
        }

        public boolean hasDefaultLayout() {
            return this.layoutCase_ == 1;
        }

        public boolean hasEvents() {
            return this.events_ != null;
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

    public static final class a extends GeneratedMessageLite.Builder<FlexiblePaneOuterClass$FlexiblePane, a> implements MessageLiteOrBuilder {
        public a() {
            super(FlexiblePaneOuterClass$FlexiblePane.DEFAULT_INSTANCE);
        }
    }

    static {
        FlexiblePaneOuterClass$FlexiblePane flexiblePaneOuterClass$FlexiblePane = new FlexiblePaneOuterClass$FlexiblePane();
        DEFAULT_INSTANCE = flexiblePaneOuterClass$FlexiblePane;
        GeneratedMessageLite.registerDefaultInstance(FlexiblePaneOuterClass$FlexiblePane.class, flexiblePaneOuterClass$FlexiblePane);
    }

    private FlexiblePaneOuterClass$FlexiblePane() {
    }

    public static FlexiblePaneOuterClass$FlexiblePane getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static FlexiblePaneOuterClass$FlexiblePane parseDelimitedFrom(InputStream inputStream) {
        return (FlexiblePaneOuterClass$FlexiblePane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FlexiblePaneOuterClass$FlexiblePane parseFrom(ByteBuffer byteBuffer) {
        return (FlexiblePaneOuterClass$FlexiblePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FlexiblePaneOuterClass$FlexiblePane> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (a5.f21473a[methodToInvoke.ordinal()]) {
            case 1:
                return new FlexiblePaneOuterClass$FlexiblePane();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FlexiblePaneOuterClass$FlexiblePane> parser = PARSER;
                if (parser == null) {
                    synchronized (FlexiblePaneOuterClass$FlexiblePane.class) {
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

    public static a newBuilder(FlexiblePaneOuterClass$FlexiblePane flexiblePaneOuterClass$FlexiblePane) {
        return (a) DEFAULT_INSTANCE.createBuilder(flexiblePaneOuterClass$FlexiblePane);
    }

    public static FlexiblePaneOuterClass$FlexiblePane parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (FlexiblePaneOuterClass$FlexiblePane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FlexiblePaneOuterClass$FlexiblePane parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (FlexiblePaneOuterClass$FlexiblePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FlexiblePaneOuterClass$FlexiblePane parseFrom(ByteString byteString) {
        return (FlexiblePaneOuterClass$FlexiblePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FlexiblePaneOuterClass$FlexiblePane parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (FlexiblePaneOuterClass$FlexiblePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FlexiblePaneOuterClass$FlexiblePane parseFrom(byte[] bArr) {
        return (FlexiblePaneOuterClass$FlexiblePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FlexiblePaneOuterClass$FlexiblePane parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (FlexiblePaneOuterClass$FlexiblePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FlexiblePaneOuterClass$FlexiblePane parseFrom(InputStream inputStream) {
        return (FlexiblePaneOuterClass$FlexiblePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FlexiblePaneOuterClass$FlexiblePane parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (FlexiblePaneOuterClass$FlexiblePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FlexiblePaneOuterClass$FlexiblePane parseFrom(CodedInputStream codedInputStream) {
        return (FlexiblePaneOuterClass$FlexiblePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FlexiblePaneOuterClass$FlexiblePane parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (FlexiblePaneOuterClass$FlexiblePane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

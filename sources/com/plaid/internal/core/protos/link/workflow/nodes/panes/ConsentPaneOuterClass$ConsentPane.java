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
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$CobrandedHeaderAsset;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$HyperlinkContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.i3;
import com.plaid.internal.y1;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class ConsentPaneOuterClass$ConsentPane extends GeneratedMessageLite<ConsentPaneOuterClass$ConsentPane, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final ConsentPaneOuterClass$ConsentPane DEFAULT_INSTANCE;
    private static volatile Parser<ConsentPaneOuterClass$ConsentPane> PARSER;

    public static final class Actions extends GeneratedMessageLite<Actions, b> implements MessageLiteOrBuilder {
        public static final int BUTTON_DISCLAIMER_TAP_FIELD_NUMBER = 1;
        public static final int BUTTON_TAP_FIELD_NUMBER = 2;
        /* access modifiers changed from: private */
        public static final Actions DEFAULT_INSTANCE;
        public static final int EXIT_FIELD_NUMBER = 4;
        private static volatile Parser<Actions> PARSER = null;
        public static final int SECONDARY_BUTTON_DISCLAIMER_TAP_FIELD_NUMBER = 5;
        public static final int SECONDARY_BUTTON_TAP_FIELD_NUMBER = 3;
        private int actionCase_ = 0;
        private Object action_;

        public static final class ButtonDisclaimerTapAction extends GeneratedMessageLite<ButtonDisclaimerTapAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final ButtonDisclaimerTapAction DEFAULT_INSTANCE;
            private static volatile Parser<ButtonDisclaimerTapAction> PARSER;

            public static final class a extends GeneratedMessageLite.Builder<ButtonDisclaimerTapAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(ButtonDisclaimerTapAction.DEFAULT_INSTANCE);
                }
            }

            static {
                ButtonDisclaimerTapAction buttonDisclaimerTapAction = new ButtonDisclaimerTapAction();
                DEFAULT_INSTANCE = buttonDisclaimerTapAction;
                GeneratedMessageLite.registerDefaultInstance(ButtonDisclaimerTapAction.class, buttonDisclaimerTapAction);
            }

            private ButtonDisclaimerTapAction() {
            }

            public static ButtonDisclaimerTapAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static ButtonDisclaimerTapAction parseDelimitedFrom(InputStream inputStream) {
                return (ButtonDisclaimerTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ButtonDisclaimerTapAction parseFrom(ByteBuffer byteBuffer) {
                return (ButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ButtonDisclaimerTapAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (i3.f22362a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ButtonDisclaimerTapAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ButtonDisclaimerTapAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (ButtonDisclaimerTapAction.class) {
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

            public static a newBuilder(ButtonDisclaimerTapAction buttonDisclaimerTapAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(buttonDisclaimerTapAction);
            }

            public static ButtonDisclaimerTapAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonDisclaimerTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ButtonDisclaimerTapAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ButtonDisclaimerTapAction parseFrom(ByteString byteString) {
                return (ButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ButtonDisclaimerTapAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ButtonDisclaimerTapAction parseFrom(byte[] bArr) {
                return (ButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ButtonDisclaimerTapAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ButtonDisclaimerTapAction parseFrom(InputStream inputStream) {
                return (ButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ButtonDisclaimerTapAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ButtonDisclaimerTapAction parseFrom(CodedInputStream codedInputStream) {
                return (ButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ButtonDisclaimerTapAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class ButtonTapAction extends GeneratedMessageLite<ButtonTapAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final ButtonTapAction DEFAULT_INSTANCE;
            private static volatile Parser<ButtonTapAction> PARSER;

            public static final class a extends GeneratedMessageLite.Builder<ButtonTapAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(ButtonTapAction.DEFAULT_INSTANCE);
                }
            }

            static {
                ButtonTapAction buttonTapAction = new ButtonTapAction();
                DEFAULT_INSTANCE = buttonTapAction;
                GeneratedMessageLite.registerDefaultInstance(ButtonTapAction.class, buttonTapAction);
            }

            private ButtonTapAction() {
            }

            public static ButtonTapAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static ButtonTapAction parseDelimitedFrom(InputStream inputStream) {
                return (ButtonTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ButtonTapAction parseFrom(ByteBuffer byteBuffer) {
                return (ButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ButtonTapAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (i3.f22362a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ButtonTapAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ButtonTapAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (ButtonTapAction.class) {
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

            public static a newBuilder(ButtonTapAction buttonTapAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(buttonTapAction);
            }

            public static ButtonTapAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ButtonTapAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ButtonTapAction parseFrom(ByteString byteString) {
                return (ButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ButtonTapAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ButtonTapAction parseFrom(byte[] bArr) {
                return (ButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ButtonTapAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ButtonTapAction parseFrom(InputStream inputStream) {
                return (ButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ButtonTapAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ButtonTapAction parseFrom(CodedInputStream codedInputStream) {
                return (ButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ButtonTapAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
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
                switch (i3.f22362a[methodToInvoke.ordinal()]) {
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

        public static final class SecondaryButtonDisclaimerTapAction extends GeneratedMessageLite<SecondaryButtonDisclaimerTapAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final SecondaryButtonDisclaimerTapAction DEFAULT_INSTANCE;
            private static volatile Parser<SecondaryButtonDisclaimerTapAction> PARSER;

            public static final class a extends GeneratedMessageLite.Builder<SecondaryButtonDisclaimerTapAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(SecondaryButtonDisclaimerTapAction.DEFAULT_INSTANCE);
                }
            }

            static {
                SecondaryButtonDisclaimerTapAction secondaryButtonDisclaimerTapAction = new SecondaryButtonDisclaimerTapAction();
                DEFAULT_INSTANCE = secondaryButtonDisclaimerTapAction;
                GeneratedMessageLite.registerDefaultInstance(SecondaryButtonDisclaimerTapAction.class, secondaryButtonDisclaimerTapAction);
            }

            private SecondaryButtonDisclaimerTapAction() {
            }

            public static SecondaryButtonDisclaimerTapAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static SecondaryButtonDisclaimerTapAction parseDelimitedFrom(InputStream inputStream) {
                return (SecondaryButtonDisclaimerTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SecondaryButtonDisclaimerTapAction parseFrom(ByteBuffer byteBuffer) {
                return (SecondaryButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<SecondaryButtonDisclaimerTapAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (i3.f22362a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new SecondaryButtonDisclaimerTapAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<SecondaryButtonDisclaimerTapAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (SecondaryButtonDisclaimerTapAction.class) {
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

            public static a newBuilder(SecondaryButtonDisclaimerTapAction secondaryButtonDisclaimerTapAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(secondaryButtonDisclaimerTapAction);
            }

            public static SecondaryButtonDisclaimerTapAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SecondaryButtonDisclaimerTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SecondaryButtonDisclaimerTapAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (SecondaryButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static SecondaryButtonDisclaimerTapAction parseFrom(ByteString byteString) {
                return (SecondaryButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static SecondaryButtonDisclaimerTapAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (SecondaryButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static SecondaryButtonDisclaimerTapAction parseFrom(byte[] bArr) {
                return (SecondaryButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static SecondaryButtonDisclaimerTapAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (SecondaryButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static SecondaryButtonDisclaimerTapAction parseFrom(InputStream inputStream) {
                return (SecondaryButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SecondaryButtonDisclaimerTapAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SecondaryButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SecondaryButtonDisclaimerTapAction parseFrom(CodedInputStream codedInputStream) {
                return (SecondaryButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static SecondaryButtonDisclaimerTapAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SecondaryButtonDisclaimerTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class SecondaryButtonTapAction extends GeneratedMessageLite<SecondaryButtonTapAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final SecondaryButtonTapAction DEFAULT_INSTANCE;
            private static volatile Parser<SecondaryButtonTapAction> PARSER;

            public static final class a extends GeneratedMessageLite.Builder<SecondaryButtonTapAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(SecondaryButtonTapAction.DEFAULT_INSTANCE);
                }
            }

            static {
                SecondaryButtonTapAction secondaryButtonTapAction = new SecondaryButtonTapAction();
                DEFAULT_INSTANCE = secondaryButtonTapAction;
                GeneratedMessageLite.registerDefaultInstance(SecondaryButtonTapAction.class, secondaryButtonTapAction);
            }

            private SecondaryButtonTapAction() {
            }

            public static SecondaryButtonTapAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static SecondaryButtonTapAction parseDelimitedFrom(InputStream inputStream) {
                return (SecondaryButtonTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SecondaryButtonTapAction parseFrom(ByteBuffer byteBuffer) {
                return (SecondaryButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<SecondaryButtonTapAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (i3.f22362a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new SecondaryButtonTapAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<SecondaryButtonTapAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (SecondaryButtonTapAction.class) {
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

            public static a newBuilder(SecondaryButtonTapAction secondaryButtonTapAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(secondaryButtonTapAction);
            }

            public static SecondaryButtonTapAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SecondaryButtonTapAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SecondaryButtonTapAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (SecondaryButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static SecondaryButtonTapAction parseFrom(ByteString byteString) {
                return (SecondaryButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static SecondaryButtonTapAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (SecondaryButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static SecondaryButtonTapAction parseFrom(byte[] bArr) {
                return (SecondaryButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static SecondaryButtonTapAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (SecondaryButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static SecondaryButtonTapAction parseFrom(InputStream inputStream) {
                return (SecondaryButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SecondaryButtonTapAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SecondaryButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SecondaryButtonTapAction parseFrom(CodedInputStream codedInputStream) {
                return (SecondaryButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static SecondaryButtonTapAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SecondaryButtonTapAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public enum a {
            BUTTON_DISCLAIMER_TAP(1),
            BUTTON_TAP(2),
            SECONDARY_BUTTON_TAP(3),
            SECONDARY_BUTTON_DISCLAIMER_TAP(5),
            EXIT(4),
            ACTION_NOT_SET(0);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f21851a;

            /* access modifiers changed from: public */
            a(int i10) {
                this.f21851a = i10;
            }

            public static a forNumber(int i10) {
                if (i10 == 0) {
                    return ACTION_NOT_SET;
                }
                if (i10 == 1) {
                    return BUTTON_DISCLAIMER_TAP;
                }
                if (i10 == 2) {
                    return BUTTON_TAP;
                }
                if (i10 == 3) {
                    return SECONDARY_BUTTON_TAP;
                }
                if (i10 == 4) {
                    return EXIT;
                }
                if (i10 != 5) {
                    return null;
                }
                return SECONDARY_BUTTON_DISCLAIMER_TAP;
            }

            public int getNumber() {
                return this.f21851a;
            }

            @Deprecated
            public static a valueOf(int i10) {
                return forNumber(i10);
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
        public void clearButtonDisclaimerTap() {
            if (this.actionCase_ == 1) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearButtonTap() {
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

        /* access modifiers changed from: private */
        public void clearSecondaryButtonDisclaimerTap() {
            if (this.actionCase_ == 5) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearSecondaryButtonTap() {
            if (this.actionCase_ == 3) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        public static Actions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeButtonDisclaimerTap(ButtonDisclaimerTapAction buttonDisclaimerTapAction) {
            buttonDisclaimerTapAction.getClass();
            if (this.actionCase_ != 1 || this.action_ == ButtonDisclaimerTapAction.getDefaultInstance()) {
                this.action_ = buttonDisclaimerTapAction;
            } else {
                this.action_ = ((ButtonDisclaimerTapAction.a) ButtonDisclaimerTapAction.newBuilder((ButtonDisclaimerTapAction) this.action_).mergeFrom(buttonDisclaimerTapAction)).buildPartial();
            }
            this.actionCase_ = 1;
        }

        /* access modifiers changed from: private */
        public void mergeButtonTap(ButtonTapAction buttonTapAction) {
            buttonTapAction.getClass();
            if (this.actionCase_ != 2 || this.action_ == ButtonTapAction.getDefaultInstance()) {
                this.action_ = buttonTapAction;
            } else {
                this.action_ = ((ButtonTapAction.a) ButtonTapAction.newBuilder((ButtonTapAction) this.action_).mergeFrom(buttonTapAction)).buildPartial();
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

        /* access modifiers changed from: private */
        public void mergeSecondaryButtonDisclaimerTap(SecondaryButtonDisclaimerTapAction secondaryButtonDisclaimerTapAction) {
            secondaryButtonDisclaimerTapAction.getClass();
            if (this.actionCase_ != 5 || this.action_ == SecondaryButtonDisclaimerTapAction.getDefaultInstance()) {
                this.action_ = secondaryButtonDisclaimerTapAction;
            } else {
                this.action_ = ((SecondaryButtonDisclaimerTapAction.a) SecondaryButtonDisclaimerTapAction.newBuilder((SecondaryButtonDisclaimerTapAction) this.action_).mergeFrom(secondaryButtonDisclaimerTapAction)).buildPartial();
            }
            this.actionCase_ = 5;
        }

        /* access modifiers changed from: private */
        public void mergeSecondaryButtonTap(SecondaryButtonTapAction secondaryButtonTapAction) {
            secondaryButtonTapAction.getClass();
            if (this.actionCase_ != 3 || this.action_ == SecondaryButtonTapAction.getDefaultInstance()) {
                this.action_ = secondaryButtonTapAction;
            } else {
                this.action_ = ((SecondaryButtonTapAction.a) SecondaryButtonTapAction.newBuilder((SecondaryButtonTapAction) this.action_).mergeFrom(secondaryButtonTapAction)).buildPartial();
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
        public void setButtonDisclaimerTap(ButtonDisclaimerTapAction buttonDisclaimerTapAction) {
            buttonDisclaimerTapAction.getClass();
            this.action_ = buttonDisclaimerTapAction;
            this.actionCase_ = 1;
        }

        /* access modifiers changed from: private */
        public void setButtonTap(ButtonTapAction buttonTapAction) {
            buttonTapAction.getClass();
            this.action_ = buttonTapAction;
            this.actionCase_ = 2;
        }

        /* access modifiers changed from: private */
        public void setExit(ExitAction exitAction) {
            exitAction.getClass();
            this.action_ = exitAction;
            this.actionCase_ = 4;
        }

        /* access modifiers changed from: private */
        public void setSecondaryButtonDisclaimerTap(SecondaryButtonDisclaimerTapAction secondaryButtonDisclaimerTapAction) {
            secondaryButtonDisclaimerTapAction.getClass();
            this.action_ = secondaryButtonDisclaimerTapAction;
            this.actionCase_ = 5;
        }

        /* access modifiers changed from: private */
        public void setSecondaryButtonTap(SecondaryButtonTapAction secondaryButtonTapAction) {
            secondaryButtonTapAction.getClass();
            this.action_ = secondaryButtonTapAction;
            this.actionCase_ = 3;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (i3.f22362a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Actions();
                case 2:
                    return new b();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000", new Object[]{"action_", "actionCase_", ButtonDisclaimerTapAction.class, ButtonTapAction.class, SecondaryButtonTapAction.class, ExitAction.class, SecondaryButtonDisclaimerTapAction.class});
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

        public ButtonDisclaimerTapAction getButtonDisclaimerTap() {
            if (this.actionCase_ == 1) {
                return (ButtonDisclaimerTapAction) this.action_;
            }
            return ButtonDisclaimerTapAction.getDefaultInstance();
        }

        public ButtonTapAction getButtonTap() {
            if (this.actionCase_ == 2) {
                return (ButtonTapAction) this.action_;
            }
            return ButtonTapAction.getDefaultInstance();
        }

        public ExitAction getExit() {
            if (this.actionCase_ == 4) {
                return (ExitAction) this.action_;
            }
            return ExitAction.getDefaultInstance();
        }

        public SecondaryButtonDisclaimerTapAction getSecondaryButtonDisclaimerTap() {
            if (this.actionCase_ == 5) {
                return (SecondaryButtonDisclaimerTapAction) this.action_;
            }
            return SecondaryButtonDisclaimerTapAction.getDefaultInstance();
        }

        public SecondaryButtonTapAction getSecondaryButtonTap() {
            if (this.actionCase_ == 3) {
                return (SecondaryButtonTapAction) this.action_;
            }
            return SecondaryButtonTapAction.getDefaultInstance();
        }

        public boolean hasButtonDisclaimerTap() {
            return this.actionCase_ == 1;
        }

        public boolean hasButtonTap() {
            return this.actionCase_ == 2;
        }

        public boolean hasExit() {
            return this.actionCase_ == 4;
        }

        public boolean hasSecondaryButtonDisclaimerTap() {
            return this.actionCase_ == 5;
        }

        public boolean hasSecondaryButtonTap() {
            return this.actionCase_ == 3;
        }

        public static final class b extends GeneratedMessageLite.Builder<Actions, b> implements MessageLiteOrBuilder {
            public b() {
                super(Actions.DEFAULT_INSTANCE);
            }

            public b a(ButtonDisclaimerTapAction buttonDisclaimerTapAction) {
                copyOnWrite();
                ((Actions) this.instance).setButtonDisclaimerTap(buttonDisclaimerTapAction);
                return this;
            }

            public b a(ButtonTapAction buttonTapAction) {
                copyOnWrite();
                ((Actions) this.instance).setButtonTap(buttonTapAction);
                return this;
            }

            public b a(SecondaryButtonTapAction secondaryButtonTapAction) {
                copyOnWrite();
                ((Actions) this.instance).setSecondaryButtonTap(secondaryButtonTapAction);
                return this;
            }

            public b a(SecondaryButtonDisclaimerTapAction secondaryButtonDisclaimerTapAction) {
                copyOnWrite();
                ((Actions) this.instance).setSecondaryButtonDisclaimerTap(secondaryButtonDisclaimerTapAction);
                return this;
            }

            public b a(ExitAction exitAction) {
                copyOnWrite();
                ((Actions) this.instance).setExit(exitAction);
                return this;
            }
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

    public static final class DisclaimerText extends GeneratedMessageLite<DisclaimerText, b> implements MessageLiteOrBuilder {
        public static final int ADDITIONAL_ACTIONS_FIELD_NUMBER = 2;
        public static final int ATTRIBUTED_TEXT_FIELD_NUMBER = 1;
        /* access modifiers changed from: private */
        public static final DisclaimerText DEFAULT_INSTANCE;
        private static volatile Parser<DisclaimerText> PARSER;
        private MapFieldLite<String, Actions> additionalActions_ = MapFieldLite.emptyMapField();
        private Common$AttributedLocalizedString attributedText_;

        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            public static final MapEntryLite<String, Actions> f21852a = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Actions.getDefaultInstance());
        }

        public static final class b extends GeneratedMessageLite.Builder<DisclaimerText, b> implements MessageLiteOrBuilder {
            public b() {
                super(DisclaimerText.DEFAULT_INSTANCE);
            }
        }

        static {
            DisclaimerText disclaimerText = new DisclaimerText();
            DEFAULT_INSTANCE = disclaimerText;
            GeneratedMessageLite.registerDefaultInstance(DisclaimerText.class, disclaimerText);
        }

        private DisclaimerText() {
        }

        /* access modifiers changed from: private */
        public void clearAttributedText() {
            this.attributedText_ = null;
        }

        public static DisclaimerText getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public Map<String, Actions> getMutableAdditionalActionsMap() {
            return internalGetMutableAdditionalActions();
        }

        private MapFieldLite<String, Actions> internalGetAdditionalActions() {
            return this.additionalActions_;
        }

        private MapFieldLite<String, Actions> internalGetMutableAdditionalActions() {
            if (!this.additionalActions_.isMutable()) {
                this.additionalActions_ = this.additionalActions_.mutableCopy();
            }
            return this.additionalActions_;
        }

        /* access modifiers changed from: private */
        public void mergeAttributedText(Common$AttributedLocalizedString common$AttributedLocalizedString) {
            common$AttributedLocalizedString.getClass();
            Common$AttributedLocalizedString common$AttributedLocalizedString2 = this.attributedText_;
            if (common$AttributedLocalizedString2 == null || common$AttributedLocalizedString2 == Common$AttributedLocalizedString.getDefaultInstance()) {
                this.attributedText_ = common$AttributedLocalizedString;
            } else {
                this.attributedText_ = (Common$AttributedLocalizedString) ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder(this.attributedText_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
            }
        }

        public static b newBuilder() {
            return (b) DEFAULT_INSTANCE.createBuilder();
        }

        public static DisclaimerText parseDelimitedFrom(InputStream inputStream) {
            return (DisclaimerText) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DisclaimerText parseFrom(ByteBuffer byteBuffer) {
            return (DisclaimerText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DisclaimerText> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setAttributedText(Common$AttributedLocalizedString common$AttributedLocalizedString) {
            common$AttributedLocalizedString.getClass();
            this.attributedText_ = common$AttributedLocalizedString;
        }

        public boolean containsAdditionalActions(String str) {
            str.getClass();
            return internalGetAdditionalActions().containsKey(str);
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (i3.f22362a[methodToInvoke.ordinal()]) {
                case 1:
                    return new DisclaimerText();
                case 2:
                    return new b();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\t\u00022", new Object[]{"attributedText_", "additionalActions_", a.f21852a});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DisclaimerText> parser = PARSER;
                    if (parser == null) {
                        synchronized (DisclaimerText.class) {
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
        public Map<String, Actions> getAdditionalActions() {
            return getAdditionalActionsMap();
        }

        public int getAdditionalActionsCount() {
            return internalGetAdditionalActions().size();
        }

        public Map<String, Actions> getAdditionalActionsMap() {
            return Collections.unmodifiableMap(internalGetAdditionalActions());
        }

        public Actions getAdditionalActionsOrDefault(String str, Actions actions) {
            str.getClass();
            MapFieldLite<String, Actions> internalGetAdditionalActions = internalGetAdditionalActions();
            if (internalGetAdditionalActions.containsKey(str)) {
                return internalGetAdditionalActions.get(str);
            }
            return actions;
        }

        public Actions getAdditionalActionsOrThrow(String str) {
            str.getClass();
            MapFieldLite<String, Actions> internalGetAdditionalActions = internalGetAdditionalActions();
            if (internalGetAdditionalActions.containsKey(str)) {
                return internalGetAdditionalActions.get(str);
            }
            throw new IllegalArgumentException();
        }

        public Common$AttributedLocalizedString getAttributedText() {
            Common$AttributedLocalizedString common$AttributedLocalizedString = this.attributedText_;
            return common$AttributedLocalizedString == null ? Common$AttributedLocalizedString.getDefaultInstance() : common$AttributedLocalizedString;
        }

        public boolean hasAttributedText() {
            return this.attributedText_ != null;
        }

        public static b newBuilder(DisclaimerText disclaimerText) {
            return (b) DEFAULT_INSTANCE.createBuilder(disclaimerText);
        }

        public static DisclaimerText parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (DisclaimerText) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DisclaimerText parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (DisclaimerText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DisclaimerText parseFrom(ByteString byteString) {
            return (DisclaimerText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DisclaimerText parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (DisclaimerText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DisclaimerText parseFrom(byte[] bArr) {
            return (DisclaimerText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DisclaimerText parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (DisclaimerText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DisclaimerText parseFrom(InputStream inputStream) {
            return (DisclaimerText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DisclaimerText parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (DisclaimerText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DisclaimerText parseFrom(CodedInputStream codedInputStream) {
            return (DisclaimerText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DisclaimerText parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (DisclaimerText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class Rendering extends GeneratedMessageLite<Rendering, a> implements MessageLiteOrBuilder {
        public static final int ACCORDION_FIELD_NUMBER = 17;
        public static final int BUTTON_DISCLAIMER_FIELD_NUMBER = 4;
        public static final int BUTTON_DISCLAIMER_TEXT_FIELD_NUMBER = 8;
        public static final int BUTTON_FIELD_NUMBER = 5;
        public static final int CONTENT_FIELD_NUMBER = 15;
        public static final int CO_BRANDED_ASSET_FIELD_NUMBER = 12;
        /* access modifiers changed from: private */
        public static final Rendering DEFAULT_INSTANCE;
        public static final int EVENTS_FIELD_NUMBER = 7;
        public static final int HEADER_ASSET_FIELD_NUMBER = 1;
        public static final int HEADER_FIELD_NUMBER = 2;
        public static final int HEADER_STYLE_FIELD_NUMBER = 14;
        private static volatile Parser<Rendering> PARSER = null;
        public static final int PLAID_BRANDED_ASSET_FIELD_NUMBER = 9;
        public static final int SECONDARY_BUTTON_FIELD_NUMBER = 6;
        public static final int SECONDARY_CONTENT_FIELD_NUMBER = 16;
        public static final int SECTIONS_FIELD_NUMBER = 3;
        public static final int SECTION_FIELD_NUMBER = 18;
        public static final int SHOW_ACTION_DIVIDER_LINE_FIELD_NUMBER = 11;
        private DisclaimerText buttonDisclaimerText_;
        private Common$HyperlinkContent buttonDisclaimer_;
        private Common$ButtonContent button_;
        private Common$AttributedLocalizedString content_;
        private Events events_;
        private int headerAssetConfigCase_ = 0;
        private Object headerAssetConfig_;
        private Common$RenderedAssetAppearance headerAsset_;
        private int headerStyle_;
        private Common$LocalizedString header_;
        private int paneContentCase_ = 0;
        private Object paneContent_;
        private Common$ButtonContent secondaryButton_;
        private Common$AttributedLocalizedString secondaryContent_;
        private Internal.ProtobufList<Section> sections_ = GeneratedMessageLite.emptyProtobufList();
        private boolean showActionDividerLine_;

        public static final class AccordionContent extends GeneratedMessageLite<AccordionContent, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final AccordionContent DEFAULT_INSTANCE;
            public static final int ITEMS_FIELD_NUMBER = 1;
            private static volatile Parser<AccordionContent> PARSER;
            private Internal.ProtobufList<Common$AccordionItem> items_ = GeneratedMessageLite.emptyProtobufList();

            public static final class a extends GeneratedMessageLite.Builder<AccordionContent, a> implements MessageLiteOrBuilder {
                public a() {
                    super(AccordionContent.DEFAULT_INSTANCE);
                }
            }

            static {
                AccordionContent accordionContent = new AccordionContent();
                DEFAULT_INSTANCE = accordionContent;
                GeneratedMessageLite.registerDefaultInstance(AccordionContent.class, accordionContent);
            }

            private AccordionContent() {
            }

            /* access modifiers changed from: private */
            public void addAllItems(Iterable<? extends Common$AccordionItem> iterable) {
                ensureItemsIsMutable();
                AbstractMessageLite.addAll(iterable, this.items_);
            }

            /* access modifiers changed from: private */
            public void addItems(Common$AccordionItem common$AccordionItem) {
                common$AccordionItem.getClass();
                ensureItemsIsMutable();
                this.items_.add(common$AccordionItem);
            }

            /* access modifiers changed from: private */
            public void clearItems() {
                this.items_ = GeneratedMessageLite.emptyProtobufList();
            }

            private void ensureItemsIsMutable() {
                Internal.ProtobufList<Common$AccordionItem> protobufList = this.items_;
                if (!protobufList.isModifiable()) {
                    this.items_ = GeneratedMessageLite.mutableCopy(protobufList);
                }
            }

            public static AccordionContent getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static AccordionContent parseDelimitedFrom(InputStream inputStream) {
                return (AccordionContent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static AccordionContent parseFrom(ByteBuffer byteBuffer) {
                return (AccordionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<AccordionContent> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void removeItems(int i10) {
                ensureItemsIsMutable();
                this.items_.remove(i10);
            }

            /* access modifiers changed from: private */
            public void setItems(int i10, Common$AccordionItem common$AccordionItem) {
                common$AccordionItem.getClass();
                ensureItemsIsMutable();
                this.items_.set(i10, common$AccordionItem);
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (i3.f22362a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new AccordionContent();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"items_", Common$AccordionItem.class});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<AccordionContent> parser = PARSER;
                        if (parser == null) {
                            synchronized (AccordionContent.class) {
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

            public Common$AccordionItem getItems(int i10) {
                return this.items_.get(i10);
            }

            public int getItemsCount() {
                return this.items_.size();
            }

            public List<Common$AccordionItem> getItemsList() {
                return this.items_;
            }

            public y1 getItemsOrBuilder(int i10) {
                return this.items_.get(i10);
            }

            public List<? extends y1> getItemsOrBuilderList() {
                return this.items_;
            }

            public static a newBuilder(AccordionContent accordionContent) {
                return (a) DEFAULT_INSTANCE.createBuilder(accordionContent);
            }

            public static AccordionContent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (AccordionContent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static AccordionContent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (AccordionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static AccordionContent parseFrom(ByteString byteString) {
                return (AccordionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            /* access modifiers changed from: private */
            public void addItems(int i10, Common$AccordionItem common$AccordionItem) {
                common$AccordionItem.getClass();
                ensureItemsIsMutable();
                this.items_.add(i10, common$AccordionItem);
            }

            public static AccordionContent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (AccordionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static AccordionContent parseFrom(byte[] bArr) {
                return (AccordionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static AccordionContent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (AccordionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static AccordionContent parseFrom(InputStream inputStream) {
                return (AccordionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static AccordionContent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (AccordionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static AccordionContent parseFrom(CodedInputStream codedInputStream) {
                return (AccordionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static AccordionContent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (AccordionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class Events extends GeneratedMessageLite<Events, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final Events DEFAULT_INSTANCE;
            public static final int ON_APPEAR_FIELD_NUMBER = 1;
            public static final int ON_BUTTON_DISCLAIMER_TAP_FIELD_NUMBER = 2;
            public static final int ON_BUTTON_TAP_FIELD_NUMBER = 3;
            public static final int ON_SECONDARY_BUTTON_TAP_FIELD_NUMBER = 4;
            public static final int ON_SECONDARY_DISCLAIMER_BUTTON_TAP_FIELD_NUMBER = 5;
            private static volatile Parser<Events> PARSER;
            private Internal.ProtobufList<Common$SDKEvent> onAppear_ = GeneratedMessageLite.emptyProtobufList();
            private Common$SDKEvent onButtonDisclaimerTap_;
            private Common$SDKEvent onButtonTap_;
            private Common$SDKEvent onSecondaryButtonTap_;
            private Common$SDKEvent onSecondaryDisclaimerButtonTap_;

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

            /* access modifiers changed from: private */
            public void clearOnButtonDisclaimerTap() {
                this.onButtonDisclaimerTap_ = null;
            }

            /* access modifiers changed from: private */
            public void clearOnButtonTap() {
                this.onButtonTap_ = null;
            }

            /* access modifiers changed from: private */
            public void clearOnSecondaryButtonTap() {
                this.onSecondaryButtonTap_ = null;
            }

            /* access modifiers changed from: private */
            public void clearOnSecondaryDisclaimerButtonTap() {
                this.onSecondaryDisclaimerButtonTap_ = null;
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

            /* access modifiers changed from: private */
            public void mergeOnButtonDisclaimerTap(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                Common$SDKEvent common$SDKEvent2 = this.onButtonDisclaimerTap_;
                if (common$SDKEvent2 == null || common$SDKEvent2 == Common$SDKEvent.getDefaultInstance()) {
                    this.onButtonDisclaimerTap_ = common$SDKEvent;
                } else {
                    this.onButtonDisclaimerTap_ = (Common$SDKEvent) ((Common$SDKEvent.a) Common$SDKEvent.newBuilder(this.onButtonDisclaimerTap_).mergeFrom(common$SDKEvent)).buildPartial();
                }
            }

            /* access modifiers changed from: private */
            public void mergeOnButtonTap(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                Common$SDKEvent common$SDKEvent2 = this.onButtonTap_;
                if (common$SDKEvent2 == null || common$SDKEvent2 == Common$SDKEvent.getDefaultInstance()) {
                    this.onButtonTap_ = common$SDKEvent;
                } else {
                    this.onButtonTap_ = (Common$SDKEvent) ((Common$SDKEvent.a) Common$SDKEvent.newBuilder(this.onButtonTap_).mergeFrom(common$SDKEvent)).buildPartial();
                }
            }

            /* access modifiers changed from: private */
            public void mergeOnSecondaryButtonTap(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                Common$SDKEvent common$SDKEvent2 = this.onSecondaryButtonTap_;
                if (common$SDKEvent2 == null || common$SDKEvent2 == Common$SDKEvent.getDefaultInstance()) {
                    this.onSecondaryButtonTap_ = common$SDKEvent;
                } else {
                    this.onSecondaryButtonTap_ = (Common$SDKEvent) ((Common$SDKEvent.a) Common$SDKEvent.newBuilder(this.onSecondaryButtonTap_).mergeFrom(common$SDKEvent)).buildPartial();
                }
            }

            /* access modifiers changed from: private */
            public void mergeOnSecondaryDisclaimerButtonTap(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                Common$SDKEvent common$SDKEvent2 = this.onSecondaryDisclaimerButtonTap_;
                if (common$SDKEvent2 == null || common$SDKEvent2 == Common$SDKEvent.getDefaultInstance()) {
                    this.onSecondaryDisclaimerButtonTap_ = common$SDKEvent;
                } else {
                    this.onSecondaryDisclaimerButtonTap_ = (Common$SDKEvent) ((Common$SDKEvent.a) Common$SDKEvent.newBuilder(this.onSecondaryDisclaimerButtonTap_).mergeFrom(common$SDKEvent)).buildPartial();
                }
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

            /* access modifiers changed from: private */
            public void setOnButtonDisclaimerTap(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                this.onButtonDisclaimerTap_ = common$SDKEvent;
            }

            /* access modifiers changed from: private */
            public void setOnButtonTap(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                this.onButtonTap_ = common$SDKEvent;
            }

            /* access modifiers changed from: private */
            public void setOnSecondaryButtonTap(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                this.onSecondaryButtonTap_ = common$SDKEvent;
            }

            /* access modifiers changed from: private */
            public void setOnSecondaryDisclaimerButtonTap(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                this.onSecondaryDisclaimerButtonTap_ = common$SDKEvent;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (i3.f22362a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Events();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002\t\u0003\t\u0004\t\u0005\t", new Object[]{"onAppear_", Common$SDKEvent.class, "onButtonDisclaimerTap_", "onButtonTap_", "onSecondaryButtonTap_", "onSecondaryDisclaimerButtonTap_"});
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

            public Common$SDKEvent getOnButtonDisclaimerTap() {
                Common$SDKEvent common$SDKEvent = this.onButtonDisclaimerTap_;
                return common$SDKEvent == null ? Common$SDKEvent.getDefaultInstance() : common$SDKEvent;
            }

            public Common$SDKEvent getOnButtonTap() {
                Common$SDKEvent common$SDKEvent = this.onButtonTap_;
                return common$SDKEvent == null ? Common$SDKEvent.getDefaultInstance() : common$SDKEvent;
            }

            public Common$SDKEvent getOnSecondaryButtonTap() {
                Common$SDKEvent common$SDKEvent = this.onSecondaryButtonTap_;
                return common$SDKEvent == null ? Common$SDKEvent.getDefaultInstance() : common$SDKEvent;
            }

            public Common$SDKEvent getOnSecondaryDisclaimerButtonTap() {
                Common$SDKEvent common$SDKEvent = this.onSecondaryDisclaimerButtonTap_;
                return common$SDKEvent == null ? Common$SDKEvent.getDefaultInstance() : common$SDKEvent;
            }

            public boolean hasOnButtonDisclaimerTap() {
                return this.onButtonDisclaimerTap_ != null;
            }

            public boolean hasOnButtonTap() {
                return this.onButtonTap_ != null;
            }

            public boolean hasOnSecondaryButtonTap() {
                return this.onSecondaryButtonTap_ != null;
            }

            public boolean hasOnSecondaryDisclaimerButtonTap() {
                return this.onSecondaryDisclaimerButtonTap_ != null;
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

        public static final class Section extends GeneratedMessageLite<Section, a> implements e {
            public static final int ATTRIBUTED_DESCRIPTION_FIELD_NUMBER = 4;
            /* access modifiers changed from: private */
            public static final Section DEFAULT_INSTANCE;
            public static final int DESCRIPTION_FIELD_NUMBER = 2;
            public static final int HEADER_FIELD_NUMBER = 1;
            public static final int ICON_FIELD_NUMBER = 3;
            private static volatile Parser<Section> PARSER;
            private Common$AttributedLocalizedString attributedDescription_;
            private Common$LocalizedString description_;
            private Common$LocalizedString header_;
            private Common$RenderedAssetAppearance icon_;

            public static final class a extends GeneratedMessageLite.Builder<Section, a> implements e {
                public a() {
                    super(Section.DEFAULT_INSTANCE);
                }
            }

            static {
                Section section = new Section();
                DEFAULT_INSTANCE = section;
                GeneratedMessageLite.registerDefaultInstance(Section.class, section);
            }

            private Section() {
            }

            /* access modifiers changed from: private */
            public void clearAttributedDescription() {
                this.attributedDescription_ = null;
            }

            /* access modifiers changed from: private */
            public void clearDescription() {
                this.description_ = null;
            }

            /* access modifiers changed from: private */
            public void clearHeader() {
                this.header_ = null;
            }

            /* access modifiers changed from: private */
            public void clearIcon() {
                this.icon_ = null;
            }

            public static Section getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* access modifiers changed from: private */
            public void mergeAttributedDescription(Common$AttributedLocalizedString common$AttributedLocalizedString) {
                common$AttributedLocalizedString.getClass();
                Common$AttributedLocalizedString common$AttributedLocalizedString2 = this.attributedDescription_;
                if (common$AttributedLocalizedString2 == null || common$AttributedLocalizedString2 == Common$AttributedLocalizedString.getDefaultInstance()) {
                    this.attributedDescription_ = common$AttributedLocalizedString;
                } else {
                    this.attributedDescription_ = (Common$AttributedLocalizedString) ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder(this.attributedDescription_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
                }
            }

            /* access modifiers changed from: private */
            public void mergeDescription(Common$LocalizedString common$LocalizedString) {
                common$LocalizedString.getClass();
                Common$LocalizedString common$LocalizedString2 = this.description_;
                if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
                    this.description_ = common$LocalizedString;
                } else {
                    this.description_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.description_).mergeFrom(common$LocalizedString)).buildPartial();
                }
            }

            /* access modifiers changed from: private */
            public void mergeHeader(Common$LocalizedString common$LocalizedString) {
                common$LocalizedString.getClass();
                Common$LocalizedString common$LocalizedString2 = this.header_;
                if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
                    this.header_ = common$LocalizedString;
                } else {
                    this.header_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.header_).mergeFrom(common$LocalizedString)).buildPartial();
                }
            }

            /* access modifiers changed from: private */
            public void mergeIcon(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
                common$RenderedAssetAppearance.getClass();
                Common$RenderedAssetAppearance common$RenderedAssetAppearance2 = this.icon_;
                if (common$RenderedAssetAppearance2 == null || common$RenderedAssetAppearance2 == Common$RenderedAssetAppearance.getDefaultInstance()) {
                    this.icon_ = common$RenderedAssetAppearance;
                } else {
                    this.icon_ = (Common$RenderedAssetAppearance) ((Common$RenderedAssetAppearance.a) Common$RenderedAssetAppearance.newBuilder(this.icon_).mergeFrom(common$RenderedAssetAppearance)).buildPartial();
                }
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static Section parseDelimitedFrom(InputStream inputStream) {
                return (Section) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Section parseFrom(ByteBuffer byteBuffer) {
                return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Section> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setAttributedDescription(Common$AttributedLocalizedString common$AttributedLocalizedString) {
                common$AttributedLocalizedString.getClass();
                this.attributedDescription_ = common$AttributedLocalizedString;
            }

            /* access modifiers changed from: private */
            public void setDescription(Common$LocalizedString common$LocalizedString) {
                common$LocalizedString.getClass();
                this.description_ = common$LocalizedString;
            }

            /* access modifiers changed from: private */
            public void setHeader(Common$LocalizedString common$LocalizedString) {
                common$LocalizedString.getClass();
                this.header_ = common$LocalizedString;
            }

            /* access modifiers changed from: private */
            public void setIcon(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
                common$RenderedAssetAppearance.getClass();
                this.icon_ = common$RenderedAssetAppearance;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (i3.f22362a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Section();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\t\u0003\t\u0004\t", new Object[]{"header_", "description_", "icon_", "attributedDescription_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Section> parser = PARSER;
                        if (parser == null) {
                            synchronized (Section.class) {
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

            public Common$AttributedLocalizedString getAttributedDescription() {
                Common$AttributedLocalizedString common$AttributedLocalizedString = this.attributedDescription_;
                return common$AttributedLocalizedString == null ? Common$AttributedLocalizedString.getDefaultInstance() : common$AttributedLocalizedString;
            }

            public Common$LocalizedString getDescription() {
                Common$LocalizedString common$LocalizedString = this.description_;
                return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
            }

            public Common$LocalizedString getHeader() {
                Common$LocalizedString common$LocalizedString = this.header_;
                return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
            }

            public Common$RenderedAssetAppearance getIcon() {
                Common$RenderedAssetAppearance common$RenderedAssetAppearance = this.icon_;
                return common$RenderedAssetAppearance == null ? Common$RenderedAssetAppearance.getDefaultInstance() : common$RenderedAssetAppearance;
            }

            public boolean hasAttributedDescription() {
                return this.attributedDescription_ != null;
            }

            public boolean hasDescription() {
                return this.description_ != null;
            }

            public boolean hasHeader() {
                return this.header_ != null;
            }

            public boolean hasIcon() {
                return this.icon_ != null;
            }

            public static a newBuilder(Section section) {
                return (a) DEFAULT_INSTANCE.createBuilder(section);
            }

            public static Section parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Section) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Section parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Section parseFrom(ByteString byteString) {
                return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Section parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Section parseFrom(byte[] bArr) {
                return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Section parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Section parseFrom(InputStream inputStream) {
                return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Section parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Section parseFrom(CodedInputStream codedInputStream) {
                return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Section parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class SectionContent extends GeneratedMessageLite<SectionContent, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final SectionContent DEFAULT_INSTANCE;
            public static final int ITEMS_FIELD_NUMBER = 1;
            private static volatile Parser<SectionContent> PARSER;
            private Internal.ProtobufList<Section> items_ = GeneratedMessageLite.emptyProtobufList();

            public static final class a extends GeneratedMessageLite.Builder<SectionContent, a> implements MessageLiteOrBuilder {
                public a() {
                    super(SectionContent.DEFAULT_INSTANCE);
                }
            }

            static {
                SectionContent sectionContent = new SectionContent();
                DEFAULT_INSTANCE = sectionContent;
                GeneratedMessageLite.registerDefaultInstance(SectionContent.class, sectionContent);
            }

            private SectionContent() {
            }

            /* access modifiers changed from: private */
            public void addAllItems(Iterable<? extends Section> iterable) {
                ensureItemsIsMutable();
                AbstractMessageLite.addAll(iterable, this.items_);
            }

            /* access modifiers changed from: private */
            public void addItems(Section section) {
                section.getClass();
                ensureItemsIsMutable();
                this.items_.add(section);
            }

            /* access modifiers changed from: private */
            public void clearItems() {
                this.items_ = GeneratedMessageLite.emptyProtobufList();
            }

            private void ensureItemsIsMutable() {
                Internal.ProtobufList<Section> protobufList = this.items_;
                if (!protobufList.isModifiable()) {
                    this.items_ = GeneratedMessageLite.mutableCopy(protobufList);
                }
            }

            public static SectionContent getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static SectionContent parseDelimitedFrom(InputStream inputStream) {
                return (SectionContent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SectionContent parseFrom(ByteBuffer byteBuffer) {
                return (SectionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<SectionContent> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void removeItems(int i10) {
                ensureItemsIsMutable();
                this.items_.remove(i10);
            }

            /* access modifiers changed from: private */
            public void setItems(int i10, Section section) {
                section.getClass();
                ensureItemsIsMutable();
                this.items_.set(i10, section);
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (i3.f22362a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new SectionContent();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"items_", Section.class});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<SectionContent> parser = PARSER;
                        if (parser == null) {
                            synchronized (SectionContent.class) {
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

            public Section getItems(int i10) {
                return this.items_.get(i10);
            }

            public int getItemsCount() {
                return this.items_.size();
            }

            public List<Section> getItemsList() {
                return this.items_;
            }

            public e getItemsOrBuilder(int i10) {
                return this.items_.get(i10);
            }

            public List<? extends e> getItemsOrBuilderList() {
                return this.items_;
            }

            public static a newBuilder(SectionContent sectionContent) {
                return (a) DEFAULT_INSTANCE.createBuilder(sectionContent);
            }

            public static SectionContent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SectionContent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SectionContent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (SectionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static SectionContent parseFrom(ByteString byteString) {
                return (SectionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            /* access modifiers changed from: private */
            public void addItems(int i10, Section section) {
                section.getClass();
                ensureItemsIsMutable();
                this.items_.add(i10, section);
            }

            public static SectionContent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (SectionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static SectionContent parseFrom(byte[] bArr) {
                return (SectionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static SectionContent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (SectionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static SectionContent parseFrom(InputStream inputStream) {
                return (SectionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SectionContent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SectionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SectionContent parseFrom(CodedInputStream codedInputStream) {
                return (SectionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static SectionContent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SectionContent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class a extends GeneratedMessageLite.Builder<Rendering, a> implements MessageLiteOrBuilder {
            public a() {
                super(Rendering.DEFAULT_INSTANCE);
            }
        }

        public enum b {
            PLAID_BRANDED_ASSET(9),
            CO_BRANDED_ASSET(12),
            HEADERASSETCONFIG_NOT_SET(0);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f21854a;

            /* access modifiers changed from: public */
            b(int i10) {
                this.f21854a = i10;
            }

            public static b forNumber(int i10) {
                if (i10 == 0) {
                    return HEADERASSETCONFIG_NOT_SET;
                }
                if (i10 == 9) {
                    return PLAID_BRANDED_ASSET;
                }
                if (i10 != 12) {
                    return null;
                }
                return CO_BRANDED_ASSET;
            }

            public int getNumber() {
                return this.f21854a;
            }

            @Deprecated
            public static b valueOf(int i10) {
                return forNumber(i10);
            }
        }

        public enum c implements Internal.EnumLite {
            HEADER_STYLE_UNKNOWN(0),
            HEADER_STYLE_CONSENT(1),
            HEADER_STYLE_THREADS(2),
            UNRECOGNIZED(-1);
            
            public static final int HEADER_STYLE_CONSENT_VALUE = 1;
            public static final int HEADER_STYLE_THREADS_VALUE = 2;
            public static final int HEADER_STYLE_UNKNOWN_VALUE = 0;

            /* renamed from: b  reason: collision with root package name */
            public static final Internal.EnumLiteMap<c> f21855b = null;

            /* renamed from: a  reason: collision with root package name */
            public final int f21857a;

            public class a implements Internal.EnumLiteMap<c> {
                public Internal.EnumLite findValueByNumber(int i10) {
                    return c.forNumber(i10);
                }
            }

            public static final class b implements Internal.EnumVerifier {

                /* renamed from: a  reason: collision with root package name */
                public static final Internal.EnumVerifier f21858a = null;

                static {
                    f21858a = new b();
                }

                public boolean isInRange(int i10) {
                    return c.forNumber(i10) != null;
                }
            }

            /* access modifiers changed from: public */
            static {
                f21855b = new a();
            }

            /* access modifiers changed from: public */
            c(int i10) {
                this.f21857a = i10;
            }

            public static c forNumber(int i10) {
                if (i10 == 0) {
                    return HEADER_STYLE_UNKNOWN;
                }
                if (i10 == 1) {
                    return HEADER_STYLE_CONSENT;
                }
                if (i10 != 2) {
                    return null;
                }
                return HEADER_STYLE_THREADS;
            }

            public static Internal.EnumLiteMap<c> internalGetValueMap() {
                return f21855b;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return b.f21858a;
            }

            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.f21857a;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static c valueOf(int i10) {
                return forNumber(i10);
            }
        }

        public enum d {
            ACCORDION(17),
            SECTION(18),
            PANECONTENT_NOT_SET(0);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f21860a;

            /* access modifiers changed from: public */
            d(int i10) {
                this.f21860a = i10;
            }

            public static d forNumber(int i10) {
                if (i10 == 0) {
                    return PANECONTENT_NOT_SET;
                }
                if (i10 == 17) {
                    return ACCORDION;
                }
                if (i10 != 18) {
                    return null;
                }
                return SECTION;
            }

            public int getNumber() {
                return this.f21860a;
            }

            @Deprecated
            public static d valueOf(int i10) {
                return forNumber(i10);
            }
        }

        public interface e extends MessageLiteOrBuilder {
        }

        static {
            Rendering rendering = new Rendering();
            DEFAULT_INSTANCE = rendering;
            GeneratedMessageLite.registerDefaultInstance(Rendering.class, rendering);
        }

        private Rendering() {
        }

        /* access modifiers changed from: private */
        public void addAllSections(Iterable<? extends Section> iterable) {
            ensureSectionsIsMutable();
            AbstractMessageLite.addAll(iterable, this.sections_);
        }

        /* access modifiers changed from: private */
        public void addSections(Section section) {
            section.getClass();
            ensureSectionsIsMutable();
            this.sections_.add(section);
        }

        /* access modifiers changed from: private */
        public void clearAccordion() {
            if (this.paneContentCase_ == 17) {
                this.paneContentCase_ = 0;
                this.paneContent_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearButton() {
            this.button_ = null;
        }

        /* access modifiers changed from: private */
        public void clearButtonDisclaimer() {
            this.buttonDisclaimer_ = null;
        }

        /* access modifiers changed from: private */
        public void clearButtonDisclaimerText() {
            this.buttonDisclaimerText_ = null;
        }

        /* access modifiers changed from: private */
        public void clearCoBrandedAsset() {
            if (this.headerAssetConfigCase_ == 12) {
                this.headerAssetConfigCase_ = 0;
                this.headerAssetConfig_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearContent() {
            this.content_ = null;
        }

        /* access modifiers changed from: private */
        public void clearEvents() {
            this.events_ = null;
        }

        /* access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = null;
        }

        /* access modifiers changed from: private */
        public void clearHeaderAsset() {
            this.headerAsset_ = null;
        }

        /* access modifiers changed from: private */
        public void clearHeaderAssetConfig() {
            this.headerAssetConfigCase_ = 0;
            this.headerAssetConfig_ = null;
        }

        /* access modifiers changed from: private */
        public void clearHeaderStyle() {
            this.headerStyle_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearPaneContent() {
            this.paneContentCase_ = 0;
            this.paneContent_ = null;
        }

        /* access modifiers changed from: private */
        public void clearPlaidBrandedAsset() {
            if (this.headerAssetConfigCase_ == 9) {
                this.headerAssetConfigCase_ = 0;
                this.headerAssetConfig_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearSecondaryButton() {
            this.secondaryButton_ = null;
        }

        /* access modifiers changed from: private */
        public void clearSecondaryContent() {
            this.secondaryContent_ = null;
        }

        /* access modifiers changed from: private */
        public void clearSection() {
            if (this.paneContentCase_ == 18) {
                this.paneContentCase_ = 0;
                this.paneContent_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearSections() {
            this.sections_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* access modifiers changed from: private */
        public void clearShowActionDividerLine() {
            this.showActionDividerLine_ = false;
        }

        private void ensureSectionsIsMutable() {
            Internal.ProtobufList<Section> protobufList = this.sections_;
            if (!protobufList.isModifiable()) {
                this.sections_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        public static Rendering getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeAccordion(AccordionContent accordionContent) {
            accordionContent.getClass();
            if (this.paneContentCase_ != 17 || this.paneContent_ == AccordionContent.getDefaultInstance()) {
                this.paneContent_ = accordionContent;
            } else {
                this.paneContent_ = ((AccordionContent.a) AccordionContent.newBuilder((AccordionContent) this.paneContent_).mergeFrom(accordionContent)).buildPartial();
            }
            this.paneContentCase_ = 17;
        }

        /* access modifiers changed from: private */
        public void mergeButton(Common$ButtonContent common$ButtonContent) {
            common$ButtonContent.getClass();
            Common$ButtonContent common$ButtonContent2 = this.button_;
            if (common$ButtonContent2 == null || common$ButtonContent2 == Common$ButtonContent.getDefaultInstance()) {
                this.button_ = common$ButtonContent;
            } else {
                this.button_ = (Common$ButtonContent) ((Common$ButtonContent.a) Common$ButtonContent.newBuilder(this.button_).mergeFrom(common$ButtonContent)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeButtonDisclaimer(Common$HyperlinkContent common$HyperlinkContent) {
            common$HyperlinkContent.getClass();
            Common$HyperlinkContent common$HyperlinkContent2 = this.buttonDisclaimer_;
            if (common$HyperlinkContent2 == null || common$HyperlinkContent2 == Common$HyperlinkContent.getDefaultInstance()) {
                this.buttonDisclaimer_ = common$HyperlinkContent;
            } else {
                this.buttonDisclaimer_ = (Common$HyperlinkContent) ((Common$HyperlinkContent.a) Common$HyperlinkContent.newBuilder(this.buttonDisclaimer_).mergeFrom(common$HyperlinkContent)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeButtonDisclaimerText(DisclaimerText disclaimerText) {
            disclaimerText.getClass();
            DisclaimerText disclaimerText2 = this.buttonDisclaimerText_;
            if (disclaimerText2 == null || disclaimerText2 == DisclaimerText.getDefaultInstance()) {
                this.buttonDisclaimerText_ = disclaimerText;
            } else {
                this.buttonDisclaimerText_ = (DisclaimerText) ((DisclaimerText.b) DisclaimerText.newBuilder(this.buttonDisclaimerText_).mergeFrom(disclaimerText)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeCoBrandedAsset(Common$CobrandedHeaderAsset common$CobrandedHeaderAsset) {
            common$CobrandedHeaderAsset.getClass();
            if (this.headerAssetConfigCase_ != 12 || this.headerAssetConfig_ == Common$CobrandedHeaderAsset.getDefaultInstance()) {
                this.headerAssetConfig_ = common$CobrandedHeaderAsset;
            } else {
                this.headerAssetConfig_ = ((Common$CobrandedHeaderAsset.a) Common$CobrandedHeaderAsset.newBuilder((Common$CobrandedHeaderAsset) this.headerAssetConfig_).mergeFrom(common$CobrandedHeaderAsset)).buildPartial();
            }
            this.headerAssetConfigCase_ = 12;
        }

        /* access modifiers changed from: private */
        public void mergeContent(Common$AttributedLocalizedString common$AttributedLocalizedString) {
            common$AttributedLocalizedString.getClass();
            Common$AttributedLocalizedString common$AttributedLocalizedString2 = this.content_;
            if (common$AttributedLocalizedString2 == null || common$AttributedLocalizedString2 == Common$AttributedLocalizedString.getDefaultInstance()) {
                this.content_ = common$AttributedLocalizedString;
            } else {
                this.content_ = (Common$AttributedLocalizedString) ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder(this.content_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
            }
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
        public void mergeHeader(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            Common$LocalizedString common$LocalizedString2 = this.header_;
            if (common$LocalizedString2 == null || common$LocalizedString2 == Common$LocalizedString.getDefaultInstance()) {
                this.header_ = common$LocalizedString;
            } else {
                this.header_ = (Common$LocalizedString) ((Common$LocalizedString.a) Common$LocalizedString.newBuilder(this.header_).mergeFrom(common$LocalizedString)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeHeaderAsset(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
            common$RenderedAssetAppearance.getClass();
            Common$RenderedAssetAppearance common$RenderedAssetAppearance2 = this.headerAsset_;
            if (common$RenderedAssetAppearance2 == null || common$RenderedAssetAppearance2 == Common$RenderedAssetAppearance.getDefaultInstance()) {
                this.headerAsset_ = common$RenderedAssetAppearance;
            } else {
                this.headerAsset_ = (Common$RenderedAssetAppearance) ((Common$RenderedAssetAppearance.a) Common$RenderedAssetAppearance.newBuilder(this.headerAsset_).mergeFrom(common$RenderedAssetAppearance)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergePlaidBrandedAsset(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
            common$RenderedAssetAppearance.getClass();
            if (this.headerAssetConfigCase_ != 9 || this.headerAssetConfig_ == Common$RenderedAssetAppearance.getDefaultInstance()) {
                this.headerAssetConfig_ = common$RenderedAssetAppearance;
            } else {
                this.headerAssetConfig_ = ((Common$RenderedAssetAppearance.a) Common$RenderedAssetAppearance.newBuilder((Common$RenderedAssetAppearance) this.headerAssetConfig_).mergeFrom(common$RenderedAssetAppearance)).buildPartial();
            }
            this.headerAssetConfigCase_ = 9;
        }

        /* access modifiers changed from: private */
        public void mergeSecondaryButton(Common$ButtonContent common$ButtonContent) {
            common$ButtonContent.getClass();
            Common$ButtonContent common$ButtonContent2 = this.secondaryButton_;
            if (common$ButtonContent2 == null || common$ButtonContent2 == Common$ButtonContent.getDefaultInstance()) {
                this.secondaryButton_ = common$ButtonContent;
            } else {
                this.secondaryButton_ = (Common$ButtonContent) ((Common$ButtonContent.a) Common$ButtonContent.newBuilder(this.secondaryButton_).mergeFrom(common$ButtonContent)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeSecondaryContent(Common$AttributedLocalizedString common$AttributedLocalizedString) {
            common$AttributedLocalizedString.getClass();
            Common$AttributedLocalizedString common$AttributedLocalizedString2 = this.secondaryContent_;
            if (common$AttributedLocalizedString2 == null || common$AttributedLocalizedString2 == Common$AttributedLocalizedString.getDefaultInstance()) {
                this.secondaryContent_ = common$AttributedLocalizedString;
            } else {
                this.secondaryContent_ = (Common$AttributedLocalizedString) ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder(this.secondaryContent_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeSection(SectionContent sectionContent) {
            sectionContent.getClass();
            if (this.paneContentCase_ != 18 || this.paneContent_ == SectionContent.getDefaultInstance()) {
                this.paneContent_ = sectionContent;
            } else {
                this.paneContent_ = ((SectionContent.a) SectionContent.newBuilder((SectionContent) this.paneContent_).mergeFrom(sectionContent)).buildPartial();
            }
            this.paneContentCase_ = 18;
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
        public void removeSections(int i10) {
            ensureSectionsIsMutable();
            this.sections_.remove(i10);
        }

        /* access modifiers changed from: private */
        public void setAccordion(AccordionContent accordionContent) {
            accordionContent.getClass();
            this.paneContent_ = accordionContent;
            this.paneContentCase_ = 17;
        }

        /* access modifiers changed from: private */
        public void setButton(Common$ButtonContent common$ButtonContent) {
            common$ButtonContent.getClass();
            this.button_ = common$ButtonContent;
        }

        /* access modifiers changed from: private */
        public void setButtonDisclaimer(Common$HyperlinkContent common$HyperlinkContent) {
            common$HyperlinkContent.getClass();
            this.buttonDisclaimer_ = common$HyperlinkContent;
        }

        /* access modifiers changed from: private */
        public void setButtonDisclaimerText(DisclaimerText disclaimerText) {
            disclaimerText.getClass();
            this.buttonDisclaimerText_ = disclaimerText;
        }

        /* access modifiers changed from: private */
        public void setCoBrandedAsset(Common$CobrandedHeaderAsset common$CobrandedHeaderAsset) {
            common$CobrandedHeaderAsset.getClass();
            this.headerAssetConfig_ = common$CobrandedHeaderAsset;
            this.headerAssetConfigCase_ = 12;
        }

        /* access modifiers changed from: private */
        public void setContent(Common$AttributedLocalizedString common$AttributedLocalizedString) {
            common$AttributedLocalizedString.getClass();
            this.content_ = common$AttributedLocalizedString;
        }

        /* access modifiers changed from: private */
        public void setEvents(Events events) {
            events.getClass();
            this.events_ = events;
        }

        /* access modifiers changed from: private */
        public void setHeader(Common$LocalizedString common$LocalizedString) {
            common$LocalizedString.getClass();
            this.header_ = common$LocalizedString;
        }

        /* access modifiers changed from: private */
        public void setHeaderAsset(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
            common$RenderedAssetAppearance.getClass();
            this.headerAsset_ = common$RenderedAssetAppearance;
        }

        /* access modifiers changed from: private */
        public void setHeaderStyle(c cVar) {
            this.headerStyle_ = cVar.getNumber();
        }

        /* access modifiers changed from: private */
        public void setHeaderStyleValue(int i10) {
            this.headerStyle_ = i10;
        }

        /* access modifiers changed from: private */
        public void setPlaidBrandedAsset(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
            common$RenderedAssetAppearance.getClass();
            this.headerAssetConfig_ = common$RenderedAssetAppearance;
            this.headerAssetConfigCase_ = 9;
        }

        /* access modifiers changed from: private */
        public void setSecondaryButton(Common$ButtonContent common$ButtonContent) {
            common$ButtonContent.getClass();
            this.secondaryButton_ = common$ButtonContent;
        }

        /* access modifiers changed from: private */
        public void setSecondaryContent(Common$AttributedLocalizedString common$AttributedLocalizedString) {
            common$AttributedLocalizedString.getClass();
            this.secondaryContent_ = common$AttributedLocalizedString;
        }

        /* access modifiers changed from: private */
        public void setSection(SectionContent sectionContent) {
            sectionContent.getClass();
            this.paneContent_ = sectionContent;
            this.paneContentCase_ = 18;
        }

        /* access modifiers changed from: private */
        public void setSections(int i10, Section section) {
            section.getClass();
            ensureSectionsIsMutable();
            this.sections_.set(i10, section);
        }

        /* access modifiers changed from: private */
        public void setShowActionDividerLine(boolean z10) {
            this.showActionDividerLine_ = z10;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (i3.f22362a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Rendering();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0010\u0002\u0000\u0001\u0012\u0010\u0000\u0001\u0000\u0001\t\u0002\t\u0003\u001b\u0004\t\u0005\t\u0006\t\u0007\t\b\t\t<\u0000\u000b\u0007\f<\u0000\u000e\f\u000f\t\u0010\t\u0011<\u0001\u0012<\u0001", new Object[]{"headerAssetConfig_", "headerAssetConfigCase_", "paneContent_", "paneContentCase_", "headerAsset_", "header_", "sections_", Section.class, "buttonDisclaimer_", "button_", "secondaryButton_", "events_", "buttonDisclaimerText_", Common$RenderedAssetAppearance.class, "showActionDividerLine_", Common$CobrandedHeaderAsset.class, "headerStyle_", "content_", "secondaryContent_", AccordionContent.class, SectionContent.class});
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

        public AccordionContent getAccordion() {
            if (this.paneContentCase_ == 17) {
                return (AccordionContent) this.paneContent_;
            }
            return AccordionContent.getDefaultInstance();
        }

        public Common$ButtonContent getButton() {
            Common$ButtonContent common$ButtonContent = this.button_;
            return common$ButtonContent == null ? Common$ButtonContent.getDefaultInstance() : common$ButtonContent;
        }

        public Common$HyperlinkContent getButtonDisclaimer() {
            Common$HyperlinkContent common$HyperlinkContent = this.buttonDisclaimer_;
            return common$HyperlinkContent == null ? Common$HyperlinkContent.getDefaultInstance() : common$HyperlinkContent;
        }

        public DisclaimerText getButtonDisclaimerText() {
            DisclaimerText disclaimerText = this.buttonDisclaimerText_;
            return disclaimerText == null ? DisclaimerText.getDefaultInstance() : disclaimerText;
        }

        public Common$CobrandedHeaderAsset getCoBrandedAsset() {
            if (this.headerAssetConfigCase_ == 12) {
                return (Common$CobrandedHeaderAsset) this.headerAssetConfig_;
            }
            return Common$CobrandedHeaderAsset.getDefaultInstance();
        }

        public Common$AttributedLocalizedString getContent() {
            Common$AttributedLocalizedString common$AttributedLocalizedString = this.content_;
            return common$AttributedLocalizedString == null ? Common$AttributedLocalizedString.getDefaultInstance() : common$AttributedLocalizedString;
        }

        public Events getEvents() {
            Events events = this.events_;
            return events == null ? Events.getDefaultInstance() : events;
        }

        public Common$LocalizedString getHeader() {
            Common$LocalizedString common$LocalizedString = this.header_;
            return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
        }

        public Common$RenderedAssetAppearance getHeaderAsset() {
            Common$RenderedAssetAppearance common$RenderedAssetAppearance = this.headerAsset_;
            return common$RenderedAssetAppearance == null ? Common$RenderedAssetAppearance.getDefaultInstance() : common$RenderedAssetAppearance;
        }

        public b getHeaderAssetConfigCase() {
            return b.forNumber(this.headerAssetConfigCase_);
        }

        public c getHeaderStyle() {
            c forNumber = c.forNumber(this.headerStyle_);
            if (forNumber == null) {
                return c.UNRECOGNIZED;
            }
            return forNumber;
        }

        public int getHeaderStyleValue() {
            return this.headerStyle_;
        }

        public d getPaneContentCase() {
            return d.forNumber(this.paneContentCase_);
        }

        public Common$RenderedAssetAppearance getPlaidBrandedAsset() {
            if (this.headerAssetConfigCase_ == 9) {
                return (Common$RenderedAssetAppearance) this.headerAssetConfig_;
            }
            return Common$RenderedAssetAppearance.getDefaultInstance();
        }

        public Common$ButtonContent getSecondaryButton() {
            Common$ButtonContent common$ButtonContent = this.secondaryButton_;
            return common$ButtonContent == null ? Common$ButtonContent.getDefaultInstance() : common$ButtonContent;
        }

        public Common$AttributedLocalizedString getSecondaryContent() {
            Common$AttributedLocalizedString common$AttributedLocalizedString = this.secondaryContent_;
            return common$AttributedLocalizedString == null ? Common$AttributedLocalizedString.getDefaultInstance() : common$AttributedLocalizedString;
        }

        public SectionContent getSection() {
            if (this.paneContentCase_ == 18) {
                return (SectionContent) this.paneContent_;
            }
            return SectionContent.getDefaultInstance();
        }

        public Section getSections(int i10) {
            return this.sections_.get(i10);
        }

        public int getSectionsCount() {
            return this.sections_.size();
        }

        public List<Section> getSectionsList() {
            return this.sections_;
        }

        public e getSectionsOrBuilder(int i10) {
            return this.sections_.get(i10);
        }

        public List<? extends e> getSectionsOrBuilderList() {
            return this.sections_;
        }

        public boolean getShowActionDividerLine() {
            return this.showActionDividerLine_;
        }

        public boolean hasAccordion() {
            return this.paneContentCase_ == 17;
        }

        public boolean hasButton() {
            return this.button_ != null;
        }

        public boolean hasButtonDisclaimer() {
            return this.buttonDisclaimer_ != null;
        }

        public boolean hasButtonDisclaimerText() {
            return this.buttonDisclaimerText_ != null;
        }

        public boolean hasCoBrandedAsset() {
            return this.headerAssetConfigCase_ == 12;
        }

        public boolean hasContent() {
            return this.content_ != null;
        }

        public boolean hasEvents() {
            return this.events_ != null;
        }

        public boolean hasHeader() {
            return this.header_ != null;
        }

        public boolean hasHeaderAsset() {
            return this.headerAsset_ != null;
        }

        public boolean hasPlaidBrandedAsset() {
            return this.headerAssetConfigCase_ == 9;
        }

        public boolean hasSecondaryButton() {
            return this.secondaryButton_ != null;
        }

        public boolean hasSecondaryContent() {
            return this.secondaryContent_ != null;
        }

        public boolean hasSection() {
            return this.paneContentCase_ == 18;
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

        /* access modifiers changed from: private */
        public void addSections(int i10, Section section) {
            section.getClass();
            ensureSectionsIsMutable();
            this.sections_.add(i10, section);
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

    public static final class a extends GeneratedMessageLite.Builder<ConsentPaneOuterClass$ConsentPane, a> implements MessageLiteOrBuilder {
        public a() {
            super(ConsentPaneOuterClass$ConsentPane.DEFAULT_INSTANCE);
        }
    }

    static {
        ConsentPaneOuterClass$ConsentPane consentPaneOuterClass$ConsentPane = new ConsentPaneOuterClass$ConsentPane();
        DEFAULT_INSTANCE = consentPaneOuterClass$ConsentPane;
        GeneratedMessageLite.registerDefaultInstance(ConsentPaneOuterClass$ConsentPane.class, consentPaneOuterClass$ConsentPane);
    }

    private ConsentPaneOuterClass$ConsentPane() {
    }

    public static ConsentPaneOuterClass$ConsentPane getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static ConsentPaneOuterClass$ConsentPane parseDelimitedFrom(InputStream inputStream) {
        return (ConsentPaneOuterClass$ConsentPane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ConsentPaneOuterClass$ConsentPane parseFrom(ByteBuffer byteBuffer) {
        return (ConsentPaneOuterClass$ConsentPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ConsentPaneOuterClass$ConsentPane> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (i3.f22362a[methodToInvoke.ordinal()]) {
            case 1:
                return new ConsentPaneOuterClass$ConsentPane();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ConsentPaneOuterClass$ConsentPane> parser = PARSER;
                if (parser == null) {
                    synchronized (ConsentPaneOuterClass$ConsentPane.class) {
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

    public static a newBuilder(ConsentPaneOuterClass$ConsentPane consentPaneOuterClass$ConsentPane) {
        return (a) DEFAULT_INSTANCE.createBuilder(consentPaneOuterClass$ConsentPane);
    }

    public static ConsentPaneOuterClass$ConsentPane parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ConsentPaneOuterClass$ConsentPane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ConsentPaneOuterClass$ConsentPane parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (ConsentPaneOuterClass$ConsentPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ConsentPaneOuterClass$ConsentPane parseFrom(ByteString byteString) {
        return (ConsentPaneOuterClass$ConsentPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ConsentPaneOuterClass$ConsentPane parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (ConsentPaneOuterClass$ConsentPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ConsentPaneOuterClass$ConsentPane parseFrom(byte[] bArr) {
        return (ConsentPaneOuterClass$ConsentPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ConsentPaneOuterClass$ConsentPane parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (ConsentPaneOuterClass$ConsentPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ConsentPaneOuterClass$ConsentPane parseFrom(InputStream inputStream) {
        return (ConsentPaneOuterClass$ConsentPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ConsentPaneOuterClass$ConsentPane parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ConsentPaneOuterClass$ConsentPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ConsentPaneOuterClass$ConsentPane parseFrom(CodedInputStream codedInputStream) {
        return (ConsentPaneOuterClass$ConsentPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ConsentPaneOuterClass$ConsentPane parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ConsentPaneOuterClass$ConsentPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

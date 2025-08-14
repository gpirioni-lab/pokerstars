package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.primitives.CardTokenizationData$CardCollectError;
import com.plaid.internal.core.protos.link.workflow.primitives.CardTokenizationData$CardCollectInputData;
import com.plaid.internal.core.protos.link.workflow.primitives.CardTokenizationData$UserInputCardCredentials;
import com.plaid.internal.q;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane extends GeneratedMessageLite<BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane DEFAULT_INSTANCE;
    private static volatile Parser<BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane> PARSER;

    public static final class Actions extends GeneratedMessageLite<Actions, b> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Actions DEFAULT_INSTANCE;
        public static final int EXIT_FIELD_NUMBER = 2;
        private static volatile Parser<Actions> PARSER = null;
        public static final int SAVE_FIELD_NUMBER = 1;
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
                switch (q.f23133a[methodToInvoke.ordinal()]) {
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

        public static final class SaveAction extends GeneratedMessageLite<SaveAction, a> implements MessageLiteOrBuilder {
            public static final int CARD_COLLECT_OUTPUT_STATE_FIELD_NUMBER = 1;
            /* access modifiers changed from: private */
            public static final SaveAction DEFAULT_INSTANCE;
            private static volatile Parser<SaveAction> PARSER;
            private CardCollectOutputState cardCollectOutputState_;

            public static final class CardCollectOutputState extends GeneratedMessageLite<CardCollectOutputState, a> implements MessageLiteOrBuilder {
                public static final int CARD_COLLECT_ERROR_FIELD_NUMBER = 1;
                /* access modifiers changed from: private */
                public static final CardCollectOutputState DEFAULT_INSTANCE;
                private static volatile Parser<CardCollectOutputState> PARSER = null;
                public static final int USER_INPUT_CARD_CREDENTIALS_FIELD_NUMBER = 2;
                private CardTokenizationData$CardCollectError cardCollectError_;
                private CardTokenizationData$UserInputCardCredentials userInputCardCredentials_;

                public static final class a extends GeneratedMessageLite.Builder<CardCollectOutputState, a> implements MessageLiteOrBuilder {
                    public a() {
                        super(CardCollectOutputState.DEFAULT_INSTANCE);
                    }
                }

                static {
                    CardCollectOutputState cardCollectOutputState = new CardCollectOutputState();
                    DEFAULT_INSTANCE = cardCollectOutputState;
                    GeneratedMessageLite.registerDefaultInstance(CardCollectOutputState.class, cardCollectOutputState);
                }

                private CardCollectOutputState() {
                }

                /* access modifiers changed from: private */
                public void clearCardCollectError() {
                    this.cardCollectError_ = null;
                }

                /* access modifiers changed from: private */
                public void clearUserInputCardCredentials() {
                    this.userInputCardCredentials_ = null;
                }

                public static CardCollectOutputState getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                /* access modifiers changed from: private */
                public void mergeCardCollectError(CardTokenizationData$CardCollectError cardTokenizationData$CardCollectError) {
                    cardTokenizationData$CardCollectError.getClass();
                    CardTokenizationData$CardCollectError cardTokenizationData$CardCollectError2 = this.cardCollectError_;
                    if (cardTokenizationData$CardCollectError2 == null || cardTokenizationData$CardCollectError2 == CardTokenizationData$CardCollectError.getDefaultInstance()) {
                        this.cardCollectError_ = cardTokenizationData$CardCollectError;
                    } else {
                        this.cardCollectError_ = (CardTokenizationData$CardCollectError) ((CardTokenizationData$CardCollectError.a) CardTokenizationData$CardCollectError.newBuilder(this.cardCollectError_).mergeFrom(cardTokenizationData$CardCollectError)).buildPartial();
                    }
                }

                /* access modifiers changed from: private */
                public void mergeUserInputCardCredentials(CardTokenizationData$UserInputCardCredentials cardTokenizationData$UserInputCardCredentials) {
                    cardTokenizationData$UserInputCardCredentials.getClass();
                    CardTokenizationData$UserInputCardCredentials cardTokenizationData$UserInputCardCredentials2 = this.userInputCardCredentials_;
                    if (cardTokenizationData$UserInputCardCredentials2 == null || cardTokenizationData$UserInputCardCredentials2 == CardTokenizationData$UserInputCardCredentials.getDefaultInstance()) {
                        this.userInputCardCredentials_ = cardTokenizationData$UserInputCardCredentials;
                    } else {
                        this.userInputCardCredentials_ = (CardTokenizationData$UserInputCardCredentials) ((CardTokenizationData$UserInputCardCredentials.a) CardTokenizationData$UserInputCardCredentials.newBuilder(this.userInputCardCredentials_).mergeFrom(cardTokenizationData$UserInputCardCredentials)).buildPartial();
                    }
                }

                public static a newBuilder() {
                    return (a) DEFAULT_INSTANCE.createBuilder();
                }

                public static CardCollectOutputState parseDelimitedFrom(InputStream inputStream) {
                    return (CardCollectOutputState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static CardCollectOutputState parseFrom(ByteBuffer byteBuffer) {
                    return (CardCollectOutputState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<CardCollectOutputState> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* access modifiers changed from: private */
                public void setCardCollectError(CardTokenizationData$CardCollectError cardTokenizationData$CardCollectError) {
                    cardTokenizationData$CardCollectError.getClass();
                    this.cardCollectError_ = cardTokenizationData$CardCollectError;
                }

                /* access modifiers changed from: private */
                public void setUserInputCardCredentials(CardTokenizationData$UserInputCardCredentials cardTokenizationData$UserInputCardCredentials) {
                    cardTokenizationData$UserInputCardCredentials.getClass();
                    this.userInputCardCredentials_ = cardTokenizationData$UserInputCardCredentials;
                }

                public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (q.f23133a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new CardCollectOutputState();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"cardCollectError_", "userInputCardCredentials_"});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<CardCollectOutputState> parser = PARSER;
                            if (parser == null) {
                                synchronized (CardCollectOutputState.class) {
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

                public CardTokenizationData$CardCollectError getCardCollectError() {
                    CardTokenizationData$CardCollectError cardTokenizationData$CardCollectError = this.cardCollectError_;
                    return cardTokenizationData$CardCollectError == null ? CardTokenizationData$CardCollectError.getDefaultInstance() : cardTokenizationData$CardCollectError;
                }

                public CardTokenizationData$UserInputCardCredentials getUserInputCardCredentials() {
                    CardTokenizationData$UserInputCardCredentials cardTokenizationData$UserInputCardCredentials = this.userInputCardCredentials_;
                    return cardTokenizationData$UserInputCardCredentials == null ? CardTokenizationData$UserInputCardCredentials.getDefaultInstance() : cardTokenizationData$UserInputCardCredentials;
                }

                public boolean hasCardCollectError() {
                    return this.cardCollectError_ != null;
                }

                public boolean hasUserInputCardCredentials() {
                    return this.userInputCardCredentials_ != null;
                }

                public static a newBuilder(CardCollectOutputState cardCollectOutputState) {
                    return (a) DEFAULT_INSTANCE.createBuilder(cardCollectOutputState);
                }

                public static CardCollectOutputState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (CardCollectOutputState) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static CardCollectOutputState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                    return (CardCollectOutputState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static CardCollectOutputState parseFrom(ByteString byteString) {
                    return (CardCollectOutputState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                public static CardCollectOutputState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                    return (CardCollectOutputState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static CardCollectOutputState parseFrom(byte[] bArr) {
                    return (CardCollectOutputState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static CardCollectOutputState parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                    return (CardCollectOutputState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static CardCollectOutputState parseFrom(InputStream inputStream) {
                    return (CardCollectOutputState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static CardCollectOutputState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (CardCollectOutputState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static CardCollectOutputState parseFrom(CodedInputStream codedInputStream) {
                    return (CardCollectOutputState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static CardCollectOutputState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (CardCollectOutputState) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public static final class a extends GeneratedMessageLite.Builder<SaveAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(SaveAction.DEFAULT_INSTANCE);
                }
            }

            static {
                SaveAction saveAction = new SaveAction();
                DEFAULT_INSTANCE = saveAction;
                GeneratedMessageLite.registerDefaultInstance(SaveAction.class, saveAction);
            }

            private SaveAction() {
            }

            /* access modifiers changed from: private */
            public void clearCardCollectOutputState() {
                this.cardCollectOutputState_ = null;
            }

            public static SaveAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* access modifiers changed from: private */
            public void mergeCardCollectOutputState(CardCollectOutputState cardCollectOutputState) {
                cardCollectOutputState.getClass();
                CardCollectOutputState cardCollectOutputState2 = this.cardCollectOutputState_;
                if (cardCollectOutputState2 == null || cardCollectOutputState2 == CardCollectOutputState.getDefaultInstance()) {
                    this.cardCollectOutputState_ = cardCollectOutputState;
                } else {
                    this.cardCollectOutputState_ = (CardCollectOutputState) ((CardCollectOutputState.a) CardCollectOutputState.newBuilder(this.cardCollectOutputState_).mergeFrom(cardCollectOutputState)).buildPartial();
                }
            }

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static SaveAction parseDelimitedFrom(InputStream inputStream) {
                return (SaveAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SaveAction parseFrom(ByteBuffer byteBuffer) {
                return (SaveAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<SaveAction> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setCardCollectOutputState(CardCollectOutputState cardCollectOutputState) {
                cardCollectOutputState.getClass();
                this.cardCollectOutputState_ = cardCollectOutputState;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (q.f23133a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new SaveAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"cardCollectOutputState_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<SaveAction> parser = PARSER;
                        if (parser == null) {
                            synchronized (SaveAction.class) {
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

            public CardCollectOutputState getCardCollectOutputState() {
                CardCollectOutputState cardCollectOutputState = this.cardCollectOutputState_;
                return cardCollectOutputState == null ? CardCollectOutputState.getDefaultInstance() : cardCollectOutputState;
            }

            public boolean hasCardCollectOutputState() {
                return this.cardCollectOutputState_ != null;
            }

            public static a newBuilder(SaveAction saveAction) {
                return (a) DEFAULT_INSTANCE.createBuilder(saveAction);
            }

            public static SaveAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SaveAction) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SaveAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (SaveAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static SaveAction parseFrom(ByteString byteString) {
                return (SaveAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static SaveAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (SaveAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static SaveAction parseFrom(byte[] bArr) {
                return (SaveAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static SaveAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (SaveAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static SaveAction parseFrom(InputStream inputStream) {
                return (SaveAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static SaveAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SaveAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static SaveAction parseFrom(CodedInputStream codedInputStream) {
                return (SaveAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static SaveAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (SaveAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public enum a {
            SAVE(1),
            EXIT(2),
            ACTION_NOT_SET(0);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f21722a;

            /* access modifiers changed from: public */
            a(int i10) {
                this.f21722a = i10;
            }

            public static a forNumber(int i10) {
                if (i10 == 0) {
                    return ACTION_NOT_SET;
                }
                if (i10 == 1) {
                    return SAVE;
                }
                if (i10 != 2) {
                    return null;
                }
                return EXIT;
            }

            public int getNumber() {
                return this.f21722a;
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
            if (this.actionCase_ == 2) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearSave() {
            if (this.actionCase_ == 1) {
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
            if (this.actionCase_ != 2 || this.action_ == ExitAction.getDefaultInstance()) {
                this.action_ = exitAction;
            } else {
                this.action_ = ((ExitAction.a) ExitAction.newBuilder((ExitAction) this.action_).mergeFrom(exitAction)).buildPartial();
            }
            this.actionCase_ = 2;
        }

        /* access modifiers changed from: private */
        public void mergeSave(SaveAction saveAction) {
            saveAction.getClass();
            if (this.actionCase_ != 1 || this.action_ == SaveAction.getDefaultInstance()) {
                this.action_ = saveAction;
            } else {
                this.action_ = ((SaveAction.a) SaveAction.newBuilder((SaveAction) this.action_).mergeFrom(saveAction)).buildPartial();
            }
            this.actionCase_ = 1;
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
            this.actionCase_ = 2;
        }

        /* access modifiers changed from: private */
        public void setSave(SaveAction saveAction) {
            saveAction.getClass();
            this.action_ = saveAction;
            this.actionCase_ = 1;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (q.f23133a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Actions();
                case 2:
                    return new b();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"action_", "actionCase_", SaveAction.class, ExitAction.class});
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
            if (this.actionCase_ == 2) {
                return (ExitAction) this.action_;
            }
            return ExitAction.getDefaultInstance();
        }

        public SaveAction getSave() {
            if (this.actionCase_ == 1) {
                return (SaveAction) this.action_;
            }
            return SaveAction.getDefaultInstance();
        }

        public boolean hasExit() {
            return this.actionCase_ == 2;
        }

        public boolean hasSave() {
            return this.actionCase_ == 1;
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
        public static final int BUTTON_FIELD_NUMBER = 4;
        /* access modifiers changed from: private */
        public static final Rendering DEFAULT_INSTANCE;
        public static final int EVENTS_FIELD_NUMBER = 1;
        public static final int HEADER_ASSET_FIELD_NUMBER = 3;
        private static volatile Parser<Rendering> PARSER = null;
        public static final int VAULT_DETAILS_FIELD_NUMBER = 2;
        private Common$ButtonContent button_;
        private Events events_;
        private Common$RenderedAssetAppearance headerAsset_;
        private VaultDetails vaultDetails_;

        public static final class Events extends GeneratedMessageLite<Events, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final Events DEFAULT_INSTANCE;
            public static final int ON_APPEAR_FIELD_NUMBER = 1;
            public static final int ON_TAP_SUBMIT_FIELD_NUMBER = 2;
            private static volatile Parser<Events> PARSER;
            private Internal.ProtobufList<Common$SDKEvent> onAppear_ = GeneratedMessageLite.emptyProtobufList();
            private Common$SDKEvent onTapSubmit_;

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
            public void clearOnTapSubmit() {
                this.onTapSubmit_ = null;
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
            public void mergeOnTapSubmit(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                Common$SDKEvent common$SDKEvent2 = this.onTapSubmit_;
                if (common$SDKEvent2 == null || common$SDKEvent2 == Common$SDKEvent.getDefaultInstance()) {
                    this.onTapSubmit_ = common$SDKEvent;
                } else {
                    this.onTapSubmit_ = (Common$SDKEvent) ((Common$SDKEvent.a) Common$SDKEvent.newBuilder(this.onTapSubmit_).mergeFrom(common$SDKEvent)).buildPartial();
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
            public void setOnTapSubmit(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                this.onTapSubmit_ = common$SDKEvent;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (q.f23133a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Events();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\t", new Object[]{"onAppear_", Common$SDKEvent.class, "onTapSubmit_"});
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

            public Common$SDKEvent getOnTapSubmit() {
                Common$SDKEvent common$SDKEvent = this.onTapSubmit_;
                return common$SDKEvent == null ? Common$SDKEvent.getDefaultInstance() : common$SDKEvent;
            }

            public boolean hasOnTapSubmit() {
                return this.onTapSubmit_ != null;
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

        static {
            Rendering rendering = new Rendering();
            DEFAULT_INSTANCE = rendering;
            GeneratedMessageLite.registerDefaultInstance(Rendering.class, rendering);
        }

        private Rendering() {
        }

        /* access modifiers changed from: private */
        public void clearButton() {
            this.button_ = null;
        }

        /* access modifiers changed from: private */
        public void clearEvents() {
            this.events_ = null;
        }

        /* access modifiers changed from: private */
        public void clearHeaderAsset() {
            this.headerAsset_ = null;
        }

        /* access modifiers changed from: private */
        public void clearVaultDetails() {
            this.vaultDetails_ = null;
        }

        public static Rendering getDefaultInstance() {
            return DEFAULT_INSTANCE;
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
        public void mergeVaultDetails(VaultDetails vaultDetails) {
            vaultDetails.getClass();
            VaultDetails vaultDetails2 = this.vaultDetails_;
            if (vaultDetails2 == null || vaultDetails2 == VaultDetails.getDefaultInstance()) {
                this.vaultDetails_ = vaultDetails;
            } else {
                this.vaultDetails_ = (VaultDetails) ((VaultDetails.a) VaultDetails.newBuilder(this.vaultDetails_).mergeFrom(vaultDetails)).buildPartial();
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
        public void setButton(Common$ButtonContent common$ButtonContent) {
            common$ButtonContent.getClass();
            this.button_ = common$ButtonContent;
        }

        /* access modifiers changed from: private */
        public void setEvents(Events events) {
            events.getClass();
            this.events_ = events;
        }

        /* access modifiers changed from: private */
        public void setHeaderAsset(Common$RenderedAssetAppearance common$RenderedAssetAppearance) {
            common$RenderedAssetAppearance.getClass();
            this.headerAsset_ = common$RenderedAssetAppearance;
        }

        /* access modifiers changed from: private */
        public void setVaultDetails(VaultDetails vaultDetails) {
            vaultDetails.getClass();
            this.vaultDetails_ = vaultDetails;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (q.f23133a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Rendering();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\t\u0003\t\u0004\t", new Object[]{"events_", "vaultDetails_", "headerAsset_", "button_"});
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

        public Common$ButtonContent getButton() {
            Common$ButtonContent common$ButtonContent = this.button_;
            return common$ButtonContent == null ? Common$ButtonContent.getDefaultInstance() : common$ButtonContent;
        }

        public Events getEvents() {
            Events events = this.events_;
            return events == null ? Events.getDefaultInstance() : events;
        }

        public Common$RenderedAssetAppearance getHeaderAsset() {
            Common$RenderedAssetAppearance common$RenderedAssetAppearance = this.headerAsset_;
            return common$RenderedAssetAppearance == null ? Common$RenderedAssetAppearance.getDefaultInstance() : common$RenderedAssetAppearance;
        }

        public VaultDetails getVaultDetails() {
            VaultDetails vaultDetails = this.vaultDetails_;
            return vaultDetails == null ? VaultDetails.getDefaultInstance() : vaultDetails;
        }

        public boolean hasButton() {
            return this.button_ != null;
        }

        public boolean hasEvents() {
            return this.events_ != null;
        }

        public boolean hasHeaderAsset() {
            return this.headerAsset_ != null;
        }

        public boolean hasVaultDetails() {
            return this.vaultDetails_ != null;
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

    public static final class VaultDetails extends GeneratedMessageLite<VaultDetails, a> implements MessageLiteOrBuilder {
        public static final int CARD_COLLECT_INPUT_DATA_FIELD_NUMBER = 1;
        /* access modifiers changed from: private */
        public static final VaultDetails DEFAULT_INSTANCE;
        public static final int INBOUND_PATH_FIELD_NUMBER = 3;
        private static volatile Parser<VaultDetails> PARSER = null;
        public static final int VAULT_ID_FIELD_NUMBER = 2;
        private CardTokenizationData$CardCollectInputData cardCollectInputData_;
        private String inboundPath_ = "";
        private String vaultId_ = "";

        public static final class a extends GeneratedMessageLite.Builder<VaultDetails, a> implements MessageLiteOrBuilder {
            public a() {
                super(VaultDetails.DEFAULT_INSTANCE);
            }
        }

        static {
            VaultDetails vaultDetails = new VaultDetails();
            DEFAULT_INSTANCE = vaultDetails;
            GeneratedMessageLite.registerDefaultInstance(VaultDetails.class, vaultDetails);
        }

        private VaultDetails() {
        }

        /* access modifiers changed from: private */
        public void clearCardCollectInputData() {
            this.cardCollectInputData_ = null;
        }

        /* access modifiers changed from: private */
        public void clearInboundPath() {
            this.inboundPath_ = getDefaultInstance().getInboundPath();
        }

        /* access modifiers changed from: private */
        public void clearVaultId() {
            this.vaultId_ = getDefaultInstance().getVaultId();
        }

        public static VaultDetails getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeCardCollectInputData(CardTokenizationData$CardCollectInputData cardTokenizationData$CardCollectInputData) {
            cardTokenizationData$CardCollectInputData.getClass();
            CardTokenizationData$CardCollectInputData cardTokenizationData$CardCollectInputData2 = this.cardCollectInputData_;
            if (cardTokenizationData$CardCollectInputData2 == null || cardTokenizationData$CardCollectInputData2 == CardTokenizationData$CardCollectInputData.getDefaultInstance()) {
                this.cardCollectInputData_ = cardTokenizationData$CardCollectInputData;
            } else {
                this.cardCollectInputData_ = (CardTokenizationData$CardCollectInputData) ((CardTokenizationData$CardCollectInputData.a) CardTokenizationData$CardCollectInputData.newBuilder(this.cardCollectInputData_).mergeFrom(cardTokenizationData$CardCollectInputData)).buildPartial();
            }
        }

        public static a newBuilder() {
            return (a) DEFAULT_INSTANCE.createBuilder();
        }

        public static VaultDetails parseDelimitedFrom(InputStream inputStream) {
            return (VaultDetails) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static VaultDetails parseFrom(ByteBuffer byteBuffer) {
            return (VaultDetails) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<VaultDetails> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* access modifiers changed from: private */
        public void setCardCollectInputData(CardTokenizationData$CardCollectInputData cardTokenizationData$CardCollectInputData) {
            cardTokenizationData$CardCollectInputData.getClass();
            this.cardCollectInputData_ = cardTokenizationData$CardCollectInputData;
        }

        /* access modifiers changed from: private */
        public void setInboundPath(String str) {
            str.getClass();
            this.inboundPath_ = str;
        }

        /* access modifiers changed from: private */
        public void setInboundPathBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.inboundPath_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setVaultId(String str) {
            str.getClass();
            this.vaultId_ = str;
        }

        /* access modifiers changed from: private */
        public void setVaultIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.vaultId_ = byteString.toStringUtf8();
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (q.f23133a[methodToInvoke.ordinal()]) {
                case 1:
                    return new VaultDetails();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003Ȉ", new Object[]{"cardCollectInputData_", "vaultId_", "inboundPath_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<VaultDetails> parser = PARSER;
                    if (parser == null) {
                        synchronized (VaultDetails.class) {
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

        public CardTokenizationData$CardCollectInputData getCardCollectInputData() {
            CardTokenizationData$CardCollectInputData cardTokenizationData$CardCollectInputData = this.cardCollectInputData_;
            return cardTokenizationData$CardCollectInputData == null ? CardTokenizationData$CardCollectInputData.getDefaultInstance() : cardTokenizationData$CardCollectInputData;
        }

        public String getInboundPath() {
            return this.inboundPath_;
        }

        public ByteString getInboundPathBytes() {
            return ByteString.copyFromUtf8(this.inboundPath_);
        }

        public String getVaultId() {
            return this.vaultId_;
        }

        public ByteString getVaultIdBytes() {
            return ByteString.copyFromUtf8(this.vaultId_);
        }

        public boolean hasCardCollectInputData() {
            return this.cardCollectInputData_ != null;
        }

        public static a newBuilder(VaultDetails vaultDetails) {
            return (a) DEFAULT_INSTANCE.createBuilder(vaultDetails);
        }

        public static VaultDetails parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (VaultDetails) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static VaultDetails parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (VaultDetails) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static VaultDetails parseFrom(ByteString byteString) {
            return (VaultDetails) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static VaultDetails parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (VaultDetails) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static VaultDetails parseFrom(byte[] bArr) {
            return (VaultDetails) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static VaultDetails parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (VaultDetails) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static VaultDetails parseFrom(InputStream inputStream) {
            return (VaultDetails) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static VaultDetails parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (VaultDetails) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static VaultDetails parseFrom(CodedInputStream codedInputStream) {
            return (VaultDetails) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static VaultDetails parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (VaultDetails) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public static final class a extends GeneratedMessageLite.Builder<BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane, a> implements MessageLiteOrBuilder {
        public a() {
            super(BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.DEFAULT_INSTANCE);
        }
    }

    static {
        BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane betaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane = new BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane();
        DEFAULT_INSTANCE = betaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane;
        GeneratedMessageLite.registerDefaultInstance(BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.class, betaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane);
    }

    private BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane() {
    }

    public static BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane parseDelimitedFrom(InputStream inputStream) {
        return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane parseFrom(ByteBuffer byteBuffer) {
        return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (q.f23133a[methodToInvoke.ordinal()]) {
            case 1:
                return new BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane> parser = PARSER;
                if (parser == null) {
                    synchronized (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane.class) {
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

    public static a newBuilder(BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane betaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane) {
        return (a) DEFAULT_INSTANCE.createBuilder(betaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane);
    }

    public static BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane parseFrom(ByteString byteString) {
        return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane parseFrom(byte[] bArr) {
        return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane parseFrom(InputStream inputStream) {
        return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane parseFrom(CodedInputStream codedInputStream) {
        return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (BetaCardDetailsEntryPaneOuterClass$BetaCardDetailsEntryPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

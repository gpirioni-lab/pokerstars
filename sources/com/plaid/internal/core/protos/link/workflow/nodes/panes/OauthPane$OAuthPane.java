package com.plaid.internal.core.protos.link.workflow.nodes.panes;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AutoLoginOpenOptions;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$OutOfProcessIOSPopupOptions;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$PaneHeader;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$PollingOptions;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$PopupOptions;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RedirectOptions;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedInstitution;
import com.plaid.internal.j2;
import com.plaid.internal.v9;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class OauthPane$OAuthPane extends GeneratedMessageLite<OauthPane$OAuthPane, a> implements MessageLiteOrBuilder {
    /* access modifiers changed from: private */
    public static final OauthPane$OAuthPane DEFAULT_INSTANCE;
    private static volatile Parser<OauthPane$OAuthPane> PARSER;

    public static final class Actions extends GeneratedMessageLite<Actions, b> implements MessageLiteOrBuilder {
        /* access modifiers changed from: private */
        public static final Actions DEFAULT_INSTANCE;
        public static final int EXIT_FIELD_NUMBER = 2;
        private static volatile Parser<Actions> PARSER = null;
        public static final int SUBMIT_FIELD_NUMBER = 1;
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
                switch (v9.f23452a[methodToInvoke.ordinal()]) {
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

        public static final class SubmitAction extends GeneratedMessageLite<SubmitAction, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final SubmitAction DEFAULT_INSTANCE;
            public static final int OAUTH_STATE_ID_FIELD_NUMBER = 2;
            private static volatile Parser<SubmitAction> PARSER = null;
            public static final int RESPONSE_REDIRECT_URI_FIELD_NUMBER = 1;
            private String oauthStateId_ = "";
            private String responseRedirectUri_ = "";

            public static final class a extends GeneratedMessageLite.Builder<SubmitAction, a> implements MessageLiteOrBuilder {
                public a() {
                    super(SubmitAction.DEFAULT_INSTANCE);
                }

                public a a(String str) {
                    copyOnWrite();
                    ((SubmitAction) this.instance).setOauthStateId(str);
                    return this;
                }

                public a b(String str) {
                    copyOnWrite();
                    ((SubmitAction) this.instance).setResponseRedirectUri(str);
                    return this;
                }
            }

            static {
                SubmitAction submitAction = new SubmitAction();
                DEFAULT_INSTANCE = submitAction;
                GeneratedMessageLite.registerDefaultInstance(SubmitAction.class, submitAction);
            }

            private SubmitAction() {
            }

            /* access modifiers changed from: private */
            public void clearOauthStateId() {
                this.oauthStateId_ = getDefaultInstance().getOauthStateId();
            }

            /* access modifiers changed from: private */
            public void clearResponseRedirectUri() {
                this.responseRedirectUri_ = getDefaultInstance().getResponseRedirectUri();
            }

            public static SubmitAction getDefaultInstance() {
                return DEFAULT_INSTANCE;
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
            public void setOauthStateId(String str) {
                str.getClass();
                this.oauthStateId_ = str;
            }

            /* access modifiers changed from: private */
            public void setOauthStateIdBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.oauthStateId_ = byteString.toStringUtf8();
            }

            /* access modifiers changed from: private */
            public void setResponseRedirectUri(String str) {
                str.getClass();
                this.responseRedirectUri_ = str;
            }

            /* access modifiers changed from: private */
            public void setResponseRedirectUriBytes(ByteString byteString) {
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.responseRedirectUri_ = byteString.toStringUtf8();
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (v9.f23452a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new SubmitAction();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"responseRedirectUri_", "oauthStateId_"});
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

            public String getOauthStateId() {
                return this.oauthStateId_;
            }

            public ByteString getOauthStateIdBytes() {
                return ByteString.copyFromUtf8(this.oauthStateId_);
            }

            public String getResponseRedirectUri() {
                return this.responseRedirectUri_;
            }

            public ByteString getResponseRedirectUriBytes() {
                return ByteString.copyFromUtf8(this.responseRedirectUri_);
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
            SUBMIT(1),
            EXIT(2),
            ACTION_NOT_SET(0);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f21893a;

            /* access modifiers changed from: public */
            a(int i10) {
                this.f21893a = i10;
            }

            public static a forNumber(int i10) {
                if (i10 == 0) {
                    return ACTION_NOT_SET;
                }
                if (i10 == 1) {
                    return SUBMIT;
                }
                if (i10 != 2) {
                    return null;
                }
                return EXIT;
            }

            public int getNumber() {
                return this.f21893a;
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
        public void clearExit() {
            if (this.actionCase_ == 2) {
                this.actionCase_ = 0;
                this.action_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearSubmit() {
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
        public void mergeSubmit(SubmitAction submitAction) {
            submitAction.getClass();
            if (this.actionCase_ != 1 || this.action_ == SubmitAction.getDefaultInstance()) {
                this.action_ = submitAction;
            } else {
                this.action_ = ((SubmitAction.a) SubmitAction.newBuilder((SubmitAction) this.action_).mergeFrom(submitAction)).buildPartial();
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
        public void setSubmit(SubmitAction submitAction) {
            submitAction.getClass();
            this.action_ = submitAction;
            this.actionCase_ = 1;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (v9.f23452a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Actions();
                case 2:
                    return new b();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"action_", "actionCase_", SubmitAction.class, ExitAction.class});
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

        public SubmitAction getSubmit() {
            if (this.actionCase_ == 1) {
                return (SubmitAction) this.action_;
            }
            return SubmitAction.getDefaultInstance();
        }

        public boolean hasExit() {
            return this.actionCase_ == 2;
        }

        public boolean hasSubmit() {
            return this.actionCase_ == 1;
        }

        public static final class b extends GeneratedMessageLite.Builder<Actions, b> implements MessageLiteOrBuilder {
            public b() {
                super(Actions.DEFAULT_INSTANCE);
            }

            public b a(SubmitAction.a aVar) {
                copyOnWrite();
                ((Actions) this.instance).setSubmit((SubmitAction) aVar.build());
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

    public static final class Rendering extends GeneratedMessageLite<Rendering, a> implements MessageLiteOrBuilder {
        public static final int AFTER_FIELD_NUMBER = 5;
        public static final int AFTER_FLEXIBLE_FIELD_NUMBER = 20;
        public static final int AUTO_LOGIN_OPEN_FIELD_NUMBER = 17;
        public static final int BEFORE_FIELD_NUMBER = 3;
        public static final int BEFORE_FLEXIBLE_FIELD_NUMBER = 18;
        public static final int CONFIGURED_WITH_REDIRECT_URI_FIELD_NUMBER = 8;
        /* access modifiers changed from: private */
        public static final Rendering DEFAULT_INSTANCE;
        public static final int DURING_FIELD_NUMBER = 4;
        public static final int DURING_FLEXIBLE_FIELD_NUMBER = 19;
        public static final int EVENTS_FIELD_NUMBER = 6;
        public static final int INSTITUTION_FIELD_NUMBER = 7;
        public static final int LOGIN_URI_FIELD_NUMBER = 1;
        public static final int OAUTH_STATE_ID_FIELD_NUMBER = 2;
        public static final int OAUTH_UI_EXPERIENCE_FIELD_NUMBER = 14;
        public static final int OUT_OF_PROCESS_IOS_POPUP_FIELD_NUMBER = 16;
        public static final int PANE_HEADER_FIELD_NUMBER = 9;
        private static volatile Parser<Rendering> PARSER = null;
        public static final int POLLING_FIELD_NUMBER = 12;
        public static final int POPUP_FIELD_NUMBER = 10;
        public static final int REDIRECT_FIELD_NUMBER = 11;
        public static final int SHOULD_AWAIT_OAUTH_LOGGING_FIELD_NUMBER = 13;
        private ContentFlexible afterFlexible_;
        private Content after_;
        private Common$AutoLoginOpenOptions autoLoginOpen_;
        private ContentFlexible beforeFlexible_;
        private Content before_;
        private boolean configuredWithRedirectUri_;
        private ContentFlexible duringFlexible_;
        private Content during_;
        private Events events_;
        private Common$RenderedInstitution institution_;
        private String loginUri_ = "";
        private String oauthStateId_ = "";
        private int oauthUiExperience_;
        private int openMethodCase_ = 0;
        private Object openMethod_;
        private Common$PaneHeader paneHeader_;
        private Common$PollingOptions polling_;
        private boolean shouldAwaitOauthLogging_;

        public static final class Content extends GeneratedMessageLite<Content, a> implements MessageLiteOrBuilder {
            public static final int BUTTON_DISCLAIMER_TEXT_FIELD_NUMBER = 10;
            public static final int BUTTON_FIELD_NUMBER = 4;
            /* access modifiers changed from: private */
            public static final Content DEFAULT_INSTANCE;
            public static final int DETAIL_ORDERED_LIST_FIELD_NUMBER = 6;
            public static final int DETAIL_TEXT_FIELD_NUMBER = 5;
            public static final int HEADER_FIELD_NUMBER = 2;
            private static volatile Parser<Content> PARSER;
            private Common$AttributedLocalizedString buttonDisclaimerText_;
            private Common$ButtonContent button_;
            private int detailCase_ = 0;
            private Object detail_;
            private Common$LocalizedString header_;

            public static final class OrderedList extends GeneratedMessageLite<OrderedList, a> implements MessageLiteOrBuilder {
                /* access modifiers changed from: private */
                public static final OrderedList DEFAULT_INSTANCE;
                public static final int ITEMS_FIELD_NUMBER = 1;
                private static volatile Parser<OrderedList> PARSER;
                private Internal.ProtobufList<Common$LocalizedString> items_ = GeneratedMessageLite.emptyProtobufList();

                public static final class a extends GeneratedMessageLite.Builder<OrderedList, a> implements MessageLiteOrBuilder {
                    public a() {
                        super(OrderedList.DEFAULT_INSTANCE);
                    }
                }

                static {
                    OrderedList orderedList = new OrderedList();
                    DEFAULT_INSTANCE = orderedList;
                    GeneratedMessageLite.registerDefaultInstance(OrderedList.class, orderedList);
                }

                private OrderedList() {
                }

                /* access modifiers changed from: private */
                public void addAllItems(Iterable<? extends Common$LocalizedString> iterable) {
                    ensureItemsIsMutable();
                    AbstractMessageLite.addAll(iterable, this.items_);
                }

                /* access modifiers changed from: private */
                public void addItems(Common$LocalizedString common$LocalizedString) {
                    common$LocalizedString.getClass();
                    ensureItemsIsMutable();
                    this.items_.add(common$LocalizedString);
                }

                /* access modifiers changed from: private */
                public void clearItems() {
                    this.items_ = GeneratedMessageLite.emptyProtobufList();
                }

                private void ensureItemsIsMutable() {
                    Internal.ProtobufList<Common$LocalizedString> protobufList = this.items_;
                    if (!protobufList.isModifiable()) {
                        this.items_ = GeneratedMessageLite.mutableCopy(protobufList);
                    }
                }

                public static OrderedList getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static a newBuilder() {
                    return (a) DEFAULT_INSTANCE.createBuilder();
                }

                public static OrderedList parseDelimitedFrom(InputStream inputStream) {
                    return (OrderedList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static OrderedList parseFrom(ByteBuffer byteBuffer) {
                    return (OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
                }

                public static Parser<OrderedList> parser() {
                    return DEFAULT_INSTANCE.getParserForType();
                }

                /* access modifiers changed from: private */
                public void removeItems(int i10) {
                    ensureItemsIsMutable();
                    this.items_.remove(i10);
                }

                /* access modifiers changed from: private */
                public void setItems(int i10, Common$LocalizedString common$LocalizedString) {
                    common$LocalizedString.getClass();
                    ensureItemsIsMutable();
                    this.items_.set(i10, common$LocalizedString);
                }

                public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (v9.f23452a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new OrderedList();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"items_", Common$LocalizedString.class});
                        case 4:
                            return DEFAULT_INSTANCE;
                        case 5:
                            Parser<OrderedList> parser = PARSER;
                            if (parser == null) {
                                synchronized (OrderedList.class) {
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

                public Common$LocalizedString getItems(int i10) {
                    return this.items_.get(i10);
                }

                public int getItemsCount() {
                    return this.items_.size();
                }

                public List<Common$LocalizedString> getItemsList() {
                    return this.items_;
                }

                public b getItemsOrBuilder(int i10) {
                    return this.items_.get(i10);
                }

                public List<? extends b> getItemsOrBuilderList() {
                    return this.items_;
                }

                public static a newBuilder(OrderedList orderedList) {
                    return (a) DEFAULT_INSTANCE.createBuilder(orderedList);
                }

                public static OrderedList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (OrderedList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static OrderedList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                    return (OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
                }

                public static OrderedList parseFrom(ByteString byteString) {
                    return (OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
                }

                /* access modifiers changed from: private */
                public void addItems(int i10, Common$LocalizedString common$LocalizedString) {
                    common$LocalizedString.getClass();
                    ensureItemsIsMutable();
                    this.items_.add(i10, common$LocalizedString);
                }

                public static OrderedList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                    return (OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
                }

                public static OrderedList parseFrom(byte[] bArr) {
                    return (OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
                }

                public static OrderedList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                    return (OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
                }

                public static OrderedList parseFrom(InputStream inputStream) {
                    return (OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
                }

                public static OrderedList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
                }

                public static OrderedList parseFrom(CodedInputStream codedInputStream) {
                    return (OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
                }

                public static OrderedList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                    return (OrderedList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
                }
            }

            public static final class a extends GeneratedMessageLite.Builder<Content, a> implements MessageLiteOrBuilder {
                public a() {
                    super(Content.DEFAULT_INSTANCE);
                }
            }

            public enum b {
                DETAIL_TEXT(5),
                DETAIL_ORDERED_LIST(6),
                DETAIL_NOT_SET(0);
                

                /* renamed from: a  reason: collision with root package name */
                public final int f21895a;

                /* access modifiers changed from: public */
                b(int i10) {
                    this.f21895a = i10;
                }

                public static b forNumber(int i10) {
                    if (i10 == 0) {
                        return DETAIL_NOT_SET;
                    }
                    if (i10 == 5) {
                        return DETAIL_TEXT;
                    }
                    if (i10 != 6) {
                        return null;
                    }
                    return DETAIL_ORDERED_LIST;
                }

                public int getNumber() {
                    return this.f21895a;
                }

                @Deprecated
                public static b valueOf(int i10) {
                    return forNumber(i10);
                }
            }

            static {
                Content content = new Content();
                DEFAULT_INSTANCE = content;
                GeneratedMessageLite.registerDefaultInstance(Content.class, content);
            }

            private Content() {
            }

            /* access modifiers changed from: private */
            public void clearButton() {
                this.button_ = null;
            }

            /* access modifiers changed from: private */
            public void clearButtonDisclaimerText() {
                this.buttonDisclaimerText_ = null;
            }

            /* access modifiers changed from: private */
            public void clearDetail() {
                this.detailCase_ = 0;
                this.detail_ = null;
            }

            /* access modifiers changed from: private */
            public void clearDetailOrderedList() {
                if (this.detailCase_ == 6) {
                    this.detailCase_ = 0;
                    this.detail_ = null;
                }
            }

            /* access modifiers changed from: private */
            public void clearDetailText() {
                if (this.detailCase_ == 5) {
                    this.detailCase_ = 0;
                    this.detail_ = null;
                }
            }

            /* access modifiers changed from: private */
            public void clearHeader() {
                this.header_ = null;
            }

            public static Content getDefaultInstance() {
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
            public void mergeButtonDisclaimerText(Common$AttributedLocalizedString common$AttributedLocalizedString) {
                common$AttributedLocalizedString.getClass();
                Common$AttributedLocalizedString common$AttributedLocalizedString2 = this.buttonDisclaimerText_;
                if (common$AttributedLocalizedString2 == null || common$AttributedLocalizedString2 == Common$AttributedLocalizedString.getDefaultInstance()) {
                    this.buttonDisclaimerText_ = common$AttributedLocalizedString;
                } else {
                    this.buttonDisclaimerText_ = (Common$AttributedLocalizedString) ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder(this.buttonDisclaimerText_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
                }
            }

            /* access modifiers changed from: private */
            public void mergeDetailOrderedList(OrderedList orderedList) {
                orderedList.getClass();
                if (this.detailCase_ != 6 || this.detail_ == OrderedList.getDefaultInstance()) {
                    this.detail_ = orderedList;
                } else {
                    this.detail_ = ((OrderedList.a) OrderedList.newBuilder((OrderedList) this.detail_).mergeFrom(orderedList)).buildPartial();
                }
                this.detailCase_ = 6;
            }

            /* access modifiers changed from: private */
            public void mergeDetailText(Common$LocalizedString common$LocalizedString) {
                common$LocalizedString.getClass();
                if (this.detailCase_ != 5 || this.detail_ == Common$LocalizedString.getDefaultInstance()) {
                    this.detail_ = common$LocalizedString;
                } else {
                    this.detail_ = ((Common$LocalizedString.a) Common$LocalizedString.newBuilder((Common$LocalizedString) this.detail_).mergeFrom(common$LocalizedString)).buildPartial();
                }
                this.detailCase_ = 5;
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

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static Content parseDelimitedFrom(InputStream inputStream) {
                return (Content) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Content parseFrom(ByteBuffer byteBuffer) {
                return (Content) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<Content> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setButton(Common$ButtonContent common$ButtonContent) {
                common$ButtonContent.getClass();
                this.button_ = common$ButtonContent;
            }

            /* access modifiers changed from: private */
            public void setButtonDisclaimerText(Common$AttributedLocalizedString common$AttributedLocalizedString) {
                common$AttributedLocalizedString.getClass();
                this.buttonDisclaimerText_ = common$AttributedLocalizedString;
            }

            /* access modifiers changed from: private */
            public void setDetailOrderedList(OrderedList orderedList) {
                orderedList.getClass();
                this.detail_ = orderedList;
                this.detailCase_ = 6;
            }

            /* access modifiers changed from: private */
            public void setDetailText(Common$LocalizedString common$LocalizedString) {
                common$LocalizedString.getClass();
                this.detail_ = common$LocalizedString;
                this.detailCase_ = 5;
            }

            /* access modifiers changed from: private */
            public void setHeader(Common$LocalizedString common$LocalizedString) {
                common$LocalizedString.getClass();
                this.header_ = common$LocalizedString;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (v9.f23452a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Content();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0002\n\u0005\u0000\u0000\u0000\u0002\t\u0004\t\u0005<\u0000\u0006<\u0000\n\t", new Object[]{"detail_", "detailCase_", "header_", "button_", Common$LocalizedString.class, OrderedList.class, "buttonDisclaimerText_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Content> parser = PARSER;
                        if (parser == null) {
                            synchronized (Content.class) {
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

            public Common$AttributedLocalizedString getButtonDisclaimerText() {
                Common$AttributedLocalizedString common$AttributedLocalizedString = this.buttonDisclaimerText_;
                return common$AttributedLocalizedString == null ? Common$AttributedLocalizedString.getDefaultInstance() : common$AttributedLocalizedString;
            }

            public b getDetailCase() {
                return b.forNumber(this.detailCase_);
            }

            public OrderedList getDetailOrderedList() {
                if (this.detailCase_ == 6) {
                    return (OrderedList) this.detail_;
                }
                return OrderedList.getDefaultInstance();
            }

            public Common$LocalizedString getDetailText() {
                if (this.detailCase_ == 5) {
                    return (Common$LocalizedString) this.detail_;
                }
                return Common$LocalizedString.getDefaultInstance();
            }

            public Common$LocalizedString getHeader() {
                Common$LocalizedString common$LocalizedString = this.header_;
                return common$LocalizedString == null ? Common$LocalizedString.getDefaultInstance() : common$LocalizedString;
            }

            public boolean hasButton() {
                return this.button_ != null;
            }

            public boolean hasButtonDisclaimerText() {
                return this.buttonDisclaimerText_ != null;
            }

            public boolean hasDetailOrderedList() {
                return this.detailCase_ == 6;
            }

            public boolean hasDetailText() {
                return this.detailCase_ == 5;
            }

            public boolean hasHeader() {
                return this.header_ != null;
            }

            public static a newBuilder(Content content) {
                return (a) DEFAULT_INSTANCE.createBuilder(content);
            }

            public static Content parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Content) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Content parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (Content) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Content parseFrom(ByteString byteString) {
                return (Content) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Content parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (Content) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Content parseFrom(byte[] bArr) {
                return (Content) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Content parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (Content) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Content parseFrom(InputStream inputStream) {
                return (Content) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Content parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Content) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Content parseFrom(CodedInputStream codedInputStream) {
                return (Content) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Content parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (Content) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class ContentFlexible extends GeneratedMessageLite<ContentFlexible, a> implements MessageLiteOrBuilder {
            public static final int BUTTON_DISCLAIMER_TEXT_FIELD_NUMBER = 3;
            public static final int BUTTON_FIELD_NUMBER = 2;
            /* access modifiers changed from: private */
            public static final ContentFlexible DEFAULT_INSTANCE;
            public static final int PANE_BODY_FIELD_NUMBER = 1;
            private static volatile Parser<ContentFlexible> PARSER;
            private Common$AttributedLocalizedString buttonDisclaimerText_;
            private Common$ButtonContent button_;
            private PaneBody paneBody_;

            public static final class PaneBody extends GeneratedMessageLite<PaneBody, a> implements MessageLiteOrBuilder {
                public static final int COMPONENTS_FIELD_NUMBER = 1;
                /* access modifiers changed from: private */
                public static final PaneBody DEFAULT_INSTANCE;
                private static volatile Parser<PaneBody> PARSER;
                private Internal.ProtobufList<Common$FlexibleComponent> components_ = GeneratedMessageLite.emptyProtobufList();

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

                public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                    switch (v9.f23452a[methodToInvoke.ordinal()]) {
                        case 1:
                            return new PaneBody();
                        case 2:
                            return new a();
                        case 3:
                            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"components_", Common$FlexibleComponent.class});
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

            public static final class a extends GeneratedMessageLite.Builder<ContentFlexible, a> implements MessageLiteOrBuilder {
                public a() {
                    super(ContentFlexible.DEFAULT_INSTANCE);
                }
            }

            static {
                ContentFlexible contentFlexible = new ContentFlexible();
                DEFAULT_INSTANCE = contentFlexible;
                GeneratedMessageLite.registerDefaultInstance(ContentFlexible.class, contentFlexible);
            }

            private ContentFlexible() {
            }

            /* access modifiers changed from: private */
            public void clearButton() {
                this.button_ = null;
            }

            /* access modifiers changed from: private */
            public void clearButtonDisclaimerText() {
                this.buttonDisclaimerText_ = null;
            }

            /* access modifiers changed from: private */
            public void clearPaneBody() {
                this.paneBody_ = null;
            }

            public static ContentFlexible getDefaultInstance() {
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
            public void mergeButtonDisclaimerText(Common$AttributedLocalizedString common$AttributedLocalizedString) {
                common$AttributedLocalizedString.getClass();
                Common$AttributedLocalizedString common$AttributedLocalizedString2 = this.buttonDisclaimerText_;
                if (common$AttributedLocalizedString2 == null || common$AttributedLocalizedString2 == Common$AttributedLocalizedString.getDefaultInstance()) {
                    this.buttonDisclaimerText_ = common$AttributedLocalizedString;
                } else {
                    this.buttonDisclaimerText_ = (Common$AttributedLocalizedString) ((Common$AttributedLocalizedString.b) Common$AttributedLocalizedString.newBuilder(this.buttonDisclaimerText_).mergeFrom(common$AttributedLocalizedString)).buildPartial();
                }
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

            public static a newBuilder() {
                return (a) DEFAULT_INSTANCE.createBuilder();
            }

            public static ContentFlexible parseDelimitedFrom(InputStream inputStream) {
                return (ContentFlexible) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ContentFlexible parseFrom(ByteBuffer byteBuffer) {
                return (ContentFlexible) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<ContentFlexible> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* access modifiers changed from: private */
            public void setButton(Common$ButtonContent common$ButtonContent) {
                common$ButtonContent.getClass();
                this.button_ = common$ButtonContent;
            }

            /* access modifiers changed from: private */
            public void setButtonDisclaimerText(Common$AttributedLocalizedString common$AttributedLocalizedString) {
                common$AttributedLocalizedString.getClass();
                this.buttonDisclaimerText_ = common$AttributedLocalizedString;
            }

            /* access modifiers changed from: private */
            public void setPaneBody(PaneBody paneBody) {
                paneBody.getClass();
                this.paneBody_ = paneBody;
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                switch (v9.f23452a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new ContentFlexible();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\t\u0003\t", new Object[]{"paneBody_", "button_", "buttonDisclaimerText_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<ContentFlexible> parser = PARSER;
                        if (parser == null) {
                            synchronized (ContentFlexible.class) {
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

            public Common$AttributedLocalizedString getButtonDisclaimerText() {
                Common$AttributedLocalizedString common$AttributedLocalizedString = this.buttonDisclaimerText_;
                return common$AttributedLocalizedString == null ? Common$AttributedLocalizedString.getDefaultInstance() : common$AttributedLocalizedString;
            }

            public PaneBody getPaneBody() {
                PaneBody paneBody = this.paneBody_;
                return paneBody == null ? PaneBody.getDefaultInstance() : paneBody;
            }

            public boolean hasButton() {
                return this.button_ != null;
            }

            public boolean hasButtonDisclaimerText() {
                return this.buttonDisclaimerText_ != null;
            }

            public boolean hasPaneBody() {
                return this.paneBody_ != null;
            }

            public static a newBuilder(ContentFlexible contentFlexible) {
                return (a) DEFAULT_INSTANCE.createBuilder(contentFlexible);
            }

            public static ContentFlexible parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ContentFlexible) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ContentFlexible parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
                return (ContentFlexible) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static ContentFlexible parseFrom(ByteString byteString) {
                return (ContentFlexible) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static ContentFlexible parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
                return (ContentFlexible) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static ContentFlexible parseFrom(byte[] bArr) {
                return (ContentFlexible) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static ContentFlexible parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
                return (ContentFlexible) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static ContentFlexible parseFrom(InputStream inputStream) {
                return (ContentFlexible) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static ContentFlexible parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ContentFlexible) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static ContentFlexible parseFrom(CodedInputStream codedInputStream) {
                return (ContentFlexible) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static ContentFlexible parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                return (ContentFlexible) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        public static final class Events extends GeneratedMessageLite<Events, a> implements MessageLiteOrBuilder {
            /* access modifiers changed from: private */
            public static final Events DEFAULT_INSTANCE;
            public static final int ON_APPEAR_FIELD_NUMBER = 1;
            public static final int ON_CLOSE_REDIRECT_FIELD_NUMBER = 3;
            public static final int ON_FAIL_REDIRECT_FIELD_NUMBER = 4;
            public static final int ON_REDIRECT_FIELD_NUMBER = 2;
            private static volatile Parser<Events> PARSER;
            private Internal.ProtobufList<Common$SDKEvent> onAppear_ = GeneratedMessageLite.emptyProtobufList();
            private Internal.ProtobufList<Common$SDKEvent> onCloseRedirect_ = GeneratedMessageLite.emptyProtobufList();
            private Internal.ProtobufList<Common$SDKEvent> onFailRedirect_ = GeneratedMessageLite.emptyProtobufList();
            private Internal.ProtobufList<Common$SDKEvent> onRedirect_ = GeneratedMessageLite.emptyProtobufList();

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
            public void addAllOnCloseRedirect(Iterable<? extends Common$SDKEvent> iterable) {
                ensureOnCloseRedirectIsMutable();
                AbstractMessageLite.addAll(iterable, this.onCloseRedirect_);
            }

            /* access modifiers changed from: private */
            public void addAllOnFailRedirect(Iterable<? extends Common$SDKEvent> iterable) {
                ensureOnFailRedirectIsMutable();
                AbstractMessageLite.addAll(iterable, this.onFailRedirect_);
            }

            /* access modifiers changed from: private */
            public void addAllOnRedirect(Iterable<? extends Common$SDKEvent> iterable) {
                ensureOnRedirectIsMutable();
                AbstractMessageLite.addAll(iterable, this.onRedirect_);
            }

            /* access modifiers changed from: private */
            public void addOnAppear(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnAppearIsMutable();
                this.onAppear_.add(common$SDKEvent);
            }

            /* access modifiers changed from: private */
            public void addOnCloseRedirect(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnCloseRedirectIsMutable();
                this.onCloseRedirect_.add(common$SDKEvent);
            }

            /* access modifiers changed from: private */
            public void addOnFailRedirect(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnFailRedirectIsMutable();
                this.onFailRedirect_.add(common$SDKEvent);
            }

            /* access modifiers changed from: private */
            public void addOnRedirect(Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnRedirectIsMutable();
                this.onRedirect_.add(common$SDKEvent);
            }

            /* access modifiers changed from: private */
            public void clearOnAppear() {
                this.onAppear_ = GeneratedMessageLite.emptyProtobufList();
            }

            /* access modifiers changed from: private */
            public void clearOnCloseRedirect() {
                this.onCloseRedirect_ = GeneratedMessageLite.emptyProtobufList();
            }

            /* access modifiers changed from: private */
            public void clearOnFailRedirect() {
                this.onFailRedirect_ = GeneratedMessageLite.emptyProtobufList();
            }

            /* access modifiers changed from: private */
            public void clearOnRedirect() {
                this.onRedirect_ = GeneratedMessageLite.emptyProtobufList();
            }

            private void ensureOnAppearIsMutable() {
                Internal.ProtobufList<Common$SDKEvent> protobufList = this.onAppear_;
                if (!protobufList.isModifiable()) {
                    this.onAppear_ = GeneratedMessageLite.mutableCopy(protobufList);
                }
            }

            private void ensureOnCloseRedirectIsMutable() {
                Internal.ProtobufList<Common$SDKEvent> protobufList = this.onCloseRedirect_;
                if (!protobufList.isModifiable()) {
                    this.onCloseRedirect_ = GeneratedMessageLite.mutableCopy(protobufList);
                }
            }

            private void ensureOnFailRedirectIsMutable() {
                Internal.ProtobufList<Common$SDKEvent> protobufList = this.onFailRedirect_;
                if (!protobufList.isModifiable()) {
                    this.onFailRedirect_ = GeneratedMessageLite.mutableCopy(protobufList);
                }
            }

            private void ensureOnRedirectIsMutable() {
                Internal.ProtobufList<Common$SDKEvent> protobufList = this.onRedirect_;
                if (!protobufList.isModifiable()) {
                    this.onRedirect_ = GeneratedMessageLite.mutableCopy(protobufList);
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
            public void removeOnCloseRedirect(int i10) {
                ensureOnCloseRedirectIsMutable();
                this.onCloseRedirect_.remove(i10);
            }

            /* access modifiers changed from: private */
            public void removeOnFailRedirect(int i10) {
                ensureOnFailRedirectIsMutable();
                this.onFailRedirect_.remove(i10);
            }

            /* access modifiers changed from: private */
            public void removeOnRedirect(int i10) {
                ensureOnRedirectIsMutable();
                this.onRedirect_.remove(i10);
            }

            /* access modifiers changed from: private */
            public void setOnAppear(int i10, Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnAppearIsMutable();
                this.onAppear_.set(i10, common$SDKEvent);
            }

            /* access modifiers changed from: private */
            public void setOnCloseRedirect(int i10, Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnCloseRedirectIsMutable();
                this.onCloseRedirect_.set(i10, common$SDKEvent);
            }

            /* access modifiers changed from: private */
            public void setOnFailRedirect(int i10, Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnFailRedirectIsMutable();
                this.onFailRedirect_.set(i10, common$SDKEvent);
            }

            /* access modifiers changed from: private */
            public void setOnRedirect(int i10, Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnRedirectIsMutable();
                this.onRedirect_.set(i10, common$SDKEvent);
            }

            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                Class<Common$SDKEvent> cls = Common$SDKEvent.class;
                switch (v9.f23452a[methodToInvoke.ordinal()]) {
                    case 1:
                        return new Events();
                    case 2:
                        return new a();
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b", new Object[]{"onAppear_", cls, "onRedirect_", cls, "onCloseRedirect_", cls, "onFailRedirect_", cls});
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

            public Common$SDKEvent getOnCloseRedirect(int i10) {
                return this.onCloseRedirect_.get(i10);
            }

            public int getOnCloseRedirectCount() {
                return this.onCloseRedirect_.size();
            }

            public List<Common$SDKEvent> getOnCloseRedirectList() {
                return this.onCloseRedirect_;
            }

            public c getOnCloseRedirectOrBuilder(int i10) {
                return this.onCloseRedirect_.get(i10);
            }

            public List<? extends c> getOnCloseRedirectOrBuilderList() {
                return this.onCloseRedirect_;
            }

            public Common$SDKEvent getOnFailRedirect(int i10) {
                return this.onFailRedirect_.get(i10);
            }

            public int getOnFailRedirectCount() {
                return this.onFailRedirect_.size();
            }

            public List<Common$SDKEvent> getOnFailRedirectList() {
                return this.onFailRedirect_;
            }

            public c getOnFailRedirectOrBuilder(int i10) {
                return this.onFailRedirect_.get(i10);
            }

            public List<? extends c> getOnFailRedirectOrBuilderList() {
                return this.onFailRedirect_;
            }

            public Common$SDKEvent getOnRedirect(int i10) {
                return this.onRedirect_.get(i10);
            }

            public int getOnRedirectCount() {
                return this.onRedirect_.size();
            }

            public List<Common$SDKEvent> getOnRedirectList() {
                return this.onRedirect_;
            }

            public c getOnRedirectOrBuilder(int i10) {
                return this.onRedirect_.get(i10);
            }

            public List<? extends c> getOnRedirectOrBuilderList() {
                return this.onRedirect_;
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

            /* access modifiers changed from: private */
            public void addOnCloseRedirect(int i10, Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnCloseRedirectIsMutable();
                this.onCloseRedirect_.add(i10, common$SDKEvent);
            }

            /* access modifiers changed from: private */
            public void addOnFailRedirect(int i10, Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnFailRedirectIsMutable();
                this.onFailRedirect_.add(i10, common$SDKEvent);
            }

            /* access modifiers changed from: private */
            public void addOnRedirect(int i10, Common$SDKEvent common$SDKEvent) {
                common$SDKEvent.getClass();
                ensureOnRedirectIsMutable();
                this.onRedirect_.add(i10, common$SDKEvent);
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

        public enum b {
            POPUP(10),
            REDIRECT(11),
            OUT_OF_PROCESS_IOS_POPUP(16),
            OPENMETHOD_NOT_SET(0);
            

            /* renamed from: a  reason: collision with root package name */
            public final int f21897a;

            /* access modifiers changed from: public */
            b(int i10) {
                this.f21897a = i10;
            }

            public static b forNumber(int i10) {
                if (i10 == 0) {
                    return OPENMETHOD_NOT_SET;
                }
                if (i10 == 16) {
                    return OUT_OF_PROCESS_IOS_POPUP;
                }
                if (i10 == 10) {
                    return POPUP;
                }
                if (i10 != 11) {
                    return null;
                }
                return REDIRECT;
            }

            public int getNumber() {
                return this.f21897a;
            }

            @Deprecated
            public static b valueOf(int i10) {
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
        public void clearAfter() {
            this.after_ = null;
        }

        /* access modifiers changed from: private */
        public void clearAfterFlexible() {
            this.afterFlexible_ = null;
        }

        /* access modifiers changed from: private */
        public void clearAutoLoginOpen() {
            this.autoLoginOpen_ = null;
        }

        /* access modifiers changed from: private */
        public void clearBefore() {
            this.before_ = null;
        }

        /* access modifiers changed from: private */
        public void clearBeforeFlexible() {
            this.beforeFlexible_ = null;
        }

        /* access modifiers changed from: private */
        public void clearConfiguredWithRedirectUri() {
            this.configuredWithRedirectUri_ = false;
        }

        /* access modifiers changed from: private */
        public void clearDuring() {
            this.during_ = null;
        }

        /* access modifiers changed from: private */
        public void clearDuringFlexible() {
            this.duringFlexible_ = null;
        }

        /* access modifiers changed from: private */
        public void clearEvents() {
            this.events_ = null;
        }

        /* access modifiers changed from: private */
        public void clearInstitution() {
            this.institution_ = null;
        }

        /* access modifiers changed from: private */
        public void clearLoginUri() {
            this.loginUri_ = getDefaultInstance().getLoginUri();
        }

        /* access modifiers changed from: private */
        public void clearOauthStateId() {
            this.oauthStateId_ = getDefaultInstance().getOauthStateId();
        }

        /* access modifiers changed from: private */
        public void clearOauthUiExperience() {
            this.oauthUiExperience_ = 0;
        }

        /* access modifiers changed from: private */
        public void clearOpenMethod() {
            this.openMethodCase_ = 0;
            this.openMethod_ = null;
        }

        /* access modifiers changed from: private */
        public void clearOutOfProcessIosPopup() {
            if (this.openMethodCase_ == 16) {
                this.openMethodCase_ = 0;
                this.openMethod_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearPaneHeader() {
            this.paneHeader_ = null;
        }

        /* access modifiers changed from: private */
        public void clearPolling() {
            this.polling_ = null;
        }

        /* access modifiers changed from: private */
        public void clearPopup() {
            if (this.openMethodCase_ == 10) {
                this.openMethodCase_ = 0;
                this.openMethod_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearRedirect() {
            if (this.openMethodCase_ == 11) {
                this.openMethodCase_ = 0;
                this.openMethod_ = null;
            }
        }

        /* access modifiers changed from: private */
        public void clearShouldAwaitOauthLogging() {
            this.shouldAwaitOauthLogging_ = false;
        }

        public static Rendering getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* access modifiers changed from: private */
        public void mergeAfter(Content content) {
            content.getClass();
            Content content2 = this.after_;
            if (content2 == null || content2 == Content.getDefaultInstance()) {
                this.after_ = content;
            } else {
                this.after_ = (Content) ((Content.a) Content.newBuilder(this.after_).mergeFrom(content)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeAfterFlexible(ContentFlexible contentFlexible) {
            contentFlexible.getClass();
            ContentFlexible contentFlexible2 = this.afterFlexible_;
            if (contentFlexible2 == null || contentFlexible2 == ContentFlexible.getDefaultInstance()) {
                this.afterFlexible_ = contentFlexible;
            } else {
                this.afterFlexible_ = (ContentFlexible) ((ContentFlexible.a) ContentFlexible.newBuilder(this.afterFlexible_).mergeFrom(contentFlexible)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeAutoLoginOpen(Common$AutoLoginOpenOptions common$AutoLoginOpenOptions) {
            common$AutoLoginOpenOptions.getClass();
            Common$AutoLoginOpenOptions common$AutoLoginOpenOptions2 = this.autoLoginOpen_;
            if (common$AutoLoginOpenOptions2 == null || common$AutoLoginOpenOptions2 == Common$AutoLoginOpenOptions.getDefaultInstance()) {
                this.autoLoginOpen_ = common$AutoLoginOpenOptions;
            } else {
                this.autoLoginOpen_ = (Common$AutoLoginOpenOptions) ((Common$AutoLoginOpenOptions.a) Common$AutoLoginOpenOptions.newBuilder(this.autoLoginOpen_).mergeFrom(common$AutoLoginOpenOptions)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeBefore(Content content) {
            content.getClass();
            Content content2 = this.before_;
            if (content2 == null || content2 == Content.getDefaultInstance()) {
                this.before_ = content;
            } else {
                this.before_ = (Content) ((Content.a) Content.newBuilder(this.before_).mergeFrom(content)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeBeforeFlexible(ContentFlexible contentFlexible) {
            contentFlexible.getClass();
            ContentFlexible contentFlexible2 = this.beforeFlexible_;
            if (contentFlexible2 == null || contentFlexible2 == ContentFlexible.getDefaultInstance()) {
                this.beforeFlexible_ = contentFlexible;
            } else {
                this.beforeFlexible_ = (ContentFlexible) ((ContentFlexible.a) ContentFlexible.newBuilder(this.beforeFlexible_).mergeFrom(contentFlexible)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeDuring(Content content) {
            content.getClass();
            Content content2 = this.during_;
            if (content2 == null || content2 == Content.getDefaultInstance()) {
                this.during_ = content;
            } else {
                this.during_ = (Content) ((Content.a) Content.newBuilder(this.during_).mergeFrom(content)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeDuringFlexible(ContentFlexible contentFlexible) {
            contentFlexible.getClass();
            ContentFlexible contentFlexible2 = this.duringFlexible_;
            if (contentFlexible2 == null || contentFlexible2 == ContentFlexible.getDefaultInstance()) {
                this.duringFlexible_ = contentFlexible;
            } else {
                this.duringFlexible_ = (ContentFlexible) ((ContentFlexible.a) ContentFlexible.newBuilder(this.duringFlexible_).mergeFrom(contentFlexible)).buildPartial();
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
        public void mergeInstitution(Common$RenderedInstitution common$RenderedInstitution) {
            common$RenderedInstitution.getClass();
            Common$RenderedInstitution common$RenderedInstitution2 = this.institution_;
            if (common$RenderedInstitution2 == null || common$RenderedInstitution2 == Common$RenderedInstitution.getDefaultInstance()) {
                this.institution_ = common$RenderedInstitution;
            } else {
                this.institution_ = (Common$RenderedInstitution) ((Common$RenderedInstitution.a) Common$RenderedInstitution.newBuilder(this.institution_).mergeFrom(common$RenderedInstitution)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergeOutOfProcessIosPopup(Common$OutOfProcessIOSPopupOptions common$OutOfProcessIOSPopupOptions) {
            common$OutOfProcessIOSPopupOptions.getClass();
            if (this.openMethodCase_ != 16 || this.openMethod_ == Common$OutOfProcessIOSPopupOptions.getDefaultInstance()) {
                this.openMethod_ = common$OutOfProcessIOSPopupOptions;
            } else {
                this.openMethod_ = ((Common$OutOfProcessIOSPopupOptions.a) Common$OutOfProcessIOSPopupOptions.newBuilder((Common$OutOfProcessIOSPopupOptions) this.openMethod_).mergeFrom(common$OutOfProcessIOSPopupOptions)).buildPartial();
            }
            this.openMethodCase_ = 16;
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

        /* access modifiers changed from: private */
        public void mergePolling(Common$PollingOptions common$PollingOptions) {
            common$PollingOptions.getClass();
            Common$PollingOptions common$PollingOptions2 = this.polling_;
            if (common$PollingOptions2 == null || common$PollingOptions2 == Common$PollingOptions.getDefaultInstance()) {
                this.polling_ = common$PollingOptions;
            } else {
                this.polling_ = (Common$PollingOptions) ((Common$PollingOptions.a) Common$PollingOptions.newBuilder(this.polling_).mergeFrom(common$PollingOptions)).buildPartial();
            }
        }

        /* access modifiers changed from: private */
        public void mergePopup(Common$PopupOptions common$PopupOptions) {
            common$PopupOptions.getClass();
            if (this.openMethodCase_ != 10 || this.openMethod_ == Common$PopupOptions.getDefaultInstance()) {
                this.openMethod_ = common$PopupOptions;
            } else {
                this.openMethod_ = ((Common$PopupOptions.a) Common$PopupOptions.newBuilder((Common$PopupOptions) this.openMethod_).mergeFrom(common$PopupOptions)).buildPartial();
            }
            this.openMethodCase_ = 10;
        }

        /* access modifiers changed from: private */
        public void mergeRedirect(Common$RedirectOptions common$RedirectOptions) {
            common$RedirectOptions.getClass();
            if (this.openMethodCase_ != 11 || this.openMethod_ == Common$RedirectOptions.getDefaultInstance()) {
                this.openMethod_ = common$RedirectOptions;
            } else {
                this.openMethod_ = ((Common$RedirectOptions.a) Common$RedirectOptions.newBuilder((Common$RedirectOptions) this.openMethod_).mergeFrom(common$RedirectOptions)).buildPartial();
            }
            this.openMethodCase_ = 11;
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
        public void setAfter(Content content) {
            content.getClass();
            this.after_ = content;
        }

        /* access modifiers changed from: private */
        public void setAfterFlexible(ContentFlexible contentFlexible) {
            contentFlexible.getClass();
            this.afterFlexible_ = contentFlexible;
        }

        /* access modifiers changed from: private */
        public void setAutoLoginOpen(Common$AutoLoginOpenOptions common$AutoLoginOpenOptions) {
            common$AutoLoginOpenOptions.getClass();
            this.autoLoginOpen_ = common$AutoLoginOpenOptions;
        }

        /* access modifiers changed from: private */
        public void setBefore(Content content) {
            content.getClass();
            this.before_ = content;
        }

        /* access modifiers changed from: private */
        public void setBeforeFlexible(ContentFlexible contentFlexible) {
            contentFlexible.getClass();
            this.beforeFlexible_ = contentFlexible;
        }

        /* access modifiers changed from: private */
        public void setConfiguredWithRedirectUri(boolean z10) {
            this.configuredWithRedirectUri_ = z10;
        }

        /* access modifiers changed from: private */
        public void setDuring(Content content) {
            content.getClass();
            this.during_ = content;
        }

        /* access modifiers changed from: private */
        public void setDuringFlexible(ContentFlexible contentFlexible) {
            contentFlexible.getClass();
            this.duringFlexible_ = contentFlexible;
        }

        /* access modifiers changed from: private */
        public void setEvents(Events events) {
            events.getClass();
            this.events_ = events;
        }

        /* access modifiers changed from: private */
        public void setInstitution(Common$RenderedInstitution common$RenderedInstitution) {
            common$RenderedInstitution.getClass();
            this.institution_ = common$RenderedInstitution;
        }

        /* access modifiers changed from: private */
        public void setLoginUri(String str) {
            str.getClass();
            this.loginUri_ = str;
        }

        /* access modifiers changed from: private */
        public void setLoginUriBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.loginUri_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setOauthStateId(String str) {
            str.getClass();
            this.oauthStateId_ = str;
        }

        /* access modifiers changed from: private */
        public void setOauthStateIdBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.oauthStateId_ = byteString.toStringUtf8();
        }

        /* access modifiers changed from: private */
        public void setOauthUiExperience(j2 j2Var) {
            this.oauthUiExperience_ = j2Var.getNumber();
        }

        /* access modifiers changed from: private */
        public void setOauthUiExperienceValue(int i10) {
            this.oauthUiExperience_ = i10;
        }

        /* access modifiers changed from: private */
        public void setOutOfProcessIosPopup(Common$OutOfProcessIOSPopupOptions common$OutOfProcessIOSPopupOptions) {
            common$OutOfProcessIOSPopupOptions.getClass();
            this.openMethod_ = common$OutOfProcessIOSPopupOptions;
            this.openMethodCase_ = 16;
        }

        /* access modifiers changed from: private */
        public void setPaneHeader(Common$PaneHeader common$PaneHeader) {
            common$PaneHeader.getClass();
            this.paneHeader_ = common$PaneHeader;
        }

        /* access modifiers changed from: private */
        public void setPolling(Common$PollingOptions common$PollingOptions) {
            common$PollingOptions.getClass();
            this.polling_ = common$PollingOptions;
        }

        /* access modifiers changed from: private */
        public void setPopup(Common$PopupOptions common$PopupOptions) {
            common$PopupOptions.getClass();
            this.openMethod_ = common$PopupOptions;
            this.openMethodCase_ = 10;
        }

        /* access modifiers changed from: private */
        public void setRedirect(Common$RedirectOptions common$RedirectOptions) {
            common$RedirectOptions.getClass();
            this.openMethod_ = common$RedirectOptions;
            this.openMethodCase_ = 11;
        }

        /* access modifiers changed from: private */
        public void setShouldAwaitOauthLogging(boolean z10) {
            this.shouldAwaitOauthLogging_ = z10;
        }

        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (v9.f23452a[methodToInvoke.ordinal()]) {
                case 1:
                    return new Rendering();
                case 2:
                    return new a();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0013\u0001\u0000\u0001\u0014\u0013\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\t\u0004\t\u0005\t\u0006\t\u0007\t\b\u0007\t\t\n<\u0000\u000b<\u0000\f\t\r\u0007\u000e\f\u0010<\u0000\u0011\t\u0012\t\u0013\t\u0014\t", new Object[]{"openMethod_", "openMethodCase_", "loginUri_", "oauthStateId_", "before_", "during_", "after_", "events_", "institution_", "configuredWithRedirectUri_", "paneHeader_", Common$PopupOptions.class, Common$RedirectOptions.class, "polling_", "shouldAwaitOauthLogging_", "oauthUiExperience_", Common$OutOfProcessIOSPopupOptions.class, "autoLoginOpen_", "beforeFlexible_", "duringFlexible_", "afterFlexible_"});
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

        public Content getAfter() {
            Content content = this.after_;
            return content == null ? Content.getDefaultInstance() : content;
        }

        public ContentFlexible getAfterFlexible() {
            ContentFlexible contentFlexible = this.afterFlexible_;
            return contentFlexible == null ? ContentFlexible.getDefaultInstance() : contentFlexible;
        }

        public Common$AutoLoginOpenOptions getAutoLoginOpen() {
            Common$AutoLoginOpenOptions common$AutoLoginOpenOptions = this.autoLoginOpen_;
            return common$AutoLoginOpenOptions == null ? Common$AutoLoginOpenOptions.getDefaultInstance() : common$AutoLoginOpenOptions;
        }

        public Content getBefore() {
            Content content = this.before_;
            return content == null ? Content.getDefaultInstance() : content;
        }

        public ContentFlexible getBeforeFlexible() {
            ContentFlexible contentFlexible = this.beforeFlexible_;
            return contentFlexible == null ? ContentFlexible.getDefaultInstance() : contentFlexible;
        }

        public boolean getConfiguredWithRedirectUri() {
            return this.configuredWithRedirectUri_;
        }

        public Content getDuring() {
            Content content = this.during_;
            return content == null ? Content.getDefaultInstance() : content;
        }

        public ContentFlexible getDuringFlexible() {
            ContentFlexible contentFlexible = this.duringFlexible_;
            return contentFlexible == null ? ContentFlexible.getDefaultInstance() : contentFlexible;
        }

        public Events getEvents() {
            Events events = this.events_;
            return events == null ? Events.getDefaultInstance() : events;
        }

        public Common$RenderedInstitution getInstitution() {
            Common$RenderedInstitution common$RenderedInstitution = this.institution_;
            return common$RenderedInstitution == null ? Common$RenderedInstitution.getDefaultInstance() : common$RenderedInstitution;
        }

        public String getLoginUri() {
            return this.loginUri_;
        }

        public ByteString getLoginUriBytes() {
            return ByteString.copyFromUtf8(this.loginUri_);
        }

        public String getOauthStateId() {
            return this.oauthStateId_;
        }

        public ByteString getOauthStateIdBytes() {
            return ByteString.copyFromUtf8(this.oauthStateId_);
        }

        public j2 getOauthUiExperience() {
            j2 forNumber = j2.forNumber(this.oauthUiExperience_);
            if (forNumber == null) {
                return j2.UNRECOGNIZED;
            }
            return forNumber;
        }

        public int getOauthUiExperienceValue() {
            return this.oauthUiExperience_;
        }

        public b getOpenMethodCase() {
            return b.forNumber(this.openMethodCase_);
        }

        public Common$OutOfProcessIOSPopupOptions getOutOfProcessIosPopup() {
            if (this.openMethodCase_ == 16) {
                return (Common$OutOfProcessIOSPopupOptions) this.openMethod_;
            }
            return Common$OutOfProcessIOSPopupOptions.getDefaultInstance();
        }

        public Common$PaneHeader getPaneHeader() {
            Common$PaneHeader common$PaneHeader = this.paneHeader_;
            return common$PaneHeader == null ? Common$PaneHeader.getDefaultInstance() : common$PaneHeader;
        }

        public Common$PollingOptions getPolling() {
            Common$PollingOptions common$PollingOptions = this.polling_;
            return common$PollingOptions == null ? Common$PollingOptions.getDefaultInstance() : common$PollingOptions;
        }

        public Common$PopupOptions getPopup() {
            if (this.openMethodCase_ == 10) {
                return (Common$PopupOptions) this.openMethod_;
            }
            return Common$PopupOptions.getDefaultInstance();
        }

        public Common$RedirectOptions getRedirect() {
            if (this.openMethodCase_ == 11) {
                return (Common$RedirectOptions) this.openMethod_;
            }
            return Common$RedirectOptions.getDefaultInstance();
        }

        public boolean getShouldAwaitOauthLogging() {
            return this.shouldAwaitOauthLogging_;
        }

        public boolean hasAfter() {
            return this.after_ != null;
        }

        public boolean hasAfterFlexible() {
            return this.afterFlexible_ != null;
        }

        public boolean hasAutoLoginOpen() {
            return this.autoLoginOpen_ != null;
        }

        public boolean hasBefore() {
            return this.before_ != null;
        }

        public boolean hasBeforeFlexible() {
            return this.beforeFlexible_ != null;
        }

        public boolean hasDuring() {
            return this.during_ != null;
        }

        public boolean hasDuringFlexible() {
            return this.duringFlexible_ != null;
        }

        public boolean hasEvents() {
            return this.events_ != null;
        }

        public boolean hasInstitution() {
            return this.institution_ != null;
        }

        public boolean hasOutOfProcessIosPopup() {
            return this.openMethodCase_ == 16;
        }

        public boolean hasPaneHeader() {
            return this.paneHeader_ != null;
        }

        public boolean hasPolling() {
            return this.polling_ != null;
        }

        public boolean hasPopup() {
            return this.openMethodCase_ == 10;
        }

        public boolean hasRedirect() {
            return this.openMethodCase_ == 11;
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

    public static final class a extends GeneratedMessageLite.Builder<OauthPane$OAuthPane, a> implements MessageLiteOrBuilder {
        public a() {
            super(OauthPane$OAuthPane.DEFAULT_INSTANCE);
        }
    }

    static {
        OauthPane$OAuthPane oauthPane$OAuthPane = new OauthPane$OAuthPane();
        DEFAULT_INSTANCE = oauthPane$OAuthPane;
        GeneratedMessageLite.registerDefaultInstance(OauthPane$OAuthPane.class, oauthPane$OAuthPane);
    }

    private OauthPane$OAuthPane() {
    }

    public static OauthPane$OAuthPane getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static a newBuilder() {
        return (a) DEFAULT_INSTANCE.createBuilder();
    }

    public static OauthPane$OAuthPane parseDelimitedFrom(InputStream inputStream) {
        return (OauthPane$OAuthPane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OauthPane$OAuthPane parseFrom(ByteBuffer byteBuffer) {
        return (OauthPane$OAuthPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<OauthPane$OAuthPane> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (v9.f23452a[methodToInvoke.ordinal()]) {
            case 1:
                return new OauthPane$OAuthPane();
            case 2:
                return new a();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", (Object[]) null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OauthPane$OAuthPane> parser = PARSER;
                if (parser == null) {
                    synchronized (OauthPane$OAuthPane.class) {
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

    public static a newBuilder(OauthPane$OAuthPane oauthPane$OAuthPane) {
        return (a) DEFAULT_INSTANCE.createBuilder(oauthPane$OAuthPane);
    }

    public static OauthPane$OAuthPane parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (OauthPane$OAuthPane) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OauthPane$OAuthPane parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (OauthPane$OAuthPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OauthPane$OAuthPane parseFrom(ByteString byteString) {
        return (OauthPane$OAuthPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OauthPane$OAuthPane parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (OauthPane$OAuthPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OauthPane$OAuthPane parseFrom(byte[] bArr) {
        return (OauthPane$OAuthPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OauthPane$OAuthPane parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (OauthPane$OAuthPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OauthPane$OAuthPane parseFrom(InputStream inputStream) {
        return (OauthPane$OAuthPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OauthPane$OAuthPane parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (OauthPane$OAuthPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OauthPane$OAuthPane parseFrom(CodedInputStream codedInputStream) {
        return (OauthPane$OAuthPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OauthPane$OAuthPane parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (OauthPane$OAuthPane) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

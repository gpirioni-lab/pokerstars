package io.noties.markwon.html.jsoup.parser;

import io.noties.markwon.html.jsoup.parser.d;

enum f {
    Data {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char q10 = aVar.q();
            if (q10 == 0) {
                eVar.q(this);
                eVar.i(aVar.d());
            } else if (q10 == '&') {
                eVar.a(f.CharacterReferenceInData);
            } else if (q10 == '<') {
                eVar.a(f.TagOpen);
            } else if (q10 != 65535) {
                eVar.k(aVar.e());
            } else {
                eVar.j(new d.e());
            }
        }
    },
    CharacterReferenceInData {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            f.readCharRef(eVar, f.Data);
        }
    },
    Rcdata {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char q10 = aVar.q();
            if (q10 == 0) {
                eVar.q(this);
                aVar.a();
                eVar.i(f.replacementChar);
            } else if (q10 == '&') {
                eVar.a(f.CharacterReferenceInRcdata);
            } else if (q10 == '<') {
                eVar.a(f.RcdataLessthanSign);
            } else if (q10 != 65535) {
                eVar.k(aVar.m('&', '<', 0));
            } else {
                eVar.j(new d.e());
            }
        }
    },
    CharacterReferenceInRcdata {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            f.readCharRef(eVar, f.Rcdata);
        }
    },
    Rawtext {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            f.readData(eVar, aVar, this, f.RawtextLessthanSign);
        }
    },
    ScriptData {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            f.readData(eVar, aVar, this, f.ScriptDataLessthanSign);
        }
    },
    PLAINTEXT {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char q10 = aVar.q();
            if (q10 == 0) {
                eVar.q(this);
                aVar.a();
                eVar.i(f.replacementChar);
            } else if (q10 != 65535) {
                eVar.k(aVar.k(0));
            } else {
                eVar.j(new d.e());
            }
        }
    },
    TagOpen {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char q10 = aVar.q();
            if (q10 == '!') {
                eVar.a(f.MarkupDeclarationOpen);
            } else if (q10 == '/') {
                eVar.a(f.EndTagOpen);
            } else if (q10 == '?') {
                eVar.a(f.BogusComment);
            } else if (aVar.C()) {
                eVar.g(true);
                eVar.u(f.TagName);
            } else {
                eVar.q(this);
                eVar.i('<');
                eVar.u(f.Data);
            }
        }
    },
    EndTagOpen {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.r()) {
                eVar.p(this);
                eVar.k("</");
                eVar.u(f.Data);
            } else if (aVar.C()) {
                eVar.g(false);
                eVar.u(f.TagName);
            } else if (aVar.w('>')) {
                eVar.q(this);
                eVar.a(f.Data);
            } else {
                eVar.q(this);
                eVar.a(f.BogusComment);
            }
        }
    },
    TagName {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            eVar.f38911i.i(aVar.j());
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != ' ') {
                    if (d10 == '/') {
                        eVar.u(f.SelfClosingStartTag);
                        return;
                    } else if (d10 == '>') {
                        eVar.o();
                        eVar.u(f.Data);
                        return;
                    } else if (d10 == 65535) {
                        eVar.p(this);
                        eVar.u(f.Data);
                        return;
                    } else if (!(d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13)) {
                        eVar.f38911i.h(d10);
                        return;
                    }
                }
                eVar.u(f.BeforeAttributeName);
                return;
            }
            eVar.f38911i.i(f.replacementStr);
        }
    },
    RcdataLessthanSign {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.w('/')) {
                eVar.h();
                eVar.a(f.RCDATAEndTagOpen);
                return;
            }
            if (aVar.C() && eVar.b() != null) {
                if (!aVar.p("</" + eVar.b())) {
                    eVar.f38911i = eVar.g(false).l(eVar.b());
                    eVar.o();
                    aVar.I();
                    eVar.u(f.Data);
                    return;
                }
            }
            eVar.k("<");
            eVar.u(f.Rcdata);
        }
    },
    RCDATAEndTagOpen {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.C()) {
                eVar.g(false);
                eVar.f38911i.h(aVar.q());
                eVar.f38910h.append(aVar.q());
                eVar.a(f.RCDATAEndTagName);
                return;
            }
            eVar.k("</");
            eVar.u(f.Rcdata);
        }
    },
    RCDATAEndTagName {
        private void anythingElse(e eVar, a aVar) {
            eVar.k("</" + eVar.f38910h.toString());
            aVar.I();
            eVar.u(f.Rcdata);
        }

        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.C()) {
                String h10 = aVar.h();
                eVar.f38911i.i(h10);
                eVar.f38910h.append(h10);
                return;
            }
            char d10 = aVar.d();
            if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ') {
                if (eVar.s()) {
                    eVar.u(f.BeforeAttributeName);
                } else {
                    anythingElse(eVar, aVar);
                }
            } else if (d10 != '/') {
                if (d10 != '>') {
                    anythingElse(eVar, aVar);
                } else if (eVar.s()) {
                    eVar.o();
                    eVar.u(f.Data);
                } else {
                    anythingElse(eVar, aVar);
                }
            } else if (eVar.s()) {
                eVar.u(f.SelfClosingStartTag);
            } else {
                anythingElse(eVar, aVar);
            }
        }
    },
    RawtextLessthanSign {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.w('/')) {
                eVar.h();
                eVar.a(f.RawtextEndTagOpen);
                return;
            }
            eVar.i('<');
            eVar.u(f.Rawtext);
        }
    },
    RawtextEndTagOpen {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            f.readEndTag(eVar, aVar, f.RawtextEndTagName, f.Rawtext);
        }
    },
    RawtextEndTagName {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            f.handleDataEndTag(eVar, aVar, f.Rawtext);
        }
    },
    ScriptDataLessthanSign {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == '!') {
                eVar.k("<!");
                eVar.u(f.ScriptDataEscapeStart);
            } else if (d10 != '/') {
                eVar.k("<");
                aVar.I();
                eVar.u(f.ScriptData);
            } else {
                eVar.h();
                eVar.u(f.ScriptDataEndTagOpen);
            }
        }
    },
    ScriptDataEndTagOpen {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            f.readEndTag(eVar, aVar, f.ScriptDataEndTagName, f.ScriptData);
        }
    },
    ScriptDataEndTagName {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            f.handleDataEndTag(eVar, aVar, f.ScriptData);
        }
    },
    ScriptDataEscapeStart {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.w('-')) {
                eVar.i('-');
                eVar.a(f.ScriptDataEscapeStartDash);
                return;
            }
            eVar.u(f.ScriptData);
        }
    },
    ScriptDataEscapeStartDash {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.w('-')) {
                eVar.i('-');
                eVar.a(f.ScriptDataEscapedDashDash);
                return;
            }
            eVar.u(f.ScriptData);
        }
    },
    ScriptDataEscaped {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.r()) {
                eVar.p(this);
                eVar.u(f.Data);
                return;
            }
            char q10 = aVar.q();
            if (q10 == 0) {
                eVar.q(this);
                aVar.a();
                eVar.i(f.replacementChar);
            } else if (q10 == '-') {
                eVar.i('-');
                eVar.a(f.ScriptDataEscapedDash);
            } else if (q10 != '<') {
                eVar.k(aVar.m('-', '<', 0));
            } else {
                eVar.a(f.ScriptDataEscapedLessthanSign);
            }
        }
    },
    ScriptDataEscapedDash {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.r()) {
                eVar.p(this);
                eVar.u(f.Data);
                return;
            }
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.i(f.replacementChar);
                eVar.u(f.ScriptDataEscaped);
            } else if (d10 == '-') {
                eVar.i(d10);
                eVar.u(f.ScriptDataEscapedDashDash);
            } else if (d10 != '<') {
                eVar.i(d10);
                eVar.u(f.ScriptDataEscaped);
            } else {
                eVar.u(f.ScriptDataEscapedLessthanSign);
            }
        }
    },
    ScriptDataEscapedDashDash {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.r()) {
                eVar.p(this);
                eVar.u(f.Data);
                return;
            }
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.i(f.replacementChar);
                eVar.u(f.ScriptDataEscaped);
            } else if (d10 == '-') {
                eVar.i(d10);
            } else if (d10 == '<') {
                eVar.u(f.ScriptDataEscapedLessthanSign);
            } else if (d10 != '>') {
                eVar.i(d10);
                eVar.u(f.ScriptDataEscaped);
            } else {
                eVar.i(d10);
                eVar.u(f.ScriptData);
            }
        }
    },
    ScriptDataEscapedLessthanSign {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.C()) {
                eVar.h();
                eVar.f38910h.append(aVar.q());
                eVar.k("<" + aVar.q());
                eVar.a(f.ScriptDataDoubleEscapeStart);
            } else if (aVar.w('/')) {
                eVar.h();
                eVar.a(f.ScriptDataEscapedEndTagOpen);
            } else {
                eVar.i('<');
                eVar.u(f.ScriptDataEscaped);
            }
        }
    },
    ScriptDataEscapedEndTagOpen {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.C()) {
                eVar.g(false);
                eVar.f38911i.h(aVar.q());
                eVar.f38910h.append(aVar.q());
                eVar.a(f.ScriptDataEscapedEndTagName);
                return;
            }
            eVar.k("</");
            eVar.u(f.ScriptDataEscaped);
        }
    },
    ScriptDataEscapedEndTagName {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            f.handleDataEndTag(eVar, aVar, f.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscapeStart {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            f.handleDataDoubleEscapeTag(eVar, aVar, f.ScriptDataDoubleEscaped, f.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscaped {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char q10 = aVar.q();
            if (q10 == 0) {
                eVar.q(this);
                aVar.a();
                eVar.i(f.replacementChar);
            } else if (q10 == '-') {
                eVar.i(q10);
                eVar.a(f.ScriptDataDoubleEscapedDash);
            } else if (q10 == '<') {
                eVar.i(q10);
                eVar.a(f.ScriptDataDoubleEscapedLessthanSign);
            } else if (q10 != 65535) {
                eVar.k(aVar.m('-', '<', 0));
            } else {
                eVar.p(this);
                eVar.u(f.Data);
            }
        }
    },
    ScriptDataDoubleEscapedDash {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.i(f.replacementChar);
                eVar.u(f.ScriptDataDoubleEscaped);
            } else if (d10 == '-') {
                eVar.i(d10);
                eVar.u(f.ScriptDataDoubleEscapedDashDash);
            } else if (d10 == '<') {
                eVar.i(d10);
                eVar.u(f.ScriptDataDoubleEscapedLessthanSign);
            } else if (d10 != 65535) {
                eVar.i(d10);
                eVar.u(f.ScriptDataDoubleEscaped);
            } else {
                eVar.p(this);
                eVar.u(f.Data);
            }
        }
    },
    ScriptDataDoubleEscapedDashDash {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.i(f.replacementChar);
                eVar.u(f.ScriptDataDoubleEscaped);
            } else if (d10 == '-') {
                eVar.i(d10);
            } else if (d10 == '<') {
                eVar.i(d10);
                eVar.u(f.ScriptDataDoubleEscapedLessthanSign);
            } else if (d10 == '>') {
                eVar.i(d10);
                eVar.u(f.ScriptData);
            } else if (d10 != 65535) {
                eVar.i(d10);
                eVar.u(f.ScriptDataDoubleEscaped);
            } else {
                eVar.p(this);
                eVar.u(f.Data);
            }
        }
    },
    ScriptDataDoubleEscapedLessthanSign {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.w('/')) {
                eVar.i('/');
                eVar.h();
                eVar.a(f.ScriptDataDoubleEscapeEnd);
                return;
            }
            eVar.u(f.ScriptDataDoubleEscaped);
        }
    },
    ScriptDataDoubleEscapeEnd {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            f.handleDataDoubleEscapeTag(eVar, aVar, f.ScriptDataEscaped, f.ScriptDataDoubleEscaped);
        }
    },
    BeforeAttributeName {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.f38911i.n();
                aVar.I();
                eVar.u(f.AttributeName);
            } else if (d10 != ' ') {
                if (!(d10 == '\"' || d10 == '\'')) {
                    if (d10 == '/') {
                        eVar.u(f.SelfClosingStartTag);
                        return;
                    } else if (d10 == 65535) {
                        eVar.p(this);
                        eVar.u(f.Data);
                        return;
                    } else if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13) {
                        switch (d10) {
                            case '<':
                            case '=':
                                break;
                            case '>':
                                eVar.o();
                                eVar.u(f.Data);
                                return;
                            default:
                                eVar.f38911i.n();
                                aVar.I();
                                eVar.u(f.AttributeName);
                                return;
                        }
                    } else {
                        return;
                    }
                }
                eVar.q(this);
                eVar.f38911i.n();
                eVar.f38911i.c(d10);
                eVar.u(f.AttributeName);
            }
        }
    },
    AttributeName {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            eVar.f38911i.d(aVar.n(f.attributeNameCharsSorted));
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != ' ') {
                    if (!(d10 == '\"' || d10 == '\'')) {
                        if (d10 == '/') {
                            eVar.u(f.SelfClosingStartTag);
                            return;
                        } else if (d10 == 65535) {
                            eVar.p(this);
                            eVar.u(f.Data);
                            return;
                        } else if (!(d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13)) {
                            switch (d10) {
                                case '<':
                                    break;
                                case '=':
                                    eVar.u(f.BeforeAttributeValue);
                                    return;
                                case '>':
                                    eVar.o();
                                    eVar.u(f.Data);
                                    return;
                                default:
                                    eVar.f38911i.c(d10);
                                    return;
                            }
                        }
                    }
                    eVar.q(this);
                    eVar.f38911i.c(d10);
                    return;
                }
                eVar.u(f.AfterAttributeName);
                return;
            }
            eVar.q(this);
            eVar.f38911i.c(f.replacementChar);
        }
    },
    AfterAttributeName {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.f38911i.c(f.replacementChar);
                eVar.u(f.AttributeName);
            } else if (d10 != ' ') {
                if (!(d10 == '\"' || d10 == '\'')) {
                    if (d10 == '/') {
                        eVar.u(f.SelfClosingStartTag);
                        return;
                    } else if (d10 == 65535) {
                        eVar.p(this);
                        eVar.u(f.Data);
                        return;
                    } else if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13) {
                        switch (d10) {
                            case '<':
                                break;
                            case '=':
                                eVar.u(f.BeforeAttributeValue);
                                return;
                            case '>':
                                eVar.o();
                                eVar.u(f.Data);
                                return;
                            default:
                                eVar.f38911i.n();
                                aVar.I();
                                eVar.u(f.AttributeName);
                                return;
                        }
                    } else {
                        return;
                    }
                }
                eVar.q(this);
                eVar.f38911i.n();
                eVar.f38911i.c(d10);
                eVar.u(f.AttributeName);
            }
        }
    },
    BeforeAttributeValue {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.f38911i.e(f.replacementChar);
                eVar.u(f.AttributeValue_unquoted);
            } else if (d10 == ' ') {
            } else {
                if (d10 != '\"') {
                    if (d10 != '`') {
                        if (d10 == 65535) {
                            eVar.p(this);
                            eVar.o();
                            eVar.u(f.Data);
                            return;
                        } else if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13) {
                            if (d10 == '&') {
                                aVar.I();
                                eVar.u(f.AttributeValue_unquoted);
                                return;
                            } else if (d10 != '\'') {
                                switch (d10) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        eVar.q(this);
                                        eVar.o();
                                        eVar.u(f.Data);
                                        return;
                                    default:
                                        aVar.I();
                                        eVar.u(f.AttributeValue_unquoted);
                                        return;
                                }
                            } else {
                                eVar.u(f.AttributeValue_singleQuoted);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    eVar.q(this);
                    eVar.f38911i.e(d10);
                    eVar.u(f.AttributeValue_unquoted);
                    return;
                }
                eVar.u(f.AttributeValue_doubleQuoted);
            }
        }
    },
    AttributeValue_doubleQuoted {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            String m10 = aVar.m(f.attributeDoubleValueCharsSorted);
            if (m10.length() > 0) {
                eVar.f38911i.f(m10);
            } else {
                eVar.f38911i.p();
            }
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.f38911i.e(f.replacementChar);
            } else if (d10 == '\"') {
                eVar.u(f.AfterAttributeValue_quoted);
            } else if (d10 == '&') {
                int[] d11 = eVar.d('\"', true);
                if (d11 != null) {
                    eVar.f38911i.g(d11);
                } else {
                    eVar.f38911i.e('&');
                }
            } else if (d10 != 65535) {
                eVar.f38911i.e(d10);
            } else {
                eVar.p(this);
                eVar.u(f.Data);
            }
        }
    },
    AttributeValue_singleQuoted {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            String m10 = aVar.m(f.attributeSingleValueCharsSorted);
            if (m10.length() > 0) {
                eVar.f38911i.f(m10);
            } else {
                eVar.f38911i.p();
            }
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.f38911i.e(f.replacementChar);
            } else if (d10 == 65535) {
                eVar.p(this);
                eVar.u(f.Data);
            } else if (d10 == '&') {
                int[] d11 = eVar.d('\'', true);
                if (d11 != null) {
                    eVar.f38911i.g(d11);
                } else {
                    eVar.f38911i.e('&');
                }
            } else if (d10 != '\'') {
                eVar.f38911i.e(d10);
            } else {
                eVar.u(f.AfterAttributeValue_quoted);
            }
        }
    },
    AttributeValue_unquoted {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            String n10 = aVar.n(f.attributeValueUnquoted);
            if (n10.length() > 0) {
                eVar.f38911i.f(n10);
            }
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != ' ') {
                    if (!(d10 == '\"' || d10 == '`')) {
                        if (d10 == 65535) {
                            eVar.p(this);
                            eVar.u(f.Data);
                            return;
                        } else if (!(d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13)) {
                            if (d10 == '&') {
                                int[] d11 = eVar.d('>', true);
                                if (d11 != null) {
                                    eVar.f38911i.g(d11);
                                    return;
                                } else {
                                    eVar.f38911i.e('&');
                                    return;
                                }
                            } else if (d10 != '\'') {
                                switch (d10) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        eVar.o();
                                        eVar.u(f.Data);
                                        return;
                                    default:
                                        eVar.f38911i.e(d10);
                                        return;
                                }
                            }
                        }
                    }
                    eVar.q(this);
                    eVar.f38911i.e(d10);
                    return;
                }
                eVar.u(f.BeforeAttributeName);
                return;
            }
            eVar.q(this);
            eVar.f38911i.e(f.replacementChar);
        }
    },
    AfterAttributeValue_quoted {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ') {
                eVar.u(f.BeforeAttributeName);
            } else if (d10 == '/') {
                eVar.u(f.SelfClosingStartTag);
            } else if (d10 == '>') {
                eVar.o();
                eVar.u(f.Data);
            } else if (d10 != 65535) {
                eVar.q(this);
                aVar.I();
                eVar.u(f.BeforeAttributeName);
            } else {
                eVar.p(this);
                eVar.u(f.Data);
            }
        }
    },
    SelfClosingStartTag {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == '>') {
                eVar.f38911i.f38899i = true;
                eVar.o();
                eVar.u(f.Data);
            } else if (d10 != 65535) {
                eVar.q(this);
                aVar.I();
                eVar.u(f.BeforeAttributeName);
            } else {
                eVar.p(this);
                eVar.u(f.Data);
            }
        }
    },
    BogusComment {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            aVar.I();
            d.c cVar = new d.c();
            cVar.f38886c = true;
            cVar.f38885b.append(aVar.k('>'));
            eVar.j(cVar);
            eVar.a(f.Data);
        }
    },
    MarkupDeclarationOpen {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.u("--")) {
                eVar.e();
                eVar.u(f.CommentStart);
            } else if (aVar.v("DOCTYPE")) {
                eVar.u(f.Doctype);
            } else if (aVar.u("[CDATA[")) {
                eVar.h();
                eVar.u(f.CdataSection);
            } else {
                eVar.q(this);
                eVar.a(f.BogusComment);
            }
        }
    },
    CommentStart {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.f38916n.f38885b.append(f.replacementChar);
                eVar.u(f.Comment);
            } else if (d10 == '-') {
                eVar.u(f.CommentStartDash);
            } else if (d10 == '>') {
                eVar.q(this);
                eVar.m();
                eVar.u(f.Data);
            } else if (d10 != 65535) {
                eVar.f38916n.f38885b.append(d10);
                eVar.u(f.Comment);
            } else {
                eVar.p(this);
                eVar.m();
                eVar.u(f.Data);
            }
        }
    },
    CommentStartDash {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.f38916n.f38885b.append(f.replacementChar);
                eVar.u(f.Comment);
            } else if (d10 == '-') {
                eVar.u(f.CommentStartDash);
            } else if (d10 == '>') {
                eVar.q(this);
                eVar.m();
                eVar.u(f.Data);
            } else if (d10 != 65535) {
                eVar.f38916n.f38885b.append(d10);
                eVar.u(f.Comment);
            } else {
                eVar.p(this);
                eVar.m();
                eVar.u(f.Data);
            }
        }
    },
    Comment {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char q10 = aVar.q();
            if (q10 == 0) {
                eVar.q(this);
                aVar.a();
                eVar.f38916n.f38885b.append(f.replacementChar);
            } else if (q10 == '-') {
                eVar.a(f.CommentEndDash);
            } else if (q10 != 65535) {
                eVar.f38916n.f38885b.append(aVar.m('-', 0));
            } else {
                eVar.p(this);
                eVar.m();
                eVar.u(f.Data);
            }
        }
    },
    CommentEndDash {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                StringBuilder sb2 = eVar.f38916n.f38885b;
                sb2.append('-');
                sb2.append(f.replacementChar);
                eVar.u(f.Comment);
            } else if (d10 == '-') {
                eVar.u(f.CommentEnd);
            } else if (d10 != 65535) {
                StringBuilder sb3 = eVar.f38916n.f38885b;
                sb3.append('-');
                sb3.append(d10);
                eVar.u(f.Comment);
            } else {
                eVar.p(this);
                eVar.m();
                eVar.u(f.Data);
            }
        }
    },
    CommentEnd {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                StringBuilder sb2 = eVar.f38916n.f38885b;
                sb2.append("--");
                sb2.append(f.replacementChar);
                eVar.u(f.Comment);
            } else if (d10 == '!') {
                eVar.q(this);
                eVar.u(f.CommentEndBang);
            } else if (d10 == '-') {
                eVar.q(this);
                eVar.f38916n.f38885b.append('-');
            } else if (d10 == '>') {
                eVar.m();
                eVar.u(f.Data);
            } else if (d10 != 65535) {
                eVar.q(this);
                StringBuilder sb3 = eVar.f38916n.f38885b;
                sb3.append("--");
                sb3.append(d10);
                eVar.u(f.Comment);
            } else {
                eVar.p(this);
                eVar.m();
                eVar.u(f.Data);
            }
        }
    },
    CommentEndBang {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                StringBuilder sb2 = eVar.f38916n.f38885b;
                sb2.append("--!");
                sb2.append(f.replacementChar);
                eVar.u(f.Comment);
            } else if (d10 == '-') {
                eVar.f38916n.f38885b.append("--!");
                eVar.u(f.CommentEndDash);
            } else if (d10 == '>') {
                eVar.m();
                eVar.u(f.Data);
            } else if (d10 != 65535) {
                StringBuilder sb3 = eVar.f38916n.f38885b;
                sb3.append("--!");
                sb3.append(d10);
                eVar.u(f.Comment);
            } else {
                eVar.p(this);
                eVar.m();
                eVar.u(f.Data);
            }
        }
    },
    Doctype {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ') {
                eVar.u(f.BeforeDoctypeName);
                return;
            }
            if (d10 != '>') {
                if (d10 != 65535) {
                    eVar.q(this);
                    eVar.u(f.BeforeDoctypeName);
                    return;
                }
                eVar.p(this);
            }
            eVar.q(this);
            eVar.f();
            eVar.f38915m.f38891f = true;
            eVar.n();
            eVar.u(f.Data);
        }
    },
    BeforeDoctypeName {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.C()) {
                eVar.f();
                eVar.u(f.DoctypeName);
                return;
            }
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.f();
                eVar.f38915m.f38887b.append(f.replacementChar);
                eVar.u(f.DoctypeName);
            } else if (d10 == ' ') {
            } else {
                if (d10 == 65535) {
                    eVar.p(this);
                    eVar.f();
                    eVar.f38915m.f38891f = true;
                    eVar.n();
                    eVar.u(f.Data);
                } else if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13) {
                    eVar.f();
                    eVar.f38915m.f38887b.append(d10);
                    eVar.u(f.DoctypeName);
                }
            }
        }
    },
    DoctypeName {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.C()) {
                eVar.f38915m.f38887b.append(aVar.h());
                return;
            }
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != ' ') {
                    if (d10 == '>') {
                        eVar.n();
                        eVar.u(f.Data);
                        return;
                    } else if (d10 == 65535) {
                        eVar.p(this);
                        eVar.f38915m.f38891f = true;
                        eVar.n();
                        eVar.u(f.Data);
                        return;
                    } else if (!(d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13)) {
                        eVar.f38915m.f38887b.append(d10);
                        return;
                    }
                }
                eVar.u(f.AfterDoctypeName);
                return;
            }
            eVar.q(this);
            eVar.f38915m.f38887b.append(f.replacementChar);
        }
    },
    AfterDoctypeName {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            if (aVar.r()) {
                eVar.p(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            } else if (aVar.y(9, 10, 13, 12, ' ')) {
                aVar.a();
            } else if (aVar.w('>')) {
                eVar.n();
                eVar.a(f.Data);
            } else if (aVar.v("PUBLIC")) {
                eVar.f38915m.f38888c = "PUBLIC";
                eVar.u(f.AfterDoctypePublicKeyword);
            } else if (aVar.v("SYSTEM")) {
                eVar.f38915m.f38888c = "SYSTEM";
                eVar.u(f.AfterDoctypeSystemKeyword);
            } else {
                eVar.q(this);
                eVar.f38915m.f38891f = true;
                eVar.a(f.BogusDoctype);
            }
        }
    },
    AfterDoctypePublicKeyword {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ') {
                eVar.u(f.BeforeDoctypePublicIdentifier);
            } else if (d10 == '\"') {
                eVar.q(this);
                eVar.u(f.DoctypePublicIdentifier_doubleQuoted);
            } else if (d10 == '\'') {
                eVar.q(this);
                eVar.u(f.DoctypePublicIdentifier_singleQuoted);
            } else if (d10 == '>') {
                eVar.q(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            } else if (d10 != 65535) {
                eVar.q(this);
                eVar.f38915m.f38891f = true;
                eVar.u(f.BogusDoctype);
            } else {
                eVar.p(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            }
        }
    },
    BeforeDoctypePublicIdentifier {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13 && d10 != ' ') {
                if (d10 == '\"') {
                    eVar.u(f.DoctypePublicIdentifier_doubleQuoted);
                } else if (d10 == '\'') {
                    eVar.u(f.DoctypePublicIdentifier_singleQuoted);
                } else if (d10 == '>') {
                    eVar.q(this);
                    eVar.f38915m.f38891f = true;
                    eVar.n();
                    eVar.u(f.Data);
                } else if (d10 != 65535) {
                    eVar.q(this);
                    eVar.f38915m.f38891f = true;
                    eVar.u(f.BogusDoctype);
                } else {
                    eVar.p(this);
                    eVar.f38915m.f38891f = true;
                    eVar.n();
                    eVar.u(f.Data);
                }
            }
        }
    },
    DoctypePublicIdentifier_doubleQuoted {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.f38915m.f38889d.append(f.replacementChar);
            } else if (d10 == '\"') {
                eVar.u(f.AfterDoctypePublicIdentifier);
            } else if (d10 == '>') {
                eVar.q(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            } else if (d10 != 65535) {
                eVar.f38915m.f38889d.append(d10);
            } else {
                eVar.p(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            }
        }
    },
    DoctypePublicIdentifier_singleQuoted {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.f38915m.f38889d.append(f.replacementChar);
            } else if (d10 == '\'') {
                eVar.u(f.AfterDoctypePublicIdentifier);
            } else if (d10 == '>') {
                eVar.q(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            } else if (d10 != 65535) {
                eVar.f38915m.f38889d.append(d10);
            } else {
                eVar.p(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            }
        }
    },
    AfterDoctypePublicIdentifier {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ') {
                eVar.u(f.BetweenDoctypePublicAndSystemIdentifiers);
            } else if (d10 == '\"') {
                eVar.q(this);
                eVar.u(f.DoctypeSystemIdentifier_doubleQuoted);
            } else if (d10 == '\'') {
                eVar.q(this);
                eVar.u(f.DoctypeSystemIdentifier_singleQuoted);
            } else if (d10 == '>') {
                eVar.n();
                eVar.u(f.Data);
            } else if (d10 != 65535) {
                eVar.q(this);
                eVar.f38915m.f38891f = true;
                eVar.u(f.BogusDoctype);
            } else {
                eVar.p(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            }
        }
    },
    BetweenDoctypePublicAndSystemIdentifiers {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13 && d10 != ' ') {
                if (d10 == '\"') {
                    eVar.q(this);
                    eVar.u(f.DoctypeSystemIdentifier_doubleQuoted);
                } else if (d10 == '\'') {
                    eVar.q(this);
                    eVar.u(f.DoctypeSystemIdentifier_singleQuoted);
                } else if (d10 == '>') {
                    eVar.n();
                    eVar.u(f.Data);
                } else if (d10 != 65535) {
                    eVar.q(this);
                    eVar.f38915m.f38891f = true;
                    eVar.u(f.BogusDoctype);
                } else {
                    eVar.p(this);
                    eVar.f38915m.f38891f = true;
                    eVar.n();
                    eVar.u(f.Data);
                }
            }
        }
    },
    AfterDoctypeSystemKeyword {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ') {
                eVar.u(f.BeforeDoctypeSystemIdentifier);
            } else if (d10 == '\"') {
                eVar.q(this);
                eVar.u(f.DoctypeSystemIdentifier_doubleQuoted);
            } else if (d10 == '\'') {
                eVar.q(this);
                eVar.u(f.DoctypeSystemIdentifier_singleQuoted);
            } else if (d10 == '>') {
                eVar.q(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            } else if (d10 != 65535) {
                eVar.q(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
            } else {
                eVar.p(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            }
        }
    },
    BeforeDoctypeSystemIdentifier {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13 && d10 != ' ') {
                if (d10 == '\"') {
                    eVar.u(f.DoctypeSystemIdentifier_doubleQuoted);
                } else if (d10 == '\'') {
                    eVar.u(f.DoctypeSystemIdentifier_singleQuoted);
                } else if (d10 == '>') {
                    eVar.q(this);
                    eVar.f38915m.f38891f = true;
                    eVar.n();
                    eVar.u(f.Data);
                } else if (d10 != 65535) {
                    eVar.q(this);
                    eVar.f38915m.f38891f = true;
                    eVar.u(f.BogusDoctype);
                } else {
                    eVar.p(this);
                    eVar.f38915m.f38891f = true;
                    eVar.n();
                    eVar.u(f.Data);
                }
            }
        }
    },
    DoctypeSystemIdentifier_doubleQuoted {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.f38915m.f38890e.append(f.replacementChar);
            } else if (d10 == '\"') {
                eVar.u(f.AfterDoctypeSystemIdentifier);
            } else if (d10 == '>') {
                eVar.q(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            } else if (d10 != 65535) {
                eVar.f38915m.f38890e.append(d10);
            } else {
                eVar.p(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            }
        }
    },
    DoctypeSystemIdentifier_singleQuoted {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == 0) {
                eVar.q(this);
                eVar.f38915m.f38890e.append(f.replacementChar);
            } else if (d10 == '\'') {
                eVar.u(f.AfterDoctypeSystemIdentifier);
            } else if (d10 == '>') {
                eVar.q(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            } else if (d10 != 65535) {
                eVar.f38915m.f38890e.append(d10);
            } else {
                eVar.p(this);
                eVar.f38915m.f38891f = true;
                eVar.n();
                eVar.u(f.Data);
            }
        }
    },
    AfterDoctypeSystemIdentifier {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13 && d10 != ' ') {
                if (d10 == '>') {
                    eVar.n();
                    eVar.u(f.Data);
                } else if (d10 != 65535) {
                    eVar.q(this);
                    eVar.u(f.BogusDoctype);
                } else {
                    eVar.p(this);
                    eVar.f38915m.f38891f = true;
                    eVar.n();
                    eVar.u(f.Data);
                }
            }
        }
    },
    BogusDoctype {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == '>') {
                eVar.n();
                eVar.u(f.Data);
            } else if (d10 == 65535) {
                eVar.n();
                eVar.u(f.Data);
            }
        }
    },
    CdataSection {
        /* access modifiers changed from: package-private */
        public void read(e eVar, a aVar) {
            eVar.f38910h.append(aVar.l("]]>"));
            if (aVar.u("]]>") || aVar.r()) {
                eVar.j(new d.a(eVar.f38910h.toString()));
                eVar.u(f.Data);
            }
        }
    };
    
    static final char[] attributeDoubleValueCharsSorted = null;
    static final char[] attributeNameCharsSorted = null;
    static final char[] attributeSingleValueCharsSorted = null;
    static final char[] attributeValueUnquoted = null;
    private static final char eof = '￿';
    static final char nullChar = '\u0000';
    private static final char replacementChar = '�';
    /* access modifiers changed from: private */
    public static final String replacementStr = null;

    static {
        attributeSingleValueCharsSorted = new char[]{0, '&', '\''};
        attributeDoubleValueCharsSorted = new char[]{0, '\"', '&'};
        attributeNameCharsSorted = new char[]{0, 9, 10, 12, 13, ' ', '\"', '\'', '/', '<', '=', '>'};
        attributeValueUnquoted = new char[]{0, 9, 10, 12, 13, ' ', '\"', '&', '\'', '<', '=', '>', '`'};
        replacementStr = String.valueOf(replacementChar);
    }

    /* access modifiers changed from: private */
    public static void handleDataDoubleEscapeTag(e eVar, a aVar, f fVar, f fVar2) {
        if (aVar.C()) {
            String h10 = aVar.h();
            eVar.f38910h.append(h10);
            eVar.k(h10);
            return;
        }
        char d10 = aVar.d();
        if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ' || d10 == '/' || d10 == '>') {
            if (eVar.f38910h.toString().equals("script")) {
                eVar.u(fVar);
            } else {
                eVar.u(fVar2);
            }
            eVar.i(d10);
            return;
        }
        aVar.I();
        eVar.u(fVar2);
    }

    /* access modifiers changed from: private */
    public static void handleDataEndTag(e eVar, a aVar, f fVar) {
        if (aVar.C()) {
            String h10 = aVar.h();
            eVar.f38911i.i(h10);
            eVar.f38910h.append(h10);
            return;
        }
        boolean z10 = false;
        boolean z11 = true;
        if (eVar.s() && !aVar.r()) {
            char d10 = aVar.d();
            if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ') {
                eVar.u(BeforeAttributeName);
            } else if (d10 == '/') {
                eVar.u(SelfClosingStartTag);
            } else if (d10 != '>') {
                eVar.f38910h.append(d10);
                z10 = true;
            } else {
                eVar.o();
                eVar.u(Data);
            }
            z11 = z10;
        }
        if (z11) {
            eVar.k("</" + eVar.f38910h.toString());
            eVar.u(fVar);
        }
    }

    /* access modifiers changed from: private */
    public static void readCharRef(e eVar, f fVar) {
        int[] d10 = eVar.d((Character) null, false);
        if (d10 == null) {
            eVar.i('&');
        } else {
            eVar.l(d10);
        }
        eVar.u(fVar);
    }

    /* access modifiers changed from: private */
    public static void readData(e eVar, a aVar, f fVar, f fVar2) {
        char q10 = aVar.q();
        if (q10 == 0) {
            eVar.q(fVar);
            aVar.a();
            eVar.i(replacementChar);
        } else if (q10 == '<') {
            eVar.a(fVar2);
        } else if (q10 != 65535) {
            eVar.k(aVar.m('<', 0));
        } else {
            eVar.j(new d.e());
        }
    }

    /* access modifiers changed from: private */
    public static void readEndTag(e eVar, a aVar, f fVar, f fVar2) {
        if (aVar.C()) {
            eVar.g(false);
            eVar.u(fVar);
            return;
        }
        eVar.k("</");
        eVar.u(fVar2);
    }

    /* access modifiers changed from: package-private */
    public abstract void read(e eVar, a aVar);
}

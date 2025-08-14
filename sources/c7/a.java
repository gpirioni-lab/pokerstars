package c7;

public abstract class a implements f {

    /* renamed from: c7.a$a  reason: collision with other inner class name */
    public enum C0250a {
        TEXT,
        FILE,
        JSON,
        FORM_INVITATION,
        FORM_SUBMISSION,
        STRUCTURED_CONTENT
    }

    public abstract String a();

    public String b(String str) {
        return str.replaceAll("^\\s+", "").replaceAll("​", "").replaceAll("‌", "").replaceAll("‍", "").replaceAll("﻿", "");
    }

    public abstract C0250a c();
}

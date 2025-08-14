package com.liveperson.api.response.model;

public enum c {
    text_html("text/html"),
    text_plain("text/plain"),
    text_structured_content("text/structured-content"),
    hosted_file("hosted/file"),
    application_json("application/json"),
    forms_secure_invitation("forms/secure-invitation"),
    forms_secure_submission("forms/secure-submission");
    
    private String text;

    private c(String str) {
        this.text = str;
    }

    public static c fromString(String str) throws IllegalArgumentException {
        if (str != null) {
            for (c cVar : values()) {
                if (str.equalsIgnoreCase(cVar.text)) {
                    return cVar;
                }
            }
        }
        throw new IllegalArgumentException("No constant with text " + str + " found");
    }

    public String getText() {
        return this.text;
    }

    public boolean isFile() {
        return this == hosted_file;
    }

    public boolean isFormInvitation() {
        return this == forms_secure_invitation;
    }

    public boolean isFormSubmission() {
        return this == forms_secure_submission;
    }

    public boolean isHtml() {
        return this == text_html;
    }

    public boolean isSimpleText() {
        return this == text_plain;
    }
}

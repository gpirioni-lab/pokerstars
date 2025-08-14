package com.fasterxml.jackson.databind;

public class p extends RuntimeException {
    public p(JsonMappingException jsonMappingException) {
        super(jsonMappingException);
    }

    public p(String str, JsonMappingException jsonMappingException) {
        super(str, jsonMappingException);
    }
}

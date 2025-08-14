package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.f;

public interface b {
    f<?> a(DeserializationContext deserializationContext, c cVar) throws JsonMappingException;
}

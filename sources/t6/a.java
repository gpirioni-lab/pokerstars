package t6;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;

public interface a {
    b a(JavaType javaType) throws JsonMappingException;

    c b(JavaType javaType) throws JsonMappingException;
}

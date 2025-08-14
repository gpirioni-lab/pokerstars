package com.nimbusds.jose.shaded.gson;

import java.io.IOException;
import java.math.BigDecimal;

public enum s implements t {
    DOUBLE {
        public Double readNumber(ed.a aVar) throws IOException {
            throw null;
        }
    },
    LAZILY_PARSED_NUMBER {
        public Number readNumber(ed.a aVar) throws IOException {
            throw null;
        }
    },
    LONG_OR_DOUBLE {
        public Number readNumber(ed.a aVar) throws IOException, m {
            throw null;
        }
    },
    BIG_DECIMAL {
        public BigDecimal readNumber(ed.a aVar) throws IOException {
            throw null;
        }
    };
}

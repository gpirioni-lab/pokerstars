package eo;

import java.util.Iterator;

public interface a<K, V> extends Iterator<K> {
    V getValue();

    boolean hasNext();

    K next();
}

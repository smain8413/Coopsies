package com.github.smain8413.cmsm.utils.object_oriented;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class IndexableLinkedHashMap<K, T> extends LinkedHashMap<K, T> {
    List<K> keysOrdered = new ArrayList<>();

    @Override
    public T put(K key, T value) {
        keysOrdered.add(key);
        return super.put(key, value);
    }

    public Map.Entry<K, T> getEntryIndexed(int index) {
        K key = keysOrdered.get(index);
        return Map.entry(key, this.get(key));
    }
}

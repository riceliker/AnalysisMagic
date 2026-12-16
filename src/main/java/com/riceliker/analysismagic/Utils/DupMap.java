package com.riceliker.analysismagic.Utils;

import java.util.HashMap;
import java.util.Map;

public class DupMap<K, V> {
    public HashMap<K, V> front_map = new HashMap<>();
    public HashMap<V, K> back_map = new HashMap<>();
    public V getF(K key) {
        return front_map.get(key);
    }
    public K getB(V value) {
        return back_map.get(value);
    }

    public void put(K k, V v) {
        if (back_map.containsKey(v)) {
            throw new IllegalArgumentException("Duplicate value: " + v);
        }
        front_map.put(k, v);
        back_map.put(v, k);
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public static <K,V> DupMap<K,V> of(Map<? extends K, ? extends V> map) {
        DupMap<K,V> res = new DupMap<>();
        res.putAll(map);
        return res;
    }
}

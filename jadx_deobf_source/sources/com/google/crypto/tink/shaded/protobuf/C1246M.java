package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.M */
/* JADX INFO: loaded from: classes.dex */
public final class C1246M extends LinkedHashMap {

    /* JADX INFO: renamed from: g */
    public static final C1246M f3291g;

    /* JADX INFO: renamed from: f */
    public boolean f3292f = true;

    static {
        C1246M c1246m = new C1246M();
        f3291g = c1246m;
        c1246m.f3292f = false;
    }

    /* JADX INFO: renamed from: a */
    public static int m2669a(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof InterfaceC1301y) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        Charset charset = AbstractC1234A.f3270a;
        int length = bArr.length;
        for (byte b3 : bArr) {
            length = (length * 31) + b3;
        }
        if (length == 0) {
            return 1;
        }
        return length;
    }

    /* JADX INFO: renamed from: b */
    public final void m2670b() {
        if (!this.f3292f) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final C1246M m2671c() {
        if (isEmpty()) {
            return new C1246M();
        }
        C1246M c1246m = new C1246M(this);
        c1246m.f3292f = true;
        return c1246m;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m2670b();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        boolean z3;
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this != map) {
            if (size() == map.size()) {
                for (Map.Entry entry : entrySet()) {
                    if (map.containsKey(entry.getKey())) {
                        Object value = entry.getValue();
                        Object obj2 = map.get(entry.getKey());
                        if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                        }
                    }
                }
                z3 = true;
            }
            z3 = false;
            break;
        }
        z3 = true;
        return z3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iM2669a = 0;
        for (Map.Entry entry : entrySet()) {
            iM2669a += m2669a(entry.getValue()) ^ m2669a(entry.getKey());
        }
        return iM2669a;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m2670b();
        Charset charset = AbstractC1234A.f3270a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m2670b();
        for (Object obj : map.keySet()) {
            Charset charset = AbstractC1234A.f3270a;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m2670b();
        return super.remove(obj);
    }
}

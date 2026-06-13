package com.google.android.gms.internal.play_billing;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1214u1 extends LinkedHashMap {

    /* JADX INFO: renamed from: g */
    public static final C1214u1 f3232g;

    /* JADX INFO: renamed from: f */
    public boolean f3233f = true;

    static {
        C1214u1 c1214u1 = new C1214u1();
        f3232g = c1214u1;
        c1214u1.f3233f = false;
    }

    /* JADX INFO: renamed from: a */
    public static C1214u1 m2590a() {
        return f3232g;
    }

    /* JADX INFO: renamed from: e */
    public static int m2591e(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof EnumC1131Z1) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        Charset charset = AbstractC1186n1.f3184a;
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
    public final C1214u1 m2592b() {
        if (isEmpty()) {
            return new C1214u1();
        }
        C1214u1 c1214u1 = new C1214u1(this);
        c1214u1.f3233f = true;
        return c1214u1;
    }

    /* JADX INFO: renamed from: c */
    public final void m2593c() {
        this.f3233f = false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m2595f();
        super.clear();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2594d() {
        return this.f3233f;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        for (Map.Entry entry : entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m2595f() {
        if (!this.f3233f) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iM2591e = 0;
        for (Map.Entry entry : entrySet()) {
            iM2591e += m2591e(entry.getValue()) ^ m2591e(entry.getKey());
        }
        return iM2591e;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m2595f();
        Charset charset = AbstractC1186n1.f3184a;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m2595f();
        for (Object obj : map.keySet()) {
            Charset charset = AbstractC1186n1.f3184a;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m2595f();
        return super.remove(obj);
    }
}

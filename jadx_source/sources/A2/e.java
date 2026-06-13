package A2;

import a.AbstractC0119a;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p2.C0633c;
import q2.AbstractC0646e;
import z2.u;
import z2.v;
import z2.w;

/* JADX INFO: loaded from: classes.dex */
public final class e implements F2.b, d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f9b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f10c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f11d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f12a;

    static {
        List listN = AbstractC0646e.N(z2.a.class, z2.l.class, z2.p.class, z2.q.class, z2.r.class, z2.s.class, z2.t.class, u.class, v.class, w.class, z2.b.class, z2.c.class, z2.d.class, z2.e.class, z2.f.class, z2.g.class, z2.h.class, z2.i.class, z2.j.class, z2.k.class, z2.m.class, z2.n.class, z2.o.class);
        ArrayList<C0633c> arrayList = new ArrayList(listN.size());
        int i3 = 0;
        for (Object obj : listN) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new C0633c((Class) obj, Integer.valueOf(i3)));
            i3 = i4;
        }
        Map mapSingletonMap = q2.m.f5287f;
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                mapSingletonMap = new LinkedHashMap(q2.o.d0(arrayList.size()));
                for (C0633c c0633c : arrayList) {
                    mapSingletonMap.put(c0633c.f5163f, c0633c.f5164g);
                }
            } else {
                C0633c c0633c2 = (C0633c) arrayList.get(0);
                i.e(c0633c2, "pair");
                mapSingletonMap = Collections.singletonMap(c0633c2.f5163f, c0633c2.f5164g);
                i.d(mapSingletonMap, "singletonMap(...)");
            }
        }
        f9b = mapSingletonMap;
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        i.d(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            i.b(str);
            sb.append(H2.l.m0(str, str));
            sb.append("CompanionObject");
            map3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f9b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        f10c = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(q2.o.d0(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            linkedHashMap.put(key, H2.l.m0(str2, str2));
        }
        f11d = linkedHashMap;
    }

    public e(Class cls) {
        i.e(cls, "jClass");
        this.f12a = cls;
    }

    @Override // A2.d
    public final Class a() {
        return this.f12a;
    }

    public final String b() {
        String str;
        Class cls = this.f12a;
        i.e(cls, "jClass");
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            LinkedHashMap linkedHashMap = f11d;
            if (!zIsArray) {
                String str2 = (String) linkedHashMap.get(cls.getName());
                return str2 == null ? cls.getSimpleName() : str2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return H2.l.l0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor != null) {
            return H2.l.l0(simpleName, enclosingConstructor.getName() + '$');
        }
        int iG0 = H2.l.g0(simpleName, '$', false, 6);
        if (iG0 == -1) {
            return simpleName;
        }
        String strSubstring = simpleName.substring(iG0 + 1, simpleName.length());
        i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e) && AbstractC0119a.e0(this).equals(AbstractC0119a.e0((F2.b) obj));
    }

    public final int hashCode() {
        return AbstractC0119a.e0(this).hashCode();
    }

    public final String toString() {
        return this.f12a.toString() + " (Kotlin reflection is not available)";
    }
}

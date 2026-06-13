package p003A2;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p022F2.InterfaceC0191b;
import p030H2.AbstractC0261l;
import p091a.AbstractC0872a;
import p150p2.C1944c;
import p154q2.AbstractC1989e;
import p154q2.AbstractC1999o;
import p154q2.C1997m;
import p184z2.InterfaceC2188a;
import p184z2.InterfaceC2189b;
import p184z2.InterfaceC2190c;
import p184z2.InterfaceC2191d;
import p184z2.InterfaceC2192e;
import p184z2.InterfaceC2193f;
import p184z2.InterfaceC2194g;
import p184z2.InterfaceC2195h;
import p184z2.InterfaceC2196i;
import p184z2.InterfaceC2197j;
import p184z2.InterfaceC2198k;
import p184z2.InterfaceC2199l;
import p184z2.InterfaceC2200m;
import p184z2.InterfaceC2201n;
import p184z2.InterfaceC2202o;
import p184z2.InterfaceC2203p;
import p184z2.InterfaceC2204q;
import p184z2.InterfaceC2205r;
import p184z2.InterfaceC2206s;
import p184z2.InterfaceC2207t;
import p184z2.InterfaceC2208u;
import p184z2.InterfaceC2209v;
import p184z2.InterfaceC2210w;

/* JADX INFO: renamed from: A2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0007e implements InterfaceC0191b, InterfaceC0006d {

    /* JADX INFO: renamed from: b */
    public static final Map f9b;

    /* JADX INFO: renamed from: c */
    public static final HashMap f10c;

    /* JADX INFO: renamed from: d */
    public static final LinkedHashMap f11d;

    /* JADX INFO: renamed from: a */
    public final Class f12a;

    static {
        List listM3823N = AbstractC1989e.m3823N(InterfaceC2188a.class, InterfaceC2199l.class, InterfaceC2203p.class, InterfaceC2204q.class, InterfaceC2205r.class, InterfaceC2206s.class, InterfaceC2207t.class, InterfaceC2208u.class, InterfaceC2209v.class, InterfaceC2210w.class, InterfaceC2189b.class, InterfaceC2190c.class, InterfaceC2191d.class, InterfaceC2192e.class, InterfaceC2193f.class, InterfaceC2194g.class, InterfaceC2195h.class, InterfaceC2196i.class, InterfaceC2197j.class, InterfaceC2198k.class, InterfaceC2200m.class, InterfaceC2201n.class, InterfaceC2202o.class);
        ArrayList<C1944c> arrayList = new ArrayList(listM3823N.size());
        int i3 = 0;
        for (Object obj : listM3823N) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new C1944c((Class) obj, Integer.valueOf(i3)));
            i3 = i4;
        }
        Map mapSingletonMap = C1997m.f5534f;
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                mapSingletonMap = new LinkedHashMap(AbstractC1999o.m3825d0(arrayList.size()));
                for (C1944c c1944c : arrayList) {
                    mapSingletonMap.put(c1944c.f5403f, c1944c.f5404g);
                }
            } else {
                C1944c c1944c2 = (C1944c) arrayList.get(0);
                AbstractC0011i.m26e(c1944c2, "pair");
                mapSingletonMap = Collections.singletonMap(c1944c2.f5403f, c1944c2.f5404g);
                AbstractC0011i.m25d(mapSingletonMap, "singletonMap(...)");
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
        AbstractC0011i.m25d(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            AbstractC0011i.m23b(str);
            sb.append(AbstractC0261l.m674m0(str, str));
            sb.append("CompanionObject");
            map3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f9b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        f10c = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1999o.m3825d0(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            linkedHashMap.put(key, AbstractC0261l.m674m0(str2, str2));
        }
        f11d = linkedHashMap;
    }

    public C0007e(Class cls) {
        AbstractC0011i.m26e(cls, "jClass");
        this.f12a = cls;
    }

    @Override // p003A2.InterfaceC0006d
    /* JADX INFO: renamed from: a */
    public final Class mo3a() {
        return this.f12a;
    }

    /* JADX INFO: renamed from: b */
    public final String m4b() {
        String str;
        Class cls = this.f12a;
        AbstractC0011i.m26e(cls, "jClass");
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
            return AbstractC0261l.m673l0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor != null) {
            return AbstractC0261l.m673l0(simpleName, enclosingConstructor.getName() + '$');
        }
        int iM668g0 = AbstractC0261l.m668g0(simpleName, '$', false, 6);
        if (iM668g0 == -1) {
            return simpleName;
        }
        String strSubstring = simpleName.substring(iM668g0 + 1, simpleName.length());
        AbstractC0011i.m25d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0007e) && AbstractC0872a.m1647e0(this).equals(AbstractC0872a.m1647e0((InterfaceC0191b) obj));
    }

    public final int hashCode() {
        return AbstractC0872a.m1647e0(this).hashCode();
    }

    public final String toString() {
        return this.f12a.toString() + " (Kotlin reflection is not available)";
    }
}

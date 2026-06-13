package k;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import m2.C0574a;
import m2.C0582i;
import p2.AbstractC0635e;
import w1.C0713a;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d0 {
    public static String a(String str, String str2) {
        return str + str2;
    }

    public static String b(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String c(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder d(int i3, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i3);
        sb.append(str2);
        return sb;
    }

    public static HashMap e(Class cls, C0713a c0713a) {
        HashMap map = new HashMap();
        map.put(cls, c0713a);
        return map;
    }

    public static Map f(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    public static void g(String str, String str2, String str3) {
        T2.a.l(new C0574a(str, str2, str3));
    }

    public static void h(String str, String str2, String str3, String str4, Object obj) {
        C0582i.l(str4, obj, AbstractC0635e.a(T2.a.l(new C0574a(str, str2, str3))));
    }

    public static void i(C0574a c0574a, String str, Object obj) {
        C0582i.l(str, obj, AbstractC0635e.a(T2.a.l(c0574a)));
    }
}

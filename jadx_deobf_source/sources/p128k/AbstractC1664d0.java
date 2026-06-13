package p128k;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p074T2.AbstractC0776a;
import p138m2.C1852a;
import p138m2.C1865i;
import p150p2.AbstractC1946e;
import p173w1.C2119a;

/* JADX INFO: renamed from: k.d0 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1664d0 {
    /* JADX INFO: renamed from: a */
    public static String m3551a(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: b */
    public static String m3552b(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* JADX INFO: renamed from: c */
    public static String m3553c(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static StringBuilder m3554d(int i3, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i3);
        sb.append(str2);
        return sb;
    }

    /* JADX INFO: renamed from: e */
    public static HashMap m3555e(Class cls, C2119a c2119a) {
        HashMap map = new HashMap();
        map.put(cls, c2119a);
        return map;
    }

    /* JADX INFO: renamed from: f */
    public static Map m3556f(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    /* JADX INFO: renamed from: g */
    public static void m3557g(String str, String str2, String str3) {
        AbstractC0776a.m1445l(new C1852a(str, str2, str3));
    }

    /* JADX INFO: renamed from: h */
    public static void m3558h(String str, String str2, String str3, String str4, Object obj) {
        C1865i.m3757l(str4, obj, AbstractC1946e.m3807a(AbstractC0776a.m1445l(new C1852a(str, str2, str3))));
    }

    /* JADX INFO: renamed from: i */
    public static void m3559i(C1852a c1852a, String str, Object obj) {
        C1865i.m3757l(str, obj, AbstractC1946e.m3807a(AbstractC0776a.m1445l(c1852a)));
    }
}

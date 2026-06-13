package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p046M0.AbstractC0511a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.L */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0904L {

    /* JADX INFO: renamed from: a */
    public static final char[] f2524a;

    static {
        char[] cArr = new char[80];
        f2524a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m1824a(int i3, StringBuilder sb) {
        while (i3 > 0) {
            int i4 = 80;
            if (i3 <= 80) {
                i4 = i3;
            }
            sb.append(f2524a, 0, i4);
            i3 -= i4;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m1825b(StringBuilder sb, int i3, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m1825b(sb, i3, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m1825b(sb, i3, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m1824a(i3, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i4 = 1; i4 < str.length(); i4++) {
                char cCharAt = str.charAt(i4);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            C0930g c0930g = C0930g.f2589h;
            sb.append(AbstractC0511a.m1031o(new C0930g(((String) obj).getBytes(AbstractC0959x.f2663a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof C0930g) {
            sb.append(": \"");
            sb.append(AbstractC0511a.m1031o((C0930g) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC0957v) {
            sb.append(" {");
            m1826c((AbstractC0957v) obj, sb, i3 + 2);
            sb.append("\n");
            m1824a(i3, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i5 = i3 + 2;
        m1825b(sb, i5, "key", entry.getKey());
        m1825b(sb, i5, "value", entry.getValue());
        sb.append("\n");
        m1824a(i3, sb);
        sb.append("}");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0197  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m1826c(androidx.datastore.preferences.protobuf.AbstractC0957v r20, java.lang.StringBuilder r21, int r22) {
        /*
            Method dump skipped, instruction units count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.AbstractC0904L.m1826c(androidx.datastore.preferences.protobuf.v, java.lang.StringBuilder, int):void");
    }
}

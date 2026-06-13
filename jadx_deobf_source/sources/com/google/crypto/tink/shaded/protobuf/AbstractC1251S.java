package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p074T2.AbstractC0776a;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.S */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1251S {

    /* JADX INFO: renamed from: a */
    public static final char[] f3295a;

    static {
        char[] cArr = new char[80];
        f3295a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m2679a(int i3, StringBuilder sb) {
        while (i3 > 0) {
            int i4 = 80;
            if (i3 <= 80) {
                i4 = i3;
            }
            sb.append(f3295a, 0, i4);
            i3 -= i4;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m2680b(StringBuilder sb, int i3, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m2680b(sb, i3, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m2680b(sb, i3, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m2679a(i3, sb);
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
            C1273h c1273h = AbstractC1275i.f3348g;
            sb.append(AbstractC0776a.m1452s(new C1273h(((String) obj).getBytes(AbstractC1234A.f3270a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC1275i) {
            sb.append(": \"");
            sb.append(AbstractC0776a.m1452s((AbstractC1275i) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC1299w) {
            sb.append(" {");
            m2681c((AbstractC1299w) obj, sb, i3 + 2);
            sb.append("\n");
            m2679a(i3, sb);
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
        m2680b(sb, i5, "key", entry.getKey());
        m2680b(sb, i5, "value", entry.getValue());
        sb.append("\n");
        m2679a(i3, sb);
        sb.append("}");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0197  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m2681c(com.google.crypto.tink.shaded.protobuf.AbstractC1299w r20, java.lang.StringBuilder r21, int r22) {
        /*
            Method dump skipped, instruction units count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.AbstractC1251S.m2681c(com.google.crypto.tink.shaded.protobuf.w, java.lang.StringBuilder, int):void");
    }
}

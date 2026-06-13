package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0265x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f3111a;

    static {
        char[] cArr = new char[80];
        f3111a = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void a(StringBuilder sb, int i3, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                a(sb, i3, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                a(sb, i3, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        b(i3, sb);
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
            sb.append(AbstractC0212f1.e(new C0197a1(((String) obj).getBytes(AbstractC0236n1.f3043a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof C0197a1) {
            sb.append(": \"");
            sb.append(AbstractC0212f1.e((C0197a1) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC0221i1) {
            sb.append(" {");
            c((AbstractC0221i1) obj, sb, i3 + 2);
            sb.append("\n");
            b(i3, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i5 = i3 + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        a(sb, i5, "key", entry.getKey());
        a(sb, i5, "value", entry.getValue());
        sb.append("\n");
        b(i3, sb);
        sb.append("}");
    }

    public static void b(int i3, StringBuilder sb) {
        while (i3 > 0) {
            int i4 = 80;
            if (i3 <= 80) {
                i4 = i3;
            }
            sb.append(f3111a, 0, i4);
            i3 -= i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(com.google.android.gms.internal.play_billing.AbstractC0221i1 r18, java.lang.StringBuilder r19, int r20) {
        /*
            Method dump skipped, instruction units count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.AbstractC0265x1.c(com.google.android.gms.internal.play_billing.i1, java.lang.StringBuilder, int):void");
    }
}

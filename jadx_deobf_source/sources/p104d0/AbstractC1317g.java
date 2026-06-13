package p104d0;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p003A2.AbstractC0011i;
import p030H2.AbstractC0261l;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: d0.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1317g {
    /* JADX INFO: renamed from: b */
    public static String m2979b(Object obj, String str) {
        AbstractC0011i.m26e(obj, "value");
        return str + " value: " + obj;
    }

    /* JADX INFO: renamed from: c */
    public static C1319i m2980c(String str) {
        String strGroup;
        if (str != null && !AbstractC0261l.m669h0(str)) {
            Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
            if (matcher.matches() && (strGroup = matcher.group(1)) != null) {
                int i3 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                if (strGroup2 != null) {
                    int i4 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    if (strGroup3 != null) {
                        int i5 = Integer.parseInt(strGroup3);
                        String strGroup4 = matcher.group(4) != null ? matcher.group(4) : "";
                        AbstractC0011i.m25d(strGroup4, "description");
                        return new C1319i(i3, i4, i5, strGroup4);
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo2977a();

    /* JADX INFO: renamed from: d */
    public abstract AbstractC1317g mo2978d(String str, InterfaceC2199l interfaceC2199l);
}

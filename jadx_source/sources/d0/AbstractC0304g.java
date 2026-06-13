package d0;

import H2.l;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: d0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0304g {
    public static String b(Object obj, String str) {
        A2.i.e(obj, "value");
        return str + " value: " + obj;
    }

    public static C0306i c(String str) {
        String strGroup;
        if (str != null && !l.h0(str)) {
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
                        A2.i.d(strGroup4, "description");
                        return new C0306i(i3, i4, i5, strGroup4);
                    }
                }
            }
        }
        return null;
    }

    public abstract Object a();

    public abstract AbstractC0304g d(String str, z2.l lVar);
}

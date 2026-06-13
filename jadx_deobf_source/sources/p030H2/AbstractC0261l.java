package p030H2;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p003A2.AbstractC0011i;
import p019E2.C0163b;
import p019E2.C0164c;

/* JADX INFO: renamed from: H2.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0261l extends AbstractC0258i {
    /* JADX INFO: renamed from: d0 */
    public static final int m665d0(CharSequence charSequence) {
        AbstractC0011i.m26e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* JADX INFO: renamed from: e0 */
    public static final int m666e0(CharSequence charSequence, String str, int i3, boolean z3) {
        AbstractC0011i.m26e(charSequence, "<this>");
        AbstractC0011i.m26e(str, "string");
        if (!z3 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i3);
        }
        int length = charSequence.length();
        if (i3 < 0) {
            i3 = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        C0164c c0164c = new C0164c(i3, length, 1);
        boolean z4 = charSequence instanceof String;
        int i4 = c0164c.f268h;
        int i5 = c0164c.f267g;
        int i6 = c0164c.f266f;
        if (!z4 || str == null) {
            if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
                while (!m671j0(i6, str.length(), charSequence, str, z3)) {
                    if (i6 != i5) {
                        i6 += i4;
                    }
                }
                return i6;
            }
            return -1;
        }
        if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
            while (!m670i0(0, i6, str.length(), str, (String) charSequence, z3)) {
                if (i6 != i5) {
                    i6 += i4;
                }
            }
            return i6;
        }
        return -1;
    }

    /* JADX INFO: renamed from: f0 */
    public static /* synthetic */ int m667f0(int i3, int i4, CharSequence charSequence, String str, boolean z3) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            z3 = false;
        }
        return m666e0(charSequence, str, i3, z3);
    }

    /* JADX INFO: renamed from: g0 */
    public static int m668g0(String str, char c3, boolean z3, int i3) {
        int i4;
        char upperCase;
        char upperCase2;
        if ((i3 & 4) != 0) {
            z3 = false;
        }
        if (!z3) {
            return str.indexOf(c3, 0);
        }
        char[] cArr = {c3};
        if (!z3) {
            return str.indexOf(cArr[0], 0);
        }
        int i5 = new C0164c(0, m665d0(str), 1).f267g;
        boolean z4 = i5 >= 0;
        int i6 = z4 ? 0 : i5;
        while (z4) {
            if (i6 != i5) {
                i4 = i6 + 1;
            } else {
                if (!z4) {
                    throw new NoSuchElementException();
                }
                z4 = false;
                i4 = i6;
            }
            char cCharAt = str.charAt(i6);
            char c4 = cArr[0];
            if (c4 == cCharAt || (z3 && ((upperCase = Character.toUpperCase(c4)) == (upperCase2 = Character.toUpperCase(cCharAt)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)))) {
                return i6;
            }
            i6 = i4;
        }
        return -1;
    }

    /* JADX INFO: renamed from: h0 */
    public static boolean m669h0(CharSequence charSequence) {
        AbstractC0011i.m26e(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable c0164c = new C0164c(0, charSequence.length() - 1, 1);
        if ((c0164c instanceof Collection) && ((Collection) c0164c).isEmpty()) {
            return true;
        }
        Iterator it = c0164c.iterator();
        while (((C0163b) it).f271h) {
            char cCharAt = charSequence.charAt(((C0163b) it).m533a());
            if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i0 */
    public static final boolean m670i0(int i3, int i4, int i5, String str, String str2, boolean z3) {
        AbstractC0011i.m26e(str, "<this>");
        AbstractC0011i.m26e(str2, "other");
        return !z3 ? str.regionMatches(i3, str2, i4, i5) : str.regionMatches(z3, i3, str2, i4, i5);
    }

    /* JADX INFO: renamed from: j0 */
    public static final boolean m671j0(int i3, int i4, CharSequence charSequence, String str, boolean z3) {
        char upperCase;
        char upperCase2;
        AbstractC0011i.m26e(str, "<this>");
        AbstractC0011i.m26e(charSequence, "other");
        if (i3 < 0 || str.length() - i4 < 0 || i3 > charSequence.length() - i4) {
            return false;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            char cCharAt = str.charAt(i5);
            char cCharAt2 = charSequence.charAt(i3 + i5);
            if (cCharAt != cCharAt2 && (!z3 || ((upperCase = Character.toUpperCase(cCharAt)) != (upperCase2 = Character.toUpperCase(cCharAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k0 */
    public static String m672k0(String str, String str2, String str3) {
        int iM666e0 = m666e0(str, str2, 0, false);
        if (iM666e0 < 0) {
            return str;
        }
        int length = str2.length();
        int i3 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i4 = 0;
        do {
            sb.append((CharSequence) str, i4, iM666e0);
            sb.append(str3);
            i4 = iM666e0 + length;
            if (iM666e0 >= str.length()) {
                break;
            }
            iM666e0 = m666e0(str, str2, iM666e0 + i3, false);
        } while (iM666e0 > 0);
        sb.append((CharSequence) str, i4, str.length());
        String string = sb.toString();
        AbstractC0011i.m25d(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: l0 */
    public static String m673l0(String str, String str2) {
        AbstractC0011i.m26e(str2, "delimiter");
        int iM667f0 = m667f0(0, 6, str, str2, false);
        if (iM667f0 == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iM667f0, str.length());
        AbstractC0011i.m25d(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: m0 */
    public static String m674m0(String str, String str2) {
        AbstractC0011i.m26e(str, "<this>");
        AbstractC0011i.m26e(str2, "missingDelimiterValue");
        int iLastIndexOf = str.lastIndexOf(46, m665d0(str));
        if (iLastIndexOf == -1) {
            return str2;
        }
        String strSubstring = str.substring(iLastIndexOf + 1, str.length());
        AbstractC0011i.m25d(strSubstring, "substring(...)");
        return strSubstring;
    }
}

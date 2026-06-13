package H2;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends i {
    public static final int d0(CharSequence charSequence) {
        A2.i.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int e0(CharSequence charSequence, String str, int i3, boolean z3) {
        A2.i.e(charSequence, "<this>");
        A2.i.e(str, "string");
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
        E2.c cVar = new E2.c(i3, length, 1);
        boolean z4 = charSequence instanceof String;
        int i4 = cVar.f249h;
        int i5 = cVar.f248g;
        int i6 = cVar.f247f;
        if (!z4 || str == null) {
            if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
                while (!j0(i6, str.length(), charSequence, str, z3)) {
                    if (i6 != i5) {
                        i6 += i4;
                    }
                }
                return i6;
            }
            return -1;
        }
        if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
            while (!i0(0, i6, str.length(), str, (String) charSequence, z3)) {
                if (i6 != i5) {
                    i6 += i4;
                }
            }
            return i6;
        }
        return -1;
    }

    public static /* synthetic */ int f0(int i3, int i4, CharSequence charSequence, String str, boolean z3) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            z3 = false;
        }
        return e0(charSequence, str, i3, z3);
    }

    public static int g0(String str, char c3, boolean z3, int i3) {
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
        int i5 = new E2.c(0, d0(str), 1).f248g;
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

    public static boolean h0(CharSequence charSequence) {
        A2.i.e(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable cVar = new E2.c(0, charSequence.length() - 1, 1);
        if ((cVar instanceof Collection) && ((Collection) cVar).isEmpty()) {
            return true;
        }
        Iterator it = cVar.iterator();
        while (((E2.b) it).f252h) {
            char cCharAt = charSequence.charAt(((E2.b) it).a());
            if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean i0(int i3, int i4, int i5, String str, String str2, boolean z3) {
        A2.i.e(str, "<this>");
        A2.i.e(str2, "other");
        return !z3 ? str.regionMatches(i3, str2, i4, i5) : str.regionMatches(z3, i3, str2, i4, i5);
    }

    public static final boolean j0(int i3, int i4, CharSequence charSequence, String str, boolean z3) {
        char upperCase;
        char upperCase2;
        A2.i.e(str, "<this>");
        A2.i.e(charSequence, "other");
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

    public static String k0(String str, String str2, String str3) {
        int iE0 = e0(str, str2, 0, false);
        if (iE0 < 0) {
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
            sb.append((CharSequence) str, i4, iE0);
            sb.append(str3);
            i4 = iE0 + length;
            if (iE0 >= str.length()) {
                break;
            }
            iE0 = e0(str, str2, iE0 + i3, false);
        } while (iE0 > 0);
        sb.append((CharSequence) str, i4, str.length());
        String string = sb.toString();
        A2.i.d(string, "toString(...)");
        return string;
    }

    public static String l0(String str, String str2) {
        A2.i.e(str2, "delimiter");
        int iF0 = f0(0, 6, str, str2, false);
        if (iF0 == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iF0, str.length());
        A2.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String m0(String str, String str2) {
        A2.i.e(str, "<this>");
        A2.i.e(str2, "missingDelimiterValue");
        int iLastIndexOf = str.lastIndexOf(46, d0(str));
        if (iLastIndexOf == -1) {
            return str2;
        }
        String strSubstring = str.substring(iLastIndexOf + 1, str.length());
        A2.i.d(strSubstring, "substring(...)");
        return strSubstring;
    }
}

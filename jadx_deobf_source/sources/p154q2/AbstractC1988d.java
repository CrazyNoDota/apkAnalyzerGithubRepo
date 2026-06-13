package p154q2;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p003A2.AbstractC0011i;
import p046M0.AbstractC0511a;
import p184z2.InterfaceC2199l;

/* JADX INFO: renamed from: q2.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1988d extends AbstractC1994j {
    /* JADX INFO: renamed from: P */
    public static final void m3817P(Collection collection, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i3, CharSequence charSequence4, InterfaceC2199l interfaceC2199l) {
        AbstractC0011i.m26e(collection, "<this>");
        AbstractC0011i.m26e(charSequence, "separator");
        AbstractC0011i.m26e(charSequence2, "prefix");
        AbstractC0011i.m26e(charSequence3, "postfix");
        AbstractC0011i.m26e(charSequence4, "truncated");
        sb.append(charSequence2);
        Iterator it = collection.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i4++;
            if (i4 > 1) {
                sb.append(charSequence);
            }
            if (i3 >= 0 && i4 > i3) {
                break;
            }
            if (interfaceC2199l != null) {
                sb.append((CharSequence) interfaceC2199l.mo32j(next));
            } else {
                if (next != null ? next instanceof CharSequence : true) {
                    sb.append((CharSequence) next);
                } else if (next instanceof Character) {
                    sb.append(((Character) next).charValue());
                } else {
                    sb.append((CharSequence) String.valueOf(next));
                }
            }
        }
        if (i3 >= 0 && i4 > i3) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    /* JADX INFO: renamed from: Q */
    public static String m3818Q(Collection collection, String str, String str2, String str3, InterfaceC2199l interfaceC2199l, int i3) {
        String str4 = (i3 & 2) != 0 ? "" : str2;
        String str5 = (i3 & 4) != 0 ? "" : str3;
        if ((i3 & 32) != 0) {
            interfaceC2199l = null;
        }
        AbstractC0011i.m26e(collection, "<this>");
        AbstractC0011i.m26e(str4, "prefix");
        AbstractC0011i.m26e(str5, "postfix");
        StringBuilder sb = new StringBuilder();
        m3817P(collection, sb, str, str4, str5, -1, "...", interfaceC2199l);
        String string = sb.toString();
        AbstractC0011i.m25d(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: R */
    public static final void m3819R(Iterable iterable, AbstractCollection abstractCollection) {
        AbstractC0011i.m26e(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    /* JADX INFO: renamed from: S */
    public static List m3820S(Iterable iterable) {
        ArrayList arrayListM3821T;
        AbstractC0011i.m26e(iterable, "<this>");
        boolean z3 = iterable instanceof Collection;
        C1996l c1996l = C1996l.f5533f;
        if (z3) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return c1996l;
            }
            if (size != 1) {
                return m3821T(collection);
            }
            return AbstractC0511a.m1037v(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        if (z3) {
            arrayListM3821T = m3821T((Collection) iterable);
        } else {
            ArrayList arrayList = new ArrayList();
            m3819R(iterable, arrayList);
            arrayListM3821T = arrayList;
        }
        int size2 = arrayListM3821T.size();
        return size2 != 0 ? size2 != 1 ? arrayListM3821T : AbstractC0511a.m1037v(arrayListM3821T.get(0)) : c1996l;
    }

    /* JADX INFO: renamed from: T */
    public static ArrayList m3821T(Collection collection) {
        AbstractC0011i.m26e(collection, "<this>");
        return new ArrayList(collection);
    }

    /* JADX INFO: renamed from: U */
    public static Set m3822U(Collection collection) {
        AbstractC0011i.m26e(collection, "<this>");
        C1998n c1998n = C1998n.f5535f;
        int size = collection.size();
        if (size == 0) {
            return c1998n;
        }
        if (size != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC1999o.m3825d0(collection.size()));
            m3819R(collection, linkedHashSet);
            return linkedHashSet;
        }
        Set setSingleton = Collections.singleton(collection instanceof List ? ((List) collection).get(0) : collection.iterator().next());
        AbstractC0011i.m25d(setSingleton, "singleton(...)");
        return setSingleton;
    }
}

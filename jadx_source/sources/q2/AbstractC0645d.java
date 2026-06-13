package q2;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: q2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0645d extends AbstractC0651j {
    public static final void P(Collection collection, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i3, CharSequence charSequence4, z2.l lVar) {
        A2.i.e(collection, "<this>");
        A2.i.e(charSequence, "separator");
        A2.i.e(charSequence2, "prefix");
        A2.i.e(charSequence3, "postfix");
        A2.i.e(charSequence4, "truncated");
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
            if (lVar != null) {
                sb.append((CharSequence) lVar.j(next));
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

    public static String Q(Collection collection, String str, String str2, String str3, z2.l lVar, int i3) {
        String str4 = (i3 & 2) != 0 ? "" : str2;
        String str5 = (i3 & 4) != 0 ? "" : str3;
        if ((i3 & 32) != 0) {
            lVar = null;
        }
        A2.i.e(collection, "<this>");
        A2.i.e(str4, "prefix");
        A2.i.e(str5, "postfix");
        StringBuilder sb = new StringBuilder();
        P(collection, sb, str, str4, str5, -1, "...", lVar);
        String string = sb.toString();
        A2.i.d(string, "toString(...)");
        return string;
    }

    public static final void R(Iterable iterable, AbstractCollection abstractCollection) {
        A2.i.e(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static List S(Iterable iterable) {
        ArrayList arrayListT;
        A2.i.e(iterable, "<this>");
        boolean z3 = iterable instanceof Collection;
        l lVar = l.f5286f;
        if (z3) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return lVar;
            }
            if (size != 1) {
                return T(collection);
            }
            return M0.a.v(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        if (z3) {
            arrayListT = T((Collection) iterable);
        } else {
            ArrayList arrayList = new ArrayList();
            R(iterable, arrayList);
            arrayListT = arrayList;
        }
        int size2 = arrayListT.size();
        return size2 != 0 ? size2 != 1 ? arrayListT : M0.a.v(arrayListT.get(0)) : lVar;
    }

    public static ArrayList T(Collection collection) {
        A2.i.e(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Set U(Collection collection) {
        A2.i.e(collection, "<this>");
        n nVar = n.f5288f;
        int size = collection.size();
        if (size == 0) {
            return nVar;
        }
        if (size != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(o.d0(collection.size()));
            R(collection, linkedHashSet);
            return linkedHashSet;
        }
        Set setSingleton = Collections.singleton(collection instanceof List ? ((List) collection).get(0) : collection.iterator().next());
        A2.i.d(setSingleton, "singleton(...)");
        return setSingleton;
    }
}

package K1;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f967b;

    public b(Set set, c cVar) {
        this.f966a = b(set);
        this.f967b = cVar;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            sb.append(aVar.f964a);
            sb.append('/');
            sb.append(aVar.f965b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        c cVar = this.f967b;
        synchronized (((HashSet) cVar.f970g)) {
            setUnmodifiableSet = Collections.unmodifiableSet((HashSet) cVar.f970g);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.f966a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(' ');
        synchronized (((HashSet) cVar.f970g)) {
            setUnmodifiableSet2 = Collections.unmodifiableSet((HashSet) cVar.f970g);
        }
        sb.append(b(setUnmodifiableSet2));
        return sb.toString();
    }
}

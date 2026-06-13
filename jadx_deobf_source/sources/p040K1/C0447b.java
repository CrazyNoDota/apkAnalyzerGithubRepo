package p040K1;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: K1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0447b {

    /* JADX INFO: renamed from: a */
    public final String f1011a;

    /* JADX INFO: renamed from: b */
    public final C0448c f1012b;

    public C0447b(Set set, C0448c c0448c) {
        this.f1011a = m914b(set);
        this.f1012b = c0448c;
    }

    /* JADX INFO: renamed from: b */
    public static String m914b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0446a c0446a = (C0446a) it.next();
            sb.append(c0446a.f1009a);
            sb.append('/');
            sb.append(c0446a.f1010b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public final String m915a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        C0448c c0448c = this.f1012b;
        synchronized (((HashSet) c0448c.f1015g)) {
            setUnmodifiableSet = Collections.unmodifiableSet((HashSet) c0448c.f1015g);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.f1011a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(' ');
        synchronized (((HashSet) c0448c.f1015g)) {
            setUnmodifiableSet2 = Collections.unmodifiableSet((HashSet) c0448c.f1015g);
        }
        sb.append(m914b(setUnmodifiableSet2));
        return sb.toString();
    }
}

package p108e1;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p009C0.C0098d;
import p084X0.C0822f;
import p084X0.C0827k;
import p118h1.C1391a;
import p118h1.C1392b;
import p180y1.C2169d;

/* JADX INFO: renamed from: e1.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1339o {

    /* JADX INFO: renamed from: a */
    public static final C2169d f3508a = new C2169d(11);

    /* JADX INFO: renamed from: a */
    public static void m3025a(C0098d c0098d) {
        C0822f c0822f;
        ArrayList arrayList = new ArrayList();
        C1391a c1391a = C1391a.f3661b;
        Iterator it = ((ConcurrentHashMap) c0098d.f125h).values().iterator();
        while (it.hasNext()) {
            for (C0827k c0827k : (List) it.next()) {
                int iOrdinal = c0827k.f2037d.ordinal();
                if (iOrdinal == 1) {
                    c0822f = C0822f.f2026c;
                } else if (iOrdinal == 2) {
                    c0822f = C0822f.f2027d;
                } else {
                    if (iOrdinal != 3) {
                        throw new IllegalStateException("Unknown key status");
                    }
                    c0822f = C0822f.f2028e;
                }
                String strSubstring = c0827k.f2040g;
                if (strSubstring.startsWith("type.googleapis.com/google.crypto.")) {
                    strSubstring = strSubstring.substring(34);
                }
                arrayList.add(new C1392b(c0822f, c0827k.f2039f, strSubstring, c0827k.f2038e.name()));
            }
        }
        C0827k c0827k2 = (C0827k) c0098d.f124g;
        Integer numValueOf = c0827k2 != null ? Integer.valueOf(c0827k2.f2039f) : null;
        if (numValueOf != null) {
            try {
                int iIntValue = numValueOf.intValue();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (((C1392b) it2.next()).f3664b == iIntValue) {
                    }
                }
                throw new GeneralSecurityException("primary key ID is not present in entries");
            } catch (GeneralSecurityException e) {
                throw new IllegalStateException(e);
            }
        }
        Collections.unmodifiableList(arrayList);
    }
}

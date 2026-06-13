package e1;

import h1.C0343a;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y1.d f3358a = new y1.d(11);

    public static void a(C0.d dVar) {
        X0.f fVar;
        ArrayList arrayList = new ArrayList();
        C0343a c0343a = C0343a.f3506b;
        Iterator it = ((ConcurrentHashMap) dVar.f116h).values().iterator();
        while (it.hasNext()) {
            for (X0.k kVar : (List) it.next()) {
                int iOrdinal = kVar.f1945d.ordinal();
                if (iOrdinal == 1) {
                    fVar = X0.f.f1935c;
                } else if (iOrdinal == 2) {
                    fVar = X0.f.f1936d;
                } else {
                    if (iOrdinal != 3) {
                        throw new IllegalStateException("Unknown key status");
                    }
                    fVar = X0.f.e;
                }
                String strSubstring = kVar.f1947g;
                if (strSubstring.startsWith("type.googleapis.com/google.crypto.")) {
                    strSubstring = strSubstring.substring(34);
                }
                arrayList.add(new h1.b(fVar, kVar.f1946f, strSubstring, kVar.e.name()));
            }
        }
        X0.k kVar2 = (X0.k) dVar.f115g;
        Integer numValueOf = kVar2 != null ? Integer.valueOf(kVar2.f1946f) : null;
        if (numValueOf != null) {
            try {
                int iIntValue = numValueOf.intValue();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (((h1.b) it2.next()).f3509b == iIntValue) {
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

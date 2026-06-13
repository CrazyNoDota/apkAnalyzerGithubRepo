package R2;

import java.io.IOException;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u extends f {
    public static final l e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f1614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f1615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f1616d;

    static {
        String str = l.f1593g;
        e = G0.f.k("/", false);
    }

    public u(l lVar, i iVar, LinkedHashMap linkedHashMap) {
        A2.i.e(iVar, "fileSystem");
        this.f1614b = lVar;
        this.f1615c = iVar;
        this.f1616d = linkedHashMap;
    }

    @Override // R2.f
    public final e b(l lVar) throws Throwable {
        p pVarC;
        A2.i.e(lVar, "path");
        l lVar2 = e;
        lVar2.getClass();
        S2.d dVar = (S2.d) this.f1616d.get(S2.b.b(lVar2, lVar, true));
        Throwable th = null;
        if (dVar == null) {
            return null;
        }
        boolean z3 = dVar.f1669b;
        e eVar = new e(!z3, z3, z3 ? null : Long.valueOf(dVar.f1670c), null, dVar.f1671d, null);
        long j3 = dVar.e;
        if (j3 == -1) {
            return eVar;
        }
        h hVarE = this.f1615c.e(this.f1614b);
        try {
            pVarC = T2.a.c(hVarE.d(j3));
            try {
                hVarE.close();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            try {
                hVarE.close();
            } catch (Throwable th4) {
                M0.a.a(th3, th4);
            }
            pVarC = null;
            th = th3;
        }
        if (th != null) {
            throw th;
        }
        A2.i.b(pVarC);
        A2.q qVar = new A2.q();
        qVar.f22f = eVar.e;
        A2.q qVar2 = new A2.q();
        A2.q qVar3 = new A2.q();
        int iA = pVarC.a();
        if (iA != 67324752) {
            throw new IOException("bad zip: expected " + S2.a.b(67324752) + " but was " + S2.a.b(iA));
        }
        pVarC.g(2L);
        short sC = pVarC.c();
        int i3 = sC & 65535;
        if ((sC & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + S2.a.b(i3));
        }
        pVarC.g(18L);
        long jC = ((long) pVarC.c()) & 65535;
        int iC = pVarC.c() & 65535;
        pVarC.g(jC);
        S2.a.d(pVarC, iC, new S2.g(pVarC, qVar, qVar2, qVar3));
        e eVar2 = new e(eVar.f1579a, eVar.f1580b, eVar.f1581c, (Long) qVar3.f22f, (Long) qVar.f22f, (Long) qVar2.f22f);
        A2.i.b(eVar2);
        return eVar2;
    }
}

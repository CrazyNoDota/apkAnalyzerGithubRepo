package S2;

import A2.i;
import R2.l;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import p2.C0633c;
import p2.C0636f;

/* JADX INFO: loaded from: classes.dex */
public final class c extends R2.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f1666c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0636f f1667b;

    static {
        String str = l.f1593g;
        f1666c = G0.f.k("/", false);
    }

    public c(ClassLoader classLoader) {
        this.f1667b = new C0636f(new N.d(1, classLoader));
    }

    @Override // R2.f
    public final R2.e b(l lVar) throws EOFException {
        l lVarD;
        i.e(lVar, "path");
        if (!D0.g.d(lVar)) {
            return null;
        }
        l lVar2 = f1666c;
        lVar2.getClass();
        i.e(lVar, "child");
        l lVarB = b.b(lVar2, lVar, true);
        int iA = b.a(lVarB);
        R2.b bVar = lVarB.f1594f;
        l lVar3 = iA == -1 ? null : new l(bVar.l(0, iA));
        int iA2 = b.a(lVar2);
        R2.b bVar2 = lVar2.f1594f;
        if (!i.a(lVar3, iA2 == -1 ? null : new l(bVar2.l(0, iA2)))) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + lVarB + " and " + lVar2).toString());
        }
        ArrayList arrayListA = lVarB.a();
        ArrayList arrayListA2 = lVar2.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i3 = 0;
        while (i3 < iMin && i.a(arrayListA.get(i3), arrayListA2.get(i3))) {
            i3++;
        }
        if (i3 == iMin && bVar.b() == bVar2.b()) {
            String str = l.f1593g;
            lVarD = G0.f.k(".", false);
        } else {
            if (arrayListA2.subList(i3, arrayListA2.size()).indexOf(b.e) != -1) {
                throw new IllegalArgumentException(("Impossible relative path to resolve: " + lVarB + " and " + lVar2).toString());
            }
            R2.a aVar = new R2.a();
            R2.b bVarC = b.c(lVar2);
            if (bVarC == null && (bVarC = b.c(lVarB)) == null) {
                bVarC = b.f(l.f1593g);
            }
            int size = arrayListA2.size();
            for (int i4 = i3; i4 < size; i4++) {
                aVar.m(b.e);
                aVar.m(bVarC);
            }
            int size2 = arrayListA.size();
            while (i3 < size2) {
                aVar.m((R2.b) arrayListA.get(i3));
                aVar.m(bVarC);
                i3++;
            }
            lVarD = b.d(aVar, false);
        }
        String strN = lVarD.f1594f.n();
        for (C0633c c0633c : (List) this.f1667b.a()) {
            R2.e eVarB = ((R2.f) c0633c.f5163f).b(((l) c0633c.f5164g).d(strN));
            if (eVarB != null) {
                return eVarB;
            }
        }
        return null;
    }
}

package S2;

import A2.h;
import A2.i;
import R2.l;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final R2.b f1662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final R2.b f1663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final R2.b f1664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final R2.b f1665d;
    public static final R2.b e;

    static {
        R2.b bVar = R2.b.f1569i;
        f1662a = M0.a.n("/");
        f1663b = M0.a.n("\\");
        f1664c = M0.a.n("/\\");
        f1665d = M0.a.n(".");
        e = M0.a.n("..");
    }

    public static final int a(l lVar) {
        if (lVar.f1594f.b() == 0) {
            return -1;
        }
        R2.b bVar = lVar.f1594f;
        if (bVar.g(0) != 47) {
            if (bVar.g(0) != 92) {
                if (bVar.b() <= 2 || bVar.g(1) != 58 || bVar.g(2) != 92) {
                    return -1;
                }
                char cG = (char) bVar.g(0);
                return (('a' > cG || cG >= '{') && ('A' > cG || cG >= '[')) ? -1 : 3;
            }
            if (bVar.b() > 2 && bVar.g(1) == 92) {
                R2.b bVar2 = f1663b;
                i.e(bVar2, "other");
                int iD = bVar.d(bVar2.f1570f, 2);
                return iD == -1 ? bVar.b() : iD;
            }
        }
        return 1;
    }

    public static final l b(l lVar, l lVar2, boolean z3) {
        i.e(lVar, "<this>");
        i.e(lVar2, "child");
        if (a(lVar2) != -1 || lVar2.g() != null) {
            return lVar2;
        }
        R2.b bVarC = c(lVar);
        if (bVarC == null && (bVarC = c(lVar2)) == null) {
            bVarC = f(l.f1593g);
        }
        R2.a aVar = new R2.a();
        aVar.m(lVar.f1594f);
        if (aVar.f1568g > 0) {
            aVar.m(bVarC);
        }
        aVar.m(lVar2.f1594f);
        return d(aVar, z3);
    }

    public static final R2.b c(l lVar) {
        R2.b bVar = lVar.f1594f;
        R2.b bVar2 = f1662a;
        if (R2.b.e(bVar, bVar2) != -1) {
            return bVar2;
        }
        R2.b bVar3 = f1663b;
        if (R2.b.e(lVar.f1594f, bVar3) != -1) {
            return bVar3;
        }
        return null;
    }

    public static final l d(R2.a aVar, boolean z3) throws EOFException {
        R2.b bVar;
        R2.b bVar2;
        char cA;
        R2.b bVarG;
        R2.a aVar2 = new R2.a();
        R2.b bVarE = null;
        int i3 = 0;
        while (true) {
            if (!aVar.c(f1662a)) {
                bVar = f1663b;
                if (!aVar.c(bVar)) {
                    break;
                }
            }
            byte bD = aVar.d();
            if (bVarE == null) {
                bVarE = e(bD);
            }
            i3++;
        }
        boolean z4 = i3 >= 2 && i.a(bVarE, bVar);
        R2.b bVar3 = f1664c;
        if (z4) {
            i.b(bVarE);
            aVar2.m(bVarE);
            aVar2.m(bVarE);
        } else if (i3 > 0) {
            i.b(bVarE);
            aVar2.m(bVarE);
        } else {
            long jB = aVar.b(bVar3);
            if (bVarE == null) {
                bVarE = jB == -1 ? f(l.f1593g) : e(aVar.a(jB));
            }
            if (i.a(bVarE, bVar)) {
                bVar2 = bVarE;
                if (aVar.f1568g >= 2 && aVar.a(1L) == 58 && (('a' <= (cA = (char) aVar.a(0L)) && cA < '{') || ('A' <= cA && cA < '['))) {
                    if (jB == 2) {
                        aVar2.l(aVar, 3L);
                    } else {
                        aVar2.l(aVar, 2L);
                    }
                }
            } else {
                bVar2 = bVarE;
            }
            bVarE = bVar2;
        }
        boolean z5 = aVar2.f1568g > 0;
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean z6 = aVar.f1568g == 0;
            R2.b bVar4 = f1665d;
            if (z6) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    if (i4 > 0) {
                        aVar2.m(bVarE);
                    }
                    aVar2.m((R2.b) arrayList.get(i4));
                }
                if (aVar2.f1568g == 0) {
                    aVar2.m(bVar4);
                }
                return new l(aVar2.g(aVar2.f1568g));
            }
            long jB2 = aVar.b(bVar3);
            if (jB2 == -1) {
                bVarG = aVar.g(aVar.f1568g);
            } else {
                bVarG = aVar.g(jB2);
                aVar.d();
            }
            R2.b bVar5 = e;
            if (i.a(bVarG, bVar5)) {
                if (!z5 || !arrayList.isEmpty()) {
                    if (z3) {
                        if (!z5) {
                            if (!arrayList.isEmpty()) {
                                if (arrayList.isEmpty()) {
                                    throw new NoSuchElementException("List is empty.");
                                }
                                if (i.a(arrayList.get(arrayList.size() - 1), bVar5)) {
                                }
                            }
                            arrayList.add(bVarG);
                        }
                        if ((!z4 || arrayList.size() != 1) && !arrayList.isEmpty()) {
                            arrayList.remove(arrayList.size() - 1);
                        }
                    } else {
                        arrayList.add(bVarG);
                    }
                }
            } else if (!i.a(bVarG, bVar4) && !i.a(bVarG, R2.b.f1569i)) {
                arrayList.add(bVarG);
            }
        }
    }

    public static final R2.b e(byte b3) {
        if (b3 == 47) {
            return f1662a;
        }
        if (b3 == 92) {
            return f1663b;
        }
        throw new IllegalArgumentException(h.j("not a directory separator: ", b3));
    }

    public static final R2.b f(String str) {
        if (i.a(str, "/")) {
            return f1662a;
        }
        if (i.a(str, "\\")) {
            return f1663b;
        }
        throw new IllegalArgumentException(h.l("not a directory separator: ", str));
    }
}

package p1;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    default Object a(Class cls) {
        return e(p.a(cls));
    }

    default Set b(p pVar) {
        return (Set) f(pVar).get();
    }

    default B1.a c(Class cls) {
        return d(p.a(cls));
    }

    B1.a d(p pVar);

    default Object e(p pVar) {
        B1.a aVarD = d(pVar);
        if (aVarD == null) {
            return null;
        }
        return aVarD.get();
    }

    B1.a f(p pVar);
}

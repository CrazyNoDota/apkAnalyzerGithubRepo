package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static e a(f fVar) {
        A2.i.e(fVar, "state");
        int iOrdinal = fVar.ordinal();
        if (iOrdinal == 1) {
            return e.ON_CREATE;
        }
        if (iOrdinal == 2) {
            return e.ON_START;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return e.ON_RESUME;
    }
}

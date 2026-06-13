package F0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D0.c f294b;

    public /* synthetic */ l(a aVar, D0.c cVar) {
        this.f293a = aVar;
        this.f294b = cVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof l)) {
            l lVar = (l) obj;
            if (G0.o.h(this.f293a, lVar.f293a) && G0.o.h(this.f294b, lVar.f294b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f293a, this.f294b});
    }

    public final String toString() {
        z1.g gVar = new z1.g(this);
        gVar.l(this.f293a, "key");
        gVar.l(this.f294b, "feature");
        return gVar.toString();
    }
}

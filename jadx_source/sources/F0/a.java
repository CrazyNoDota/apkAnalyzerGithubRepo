package F0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z1.g f256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f257c;

    public a(z1.g gVar, String str) {
        G0.i iVar = G0.i.f387a;
        this.f256b = gVar;
        this.f257c = str;
        this.f255a = Arrays.hashCode(new Object[]{gVar, iVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (G0.o.h(this.f256b, aVar.f256b)) {
            G0.i iVar = G0.i.f387a;
            if (G0.o.h(iVar, iVar) && G0.o.h(this.f257c, aVar.f257c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f255a;
    }
}

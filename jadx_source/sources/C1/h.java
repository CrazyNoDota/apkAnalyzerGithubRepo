package C1;

/* JADX INFO: loaded from: classes.dex */
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W0.i f171a;

    public h(W0.i iVar) {
        this.f171a = iVar;
    }

    @Override // C1.j
    public final boolean a(D1.b bVar) {
        int i3 = bVar.f218b;
        if (i3 != 3 && i3 != 4 && i3 != 5) {
            return false;
        }
        this.f171a.d(bVar.f217a);
        return true;
    }

    @Override // C1.j
    public final boolean b(Exception exc) {
        return false;
    }
}

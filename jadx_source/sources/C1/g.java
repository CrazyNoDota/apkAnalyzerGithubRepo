package C1;

/* JADX INFO: loaded from: classes.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W0.i f170b;

    public g(k kVar, W0.i iVar) {
        this.f169a = kVar;
        this.f170b = iVar;
    }

    @Override // C1.j
    public final boolean a(D1.b bVar) {
        if (bVar.f218b != 4 || this.f169a.a(bVar)) {
            return false;
        }
        String str = bVar.f219c;
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.f170b.b(new a(str, bVar.e, bVar.f221f));
        return true;
    }

    @Override // C1.j
    public final boolean b(Exception exc) {
        this.f170b.c(exc);
        return true;
    }
}

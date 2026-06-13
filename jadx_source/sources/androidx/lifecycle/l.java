package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f2551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f2552b;

    public final void a(k kVar, e eVar) {
        f fVarA = eVar.a();
        f fVar = this.f2551a;
        A2.i.e(fVar, "state1");
        if (fVarA.compareTo(fVar) < 0) {
            fVar = fVarA;
        }
        this.f2551a = fVar;
        this.f2552b.a(kVar, eVar);
        this.f2551a = fVarA;
    }
}

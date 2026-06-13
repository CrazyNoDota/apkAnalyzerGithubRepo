package z1;

import com.google.firebase.iid.Registrar;
import e1.n;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements p1.c, W0.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f5604g = new e(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f5605h = new e(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f5606i = new e(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5607f;

    public /* synthetic */ e(int i3) {
        this.f5607f = i3;
    }

    @Override // p1.c
    public Object d(n nVar) {
        switch (this.f5607f) {
            case 0:
                return Registrar.lambda$getComponents$0$Registrar(nVar);
            default:
                return Registrar.lambda$getComponents$1$Registrar(nVar);
        }
    }

    @Override // W0.a
    public Object m(W0.h hVar) {
        return ((d) hVar.c()).f5603a;
    }
}

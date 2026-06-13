package m1;

import A2.i;
import I2.K;
import e1.n;
import java.util.concurrent.Executor;
import o1.InterfaceC0625a;
import p1.p;

/* JADX INFO: renamed from: m1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0551b implements p1.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0551b f4849g = new C0551b(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0551b f4850h = new C0551b(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0551b f4851i = new C0551b(3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0551b f4852j = new C0551b(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4853f;

    public /* synthetic */ C0551b(int i3) {
        this.f4853f = i3;
    }

    @Override // p1.c
    public Object d(n nVar) {
        switch (this.f4853f) {
            case 1:
                Object objE = nVar.e(new p(InterfaceC0625a.class, Executor.class));
                i.d(objE, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new K((Executor) objE);
            case 2:
                Object objE2 = nVar.e(new p(o1.c.class, Executor.class));
                i.d(objE2, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new K((Executor) objE2);
            case 3:
                Object objE3 = nVar.e(new p(o1.b.class, Executor.class));
                i.d(objE3, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new K((Executor) objE3);
            default:
                Object objE4 = nVar.e(new p(o1.d.class, Executor.class));
                i.d(objE4, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new K((Executor) objE4);
        }
    }
}

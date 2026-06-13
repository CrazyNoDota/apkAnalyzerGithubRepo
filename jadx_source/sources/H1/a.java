package H1;

import A2.i;
import I2.K;
import e1.n;
import java.util.concurrent.Executor;
import o1.InterfaceC0625a;
import o1.b;
import o1.d;
import p1.c;
import p1.p;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f457g = new a(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f458h = new a(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f459i = new a(2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f460j = new a(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f461f;

    public /* synthetic */ a(int i3) {
        this.f461f = i3;
    }

    @Override // p1.c
    public final Object d(n nVar) {
        switch (this.f461f) {
            case 0:
                Object objE = nVar.e(new p(InterfaceC0625a.class, Executor.class));
                i.d(objE, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new K((Executor) objE);
            case 1:
                Object objE2 = nVar.e(new p(o1.c.class, Executor.class));
                i.d(objE2, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new K((Executor) objE2);
            case 2:
                Object objE3 = nVar.e(new p(b.class, Executor.class));
                i.d(objE3, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new K((Executor) objE3);
            default:
                Object objE4 = nVar.e(new p(d.class, Executor.class));
                i.d(objE4, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new K((Executor) objE4);
        }
    }
}

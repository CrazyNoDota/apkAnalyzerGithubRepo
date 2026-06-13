package R1;

import android.os.Build;
import java.util.Iterator;

/* JADX INFO: renamed from: R1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0100e implements io.flutter.embedding.engine.renderer.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1487b;

    public /* synthetic */ C0100e(int i3, Object obj) {
        this.f1486a = i3;
        this.f1487b = obj;
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void a() {
        switch (this.f1486a) {
            case 0:
                g gVar = (g) this.f1487b;
                gVar.f1490a.getClass();
                gVar.f1496h = false;
                break;
            case 1:
                o oVar = (o) this.f1487b;
                oVar.f1531l = false;
                Iterator it = oVar.f1530k.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.k) it.next()).a();
                }
                break;
            case 2:
                break;
            default:
                ((io.flutter.embedding.engine.renderer.j) this.f1487b).f3765d = false;
                break;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void b() {
        switch (this.f1486a) {
            case 0:
                g gVar = (g) this.f1487b;
                AbstractActivityC0099d abstractActivityC0099d = gVar.f1490a;
                if (Build.VERSION.SDK_INT >= 29) {
                    abstractActivityC0099d.reportFullyDrawn();
                } else {
                    abstractActivityC0099d.getClass();
                }
                gVar.f1496h = true;
                gVar.f1497i = true;
                break;
            case 1:
                o oVar = (o) this.f1487b;
                oVar.f1531l = true;
                Iterator it = oVar.f1530k.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.k) it.next()).b();
                }
                break;
            case 2:
                F f2 = (F) this.f1487b;
                f2.f1469a.setAlpha(1.0f);
                io.flutter.embedding.engine.renderer.j jVar = f2.f1470b;
                if (jVar != null) {
                    jVar.g(this);
                }
                break;
            default:
                ((io.flutter.embedding.engine.renderer.j) this.f1487b).f3765d = true;
                break;
        }
    }

    private final void c() {
    }
}

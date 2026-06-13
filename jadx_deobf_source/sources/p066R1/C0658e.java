package p066R1;

import android.os.Build;
import io.flutter.embedding.engine.renderer.C1461j;
import io.flutter.embedding.engine.renderer.InterfaceC1462k;
import java.util.Iterator;

/* JADX INFO: renamed from: R1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0658e implements InterfaceC1462k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1550a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1551b;

    public /* synthetic */ C0658e(int i3, Object obj) {
        this.f1550a = i3;
        this.f1551b = obj;
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1462k
    /* JADX INFO: renamed from: a */
    public final void mo1214a() {
        switch (this.f1550a) {
            case 0:
                C0660g c0660g = (C0660g) this.f1551b;
                c0660g.f1554a.getClass();
                c0660g.f1561h = false;
                break;
            case 1:
                C0668o c0668o = (C0668o) this.f1551b;
                c0668o.f1596l = false;
                Iterator it = c0668o.f1595k.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1462k) it.next()).mo1214a();
                }
                break;
            case 2:
                break;
            default:
                ((C1461j) this.f1551b).f3937d = false;
                break;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1462k
    /* JADX INFO: renamed from: b */
    public final void mo1215b() {
        switch (this.f1550a) {
            case 0:
                C0660g c0660g = (C0660g) this.f1551b;
                AbstractActivityC0657d abstractActivityC0657d = c0660g.f1554a;
                if (Build.VERSION.SDK_INT >= 29) {
                    abstractActivityC0657d.reportFullyDrawn();
                } else {
                    abstractActivityC0657d.getClass();
                }
                c0660g.f1561h = true;
                c0660g.f1562i = true;
                break;
            case 1:
                C0668o c0668o = (C0668o) this.f1551b;
                c0668o.f1596l = true;
                Iterator it = c0668o.f1595k.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1462k) it.next()).mo1215b();
                }
                break;
            case 2:
                SurfaceHolderCallback2C0653F surfaceHolderCallback2C0653F = (SurfaceHolderCallback2C0653F) this.f1551b;
                surfaceHolderCallback2C0653F.f1531a.setAlpha(1.0f);
                C1461j c1461j = surfaceHolderCallback2C0653F.f1532b;
                if (c1461j != null) {
                    c1461j.m3090g(this);
                }
                break;
            default:
                ((C1461j) this.f1551b).f3937d = true;
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m1230c() {
    }
}

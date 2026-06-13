package p066R1;

import io.flutter.embedding.engine.renderer.C1461j;
import io.flutter.embedding.engine.renderer.InterfaceC1462k;

/* JADX INFO: renamed from: R1.D */
/* JADX INFO: loaded from: classes.dex */
public final class C0651D implements InterfaceC1462k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Runnable f1529a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SurfaceHolderCallback2C0653F f1530b;

    public C0651D(SurfaceHolderCallback2C0653F surfaceHolderCallback2C0653F, Runnable runnable) {
        this.f1530b = surfaceHolderCallback2C0653F;
        this.f1529a = runnable;
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1462k
    /* JADX INFO: renamed from: b */
    public final void mo1215b() {
        this.f1529a.run();
        C1461j c1461j = this.f1530b.f1532b;
        if (c1461j != null) {
            c1461j.m3090g(this);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.InterfaceC1462k
    /* JADX INFO: renamed from: a */
    public final void mo1214a() {
    }
}

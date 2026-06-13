package io.flutter.embedding.engine.renderer;

import io.flutter.view.InterfaceC1519n;

/* JADX INFO: renamed from: io.flutter.embedding.engine.renderer.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1453b implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f3899f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC1519n f3900g;

    public /* synthetic */ RunnableC1453b(InterfaceC1519n interfaceC1519n, int i3) {
        this.f3899f = i3;
        this.f3900g = interfaceC1519n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3899f) {
            case 0:
                ((FlutterRenderer$ImageReaderSurfaceProducer) this.f3900g).lambda$dequeueImage$0();
                break;
            default:
                ((C1458g) this.f3900g).getClass();
                break;
        }
    }
}

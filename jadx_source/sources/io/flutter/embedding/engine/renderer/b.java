package io.flutter.embedding.engine.renderer;

import io.flutter.view.n;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f3730g;

    public /* synthetic */ b(n nVar, int i3) {
        this.f3729f = i3;
        this.f3730g = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3729f) {
            case 0:
                ((FlutterRenderer$ImageReaderSurfaceProducer) this.f3730g).lambda$dequeueImage$0();
                break;
            default:
                ((g) this.f3730g).getClass();
                break;
        }
    }
}

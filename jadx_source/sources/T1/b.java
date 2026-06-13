package T1;

import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import n2.AbstractC0605a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements b2.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FlutterJNI f1804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AssetManager f1805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f1806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f1807i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final K1.c f1808j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1809k;

    public b(FlutterJNI flutterJNI, AssetManager assetManager, long j3) {
        this.f1809k = false;
        C.k kVar = new C.k(15, this);
        this.f1804f = flutterJNI;
        this.f1805g = assetManager;
        this.f1806h = j3;
        j jVar = new j(flutterJNI);
        this.f1807i = jVar;
        jVar.b("flutter/isolate", kVar, null);
        this.f1808j = new K1.c(17, jVar);
        if (flutterJNI.isAttached()) {
            this.f1809k = true;
        }
    }

    public final void a(a aVar, List list) {
        if (this.f1809k) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        AbstractC0605a.b("DartExecutor#executeDartEntrypoint");
        try {
            Objects.toString(aVar);
            this.f1804f.runBundleAndSnapshotFromLibrary(aVar.f1801a, aVar.f1803c, aVar.f1802b, this.f1805g, list, this.f1806h);
            this.f1809k = true;
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // b2.g
    public final void b(String str, b2.e eVar, G0.f fVar) {
        this.f1808j.b(str, eVar, fVar);
    }

    @Override // b2.g
    public final void e(String str, ByteBuffer byteBuffer) {
        this.f1808j.e(str, byteBuffer);
    }

    @Override // b2.g
    public final G0.f m(b2.k kVar) {
        return ((j) this.f1808j.f970g).m(kVar);
    }

    @Override // b2.g
    public final void s(String str, ByteBuffer byteBuffer, b2.f fVar) {
        this.f1808j.s(str, byteBuffer, fVar);
    }

    @Override // b2.g
    public final void u(String str, b2.e eVar) {
        this.f1808j.u(str, eVar);
    }
}

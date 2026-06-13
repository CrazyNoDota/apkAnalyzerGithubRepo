package p073T1;

import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import p008C.C0087k;
import p024G0.C0214f;
import p040K1.C0448c;
import p098b2.C1034k;
import p098b2.InterfaceC1028e;
import p098b2.InterfaceC1029f;
import p098b2.InterfaceC1030g;
import p142n2.AbstractC1888a;

/* JADX INFO: renamed from: T1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0765b implements InterfaceC1030g {

    /* JADX INFO: renamed from: f */
    public final FlutterJNI f1890f;

    /* JADX INFO: renamed from: g */
    public final AssetManager f1891g;

    /* JADX INFO: renamed from: h */
    public final long f1892h;

    /* JADX INFO: renamed from: i */
    public final C0773j f1893i;

    /* JADX INFO: renamed from: j */
    public final C0448c f1894j;

    /* JADX INFO: renamed from: k */
    public boolean f1895k;

    public C0765b(FlutterJNI flutterJNI, AssetManager assetManager, long j3) {
        this.f1895k = false;
        C0087k c0087k = new C0087k(15, this);
        this.f1890f = flutterJNI;
        this.f1891g = assetManager;
        this.f1892h = j3;
        C0773j c0773j = new C0773j(flutterJNI);
        this.f1893i = c0773j;
        c0773j.mo920b("flutter/isolate", c0087k, null);
        this.f1894j = new C0448c(17, c0773j);
        if (flutterJNI.isAttached()) {
            this.f1895k = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1403a(C0764a c0764a, List list) {
        if (this.f1895k) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        AbstractC1888a.m3764b("DartExecutor#executeDartEntrypoint");
        try {
            Objects.toString(c0764a);
            this.f1890f.runBundleAndSnapshotFromLibrary(c0764a.f1887a, c0764a.f1889c, c0764a.f1888b, this.f1891g, list, this.f1892h);
            this.f1895k = true;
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

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: b */
    public final void mo920b(String str, InterfaceC1028e interfaceC1028e, C0214f c0214f) {
        this.f1894j.mo920b(str, interfaceC1028e, c0214f);
    }

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: e */
    public final void mo921e(String str, ByteBuffer byteBuffer) {
        this.f1894j.mo921e(str, byteBuffer);
    }

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: m */
    public final C0214f mo922m(C1034k c1034k) {
        return ((C0773j) this.f1894j.f1015g).mo922m(c1034k);
    }

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: s */
    public final void mo923s(String str, ByteBuffer byteBuffer, InterfaceC1029f interfaceC1029f) {
        this.f1894j.mo923s(str, byteBuffer, interfaceC1029f);
    }

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: u */
    public final void mo925u(String str, InterfaceC1028e interfaceC1028e) {
        this.f1894j.mo925u(str, interfaceC1028e);
    }
}

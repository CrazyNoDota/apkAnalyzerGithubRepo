package R1;

import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import android.view.KeyEvent;
import io.flutter.view.FlutterCallbackInformation;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import n2.AbstractC0605a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f1555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f1556j;

    public /* synthetic */ t(C0.d dVar, V1.e eVar, C.k kVar, long j3) {
        this.f1552f = 2;
        this.f1553g = dVar;
        this.f1554h = eVar;
        this.f1556j = kVar;
        this.f1555i = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1552f) {
            case 0:
                u uVar = (u) this.f1553g;
                uVar.getClass();
                uVar.c(false, Long.valueOf(((z) this.f1554h).f1566b), Long.valueOf(this.f1555i), ((KeyEvent) this.f1556j).getEventTime());
                return;
            case 1:
                u uVar2 = (u) this.f1553g;
                uVar2.getClass();
                uVar2.c(false, Long.valueOf(((z) this.f1554h).f1566b), Long.valueOf(this.f1555i), ((KeyEvent) this.f1556j).getEventTime());
                return;
            default:
                C0.d dVar = (C0.d) this.f1553g;
                dVar.getClass();
                String str = (String) ((V1.e) this.f1554h).f1893d.f640c;
                AssetManager assets = M0.a.e.getAssets();
                if (((AtomicBoolean) dVar.f116h).get()) {
                    return;
                }
                C.k kVar = (C.k) this.f1556j;
                if (kVar != null) {
                    Log.i("FLTFireBGExecutor", "Creating background FlutterEngine instance, with args: " + Arrays.toString(kVar.C()));
                    dVar.f117i = new S1.c(M0.a.e, kVar.C());
                } else {
                    Log.i("FLTFireBGExecutor", "Creating background FlutterEngine instance.");
                    dVar.f117i = new S1.c(M0.a.e, null);
                }
                FlutterCallbackInformation flutterCallbackInformationLookupCallbackInformation = FlutterCallbackInformation.lookupCallbackInformation(this.f1555i);
                T1.b bVar = ((S1.c) dVar.f117i).f1623c;
                C0.d dVar2 = new C0.d(bVar, "plugins.flutter.io/firebase_messaging_background");
                dVar.f115g = dVar2;
                dVar2.P(dVar);
                z1.g gVar = new z1.g(assets, str, flutterCallbackInformationLookupCallbackInformation);
                if (bVar.f1809k) {
                    Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
                    return;
                }
                AbstractC0605a.b("DartExecutor#executeDartCallback");
                try {
                    Objects.toString(gVar);
                    bVar.f1804f.runBundleAndSnapshotFromLibrary(str, flutterCallbackInformationLookupCallbackInformation.callbackName, flutterCallbackInformationLookupCallbackInformation.callbackLibraryPath, assets, null, bVar.f1806h);
                    bVar.f1809k = true;
                    Trace.endSection();
                    return;
                } catch (Throwable th) {
                    try {
                        Trace.endSection();
                        break;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
        }
    }

    public /* synthetic */ t(u uVar, z zVar, long j3, KeyEvent keyEvent, int i3) {
        this.f1552f = i3;
        this.f1553g = uVar;
        this.f1554h = zVar;
        this.f1555i = j3;
        this.f1556j = keyEvent;
    }
}

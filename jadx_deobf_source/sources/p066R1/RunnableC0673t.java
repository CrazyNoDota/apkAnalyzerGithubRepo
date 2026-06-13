package p066R1;

import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import android.view.KeyEvent;
import io.flutter.view.FlutterCallbackInformation;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import p008C.C0087k;
import p009C0.C0098d;
import p046M0.AbstractC0511a;
import p069S1.C0704c;
import p073T1.C0765b;
import p079V1.C0794e;
import p142n2.AbstractC1888a;
import p183z1.C2186g;

/* JADX INFO: renamed from: R1.t */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0673t implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f1619f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f1620g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f1621h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ long f1622i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f1623j;

    public /* synthetic */ RunnableC0673t(C0098d c0098d, C0794e c0794e, C0087k c0087k, long j3) {
        this.f1619f = 2;
        this.f1620g = c0098d;
        this.f1621h = c0794e;
        this.f1623j = c0087k;
        this.f1622i = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1619f) {
            case 0:
                C0674u c0674u = (C0674u) this.f1620g;
                c0674u.getClass();
                c0674u.m1257c(false, Long.valueOf(((C0679z) this.f1621h).f1633b), Long.valueOf(this.f1622i), ((KeyEvent) this.f1623j).getEventTime());
                return;
            case 1:
                C0674u c0674u2 = (C0674u) this.f1620g;
                c0674u2.getClass();
                c0674u2.m1257c(false, Long.valueOf(((C0679z) this.f1621h).f1633b), Long.valueOf(this.f1622i), ((KeyEvent) this.f1623j).getEventTime());
                return;
            default:
                C0098d c0098d = (C0098d) this.f1620g;
                c0098d.getClass();
                String str = (String) ((C0794e) this.f1621h).f1981d.f678c;
                AssetManager assets = AbstractC0511a.f1193e.getAssets();
                if (((AtomicBoolean) c0098d.f125h).get()) {
                    return;
                }
                C0087k c0087k = (C0087k) this.f1623j;
                if (c0087k != null) {
                    Log.i("FLTFireBGExecutor", "Creating background FlutterEngine instance, with args: " + Arrays.toString(c0087k.m379C()));
                    c0098d.f126i = new C0704c(AbstractC0511a.f1193e, c0087k.m379C());
                } else {
                    Log.i("FLTFireBGExecutor", "Creating background FlutterEngine instance.");
                    c0098d.f126i = new C0704c(AbstractC0511a.f1193e, null);
                }
                FlutterCallbackInformation flutterCallbackInformationLookupCallbackInformation = FlutterCallbackInformation.lookupCallbackInformation(this.f1622i);
                C0765b c0765b = ((C0704c) c0098d.f126i).f1693c;
                C0098d c0098d2 = new C0098d(c0765b, "plugins.flutter.io/firebase_messaging_background");
                c0098d.f124g = c0098d2;
                c0098d2.m423P(c0098d);
                C2186g c2186g = new C2186g(assets, str, flutterCallbackInformationLookupCallbackInformation);
                if (c0765b.f1895k) {
                    Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
                    return;
                }
                AbstractC1888a.m3764b("DartExecutor#executeDartCallback");
                try {
                    Objects.toString(c2186g);
                    c0765b.f1890f.runBundleAndSnapshotFromLibrary(str, flutterCallbackInformationLookupCallbackInformation.callbackName, flutterCallbackInformationLookupCallbackInformation.callbackLibraryPath, assets, null, c0765b.f1892h);
                    c0765b.f1895k = true;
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

    public /* synthetic */ RunnableC0673t(C0674u c0674u, C0679z c0679z, long j3, KeyEvent keyEvent, int i3) {
        this.f1619f = i3;
        this.f1620g = c0674u;
        this.f1621h = c0679z;
        this.f1622i = j3;
        this.f1623j = keyEvent;
    }
}

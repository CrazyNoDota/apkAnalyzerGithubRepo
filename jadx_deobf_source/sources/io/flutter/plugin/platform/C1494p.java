package io.flutter.plugin.platform;

import android.app.Activity;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.editing.C1474j;
import io.flutter.view.C1512g;
import java.util.ArrayList;
import p066R1.C0654a;
import p066R1.C0668o;
import p183z1.C2186g;

/* JADX INFO: renamed from: io.flutter.plugin.platform.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1494p implements InterfaceC1488j {

    /* JADX INFO: renamed from: f */
    public C1492n f4053f;

    /* JADX INFO: renamed from: g */
    public C0654a f4054g;

    /* JADX INFO: renamed from: h */
    public Activity f4055h;

    /* JADX INFO: renamed from: i */
    public C0668o f4056i;

    /* JADX INFO: renamed from: k */
    public C1474j f4058k;

    /* JADX INFO: renamed from: l */
    public C2186g f4059l;

    /* JADX INFO: renamed from: p */
    public final C2186g f4063p;

    /* JADX INFO: renamed from: j */
    public FlutterJNI f4057j = null;

    /* JADX INFO: renamed from: s */
    public Surface f4066s = null;

    /* JADX INFO: renamed from: t */
    public SurfaceControl f4067t = null;

    /* JADX INFO: renamed from: u */
    public final C1492n f4068u = new C1492n(3, this);

    /* JADX INFO: renamed from: m */
    public final C1479a f4060m = new C1479a();

    /* JADX INFO: renamed from: n */
    public final SparseArray f4061n = new SparseArray();

    /* JADX INFO: renamed from: o */
    public final SparseArray f4062o = new SparseArray();

    /* JADX INFO: renamed from: q */
    public final ArrayList f4064q = new ArrayList();

    /* JADX INFO: renamed from: r */
    public final ArrayList f4065r = new ArrayList();

    public C1494p() {
        if (C2186g.f5874j == null) {
            C2186g.f5874j = new C2186g(18);
        }
        this.f4063p = C2186g.f5874j;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1488j
    /* JADX INFO: renamed from: b */
    public final void mo2225b() {
        this.f4060m.f4022a = null;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1488j
    /* JADX INFO: renamed from: e */
    public final void mo2226e(C1512g c1512g) {
        this.f4060m.f4022a = c1512g;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1488j
    /* JADX INFO: renamed from: k */
    public final boolean mo2227k(int i3) {
        return false;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1488j
    /* JADX INFO: renamed from: n */
    public final View mo2228n(int i3) {
        InterfaceC1485g interfaceC1485g = (InterfaceC1485g) this.f4061n.get(i3);
        if (interfaceC1485g == null) {
            return null;
        }
        return interfaceC1485g.getView();
    }
}

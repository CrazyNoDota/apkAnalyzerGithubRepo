package io.flutter.plugin.platform;

import R1.C0096a;
import android.app.Activity;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p implements j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public n f3874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0096a f3875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Activity f3876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public R1.o f3877i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public io.flutter.plugin.editing.j f3879k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public z1.g f3880l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final z1.g f3884p;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FlutterJNI f3878j = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Surface f3887s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public SurfaceControl f3888t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final n f3889u = new n(3, this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0397a f3881m = new C0397a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final SparseArray f3882n = new SparseArray();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final SparseArray f3883o = new SparseArray();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f3885q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f3886r = new ArrayList();

    public p() {
        if (z1.g.f5610j == null) {
            z1.g.f5610j = new z1.g(18);
        }
        this.f3884p = z1.g.f5610j;
    }

    @Override // io.flutter.plugin.platform.j
    public final void b() {
        this.f3881m.f3844a = null;
    }

    @Override // io.flutter.plugin.platform.j
    public final void e(io.flutter.view.g gVar) {
        this.f3881m.f3844a = gVar;
    }

    @Override // io.flutter.plugin.platform.j
    public final boolean k(int i3) {
        return false;
    }

    @Override // io.flutter.plugin.platform.j
    public final View n(int i3) {
        g gVar = (g) this.f3882n.get(i3);
        if (gVar == null) {
            return null;
        }
        return gVar.getView();
    }
}

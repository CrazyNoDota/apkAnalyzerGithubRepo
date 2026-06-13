package io.flutter.plugin.platform;

import R1.C0096a;
import a2.C0127f;
import a2.C0128g;
import android.app.Activity;
import android.content.MutableContextWrapper;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import m2.C0595v;

/* JADX INFO: loaded from: classes.dex */
public final class q implements j {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final Class[] f3890C = {SurfaceView.class};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0096a f3894g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Activity f3895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public R1.o f3896i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.j f3898k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public io.flutter.plugin.editing.j f3899l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public z1.g f3900m;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final z1.g f3912z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FlutterJNI f3897j = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3908u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3909v = false;
    public boolean w = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f3891A = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final n f3892B = new n(0, this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f3893f = new n(2);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final HashMap f3902o = new HashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0397a f3901n = new C0397a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final HashMap f3903p = new HashMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SparseArray f3906s = new SparseArray();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final HashSet f3910x = new HashSet();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final HashSet f3911y = new HashSet();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final SparseArray f3907t = new SparseArray();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final SparseArray f3904q = new SparseArray();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final SparseArray f3905r = new SparseArray();

    public q() {
        if (z1.g.f5610j == null) {
            z1.g.f5610j = new z1.g(18);
        }
        this.f3912z = z1.g.f5610j;
    }

    public static void a(q qVar, C0127f c0127f) {
        qVar.getClass();
        int i3 = c0127f.f2073g;
        if (i3 == 0 || i3 == 1) {
            return;
        }
        throw new IllegalStateException("Trying to create a view with unknown direction value: " + i3 + "(view id: " + c0127f.f2068a + ")");
    }

    public static void f(int i3) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < i3) {
            throw new IllegalStateException(A2.h.k("Trying to use platform views with API ", i4, ", required API level is: ", i3));
        }
    }

    public static h j(io.flutter.embedding.engine.renderer.j jVar) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 29) {
            return i3 >= 29 ? new T.z(jVar.c()) : new x(jVar.e());
        }
        TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducerD = jVar.d(i3 <= 34 ? 2 : 1);
        n nVar = new n(4);
        nVar.f3873g = textureRegistry$SurfaceProducerD;
        return nVar;
    }

    @Override // io.flutter.plugin.platform.j
    public final void b() {
        this.f3901n.f3844a = null;
    }

    public final g c(C0127f c0127f, boolean z3) {
        HashMap map = (HashMap) this.f3893f.f3873g;
        String str = c0127f.f2069b;
        C0595v c0595v = (C0595v) map.get(str);
        if (c0595v == null) {
            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
        }
        ByteBuffer byteBuffer = c0127f.f2075i;
        Object objA = byteBuffer != null ? c0595v.f5019a.a(byteBuffer) : null;
        if (z3) {
            new MutableContextWrapper(this.f3895h);
        }
        g gVarA = c0595v.a(objA);
        View view = gVarA.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        view.setLayoutDirection(c0127f.f2073g);
        this.f3904q.put(c0127f.f2068a, gVarA);
        return gVarA;
    }

    public final void d() {
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.f3906s;
            if (i3 >= sparseArray.size()) {
                return;
            }
            C0399c c0399c = (C0399c) sparseArray.valueAt(i3);
            c0399c.c();
            c0399c.f1501f.close();
            i3++;
        }
    }

    @Override // io.flutter.plugin.platform.j
    public final void e(io.flutter.view.g gVar) {
        this.f3901n.f3844a = gVar;
    }

    public final void g(boolean z3) {
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.f3906s;
            if (i3 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i3);
            C0399c c0399c = (C0399c) sparseArray.valueAt(i3);
            if (this.f3910x.contains(Integer.valueOf(iKeyAt))) {
                S1.c cVar = this.f3896i.f1532m;
                if (cVar != null) {
                    c0399c.a(cVar.f1622b);
                }
                z3 &= c0399c.e();
            } else {
                if (!this.f3909v) {
                    c0399c.c();
                }
                c0399c.setVisibility(8);
                this.f3896i.removeView(c0399c);
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            SparseArray sparseArray2 = this.f3905r;
            if (i4 >= sparseArray2.size()) {
                return;
            }
            int iKeyAt2 = sparseArray2.keyAt(i4);
            View view = (View) sparseArray2.get(iKeyAt2);
            if (!this.f3911y.contains(Integer.valueOf(iKeyAt2)) || (!z3 && this.w)) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
            i4++;
        }
    }

    public final float h() {
        return this.f3895h.getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.l] */
    public final void i() {
        if (!this.w || this.f3909v) {
            return;
        }
        R1.o oVar = this.f3896i;
        oVar.f1528i.b();
        R1.h hVar = oVar.f1527h;
        if (hVar == null) {
            R1.h hVar2 = new R1.h(oVar.getContext(), oVar.getWidth(), oVar.getHeight(), 1);
            oVar.f1527h = hVar2;
            oVar.addView(hVar2);
        } else {
            hVar.g(oVar.getWidth(), oVar.getHeight());
        }
        oVar.f1529j = oVar.f1528i;
        R1.h hVar3 = oVar.f1527h;
        oVar.f1528i = hVar3;
        S1.c cVar = oVar.f1532m;
        if (cVar != null) {
            hVar3.a(cVar.f1622b);
        }
        this.f3909v = true;
    }

    @Override // io.flutter.plugin.platform.j
    public final boolean k(int i3) {
        return this.f3902o.containsKey(Integer.valueOf(i3));
    }

    public final void l() {
        for (C c3 : this.f3902o.values()) {
            int width = c3.f3839f.getWidth();
            h hVar = c3.f3839f;
            int height = hVar.getHeight();
            boolean zIsFocused = c3.a().isFocused();
            v vVarDetachState = c3.f3835a.detachState();
            c3.f3841h.setSurface(null);
            c3.f3841h.release();
            c3.f3841h = ((DisplayManager) c3.f3836b.getSystemService("display")).createVirtualDisplay("flutter-vd#" + c3.e, width, height, c3.f3838d, hVar.getSurface(), 0, C.f3834i, null);
            SingleViewPresentation singleViewPresentation = new SingleViewPresentation(c3.f3836b, c3.f3841h.getDisplay(), c3.f3837c, vVarDetachState, c3.f3840g, zIsFocused);
            singleViewPresentation.show();
            c3.f3835a.cancel();
            c3.f3835a = singleViewPresentation;
        }
    }

    public final MotionEvent m(float f2, C0128g c0128g, boolean z3) {
        MotionEvent motionEventA = this.f3912z.A(new R1.C(c0128g.f2090p));
        List<List> list = (List) c0128g.f2081g;
        ArrayList arrayList = new ArrayList();
        for (List list2 : list) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
            pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
            pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
            double d3 = f2;
            pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d3);
            pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d3);
            pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d3);
            pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d3);
            pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d3);
            pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d3);
            arrayList.add(pointerCoords);
        }
        int i3 = c0128g.e;
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i3]);
        if (!z3 && motionEventA != null) {
            if (pointerCoordsArr.length >= 1) {
                motionEventA.offsetLocation(pointerCoordsArr[0].x - motionEventA.getX(), pointerCoordsArr[0].y - motionEventA.getY());
            }
            return motionEventA;
        }
        List<List> list3 = (List) c0128g.f2080f;
        ArrayList arrayList2 = new ArrayList();
        for (List list4 : list3) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = ((Integer) list4.get(0)).intValue();
            pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
            arrayList2.add(pointerProperties);
        }
        return MotionEvent.obtain(c0128g.f2077b.longValue(), c0128g.f2078c.longValue(), c0128g.f2079d, c0128g.e, (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i3]), pointerCoordsArr, c0128g.f2082h, c0128g.f2083i, c0128g.f2084j, c0128g.f2085k, c0128g.f2086l, c0128g.f2087m, c0128g.f2088n, c0128g.f2089o);
    }

    @Override // io.flutter.plugin.platform.j
    public final View n(int i3) {
        if (k(i3)) {
            return ((C) this.f3902o.get(Integer.valueOf(i3))).a();
        }
        g gVar = (g) this.f3904q.get(i3);
        if (gVar == null) {
            return null;
        }
        return gVar.getView();
    }

    public final int o(double d3) {
        return (int) Math.round(d3 * ((double) h()));
    }
}

package io.flutter.plugin.platform;

import android.app.Activity;
import android.content.MutableContextWrapper;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.C1461j;
import io.flutter.plugin.editing.C1474j;
import io.flutter.view.C1512g;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import p003A2.AbstractC0010h;
import p066R1.C0650C;
import p066R1.C0654a;
import p066R1.C0661h;
import p066R1.C0668o;
import p069S1.C0704c;
import p071T.C0760z;
import p094a2.C0880f;
import p094a2.C0881g;
import p138m2.C1878v;
import p183z1.C2186g;

/* JADX INFO: renamed from: io.flutter.plugin.platform.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1495q implements InterfaceC1488j {

    /* JADX INFO: renamed from: C */
    public static final Class[] f4069C = {SurfaceView.class};

    /* JADX INFO: renamed from: g */
    public C0654a f4073g;

    /* JADX INFO: renamed from: h */
    public Activity f4074h;

    /* JADX INFO: renamed from: i */
    public C0668o f4075i;

    /* JADX INFO: renamed from: k */
    public C1461j f4077k;

    /* JADX INFO: renamed from: l */
    public C1474j f4078l;

    /* JADX INFO: renamed from: m */
    public C2186g f4079m;

    /* JADX INFO: renamed from: z */
    public final C2186g f4092z;

    /* JADX INFO: renamed from: j */
    public FlutterJNI f4076j = null;

    /* JADX INFO: renamed from: u */
    public int f4087u = 0;

    /* JADX INFO: renamed from: v */
    public boolean f4088v = false;

    /* JADX INFO: renamed from: w */
    public boolean f4089w = true;

    /* JADX INFO: renamed from: A */
    public boolean f4070A = false;

    /* JADX INFO: renamed from: B */
    public final C1492n f4071B = new C1492n(0, this);

    /* JADX INFO: renamed from: f */
    public final C1492n f4072f = new C1492n(2);

    /* JADX INFO: renamed from: o */
    public final HashMap f4081o = new HashMap();

    /* JADX INFO: renamed from: n */
    public final C1479a f4080n = new C1479a();

    /* JADX INFO: renamed from: p */
    public final HashMap f4082p = new HashMap();

    /* JADX INFO: renamed from: s */
    public final SparseArray f4085s = new SparseArray();

    /* JADX INFO: renamed from: x */
    public final HashSet f4090x = new HashSet();

    /* JADX INFO: renamed from: y */
    public final HashSet f4091y = new HashSet();

    /* JADX INFO: renamed from: t */
    public final SparseArray f4086t = new SparseArray();

    /* JADX INFO: renamed from: q */
    public final SparseArray f4083q = new SparseArray();

    /* JADX INFO: renamed from: r */
    public final SparseArray f4084r = new SparseArray();

    public C1495q() {
        if (C2186g.f5874j == null) {
            C2186g.f5874j = new C2186g(18);
        }
        this.f4092z = C2186g.f5874j;
    }

    /* JADX INFO: renamed from: a */
    public static void m3169a(C1495q c1495q, C0880f c0880f) {
        c1495q.getClass();
        int i3 = c0880f.f2174g;
        if (i3 == 0 || i3 == 1) {
            return;
        }
        throw new IllegalStateException("Trying to create a view with unknown direction value: " + i3 + "(view id: " + c0880f.f2168a + ")");
    }

    /* JADX INFO: renamed from: f */
    public static void m3170f(int i3) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < i3) {
            throw new IllegalStateException(AbstractC0010h.m16k("Trying to use platform views with API ", i4, ", required API level is: ", i3));
        }
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC1486h m3171j(C1461j c1461j) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 29) {
            return i3 >= 29 ? new C0760z(c1461j.m3086c()) : new C1502x(c1461j.m3088e());
        }
        TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducerM3087d = c1461j.m3087d(i3 <= 34 ? 2 : 1);
        C1492n c1492n = new C1492n(4);
        c1492n.f4052g = textureRegistry$SurfaceProducerM3087d;
        return c1492n;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1488j
    /* JADX INFO: renamed from: b */
    public final void mo2225b() {
        this.f4080n.f4022a = null;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC1485g m3172c(C0880f c0880f, boolean z3) {
        HashMap map = (HashMap) this.f4072f.f4052g;
        String str = c0880f.f2169b;
        C1878v c1878v = (C1878v) map.get(str);
        if (c1878v == null) {
            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
        }
        ByteBuffer byteBuffer = c0880f.f2176i;
        Object objMo2239a = byteBuffer != null ? c1878v.f5252a.mo2239a(byteBuffer) : null;
        if (z3) {
            new MutableContextWrapper(this.f4074h);
        }
        InterfaceC1485g interfaceC1485gM3759a = c1878v.m3759a(objMo2239a);
        View view = interfaceC1485gM3759a.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        view.setLayoutDirection(c0880f.f2174g);
        this.f4083q.put(c0880f.f2168a, interfaceC1485gM3759a);
        return interfaceC1485gM3759a;
    }

    /* JADX INFO: renamed from: d */
    public final void m3173d() {
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.f4085s;
            if (i3 >= sparseArray.size()) {
                return;
            }
            C1481c c1481c = (C1481c) sparseArray.valueAt(i3);
            c1481c.mo1240c();
            c1481c.f1566f.close();
            i3++;
        }
    }

    @Override // io.flutter.plugin.platform.InterfaceC1488j
    /* JADX INFO: renamed from: e */
    public final void mo2226e(C1512g c1512g) {
        this.f4080n.f4022a = c1512g;
    }

    /* JADX INFO: renamed from: g */
    public final void m3174g(boolean z3) {
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.f4085s;
            if (i3 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i3);
            C1481c c1481c = (C1481c) sparseArray.valueAt(i3);
            if (this.f4090x.contains(Integer.valueOf(iKeyAt))) {
                C0704c c0704c = this.f4075i.f1597m;
                if (c0704c != null) {
                    c1481c.mo1238a(c0704c.f1692b);
                }
                z3 &= c1481c.m1242e();
            } else {
                if (!this.f4088v) {
                    c1481c.mo1240c();
                }
                c1481c.setVisibility(8);
                this.f4075i.removeView(c1481c);
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            SparseArray sparseArray2 = this.f4084r;
            if (i4 >= sparseArray2.size()) {
                return;
            }
            int iKeyAt2 = sparseArray2.keyAt(i4);
            View view = (View) sparseArray2.get(iKeyAt2);
            if (!this.f4091y.contains(Integer.valueOf(iKeyAt2)) || (!z3 && this.f4089w)) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
            i4++;
        }
    }

    /* JADX INFO: renamed from: h */
    public final float m3175h() {
        return this.f4074h.getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.l] */
    /* JADX INFO: renamed from: i */
    public final void m3176i() {
        if (!this.f4089w || this.f4088v) {
            return;
        }
        C0668o c0668o = this.f4075i;
        c0668o.f1593i.mo1239b();
        C0661h c0661h = c0668o.f1592h;
        if (c0661h == null) {
            C0661h c0661h2 = new C0661h(c0668o.getContext(), c0668o.getWidth(), c0668o.getHeight(), 1);
            c0668o.f1592h = c0661h2;
            c0668o.addView(c0661h2);
        } else {
            c0661h.m1243g(c0668o.getWidth(), c0668o.getHeight());
        }
        c0668o.f1594j = c0668o.f1593i;
        C0661h c0661h3 = c0668o.f1592h;
        c0668o.f1593i = c0661h3;
        C0704c c0704c = c0668o.f1597m;
        if (c0704c != null) {
            c0661h3.mo1238a(c0704c.f1692b);
        }
        this.f4088v = true;
    }

    @Override // io.flutter.plugin.platform.InterfaceC1488j
    /* JADX INFO: renamed from: k */
    public final boolean mo2227k(int i3) {
        return this.f4081o.containsKey(Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: l */
    public final void m3177l() {
        for (C1477C c1477c : this.f4081o.values()) {
            int width = c1477c.f4017f.getWidth();
            InterfaceC1486h interfaceC1486h = c1477c.f4017f;
            int height = interfaceC1486h.getHeight();
            boolean zIsFocused = c1477c.m3141a().isFocused();
            C1500v c1500vDetachState = c1477c.f4012a.detachState();
            c1477c.f4019h.setSurface(null);
            c1477c.f4019h.release();
            c1477c.f4019h = ((DisplayManager) c1477c.f4013b.getSystemService("display")).createVirtualDisplay("flutter-vd#" + c1477c.f4016e, width, height, c1477c.f4015d, interfaceC1486h.getSurface(), 0, C1477C.f4011i, null);
            SingleViewPresentation singleViewPresentation = new SingleViewPresentation(c1477c.f4013b, c1477c.f4019h.getDisplay(), c1477c.f4014c, c1500vDetachState, c1477c.f4018g, zIsFocused);
            singleViewPresentation.show();
            c1477c.f4012a.cancel();
            c1477c.f4012a = singleViewPresentation;
        }
    }

    /* JADX INFO: renamed from: m */
    public final MotionEvent m3178m(float f2, C0881g c0881g, boolean z3) {
        MotionEvent motionEventM4034A = this.f4092z.m4034A(new C0650C(c0881g.f2192p));
        List<List> list = (List) c0881g.f2183g;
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
        int i3 = c0881g.f2181e;
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i3]);
        if (!z3 && motionEventM4034A != null) {
            if (pointerCoordsArr.length >= 1) {
                motionEventM4034A.offsetLocation(pointerCoordsArr[0].x - motionEventM4034A.getX(), pointerCoordsArr[0].y - motionEventM4034A.getY());
            }
            return motionEventM4034A;
        }
        List<List> list3 = (List) c0881g.f2182f;
        ArrayList arrayList2 = new ArrayList();
        for (List list4 : list3) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = ((Integer) list4.get(0)).intValue();
            pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
            arrayList2.add(pointerProperties);
        }
        return MotionEvent.obtain(c0881g.f2178b.longValue(), c0881g.f2179c.longValue(), c0881g.f2180d, c0881g.f2181e, (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i3]), pointerCoordsArr, c0881g.f2184h, c0881g.f2185i, c0881g.f2186j, c0881g.f2187k, c0881g.f2188l, c0881g.f2189m, c0881g.f2190n, c0881g.f2191o);
    }

    @Override // io.flutter.plugin.platform.InterfaceC1488j
    /* JADX INFO: renamed from: n */
    public final View mo2228n(int i3) {
        if (mo2227k(i3)) {
            return ((C1477C) this.f4081o.get(Integer.valueOf(i3))).m3141a();
        }
        InterfaceC1485g interfaceC1485g = (InterfaceC1485g) this.f4083q.get(i3);
        if (interfaceC1485g == null) {
            return null;
        }
        return interfaceC1485g.getView();
    }

    /* JADX INFO: renamed from: o */
    public final int m3179o(double d3) {
        return (int) Math.round(d3 * ((double) m3175h()));
    }
}

package p066R1;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.TextServicesManager;
import android.widget.FrameLayout;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.C1452a;
import io.flutter.embedding.engine.renderer.C1460i;
import io.flutter.embedding.engine.renderer.C1461j;
import io.flutter.plugin.editing.AbstractC1473i;
import io.flutter.plugin.editing.C1474j;
import io.flutter.plugin.editing.SpellCheckerSessionSpellCheckerSessionListenerC1471g;
import io.flutter.plugin.platform.C1487i;
import io.flutter.plugin.platform.C1494p;
import io.flutter.plugin.platform.C1495q;
import io.flutter.plugin.platform.InterfaceC1485g;
import io.flutter.view.C1512g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import p003A2.AbstractC0011i;
import p008C.C0087k;
import p009C0.C0098d;
import p027H.C0243a;
import p033I1.C0271C;
import p034I2.AbstractC0316C;
import p034I2.AbstractC0339a;
import p034I2.AbstractC0374w;
import p034I2.C0324K;
import p034I2.C0333U;
import p034I2.C0350f0;
import p034I2.C0371t;
import p034I2.InterfaceC0330Q;
import p038J2.C0440c;
import p040K1.C0448c;
import p044L2.C0482c;
import p044L2.InterfaceC0483d;
import p045M.AbstractC0509j;
import p048M2.AbstractC0529l;
import p052N2.AbstractC0567o;
import p059P2.C0609d;
import p069S1.C0704c;
import p074T2.AbstractC0776a;
import p081W0.ExecutorC0812p;
import p082W1.C0815b;
import p094a2.C0887m;
import p094a2.C0889o;
import p098b2.C1024a;
import p098b2.InterfaceC1030g;
import p102c2.C1053a;
import p104d0.C1312b;
import p106d2.InterfaceC1323a;
import p107e0.C1324a;
import p113g0.C1364b;
import p113g0.C1365c;
import p113g0.C1369g;
import p113g0.C1371i;
import p113g0.C1372j;
import p113g0.InterfaceC1370h;
import p157r2.C2043e;
import p157r2.C2048j;
import p157r2.InterfaceC2047i;
import p158s.AbstractC2053e;
import p183z1.C2186g;

/* JADX INFO: renamed from: R1.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0668o extends FrameLayout implements InterfaceC1323a, InterfaceC0677x {

    /* JADX INFO: renamed from: A */
    public final C0658e f1587A;

    /* JADX INFO: renamed from: B */
    public C0666m f1588B;

    /* JADX INFO: renamed from: C */
    public C0670q f1589C;

    /* JADX INFO: renamed from: f */
    public final C0663j f1590f;

    /* JADX INFO: renamed from: g */
    public final C0665l f1591g;

    /* JADX INFO: renamed from: h */
    public C0661h f1592h;

    /* JADX INFO: renamed from: i */
    public View f1593i;

    /* JADX INFO: renamed from: j */
    public View f1594j;

    /* JADX INFO: renamed from: k */
    public final HashSet f1595k;

    /* JADX INFO: renamed from: l */
    public boolean f1596l;

    /* JADX INFO: renamed from: m */
    public C0704c f1597m;

    /* JADX INFO: renamed from: n */
    public final HashSet f1598n;

    /* JADX INFO: renamed from: o */
    public C1024a f1599o;

    /* JADX INFO: renamed from: p */
    public C1474j f1600p;

    /* JADX INFO: renamed from: q */
    public SpellCheckerSessionSpellCheckerSessionListenerC1471g f1601q;

    /* JADX INFO: renamed from: r */
    public C1053a f1602r;

    /* JADX INFO: renamed from: s */
    public C0098d f1603s;

    /* JADX INFO: renamed from: t */
    public C0654a f1604t;

    /* JADX INFO: renamed from: u */
    public C1512g f1605u;

    /* JADX INFO: renamed from: v */
    public TextServicesManager f1606v;

    /* JADX INFO: renamed from: w */
    public C0448c f1607w;

    /* JADX INFO: renamed from: x */
    public final C1460i f1608x;

    /* JADX INFO: renamed from: y */
    public final C0087k f1609y;

    /* JADX INFO: renamed from: z */
    public final C0243a f1610z;

    public C0668o(AbstractActivityC0657d abstractActivityC0657d, C0663j c0663j) {
        super(abstractActivityC0657d, null);
        this.f1595k = new HashSet();
        this.f1598n = new HashSet();
        this.f1608x = new C1460i();
        this.f1609y = new C0087k(10, this);
        this.f1610z = new C0243a(this, new Handler(Looper.getMainLooper()), 1);
        this.f1587A = new C0658e(1, this);
        this.f1589C = new C0670q();
        this.f1590f = c0663j;
        this.f1593i = c0663j;
        m1247b();
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [android.view.View, io.flutter.embedding.engine.renderer.l] */
    /* JADX INFO: renamed from: a */
    public final void m1246a() {
        SparseArray sparseArray;
        Objects.toString(this.f1597m);
        if (m1248c()) {
            Iterator it = this.f1598n.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            getContext().getContentResolver().unregisterContentObserver(this.f1610z);
            C1495q c1495q = this.f1597m.f1709s;
            int i3 = 0;
            while (true) {
                SparseArray sparseArray2 = c1495q.f4086t;
                if (i3 >= sparseArray2.size()) {
                    break;
                }
                c1495q.f4075i.removeView((C1487i) sparseArray2.valueAt(i3));
                i3++;
            }
            int i4 = 0;
            while (true) {
                SparseArray sparseArray3 = c1495q.f4084r;
                if (i4 >= sparseArray3.size()) {
                    break;
                }
                c1495q.f4075i.removeView((C0815b) sparseArray3.valueAt(i4));
                i4++;
            }
            c1495q.m3173d();
            if (c1495q.f4075i == null) {
                Log.e("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            } else {
                int i5 = 0;
                while (true) {
                    sparseArray = c1495q.f4085s;
                    if (i5 >= sparseArray.size()) {
                        break;
                    }
                    c1495q.f4075i.removeView((View) sparseArray.valueAt(i5));
                    i5++;
                }
                sparseArray.clear();
            }
            c1495q.f4075i = null;
            c1495q.f4088v = false;
            int i6 = 0;
            while (true) {
                SparseArray sparseArray4 = c1495q.f4083q;
                if (i6 >= sparseArray4.size()) {
                    break;
                }
                ((InterfaceC1485g) sparseArray4.valueAt(i6)).getClass();
                i6++;
            }
            C1494p c1494p = this.f1597m.f1710t;
            int i7 = 0;
            while (true) {
                SparseArray sparseArray5 = c1494p.f4062o;
                if (i7 >= sparseArray5.size()) {
                    break;
                }
                c1494p.f4056i.removeView((C0815b) sparseArray5.valueAt(i7));
                i7++;
            }
            Surface surface = c1494p.f4066s;
            if (surface != null) {
                surface.release();
                c1494p.f4066s = null;
                c1494p.f4067t = null;
            }
            c1494p.f4056i = null;
            int i8 = 0;
            while (true) {
                SparseArray sparseArray6 = c1494p.f4061n;
                if (i8 >= sparseArray6.size()) {
                    break;
                }
                ((InterfaceC1485g) sparseArray6.valueAt(i8)).getClass();
                i8++;
            }
            this.f1597m.f1709s.mo2225b();
            this.f1597m.f1710t.mo2225b();
            C1512g c1512g = this.f1605u;
            c1512g.f4238u = true;
            c1512g.f4222e.mo2225b();
            c1512g.f4236s = null;
            AccessibilityManager accessibilityManager = c1512g.f4220c;
            accessibilityManager.removeAccessibilityStateChangeListener(c1512g.f4240w);
            accessibilityManager.removeTouchExplorationStateChangeListener(c1512g.f4241x);
            c1512g.f4223f.unregisterContentObserver(c1512g.f4242y);
            C0098d c0098d = c1512g.f4219b;
            c0098d.f126i = null;
            ((FlutterJNI) c0098d.f124g).setAccessibilityDelegate(null);
            this.f1605u = null;
            this.f1600p.f3991b.restartInput(this);
            this.f1600p.m3137c();
            int size = ((HashSet) this.f1603s.f124g).size();
            if (size > 0) {
                Log.w("KeyboardManager", "A KeyboardManager was destroyed with " + size + " unhandled redispatch event(s).");
            }
            SpellCheckerSessionSpellCheckerSessionListenerC1471g spellCheckerSessionSpellCheckerSessionListenerC1471g = this.f1601q;
            if (spellCheckerSessionSpellCheckerSessionListenerC1471g != null) {
                spellCheckerSessionSpellCheckerSessionListenerC1471g.f3978a.f1015g = null;
                SpellCheckerSession spellCheckerSession = spellCheckerSessionSpellCheckerSessionListenerC1471g.f3980c;
                if (spellCheckerSession != null) {
                    spellCheckerSession.close();
                }
            }
            C1024a c1024a = this.f1599o;
            if (c1024a != null) {
                ((C0448c) c1024a.f2903h).f1015g = null;
            }
            C1461j c1461j = this.f1597m.f1692b;
            this.f1596l = false;
            c1461j.m3090g(this.f1587A);
            c1461j.m3093j();
            c1461j.f3934a.setSemanticsEnabled(false);
            View view = this.f1594j;
            if (view != null && this.f1593i == this.f1592h) {
                this.f1593i = view;
            }
            this.f1593i.mo1240c();
            C0661h c0661h = this.f1592h;
            if (c0661h != null) {
                c0661h.f1566f.close();
                removeView(this.f1592h);
                this.f1592h = null;
            }
            this.f1594j = null;
            this.f1597m = null;
        }
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        C0271C c0271c;
        C0271C c0271c2;
        C1474j c1474j = this.f1600p;
        if (Build.VERSION.SDK_INT < 26) {
            c1474j.getClass();
            return;
        }
        C0887m c0887m = c1474j.f3995f;
        if (c0887m == null || c1474j.f3996g == null || (c0271c = c0887m.f2216j) == null) {
            return;
        }
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            C0887m c0887m2 = (C0887m) c1474j.f3996g.get(sparseArray.keyAt(i3));
            if (c0887m2 != null && (c0271c2 = c0887m2.f2216j) != null) {
                String string = AbstractC1473i.m3113d(sparseArray.valueAt(i3)).getTextValue().toString();
                C0889o c0889o = new C0889o(string, string.length(), string.length(), -1, -1);
                String str = (String) c0271c2.f546f;
                if (str.equals((String) c0271c.f546f)) {
                    c1474j.f3997h.m3104f(c0889o);
                } else {
                    map.put(str, c0889o);
                }
            }
        }
        int i4 = c1474j.f3994e.f84c;
        C2186g c2186g = c1474j.f3993d;
        c2186g.getClass();
        String.valueOf(map.size());
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            C0889o c0889o2 = (C0889o) entry.getValue();
            map2.put((String) entry.getKey(), C2186g.m4032n(c0889o2.f2223a, c0889o2.f2224b, c0889o2.f2225c, -1, -1));
        }
        ((C0098d) c2186g.f5876g).m416G("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i4), map2), null);
    }

    /* JADX INFO: renamed from: b */
    public final void m1247b() {
        C0663j c0663j = this.f1590f;
        if (c0663j != null) {
            addView(c0663j);
        } else {
            C0665l c0665l = this.f1591g;
            if (c0665l != null) {
                addView(c0665l);
            } else {
                addView(this.f1592h);
            }
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.l] */
    /* JADX INFO: renamed from: c */
    public final boolean m1248c() {
        C0704c c0704c = this.f1597m;
        if (c0704c != null) {
            if (c0704c.f1692b == this.f1593i.getAttachedRenderer()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean checkInputConnectionProxy(View view) {
        C0704c c0704c = this.f1597m;
        if (c0704c == null) {
            return super.checkInputConnectionProxy(view);
        }
        C1495q c1495q = c0704c.f1709s;
        if (view == null) {
            c1495q.getClass();
            return false;
        }
        HashMap map = c1495q.f4082p;
        if (!map.containsKey(view.getContext())) {
            return false;
        }
        View view2 = (View) map.get(view.getContext());
        if (view2 == view) {
            return true;
        }
        return view2.checkInputConnectionProxy(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1249d() {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p066R1.C0668o.m1249d():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        return (m1248c() && this.f1603s.m414D(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: e */
    public final void m1250e() {
        if (!m1248c()) {
            Log.w("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        float f2 = getResources().getDisplayMetrics().density;
        C1460i c1460i = this.f1608x;
        c1460i.f3916a = f2;
        c1460i.f3931p = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        C1461j c1461j = this.f1597m.f1692b;
        c1461j.getClass();
        if (c1460i.f3917b <= 0 || c1460i.f3918c <= 0 || c1460i.f3916a <= 0.0f) {
            return;
        }
        ArrayList arrayList = c1460i.f3932q;
        arrayList.size();
        ArrayList arrayList2 = c1460i.f3933r;
        arrayList2.size();
        int size = arrayList2.size() + arrayList.size();
        int[] iArr = new int[size * 4];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            C1452a c1452a = (C1452a) arrayList.get(i3);
            int i4 = i3 * 4;
            Rect rect = c1452a.f3896a;
            iArr[i4] = rect.left;
            iArr[i4 + 1] = rect.top;
            iArr[i4 + 2] = rect.right;
            iArr[i4 + 3] = rect.bottom;
            iArr2[i3] = AbstractC0509j.m989b(c1452a.f3897b);
            iArr3[i3] = AbstractC0509j.m989b(c1452a.f3898c);
        }
        int size2 = arrayList.size() * 4;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            C1452a c1452a2 = (C1452a) arrayList2.get(i5);
            int i6 = (i5 * 4) + size2;
            Rect rect2 = c1452a2.f3896a;
            iArr[i6] = rect2.left;
            iArr[i6 + 1] = rect2.top;
            iArr[i6 + 2] = rect2.right;
            iArr[i6 + 3] = rect2.bottom;
            iArr2[arrayList.size() + i5] = AbstractC0509j.m989b(c1452a2.f3897b);
            iArr3[arrayList.size() + i5] = AbstractC0509j.m989b(c1452a2.f3898c);
        }
        c1461j.f3934a.setViewportMetrics(c1460i.f3916a, c1460i.f3917b, c1460i.f3918c, c1460i.f3919d, c1460i.f3920e, c1460i.f3921f, c1460i.f3922g, c1460i.f3923h, c1460i.f3924i, c1460i.f3925j, c1460i.f3926k, c1460i.f3927l, c1460i.f3928m, c1460i.f3929n, c1460i.f3930o, c1460i.f3931p, iArr, iArr2, iArr3);
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        C1512g c1512g = this.f1605u;
        if (c1512g == null || !c1512g.f4220c.isEnabled()) {
            return null;
        }
        return this.f1605u;
    }

    public C0704c getAttachedFlutterEngine() {
        return this.f1597m;
    }

    public InterfaceC1030g getBinaryMessenger() {
        return this.f1597m.f1693c;
    }

    public C0661h getCurrentImageSurface() {
        return this.f1592h;
    }

    public C1460i getViewportMetrics() {
        return this.f1608x;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0173  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.WindowInsets onApplyWindowInsets(android.view.WindowInsets r16) {
        /*
            Method dump skipped, instruction units count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p066R1.C0668o.onApplyWindowInsets(android.view.WindowInsets):android.view.WindowInsets");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C0448c c0448c;
        C2048j c2048j = C2048j.f5625f;
        int i3 = 0;
        super.onAttachedToWindow();
        try {
            C1369g c1369g = InterfaceC1370h.f3611c;
            Context context = getContext();
            c1369g.getClass();
            c0448c = new C0448c(13, new C1024a(C1369g.m3044a(context)));
        } catch (NoClassDefFoundError unused) {
            c0448c = null;
        }
        this.f1607w = c0448c;
        Activity activityM1453t = AbstractC0776a.m1453t(getContext());
        C0448c c0448c2 = this.f1607w;
        if (c0448c2 == null || activityM1453t == null) {
            return;
        }
        this.f1588B = new C0666m(i3, this);
        Context context2 = getContext();
        Executor executorM3910a = Build.VERSION.SDK_INT >= 28 ? AbstractC2053e.m3910a(context2) : new ExecutorC0812p(2, new Handler(context2.getMainLooper()));
        C0666m c0666m = this.f1588B;
        C1024a c1024a = (C1024a) c0448c2.f1015g;
        AbstractC0011i.m26e(executorM3910a, "executor");
        AbstractC0011i.m26e(c0666m, "consumer");
        C1364b c1364b = (C1364b) c1024a.f2902g;
        c1364b.getClass();
        C0482c c0482c = new C0482c(new C1371i(c1364b, activityM1453t, null), c2048j, -2, 1);
        C0609d c0609d = AbstractC0316C.f696a;
        C0440c c0440c = AbstractC0567o.f1318a;
        if (c0440c.mo832n(C0371t.f767g) != null) {
            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + c0440c).toString());
        }
        InterfaceC0483d interfaceC0483dM1066a = c0482c;
        if (!c0440c.equals(c2048j)) {
            interfaceC0483dM1066a = AbstractC0529l.m1066a(c0482c, c0440c, 0, 0, 6);
        }
        C1024a c1024a2 = (C1024a) c1024a.f2903h;
        c1024a2.getClass();
        AbstractC0011i.m26e(interfaceC0483dM1066a, "flow");
        ReentrantLock reentrantLock = (ReentrantLock) c1024a2.f2902g;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1024a2.f2903h;
        try {
            if (linkedHashMap.get(c0666m) == null) {
                InterfaceC2047i c0324k = new C0324K(executorM3910a);
                if (c0324k.mo832n(C0371t.f767g) == null) {
                    c0324k = c0324k.mo830d(new C0333U(null));
                }
                C1324a c1324a = new C1324a(interfaceC0483dM1066a, c0666m, null);
                InterfaceC2047i interfaceC2047iM869a = AbstractC0374w.m869a(c0324k, c2048j, true);
                C0609d c0609d2 = AbstractC0316C.f696a;
                if (interfaceC2047iM869a != c0609d2 && interfaceC2047iM869a.mo832n(C2043e.f5624f) == null) {
                    interfaceC2047iM869a = interfaceC2047iM869a.mo830d(c0609d2);
                }
                AbstractC0339a c0350f0 = new C0350f0(interfaceC2047iM869a, true);
                c0350f0.m808W(1, c0350f0, c1324a);
                linkedHashMap.put(c0666m, c0350f0);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Exception {
        super.onConfigurationChanged(configuration);
        if (this.f1597m != null) {
            this.f1602r.m2263b(configuration);
            m1249d();
            AbstractC0776a.m1437d(getContext(), this.f1597m);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r11) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p066R1.C0668o.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C0666m c0666m;
        C0448c c0448c = this.f1607w;
        if (c0448c != null && (c0666m = this.f1588B) != null) {
            C1024a c1024a = (C1024a) ((C1024a) c0448c.f1015g).f2903h;
            c1024a.getClass();
            ReentrantLock reentrantLock = (ReentrantLock) c1024a.f2902g;
            reentrantLock.lock();
            LinkedHashMap linkedHashMap = (LinkedHashMap) c1024a.f2903h;
            try {
                InterfaceC0330Q interfaceC0330Q = (InterfaceC0330Q) linkedHashMap.get(c0666m);
                if (interfaceC0330Q != null) {
                    interfaceC0330Q.mo790a(null);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        this.f1588B = null;
        this.f1607w = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (m1248c()) {
            C0654a c0654a = this.f1604t;
            Context context = getContext();
            c0654a.getClass();
            boolean zIsFromSource = motionEvent.isFromSource(2);
            boolean z3 = motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 8;
            if (zIsFromSource && z3) {
                int iM1216b = C0654a.m1216b(motionEvent.getActionMasked());
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 288);
                byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                c0654a.m1217a(motionEvent, motionEvent.getActionIndex(), iM1216b, 0, C0654a.f1536f, byteBufferAllocateDirect, context);
                if (byteBufferAllocateDirect.position() % 288 != 0) {
                    throw new AssertionError("Packet position is not on field boundary.");
                }
                c0654a.f1537a.f3934a.dispatchPointerDataPacket(byteBufferAllocateDirect, byteBufferAllocateDirect.position());
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return !m1248c() ? super.onHoverEvent(motionEvent) : this.f1605u.m3228f(motionEvent, false);
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i3) {
        Rect rect;
        super.onProvideAutofillVirtualStructure(viewStructure, i3);
        C1474j c1474j = this.f1600p;
        if (Build.VERSION.SDK_INT < 26) {
            c1474j.getClass();
            return;
        }
        if (c1474j.f3996g != null) {
            String str = (String) c1474j.f3995f.f2216j.f546f;
            AutofillId autofillId = viewStructure.getAutofillId();
            for (int i4 = 0; i4 < c1474j.f3996g.size(); i4++) {
                int iKeyAt = c1474j.f3996g.keyAt(i4);
                C0271C c0271c = ((C0887m) c1474j.f3996g.valueAt(i4)).f2216j;
                if (c0271c != null) {
                    viewStructure.addChildCount(1);
                    ViewStructure viewStructureNewChild = viewStructure.newChild(i4);
                    viewStructureNewChild.setAutofillId(autofillId, iKeyAt);
                    String[] strArr = (String[]) c0271c.f547g;
                    if (strArr.length > 0) {
                        viewStructureNewChild.setAutofillHints(strArr);
                    }
                    viewStructureNewChild.setAutofillType(1);
                    viewStructureNewChild.setVisibility(0);
                    String str2 = (String) c0271c.f549i;
                    if (str2 != null) {
                        viewStructureNewChild.setHint(str2);
                    }
                    if (str.hashCode() != iKeyAt || (rect = c1474j.f4002m) == null) {
                        viewStructureNewChild.setDimens(0, 0, 0, 0, 1, 1);
                        viewStructureNewChild.setAutofillValue(AutofillValue.forText(((C0889o) c0271c.f548h).f2223a));
                    } else {
                        viewStructureNewChild.setDimens(rect.left, rect.top, 0, 0, rect.width(), c1474j.f4002m.height());
                        viewStructureNewChild.setAutofillValue(AutofillValue.forText(c1474j.f3997h));
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        C1460i c1460i = this.f1608x;
        c1460i.f3917b = i3;
        c1460i.f3918c = i4;
        m1250e();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m1248c()) {
            return super.onTouchEvent(motionEvent);
        }
        requestUnbufferedDispatch(motionEvent);
        this.f1604t.m1219d(motionEvent, C0654a.f1536f);
        return true;
    }

    public void setDelegate(C0670q c0670q) {
        this.f1589C = c0670q;
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        View view = this.f1593i;
        if (view instanceof C0663j) {
            ((C0663j) view).setVisibility(i3);
        }
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    public void setWindowInfoListenerDisplayFeatures(C1372j c1372j) {
        ?? r8 = c1372j.f3616a;
        ArrayList arrayList = new ArrayList();
        for (C1365c c1365c : r8) {
            c1365c.f3599a.m2975c().toString();
            C1312b c1312b = c1365c.f3599a;
            int iM2974b = c1312b.m2974b();
            C1364b c1364b = C1364b.f3592i;
            int i3 = 2;
            int i4 = ((iM2974b == 0 || c1312b.m2973a() == 0) ? C1364b.f3591h : c1364b) == c1364b ? 3 : 2;
            C1364b c1364b2 = C1364b.f3593j;
            C1364b c1364b3 = c1365c.f3601c;
            if (c1364b3 != c1364b2) {
                i3 = c1364b3 == C1364b.f3594k ? 3 : 1;
            }
            arrayList.add(new C1452a(c1312b.m2975c(), i4, i3));
        }
        ArrayList arrayList2 = this.f1608x.f3932q;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        m1250e();
    }

    public C0668o(AbstractActivityC0657d abstractActivityC0657d, C0665l c0665l) {
        super(abstractActivityC0657d, null);
        this.f1595k = new HashSet();
        this.f1598n = new HashSet();
        this.f1608x = new C1460i();
        this.f1609y = new C0087k(10, this);
        this.f1610z = new C0243a(this, new Handler(Looper.getMainLooper()), 1);
        this.f1587A = new C0658e(1, this);
        this.f1589C = new C0670q();
        this.f1591g = c0665l;
        this.f1593i = c0665l;
        m1247b();
    }
}

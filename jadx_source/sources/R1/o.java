package R1;

import I2.AbstractC0045a;
import I2.AbstractC0066w;
import I2.C0063t;
import I2.K;
import I2.Q;
import I2.U;
import I2.f0;
import a2.C0134m;
import a2.C0136o;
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
import b2.C0184a;
import c2.C0194a;
import d0.C0299b;
import d2.InterfaceC0310a;
import e0.C0311a;
import g0.C0321b;
import g0.C0322c;
import g0.C0326g;
import g0.C0328i;
import g0.C0329j;
import g0.InterfaceC0327h;
import io.flutter.embedding.engine.FlutterJNI;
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
import r2.C0671e;
import r2.C0676j;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class o extends FrameLayout implements InterfaceC0310a, x {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final C0100e f1522A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public m f1523B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public q f1524C;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f1525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f1526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f1527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f1528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f1529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashSet f1530k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1531l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public S1.c f1532m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HashSet f1533n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C0184a f1534o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public io.flutter.plugin.editing.j f1535p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public io.flutter.plugin.editing.g f1536q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0194a f1537r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C0.d f1538s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0096a f1539t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public io.flutter.view.g f1540u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public TextServicesManager f1541v;
    public K1.c w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.i f1542x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C.k f1543y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final H.a f1544z;

    public o(AbstractActivityC0099d abstractActivityC0099d, j jVar) {
        super(abstractActivityC0099d, null);
        this.f1530k = new HashSet();
        this.f1533n = new HashSet();
        this.f1542x = new io.flutter.embedding.engine.renderer.i();
        this.f1543y = new C.k(10, this);
        this.f1544z = new H.a(this, new Handler(Looper.getMainLooper()), 1);
        this.f1522A = new C0100e(1, this);
        this.f1524C = new q();
        this.f1525f = jVar;
        this.f1528i = jVar;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [android.view.View, io.flutter.embedding.engine.renderer.l] */
    public final void a() {
        SparseArray sparseArray;
        Objects.toString(this.f1532m);
        if (c()) {
            Iterator it = this.f1533n.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            getContext().getContentResolver().unregisterContentObserver(this.f1544z);
            io.flutter.plugin.platform.q qVar = this.f1532m.f1638s;
            int i3 = 0;
            while (true) {
                SparseArray sparseArray2 = qVar.f3907t;
                if (i3 >= sparseArray2.size()) {
                    break;
                }
                qVar.f3896i.removeView((io.flutter.plugin.platform.i) sparseArray2.valueAt(i3));
                i3++;
            }
            int i4 = 0;
            while (true) {
                SparseArray sparseArray3 = qVar.f3905r;
                if (i4 >= sparseArray3.size()) {
                    break;
                }
                qVar.f3896i.removeView((W1.b) sparseArray3.valueAt(i4));
                i4++;
            }
            qVar.d();
            if (qVar.f3896i == null) {
                Log.e("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            } else {
                int i5 = 0;
                while (true) {
                    sparseArray = qVar.f3906s;
                    if (i5 >= sparseArray.size()) {
                        break;
                    }
                    qVar.f3896i.removeView((View) sparseArray.valueAt(i5));
                    i5++;
                }
                sparseArray.clear();
            }
            qVar.f3896i = null;
            qVar.f3909v = false;
            int i6 = 0;
            while (true) {
                SparseArray sparseArray4 = qVar.f3904q;
                if (i6 >= sparseArray4.size()) {
                    break;
                }
                ((io.flutter.plugin.platform.g) sparseArray4.valueAt(i6)).getClass();
                i6++;
            }
            io.flutter.plugin.platform.p pVar = this.f1532m.f1639t;
            int i7 = 0;
            while (true) {
                SparseArray sparseArray5 = pVar.f3883o;
                if (i7 >= sparseArray5.size()) {
                    break;
                }
                pVar.f3877i.removeView((W1.b) sparseArray5.valueAt(i7));
                i7++;
            }
            Surface surface = pVar.f3887s;
            if (surface != null) {
                surface.release();
                pVar.f3887s = null;
                pVar.f3888t = null;
            }
            pVar.f3877i = null;
            int i8 = 0;
            while (true) {
                SparseArray sparseArray6 = pVar.f3882n;
                if (i8 >= sparseArray6.size()) {
                    break;
                }
                ((io.flutter.plugin.platform.g) sparseArray6.valueAt(i8)).getClass();
                i8++;
            }
            this.f1532m.f1638s.b();
            this.f1532m.f1639t.b();
            io.flutter.view.g gVar = this.f1540u;
            gVar.f4052u = true;
            gVar.e.b();
            gVar.f4050s = null;
            AccessibilityManager accessibilityManager = gVar.f4035c;
            accessibilityManager.removeAccessibilityStateChangeListener(gVar.w);
            accessibilityManager.removeTouchExplorationStateChangeListener(gVar.f4054x);
            gVar.f4037f.unregisterContentObserver(gVar.f4055y);
            C0.d dVar = gVar.f4034b;
            dVar.f117i = null;
            ((FlutterJNI) dVar.f115g).setAccessibilityDelegate(null);
            this.f1540u = null;
            this.f1535p.f3815b.restartInput(this);
            this.f1535p.c();
            int size = ((HashSet) this.f1538s.f115g).size();
            if (size > 0) {
                Log.w("KeyboardManager", "A KeyboardManager was destroyed with " + size + " unhandled redispatch event(s).");
            }
            io.flutter.plugin.editing.g gVar2 = this.f1536q;
            if (gVar2 != null) {
                gVar2.f3803a.f970g = null;
                SpellCheckerSession spellCheckerSession = gVar2.f3805c;
                if (spellCheckerSession != null) {
                    spellCheckerSession.close();
                }
            }
            C0184a c0184a = this.f1534o;
            if (c0184a != null) {
                ((K1.c) c0184a.f2768h).f970g = null;
            }
            io.flutter.embedding.engine.renderer.j jVar = this.f1532m.f1622b;
            this.f1531l = false;
            jVar.g(this.f1522A);
            jVar.j();
            jVar.f3762a.setSemanticsEnabled(false);
            View view = this.f1529j;
            if (view != null && this.f1528i == this.f1527h) {
                this.f1528i = view;
            }
            this.f1528i.c();
            h hVar = this.f1527h;
            if (hVar != null) {
                hVar.f1501f.close();
                removeView(this.f1527h);
                this.f1527h = null;
            }
            this.f1529j = null;
            this.f1532m = null;
        }
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        I1.C c3;
        I1.C c4;
        io.flutter.plugin.editing.j jVar = this.f1535p;
        if (Build.VERSION.SDK_INT < 26) {
            jVar.getClass();
            return;
        }
        C0134m c0134m = jVar.f3818f;
        if (c0134m == null || jVar.f3819g == null || (c3 = c0134m.f2112j) == null) {
            return;
        }
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            C0134m c0134m2 = (C0134m) jVar.f3819g.get(sparseArray.keyAt(i3));
            if (c0134m2 != null && (c4 = c0134m2.f2112j) != null) {
                String string = io.flutter.plugin.editing.i.d(sparseArray.valueAt(i3)).getTextValue().toString();
                C0136o c0136o = new C0136o(string, string.length(), string.length(), -1, -1);
                String str = (String) c4.f512f;
                if (str.equals((String) c3.f512f)) {
                    jVar.f3820h.f(c0136o);
                } else {
                    map.put(str, c0136o);
                }
            }
        }
        int i4 = jVar.e.f78c;
        z1.g gVar = jVar.f3817d;
        gVar.getClass();
        String.valueOf(map.size());
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            C0136o c0136o2 = (C0136o) entry.getValue();
            map2.put((String) entry.getKey(), z1.g.n(c0136o2.f2119a, c0136o2.f2120b, c0136o2.f2121c, -1, -1));
        }
        ((C0.d) gVar.f5612g).G("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i4), map2), null);
    }

    public final void b() {
        j jVar = this.f1525f;
        if (jVar != null) {
            addView(jVar);
        } else {
            l lVar = this.f1526g;
            if (lVar != null) {
                addView(lVar);
            } else {
                addView(this.f1527h);
            }
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.l] */
    public final boolean c() {
        S1.c cVar = this.f1532m;
        if (cVar != null) {
            if (cVar.f1622b == this.f1528i.getAttachedRenderer()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean checkInputConnectionProxy(View view) {
        S1.c cVar = this.f1532m;
        if (cVar == null) {
            return super.checkInputConnectionProxy(view);
        }
        io.flutter.plugin.platform.q qVar = cVar.f1638s;
        if (view == null) {
            qVar.getClass();
            return false;
        }
        HashMap map = qVar.f3903p;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R1.o.d():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        return (c() && this.f1538s.D(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    public final void e() {
        if (!c()) {
            Log.w("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        float f2 = getResources().getDisplayMetrics().density;
        io.flutter.embedding.engine.renderer.i iVar = this.f1542x;
        iVar.f3745a = f2;
        iVar.f3759p = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        io.flutter.embedding.engine.renderer.j jVar = this.f1532m.f1622b;
        jVar.getClass();
        if (iVar.f3746b <= 0 || iVar.f3747c <= 0 || iVar.f3745a <= 0.0f) {
            return;
        }
        ArrayList arrayList = iVar.f3760q;
        arrayList.size();
        ArrayList arrayList2 = iVar.f3761r;
        arrayList2.size();
        int size = arrayList2.size() + arrayList.size();
        int[] iArr = new int[size * 4];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            io.flutter.embedding.engine.renderer.a aVar = (io.flutter.embedding.engine.renderer.a) arrayList.get(i3);
            int i4 = i3 * 4;
            Rect rect = aVar.f3726a;
            iArr[i4] = rect.left;
            iArr[i4 + 1] = rect.top;
            iArr[i4 + 2] = rect.right;
            iArr[i4 + 3] = rect.bottom;
            iArr2[i3] = M.j.b(aVar.f3727b);
            iArr3[i3] = M.j.b(aVar.f3728c);
        }
        int size2 = arrayList.size() * 4;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            io.flutter.embedding.engine.renderer.a aVar2 = (io.flutter.embedding.engine.renderer.a) arrayList2.get(i5);
            int i6 = (i5 * 4) + size2;
            Rect rect2 = aVar2.f3726a;
            iArr[i6] = rect2.left;
            iArr[i6 + 1] = rect2.top;
            iArr[i6 + 2] = rect2.right;
            iArr[i6 + 3] = rect2.bottom;
            iArr2[arrayList.size() + i5] = M.j.b(aVar2.f3727b);
            iArr3[arrayList.size() + i5] = M.j.b(aVar2.f3728c);
        }
        jVar.f3762a.setViewportMetrics(iVar.f3745a, iVar.f3746b, iVar.f3747c, iVar.f3748d, iVar.e, iVar.f3749f, iVar.f3750g, iVar.f3751h, iVar.f3752i, iVar.f3753j, iVar.f3754k, iVar.f3755l, iVar.f3756m, iVar.f3757n, iVar.f3758o, iVar.f3759p, iArr, iArr2, iArr3);
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        io.flutter.view.g gVar = this.f1540u;
        if (gVar == null || !gVar.f4035c.isEnabled()) {
            return null;
        }
        return this.f1540u;
    }

    public S1.c getAttachedFlutterEngine() {
        return this.f1532m;
    }

    public b2.g getBinaryMessenger() {
        return this.f1532m.f1623c;
    }

    public h getCurrentImageSurface() {
        return this.f1527h;
    }

    public io.flutter.embedding.engine.renderer.i getViewportMetrics() {
        return this.f1542x;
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
        throw new UnsupportedOperationException("Method not decompiled: R1.o.onApplyWindowInsets(android.view.WindowInsets):android.view.WindowInsets");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        K1.c cVar;
        C0676j c0676j = C0676j.f5373f;
        int i3 = 0;
        super.onAttachedToWindow();
        try {
            C0326g c0326g = InterfaceC0327h.f3457c;
            Context context = getContext();
            c0326g.getClass();
            cVar = new K1.c(13, new C0184a(C0326g.a(context)));
        } catch (NoClassDefFoundError unused) {
            cVar = null;
        }
        this.w = cVar;
        Activity activityT = T2.a.t(getContext());
        K1.c cVar2 = this.w;
        if (cVar2 == null || activityT == null) {
            return;
        }
        this.f1523B = new m(i3, this);
        Context context2 = getContext();
        Executor executorA = Build.VERSION.SDK_INT >= 28 ? s.e.a(context2) : new W0.p(2, new Handler(context2.getMainLooper()));
        m mVar = this.f1523B;
        C0184a c0184a = (C0184a) cVar2.f970g;
        A2.i.e(executorA, "executor");
        A2.i.e(mVar, "consumer");
        C0321b c0321b = (C0321b) c0184a.f2767g;
        c0321b.getClass();
        L2.c cVar3 = new L2.c(new C0328i(c0321b, activityT, null), c0676j, -2, 1);
        P2.d dVar = I2.C.f656a;
        J2.c cVar4 = N2.o.f1266a;
        if (cVar4.n(C0063t.f725g) != null) {
            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + cVar4).toString());
        }
        L2.d dVarA = cVar3;
        if (!cVar4.equals(c0676j)) {
            dVarA = M2.l.a(cVar3, cVar4, 0, 0, 6);
        }
        C0184a c0184a2 = (C0184a) c0184a.f2768h;
        c0184a2.getClass();
        A2.i.e(dVarA, "flow");
        ReentrantLock reentrantLock = (ReentrantLock) c0184a2.f2767g;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = (LinkedHashMap) c0184a2.f2768h;
        try {
            if (linkedHashMap.get(mVar) == null) {
                InterfaceC0675i k3 = new K(executorA);
                if (k3.n(C0063t.f725g) == null) {
                    k3 = k3.d(new U(null));
                }
                C0311a c0311a = new C0311a(dVarA, mVar, null);
                InterfaceC0675i interfaceC0675iA = AbstractC0066w.a(k3, c0676j, true);
                P2.d dVar2 = I2.C.f656a;
                if (interfaceC0675iA != dVar2 && interfaceC0675iA.n(C0671e.f5372f) == null) {
                    interfaceC0675iA = interfaceC0675iA.d(dVar2);
                }
                AbstractC0045a f0Var = new f0(interfaceC0675iA, true);
                f0Var.W(1, f0Var, c0311a);
                linkedHashMap.put(mVar, f0Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Exception {
        super.onConfigurationChanged(configuration);
        if (this.f1532m != null) {
            this.f1537r.b(configuration);
            d();
            T2.a.d(getContext(), this.f1532m);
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
        throw new UnsupportedOperationException("Method not decompiled: R1.o.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        m mVar;
        K1.c cVar = this.w;
        if (cVar != null && (mVar = this.f1523B) != null) {
            C0184a c0184a = (C0184a) ((C0184a) cVar.f970g).f2768h;
            c0184a.getClass();
            ReentrantLock reentrantLock = (ReentrantLock) c0184a.f2767g;
            reentrantLock.lock();
            LinkedHashMap linkedHashMap = (LinkedHashMap) c0184a.f2768h;
            try {
                Q q3 = (Q) linkedHashMap.get(mVar);
                if (q3 != null) {
                    q3.a(null);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        this.f1523B = null;
        this.w = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (c()) {
            C0096a c0096a = this.f1539t;
            Context context = getContext();
            c0096a.getClass();
            boolean zIsFromSource = motionEvent.isFromSource(2);
            boolean z3 = motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 8;
            if (zIsFromSource && z3) {
                int iB = C0096a.b(motionEvent.getActionMasked());
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 288);
                byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                c0096a.a(motionEvent, motionEvent.getActionIndex(), iB, 0, C0096a.f1473f, byteBufferAllocateDirect, context);
                if (byteBufferAllocateDirect.position() % 288 != 0) {
                    throw new AssertionError("Packet position is not on field boundary.");
                }
                c0096a.f1474a.f3762a.dispatchPointerDataPacket(byteBufferAllocateDirect, byteBufferAllocateDirect.position());
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return !c() ? super.onHoverEvent(motionEvent) : this.f1540u.f(motionEvent, false);
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i3) {
        Rect rect;
        super.onProvideAutofillVirtualStructure(viewStructure, i3);
        io.flutter.plugin.editing.j jVar = this.f1535p;
        if (Build.VERSION.SDK_INT < 26) {
            jVar.getClass();
            return;
        }
        if (jVar.f3819g != null) {
            String str = (String) jVar.f3818f.f2112j.f512f;
            AutofillId autofillId = viewStructure.getAutofillId();
            for (int i4 = 0; i4 < jVar.f3819g.size(); i4++) {
                int iKeyAt = jVar.f3819g.keyAt(i4);
                I1.C c3 = ((C0134m) jVar.f3819g.valueAt(i4)).f2112j;
                if (c3 != null) {
                    viewStructure.addChildCount(1);
                    ViewStructure viewStructureNewChild = viewStructure.newChild(i4);
                    viewStructureNewChild.setAutofillId(autofillId, iKeyAt);
                    String[] strArr = (String[]) c3.f513g;
                    if (strArr.length > 0) {
                        viewStructureNewChild.setAutofillHints(strArr);
                    }
                    viewStructureNewChild.setAutofillType(1);
                    viewStructureNewChild.setVisibility(0);
                    String str2 = (String) c3.f515i;
                    if (str2 != null) {
                        viewStructureNewChild.setHint(str2);
                    }
                    if (str.hashCode() != iKeyAt || (rect = jVar.f3825m) == null) {
                        viewStructureNewChild.setDimens(0, 0, 0, 0, 1, 1);
                        viewStructureNewChild.setAutofillValue(AutofillValue.forText(((C0136o) c3.f514h).f2119a));
                    } else {
                        viewStructureNewChild.setDimens(rect.left, rect.top, 0, 0, rect.width(), jVar.f3825m.height());
                        viewStructureNewChild.setAutofillValue(AutofillValue.forText(jVar.f3820h));
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        io.flutter.embedding.engine.renderer.i iVar = this.f1542x;
        iVar.f3746b = i3;
        iVar.f3747c = i4;
        e();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!c()) {
            return super.onTouchEvent(motionEvent);
        }
        requestUnbufferedDispatch(motionEvent);
        this.f1539t.d(motionEvent, C0096a.f1473f);
        return true;
    }

    public void setDelegate(q qVar) {
        this.f1524C = qVar;
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        View view = this.f1528i;
        if (view instanceof j) {
            ((j) view).setVisibility(i3);
        }
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    public void setWindowInfoListenerDisplayFeatures(C0329j c0329j) {
        ?? r8 = c0329j.f3462a;
        ArrayList arrayList = new ArrayList();
        for (C0322c c0322c : r8) {
            c0322c.f3445a.c().toString();
            C0299b c0299b = c0322c.f3445a;
            int iB = c0299b.b();
            C0321b c0321b = C0321b.f3438i;
            int i3 = 2;
            int i4 = ((iB == 0 || c0299b.a() == 0) ? C0321b.f3437h : c0321b) == c0321b ? 3 : 2;
            C0321b c0321b2 = C0321b.f3439j;
            C0321b c0321b3 = c0322c.f3447c;
            if (c0321b3 != c0321b2) {
                i3 = c0321b3 == C0321b.f3440k ? 3 : 1;
            }
            arrayList.add(new io.flutter.embedding.engine.renderer.a(c0299b.c(), i4, i3));
        }
        ArrayList arrayList2 = this.f1542x.f3760q;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        e();
    }

    public o(AbstractActivityC0099d abstractActivityC0099d, l lVar) {
        super(abstractActivityC0099d, null);
        this.f1530k = new HashSet();
        this.f1533n = new HashSet();
        this.f1542x = new io.flutter.embedding.engine.renderer.i();
        this.f1543y = new C.k(10, this);
        this.f1544z = new H.a(this, new Handler(Looper.getMainLooper()), 1);
        this.f1522A = new C0100e(1, this);
        this.f1524C = new q();
        this.f1526g = lVar;
        this.f1528i = lVar;
        b();
    }
}

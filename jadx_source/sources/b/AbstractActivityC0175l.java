package b;

import F0.u;
import I1.D;
import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.A;
import androidx.lifecycle.B;
import androidx.lifecycle.InterfaceC0163b;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import c.C0185a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kz.oigroup.sapar.R;
import m.C0534c;
import m.C0535d;
import m.C0537f;
import q2.C0643b;
import r.AbstractActivityC0656e;
import r.C0657f;

/* JADX INFO: renamed from: b.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC0175l extends AbstractActivityC0656e implements B, InterfaceC0163b, U.f, InterfaceC0181r, s.h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0185a f2722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K1.c f2723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.lifecycle.m f2724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u f2725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public K1.c f2726k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public F0.m f2727l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ExecutorC0174k f2728m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final u f2729n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AtomicInteger f2730o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0170g f2731p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f2732q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArrayList f2733r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CopyOnWriteArrayList f2734s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final CopyOnWriteArrayList f2735t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList f2736u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2737v;
    public boolean w;

    /* JADX WARN: Type inference failed for: r6v0, types: [b.c] */
    public AbstractActivityC0175l() {
        C0185a c0185a = new C0185a();
        this.f2722g = c0185a;
        this.f2723h = new K1.c(new D(5, this));
        androidx.lifecycle.m mVar = new androidx.lifecycle.m(this);
        this.f2724i = mVar;
        u uVar = new u(this);
        this.f2725j = uVar;
        Object obj = null;
        this.f2727l = null;
        ExecutorC0174k executorC0174k = new ExecutorC0174k(this);
        this.f2728m = executorC0174k;
        this.f2729n = new u(executorC0174k, new z2.a() { // from class: b.c
            @Override // z2.a
            public final Object a() {
                this.f2702f.reportFullyDrawn();
                return null;
            }
        });
        this.f2730o = new AtomicInteger();
        this.f2731p = new C0170g(this);
        this.f2732q = new CopyOnWriteArrayList();
        this.f2733r = new CopyOnWriteArrayList();
        this.f2734s = new CopyOnWriteArrayList();
        this.f2735t = new CopyOnWriteArrayList();
        this.f2736u = new CopyOnWriteArrayList();
        this.f2737v = false;
        this.w = false;
        mVar.a(new C0171h(this, 0));
        mVar.a(new C0171h(this, 1));
        mVar.a(new C0171h(this, 2));
        uVar.c();
        x.a(this);
        U.e eVar = (U.e) uVar.f309c;
        U.d dVar = new U.d() { // from class: b.d
            @Override // U.d
            public final Bundle a() {
                AbstractActivityC0175l abstractActivityC0175l = this.f2703a;
                abstractActivityC0175l.getClass();
                Bundle bundle = new Bundle();
                C0170g c0170g = abstractActivityC0175l.f2731p;
                c0170g.getClass();
                HashMap map = c0170g.f2709b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(map.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(map.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(c0170g.f2711d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) c0170g.f2713g.clone());
                return bundle;
            }
        };
        C0537f c0537f = (C0537f) eVar.f1849c;
        C0534c c0534cG = c0537f.g("android:support:activity-result");
        if (c0534cG != null) {
            obj = c0534cG.f4689g;
        } else {
            C0534c c0534c = new C0534c("android:support:activity-result", dVar);
            c0537f.f4698i++;
            C0534c c0534c2 = c0537f.f4696g;
            if (c0534c2 == null) {
                c0537f.f4695f = c0534c;
                c0537f.f4696g = c0534c;
            } else {
                c0534c2.f4690h = c0534c;
                c0534c.f4691i = c0534c2;
                c0537f.f4696g = c0534c;
            }
        }
        if (((U.d) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
        C0168e c0168e = new C0168e(this);
        if (c0185a.f2785b != null) {
            c0168e.a();
        }
        c0185a.f2784a.add(c0168e);
    }

    @Override // androidx.lifecycle.InterfaceC0163b
    public final P.b a() {
        P.c cVar = new P.c(P.a.f1342b);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = (LinkedHashMap) cVar.f1343a;
        if (application != null) {
            linkedHashMap.put(A.f2541a, getApplication());
        }
        linkedHashMap.put(x.f2589a, this);
        linkedHashMap.put(x.f2590b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(x.f2591c, getIntent().getExtras());
        }
        return cVar;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        this.f2728m.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // b.InterfaceC0181r
    public final F0.m b() {
        if (this.f2727l == null) {
            C0.c cVar = new C0.c(11, this);
            F0.m mVar = new F0.m();
            mVar.f296b = cVar;
            mVar.f297c = new C0643b();
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 33) {
                mVar.e = i3 >= 34 ? C0180q.f2747a.a(new C0176m(mVar, 0), new C0176m(mVar, 1), new C0177n(mVar, 0), new C0177n(mVar, 1)) : C0178o.f2742a.a(new C0177n(mVar, 2));
            }
            this.f2727l = mVar;
            this.f2724i.a(new C0171h(this, 3));
        }
        return this.f2727l;
    }

    @Override // U.f
    public final U.e c() {
        return (U.e) this.f2725j.f309c;
    }

    @Override // androidx.lifecycle.B
    public final K1.c d() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f2726k == null) {
            C0173j c0173j = (C0173j) getLastNonConfigurationInstance();
            if (c0173j != null) {
                this.f2726k = c0173j.f2717a;
            }
            if (this.f2726k == null) {
                this.f2726k = new K1.c(29);
            }
        }
        return this.f2726k;
    }

    @Override // androidx.lifecycle.k
    public final androidx.lifecycle.m e() {
        return this.f2724i;
    }

    public final void g(j0.g gVar) {
        this.f2732q.add(gVar);
    }

    public final void h() {
        View decorView = getWindow().getDecorView();
        A2.i.e(decorView, "<this>");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        A2.i.e(decorView2, "<this>");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        A2.i.e(decorView3, "<this>");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        A2.i.e(decorView4, "<this>");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        A2.i.e(decorView5, "<this>");
        decorView5.setTag(R.id.report_drawn, this);
    }

    public final C0.d i(G0.f fVar, d.b bVar) {
        int i3;
        HashMap map;
        String str = "activity_rq#" + this.f2730o.getAndIncrement();
        C0170g c0170g = this.f2731p;
        c0170g.getClass();
        androidx.lifecycle.m mVar = this.f2724i;
        if (mVar.f2555c.compareTo(androidx.lifecycle.f.f2547i) >= 0) {
            throw new IllegalStateException("LifecycleOwner " + this + " is attempting to register while current state is " + mVar.f2555c + ". LifecycleOwners must call register before they are STARTED.");
        }
        HashMap map2 = c0170g.f2709b;
        if (((Integer) map2.get(str)) == null) {
            C2.e.f180f.getClass();
            int iNextInt = C2.e.f181g.a().nextInt(2147418112);
            while (true) {
                i3 = iNextInt + 65536;
                map = c0170g.f2708a;
                if (!map.containsKey(Integer.valueOf(i3))) {
                    break;
                }
                C2.e.f180f.getClass();
                iNextInt = C2.e.f181g.a().nextInt(2147418112);
            }
            map.put(Integer.valueOf(i3), str);
            map2.put(str, Integer.valueOf(i3));
        }
        HashMap map3 = c0170g.f2710c;
        d.e eVar = (d.e) map3.get(str);
        if (eVar == null) {
            eVar = new d.e(mVar);
        }
        d.c cVar = new d.c(c0170g, str, bVar, fVar);
        eVar.f3293a.a(cVar);
        eVar.f3294b.add(cVar);
        map3.put(str, eVar);
        return new C0.d(c0170g, str, fVar);
    }

    public final void j(A.a aVar) {
        this.f2732q.remove(aVar);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i3, int i4, Intent intent) {
        if (this.f2731p.a(i3, i4, intent)) {
            return;
        }
        super.onActivityResult(i3, i4, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        b().a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.f2732q.iterator();
        while (it.hasNext()) {
            ((A.a) it.next()).accept(configuration);
        }
    }

    @Override // r.AbstractActivityC0656e, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f2725j.d(bundle);
        C0185a c0185a = this.f2722g;
        c0185a.getClass();
        c0185a.f2785b = this;
        Iterator it = c0185a.f2784a.iterator();
        while (it.hasNext()) {
            ((C0168e) it.next()).a();
        }
        super.onCreate(bundle);
        int i3 = w.f2587g;
        androidx.lifecycle.u.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i3, Menu menu) {
        if (i3 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i3, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f2723h.f970g).iterator();
        if (!it.hasNext()) {
            return true;
        }
        ((O.i) it.next()).getClass();
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i3, MenuItem menuItem) {
        if (super.onMenuItemSelected(i3, menuItem)) {
            return true;
        }
        if (i3 != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2723h.f970g).iterator();
        if (!it.hasNext()) {
            return false;
        }
        ((O.i) it.next()).getClass();
        throw null;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3) {
        if (this.f2737v) {
            return;
        }
        Iterator it = this.f2735t.iterator();
        while (it.hasNext()) {
            ((A.a) it.next()).accept(new C0657f(z3));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.f2734s.iterator();
        while (it.hasNext()) {
            ((A.a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i3, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.f2723h.f970g).iterator();
        if (it.hasNext()) {
            ((O.i) it.next()).getClass();
            throw null;
        }
        super.onPanelClosed(i3, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3) {
        if (this.w) {
            return;
        }
        Iterator it = this.f2736u.iterator();
        while (it.hasNext()) {
            ((A.a) it.next()).accept(new r.x(z3));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i3, View view, Menu menu) {
        if (i3 != 0) {
            return true;
        }
        super.onPreparePanel(i3, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f2723h.f970g).iterator();
        if (!it.hasNext()) {
            return true;
        }
        ((O.i) it.next()).getClass();
        throw null;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        if (this.f2731p.a(i3, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i3, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C0173j c0173j;
        K1.c cVar = this.f2726k;
        if (cVar == null && (c0173j = (C0173j) getLastNonConfigurationInstance()) != null) {
            cVar = c0173j.f2717a;
        }
        if (cVar == null) {
            return null;
        }
        C0173j c0173j2 = new C0173j();
        c0173j2.f2717a = cVar;
        return c0173j2;
    }

    @Override // r.AbstractActivityC0656e, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        androidx.lifecycle.m mVar = this.f2724i;
        if (mVar != null) {
            androidx.lifecycle.f fVar = androidx.lifecycle.f.f2546h;
            mVar.d("setCurrentState");
            mVar.f(fVar);
        }
        super.onSaveInstanceState(bundle);
        u uVar = this.f2725j;
        uVar.getClass();
        A2.i.e(bundle, "outBundle");
        U.e eVar = (U.e) uVar.f309c;
        eVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) eVar.f1850d;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C0537f c0537f = (C0537f) eVar.f1849c;
        c0537f.getClass();
        C0535d c0535d = new C0535d(c0537f);
        c0537f.f4697h.put(c0535d, Boolean.FALSE);
        while (c0535d.hasNext()) {
            Map.Entry entry = (Map.Entry) c0535d.next();
            bundle2.putBundle((String) entry.getKey(), ((U.d) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
        super.onTrimMemory(i3);
        Iterator it = this.f2733r.iterator();
        while (it.hasNext()) {
            ((A.a) it.next()).accept(Integer.valueOf(i3));
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (T2.a.y()) {
                Trace.beginSection(T2.a.T("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            u uVar = this.f2729n;
            synchronized (uVar.f308b) {
                try {
                    uVar.f307a = true;
                    Iterator it = ((ArrayList) uVar.f309c).iterator();
                    while (it.hasNext()) {
                        ((z2.a) it.next()).a();
                    }
                    ((ArrayList) uVar.f309c).clear();
                } finally {
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i3) {
        h();
        this.f2728m.a(getWindow().getDecorView());
        super.setContentView(i3);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3, Configuration configuration) {
        this.f2737v = true;
        try {
            super.onMultiWindowModeChanged(z3, configuration);
            this.f2737v = false;
            for (A.a aVar : this.f2735t) {
                A2.i.e(configuration, "newConfig");
                aVar.accept(new C0657f(z3));
            }
        } catch (Throwable th) {
            this.f2737v = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3, Configuration configuration) {
        this.w = true;
        try {
            super.onPictureInPictureModeChanged(z3, configuration);
            this.w = false;
            for (A.a aVar : this.f2736u) {
                A2.i.e(configuration, "newConfig");
                aVar.accept(new r.x(z3));
            }
        } catch (Throwable th) {
            this.w = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        h();
        this.f2728m.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        this.f2728m.a(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}

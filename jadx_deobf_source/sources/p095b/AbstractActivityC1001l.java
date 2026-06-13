package p095b;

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
import androidx.lifecycle.AbstractC0984u;
import androidx.lifecycle.AbstractC0987x;
import androidx.lifecycle.C0962A;
import androidx.lifecycle.C0976m;
import androidx.lifecycle.EnumC0969f;
import androidx.lifecycle.FragmentC0986w;
import androidx.lifecycle.InterfaceC0963B;
import androidx.lifecycle.InterfaceC0965b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kz.oigroup.sapar.R;
import p000A.InterfaceC0000a;
import p003A2.AbstractC0011i;
import p009C0.C0098d;
import p009C0.RunnableC0097c;
import p011C2.AbstractC0128e;
import p021F0.C0178m;
import p021F0.C0186u;
import p024G0.C0214f;
import p033I1.RunnableC0272D;
import p040K1.C0448c;
import p053O.AbstractC0587i;
import p056P.AbstractC0602b;
import p056P.C0601a;
import p056P.C0603c;
import p074T2.AbstractC0776a;
import p075U.C0781e;
import p075U.InterfaceC0780d;
import p075U.InterfaceC0782f;
import p099c.C1044a;
import p103d.C1307c;
import p103d.C1309e;
import p103d.InterfaceC1306b;
import p125j0.C1550g;
import p135m.C1779c;
import p135m.C1780d;
import p135m.C1782f;
import p154q2.C1986b;
import p155r.AbstractActivityC2004e;
import p155r.C2005f;
import p155r.C2023x;
import p158s.InterfaceC2056h;
import p184z2.InterfaceC2188a;

/* JADX INFO: renamed from: b.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC1001l extends AbstractActivityC2004e implements InterfaceC0963B, InterfaceC0965b, InterfaceC0782f, InterfaceC1007r, InterfaceC2056h {

    /* JADX INFO: renamed from: g */
    public final C1044a f2855g;

    /* JADX INFO: renamed from: h */
    public final C0448c f2856h;

    /* JADX INFO: renamed from: i */
    public final C0976m f2857i;

    /* JADX INFO: renamed from: j */
    public final C0186u f2858j;

    /* JADX INFO: renamed from: k */
    public C0448c f2859k;

    /* JADX INFO: renamed from: l */
    public C0178m f2860l;

    /* JADX INFO: renamed from: m */
    public final ExecutorC1000k f2861m;

    /* JADX INFO: renamed from: n */
    public final C0186u f2862n;

    /* JADX INFO: renamed from: o */
    public final AtomicInteger f2863o;

    /* JADX INFO: renamed from: p */
    public final C0996g f2864p;

    /* JADX INFO: renamed from: q */
    public final CopyOnWriteArrayList f2865q;

    /* JADX INFO: renamed from: r */
    public final CopyOnWriteArrayList f2866r;

    /* JADX INFO: renamed from: s */
    public final CopyOnWriteArrayList f2867s;

    /* JADX INFO: renamed from: t */
    public final CopyOnWriteArrayList f2868t;

    /* JADX INFO: renamed from: u */
    public final CopyOnWriteArrayList f2869u;

    /* JADX INFO: renamed from: v */
    public boolean f2870v;

    /* JADX INFO: renamed from: w */
    public boolean f2871w;

    /* JADX WARN: Type inference failed for: r6v0, types: [b.c] */
    public AbstractActivityC1001l() {
        C1044a c1044a = new C1044a();
        this.f2855g = c1044a;
        this.f2856h = new C0448c(new RunnableC0272D(5, this));
        C0976m c0976m = new C0976m(this);
        this.f2857i = c0976m;
        C0186u c0186u = new C0186u(this);
        this.f2858j = c0186u;
        Object obj = null;
        this.f2860l = null;
        ExecutorC1000k executorC1000k = new ExecutorC1000k(this);
        this.f2861m = executorC1000k;
        this.f2862n = new C0186u(executorC1000k, new InterfaceC2188a() { // from class: b.c
            @Override // p184z2.InterfaceC2188a
            /* JADX INFO: renamed from: a */
            public final Object mo901a() {
                this.f2834f.reportFullyDrawn();
                return null;
            }
        });
        this.f2863o = new AtomicInteger();
        this.f2864p = new C0996g(this);
        this.f2865q = new CopyOnWriteArrayList();
        this.f2866r = new CopyOnWriteArrayList();
        this.f2867s = new CopyOnWriteArrayList();
        this.f2868t = new CopyOnWriteArrayList();
        this.f2869u = new CopyOnWriteArrayList();
        this.f2870v = false;
        this.f2871w = false;
        c0976m.mo2117a(new C0997h(this, 0));
        c0976m.mo2117a(new C0997h(this, 1));
        c0976m.mo2117a(new C0997h(this, 2));
        c0186u.m573c();
        AbstractC0987x.m2136a(this);
        C0781e c0781e = (C0781e) c0186u.f331c;
        InterfaceC0780d interfaceC0780d = new InterfaceC0780d() { // from class: b.d
            @Override // p075U.InterfaceC0780d
            /* JADX INFO: renamed from: a */
            public final Bundle mo1461a() {
                AbstractActivityC1001l abstractActivityC1001l = this.f2835a;
                abstractActivityC1001l.getClass();
                Bundle bundle = new Bundle();
                C0996g c0996g = abstractActivityC1001l.f2864p;
                c0996g.getClass();
                HashMap map = c0996g.f2841b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(map.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(map.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(c0996g.f2843d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) c0996g.f2846g.clone());
                return bundle;
            }
        };
        C1782f c1782f = (C1782f) c0781e.f1935c;
        C1779c c1779cMo3669g = c1782f.mo3669g("android:support:activity-result");
        if (c1779cMo3669g != null) {
            obj = c1779cMo3669g.f4906g;
        } else {
            C1779c c1779c = new C1779c("android:support:activity-result", interfaceC0780d);
            c1782f.f4915i++;
            C1779c c1779c2 = c1782f.f4913g;
            if (c1779c2 == null) {
                c1782f.f4912f = c1779c;
                c1782f.f4913g = c1779c;
            } else {
                c1779c2.f4907h = c1779c;
                c1779c.f4908i = c1779c2;
                c1782f.f4913g = c1779c;
            }
        }
        if (((InterfaceC0780d) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
        C0994e c0994e = new C0994e(this);
        if (c1044a.f2920b != null) {
            c0994e.m2182a();
        }
        c1044a.f2919a.add(c0994e);
    }

    @Override // androidx.lifecycle.InterfaceC0965b
    /* JADX INFO: renamed from: a */
    public final AbstractC0602b mo1119a() {
        C0603c c0603c = new C0603c(C0601a.f1396b);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = (LinkedHashMap) c0603c.f1397a;
        if (application != null) {
            linkedHashMap.put(C0962A.f2666a, getApplication());
        }
        linkedHashMap.put(AbstractC0987x.f2716a, this);
        linkedHashMap.put(AbstractC0987x.f2717b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(AbstractC0987x.f2718c, getIntent().getExtras());
        }
        return c0603c;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m2190h();
        this.f2861m.m2186a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // p095b.InterfaceC1007r
    /* JADX INFO: renamed from: b */
    public final C0178m mo2188b() {
        if (this.f2860l == null) {
            RunnableC0097c runnableC0097c = new RunnableC0097c(11, this);
            C0178m c0178m = new C0178m();
            c0178m.f317b = runnableC0097c;
            c0178m.f318c = new C1986b();
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 33) {
                c0178m.f320e = i3 >= 34 ? C1006q.f2881a.m2196a(new C1002m(c0178m, 0), new C1002m(c0178m, 1), new C1003n(c0178m, 0), new C1003n(c0178m, 1)) : C1004o.f2876a.m2193a(new C1003n(c0178m, 2));
            }
            this.f2860l = c0178m;
            this.f2857i.mo2117a(new C0997h(this, 3));
        }
        return this.f2860l;
    }

    @Override // p075U.InterfaceC0782f
    /* JADX INFO: renamed from: c */
    public final C0781e mo1120c() {
        return (C0781e) this.f2858j.f331c;
    }

    @Override // androidx.lifecycle.InterfaceC0963B
    /* JADX INFO: renamed from: d */
    public final C0448c mo1121d() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.f2859k == null) {
            C0999j c0999j = (C0999j) getLastNonConfigurationInstance();
            if (c0999j != null) {
                this.f2859k = c0999j.f2850a;
            }
            if (this.f2859k == null) {
                this.f2859k = new C0448c(29);
            }
        }
        return this.f2859k;
    }

    @Override // androidx.lifecycle.InterfaceC0974k
    /* JADX INFO: renamed from: e */
    public final C0976m mo1122e() {
        return this.f2857i;
    }

    /* JADX INFO: renamed from: g */
    public final void m2189g(C1550g c1550g) {
        this.f2865q.add(c1550g);
    }

    /* JADX INFO: renamed from: h */
    public final void m2190h() {
        View decorView = getWindow().getDecorView();
        AbstractC0011i.m26e(decorView, "<this>");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        AbstractC0011i.m26e(decorView2, "<this>");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        AbstractC0011i.m26e(decorView3, "<this>");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        AbstractC0011i.m26e(decorView4, "<this>");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        AbstractC0011i.m26e(decorView5, "<this>");
        decorView5.setTag(R.id.report_drawn, this);
    }

    /* JADX INFO: renamed from: i */
    public final C0098d m2191i(C0214f c0214f, InterfaceC1306b interfaceC1306b) {
        int i3;
        HashMap map;
        String str = "activity_rq#" + this.f2863o.getAndIncrement();
        C0996g c0996g = this.f2864p;
        c0996g.getClass();
        C0976m c0976m = this.f2857i;
        if (c0976m.f2680c.compareTo(EnumC0969f.f2672i) >= 0) {
            throw new IllegalStateException("LifecycleOwner " + this + " is attempting to register while current state is " + c0976m.f2680c + ". LifecycleOwners must call register before they are STARTED.");
        }
        HashMap map2 = c0996g.f2841b;
        if (((Integer) map2.get(str)) == null) {
            AbstractC0128e.f192f.getClass();
            int iNextInt = AbstractC0128e.f193g.mo478a().nextInt(2147418112);
            while (true) {
                i3 = iNextInt + 65536;
                map = c0996g.f2840a;
                if (!map.containsKey(Integer.valueOf(i3))) {
                    break;
                }
                AbstractC0128e.f192f.getClass();
                iNextInt = AbstractC0128e.f193g.mo478a().nextInt(2147418112);
            }
            map.put(Integer.valueOf(i3), str);
            map2.put(str, Integer.valueOf(i3));
        }
        HashMap map3 = c0996g.f2842c;
        C1309e c1309e = (C1309e) map3.get(str);
        if (c1309e == null) {
            c1309e = new C1309e(c0976m);
        }
        C1307c c1307c = new C1307c(c0996g, str, interfaceC1306b, c0214f);
        c1309e.f3442a.mo2117a(c1307c);
        c1309e.f3443b.add(c1307c);
        map3.put(str, c1309e);
        return new C0098d(c0996g, str, c0214f);
    }

    /* JADX INFO: renamed from: j */
    public final void m2192j(InterfaceC0000a interfaceC0000a) {
        this.f2865q.remove(interfaceC0000a);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i3, int i4, Intent intent) {
        if (this.f2864p.m2183a(i3, i4, intent)) {
            return;
        }
        super.onActivityResult(i3, i4, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        mo2188b().m561a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.f2865q.iterator();
        while (it.hasNext()) {
            ((InterfaceC0000a) it.next()).accept(configuration);
        }
    }

    @Override // p155r.AbstractActivityC2004e, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f2858j.m574d(bundle);
        C1044a c1044a = this.f2855g;
        c1044a.getClass();
        c1044a.f2920b = this;
        Iterator it = c1044a.f2919a.iterator();
        while (it.hasNext()) {
            ((C0994e) it.next()).m2182a();
        }
        super.onCreate(bundle);
        int i3 = FragmentC0986w.f2714g;
        AbstractC0984u.m2134b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i3, Menu menu) {
        if (i3 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i3, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f2856h.f1015g).iterator();
        if (!it.hasNext()) {
            return true;
        }
        ((AbstractC0587i) it.next()).getClass();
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
        Iterator it = ((CopyOnWriteArrayList) this.f2856h.f1015g).iterator();
        if (!it.hasNext()) {
            return false;
        }
        ((AbstractC0587i) it.next()).getClass();
        throw null;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3) {
        if (this.f2870v) {
            return;
        }
        Iterator it = this.f2868t.iterator();
        while (it.hasNext()) {
            ((InterfaceC0000a) it.next()).accept(new C2005f(z3));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.f2867s.iterator();
        while (it.hasNext()) {
            ((InterfaceC0000a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i3, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.f2856h.f1015g).iterator();
        if (it.hasNext()) {
            ((AbstractC0587i) it.next()).getClass();
            throw null;
        }
        super.onPanelClosed(i3, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3) {
        if (this.f2871w) {
            return;
        }
        Iterator it = this.f2869u.iterator();
        while (it.hasNext()) {
            ((InterfaceC0000a) it.next()).accept(new C2023x(z3));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i3, View view, Menu menu) {
        if (i3 != 0) {
            return true;
        }
        super.onPreparePanel(i3, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f2856h.f1015g).iterator();
        if (!it.hasNext()) {
            return true;
        }
        ((AbstractC0587i) it.next()).getClass();
        throw null;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        if (this.f2864p.m2183a(i3, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i3, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C0999j c0999j;
        C0448c c0448c = this.f2859k;
        if (c0448c == null && (c0999j = (C0999j) getLastNonConfigurationInstance()) != null) {
            c0448c = c0999j.f2850a;
        }
        if (c0448c == null) {
            return null;
        }
        C0999j c0999j2 = new C0999j();
        c0999j2.f2850a = c0448c;
        return c0999j2;
    }

    @Override // p155r.AbstractActivityC2004e, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C0976m c0976m = this.f2857i;
        if (c0976m != null) {
            EnumC0969f enumC0969f = EnumC0969f.f2671h;
            c0976m.m2121d("setCurrentState");
            c0976m.m2123f(enumC0969f);
        }
        super.onSaveInstanceState(bundle);
        C0186u c0186u = this.f2858j;
        c0186u.getClass();
        AbstractC0011i.m26e(bundle, "outBundle");
        C0781e c0781e = (C0781e) c0186u.f331c;
        c0781e.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) c0781e.f1936d;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C1782f c1782f = (C1782f) c0781e.f1935c;
        c1782f.getClass();
        C1780d c1780d = new C1780d(c1782f);
        c1782f.f4914h.put(c1780d, Boolean.FALSE);
        while (c1780d.hasNext()) {
            Map.Entry entry = (Map.Entry) c1780d.next();
            bundle2.putBundle((String) entry.getKey(), ((InterfaceC0780d) entry.getValue()).mo1461a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
        super.onTrimMemory(i3);
        Iterator it = this.f2866r.iterator();
        while (it.hasNext()) {
            ((InterfaceC0000a) it.next()).accept(Integer.valueOf(i3));
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (AbstractC0776a.m1458y()) {
                Trace.beginSection(AbstractC0776a.m1424T("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            C0186u c0186u = this.f2862n;
            synchronized (c0186u.f330b) {
                try {
                    c0186u.f329a = true;
                    Iterator it = ((ArrayList) c0186u.f331c).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC2188a) it.next()).mo901a();
                    }
                    ((ArrayList) c0186u.f331c).clear();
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
        m2190h();
        this.f2861m.m2186a(getWindow().getDecorView());
        super.setContentView(i3);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3, Configuration configuration) {
        this.f2870v = true;
        try {
            super.onMultiWindowModeChanged(z3, configuration);
            this.f2870v = false;
            for (InterfaceC0000a interfaceC0000a : this.f2868t) {
                AbstractC0011i.m26e(configuration, "newConfig");
                interfaceC0000a.accept(new C2005f(z3));
            }
        } catch (Throwable th) {
            this.f2870v = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3, Configuration configuration) {
        this.f2871w = true;
        try {
            super.onPictureInPictureModeChanged(z3, configuration);
            this.f2871w = false;
            for (InterfaceC0000a interfaceC0000a : this.f2869u) {
                AbstractC0011i.m26e(configuration, "newConfig");
                interfaceC0000a.accept(new C2023x(z3));
            }
        } catch (Throwable th) {
            this.f2871w = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m2190h();
        this.f2861m.m2186a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m2190h();
        this.f2861m.m2186a(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}

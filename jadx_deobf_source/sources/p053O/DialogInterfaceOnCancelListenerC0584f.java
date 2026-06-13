package p053O;

import android.content.ComponentCallbacks;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.util.Log;
import android.view.ContextMenu;
import android.view.View;
import androidx.lifecycle.AbstractC0987x;
import androidx.lifecycle.C0976m;
import androidx.lifecycle.C0979p;
import androidx.lifecycle.EnumC0969f;
import androidx.lifecycle.InterfaceC0963B;
import androidx.lifecycle.InterfaceC0965b;
import androidx.lifecycle.InterfaceC0974k;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import p003A2.AbstractC0010h;
import p008C.C0087k;
import p009C0.C0098d;
import p021F0.C0186u;
import p040K1.C0448c;
import p056P.AbstractC0602b;
import p075U.C0781e;
import p075U.InterfaceC0782f;

/* JADX INFO: renamed from: O.f */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC0584f implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC0974k, InterfaceC0963B, InterfaceC0965b, InterfaceC0782f {

    /* JADX INFO: renamed from: u */
    public static final Object f1346u = new Object();

    /* JADX INFO: renamed from: f */
    public final int f1347f = -1;

    /* JADX INFO: renamed from: g */
    public final String f1348g = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: h */
    public final C0589k f1349h = new C0589k();

    /* JADX INFO: renamed from: i */
    public final boolean f1350i = true;

    /* JADX INFO: renamed from: j */
    public C0098d f1351j;

    /* JADX INFO: renamed from: k */
    public final EnumC0969f f1352k;

    /* JADX INFO: renamed from: l */
    public C0976m f1353l;

    /* JADX INFO: renamed from: m */
    public C0186u f1354m;

    /* JADX INFO: renamed from: n */
    public final ArrayList f1355n;

    /* JADX INFO: renamed from: o */
    public final C0087k f1356o;

    /* JADX INFO: renamed from: p */
    public final DialogInterfaceOnDismissListenerC0583e f1357p;

    /* JADX INFO: renamed from: q */
    public final boolean f1358q;

    /* JADX INFO: renamed from: r */
    public int f1359r;

    /* JADX INFO: renamed from: s */
    public boolean f1360s;

    /* JADX INFO: renamed from: t */
    public boolean f1361t;

    public DialogInterfaceOnCancelListenerC0584f() {
        new RunnableC0581c(this, 1);
        this.f1352k = EnumC0969f.f2673j;
        new C0979p();
        new AtomicInteger();
        this.f1355n = new ArrayList();
        this.f1356o = new C0087k(9, this);
        this.f1353l = new C0976m(this);
        this.f1354m = new C0186u(this);
        ArrayList arrayList = this.f1355n;
        C0087k c0087k = this.f1356o;
        if (!arrayList.contains(c0087k)) {
            if (this.f1347f >= 0) {
                DialogInterfaceOnCancelListenerC0584f dialogInterfaceOnCancelListenerC0584f = (DialogInterfaceOnCancelListenerC0584f) c0087k.f107g;
                dialogInterfaceOnCancelListenerC0584f.f1354m.m573c();
                AbstractC0987x.m2136a(dialogInterfaceOnCancelListenerC0584f);
                dialogInterfaceOnCancelListenerC0584f.f1354m.m574d(null);
            } else {
                arrayList.add(c0087k);
            }
        }
        new RunnableC0581c(this, 0);
        new DialogInterfaceOnCancelListenerC0582d(this);
        this.f1357p = new DialogInterfaceOnDismissListenerC0583e(this);
        this.f1358q = true;
        this.f1359r = -1;
        new C0448c(10, this);
    }

    @Override // androidx.lifecycle.InterfaceC0965b
    /* JADX INFO: renamed from: a */
    public final AbstractC0602b mo1119a() {
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @Override // p075U.InterfaceC0782f
    /* JADX INFO: renamed from: c */
    public final C0781e mo1120c() {
        return (C0781e) this.f1354m.f331c;
    }

    @Override // androidx.lifecycle.InterfaceC0963B
    /* JADX INFO: renamed from: d */
    public final C0448c mo1121d() {
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // androidx.lifecycle.InterfaceC0974k
    /* JADX INFO: renamed from: e */
    public final C0976m mo1122e() {
        return this.f1353l;
    }

    /* JADX INFO: renamed from: f */
    public final C0589k m1123f() {
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.f1360s) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.f1361t) {
            return;
        }
        this.f1361t = true;
        this.f1360s = true;
        if (this.f1359r >= 0) {
            C0589k c0589kM1123f = m1123f();
            int i3 = this.f1359r;
            if (i3 < 0) {
                throw new IllegalArgumentException(AbstractC0010h.m15j("Bad id: ", i3));
            }
            synchronized (c0589kM1123f.f1366a) {
            }
            this.f1359r = -1;
            return;
        }
        C0579a c0579a = new C0579a(m1123f());
        C0591m c0591m = new C0591m();
        c0591m.f1374a = 3;
        c0591m.f1375b = this;
        c0579a.f1335a.add(c0591m);
        c0591m.f1376c = 0;
        c0591m.f1377d = 0;
        c0591m.f1378e = 0;
        c0591m.f1379f = 0;
        c0579a.m1117a(true);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f1348g);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}

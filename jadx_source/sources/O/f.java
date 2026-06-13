package O;

import F0.u;
import android.content.ComponentCallbacks;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.util.Log;
import android.view.ContextMenu;
import android.view.View;
import androidx.lifecycle.B;
import androidx.lifecycle.InterfaceC0163b;
import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class f implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.k, B, InterfaceC0163b, U.f {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Object f1294u = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1295f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f1296g = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f1297h = new k();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1298i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0.d f1299j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.f f1300k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.lifecycle.m f1301l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public u f1302m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f1303n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C.k f1304o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e f1305p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f1306q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1307r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1308s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1309t;

    public f() {
        new c(this, 1);
        this.f1300k = androidx.lifecycle.f.f2548j;
        new androidx.lifecycle.p();
        new AtomicInteger();
        this.f1303n = new ArrayList();
        this.f1304o = new C.k(9, this);
        this.f1301l = new androidx.lifecycle.m(this);
        this.f1302m = new u(this);
        ArrayList arrayList = this.f1303n;
        C.k kVar = this.f1304o;
        if (!arrayList.contains(kVar)) {
            if (this.f1295f >= 0) {
                f fVar = (f) kVar.f99g;
                fVar.f1302m.c();
                x.a(fVar);
                fVar.f1302m.d(null);
            } else {
                arrayList.add(kVar);
            }
        }
        new c(this, 0);
        new d(this);
        this.f1305p = new e(this);
        this.f1306q = true;
        this.f1307r = -1;
        new K1.c(10, this);
    }

    @Override // androidx.lifecycle.InterfaceC0163b
    public final P.b a() {
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @Override // U.f
    public final U.e c() {
        return (U.e) this.f1302m.f309c;
    }

    @Override // androidx.lifecycle.B
    public final K1.c d() {
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // androidx.lifecycle.k
    public final androidx.lifecycle.m e() {
        return this.f1301l;
    }

    public final k f() {
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.f1308s) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.f1309t) {
            return;
        }
        this.f1309t = true;
        this.f1308s = true;
        if (this.f1307r >= 0) {
            k kVarF = f();
            int i3 = this.f1307r;
            if (i3 < 0) {
                throw new IllegalArgumentException(A2.h.j("Bad id: ", i3));
            }
            synchronized (kVarF.f1314a) {
            }
            this.f1307r = -1;
            return;
        }
        a aVar = new a(f());
        m mVar = new m();
        mVar.f1321a = 3;
        mVar.f1322b = this;
        aVar.f1283a.add(mVar);
        mVar.f1323c = 0;
        mVar.f1324d = 0;
        mVar.e = 0;
        mVar.f1325f = 0;
        aVar.a(true);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f1296g);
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

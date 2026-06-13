package e2;

import I1.C;
import M1.c;
import R1.AbstractActivityC0099d;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import e1.n;
import java.util.HashMap;
import java.util.HashSet;
import z1.g;

/* JADX INFO: renamed from: e2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0317a implements X1.a, Y1.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PackageManager f3368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n f3369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashMap f3370h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f3371i = new HashMap();

    public C0317a(g gVar) {
        this.f3368f = (PackageManager) gVar.f5612g;
        gVar.f5613h = this;
    }

    public final void a(String str, String str2, boolean z3, c cVar) {
        if (this.f3369g == null) {
            cVar.a("error", "Plugin not bound to an Activity", null);
            return;
        }
        HashMap map = this.f3370h;
        if (map == null) {
            cVar.a("error", "Can not process text actions before calling queryTextActions", null);
            return;
        }
        ResolveInfo resolveInfo = (ResolveInfo) map.get(str);
        if (resolveInfo == null) {
            cVar.a("error", "Text processing activity not found", null);
            return;
        }
        int iHashCode = cVar.hashCode();
        this.f3371i.put(Integer.valueOf(iHashCode), cVar);
        Intent intent = new Intent();
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent.setClassName(activityInfo.packageName, activityInfo.name);
        intent.setAction("android.intent.action.PROCESS_TEXT");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.PROCESS_TEXT", str2);
        intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z3);
        ((AbstractActivityC0099d) this.f3369g.f3353a).startActivityForResult(intent, iHashCode);
    }

    @Override // Y1.a
    public final void b() {
        ((HashSet) this.f3369g.f3355c).remove(this);
        this.f3369g = null;
    }

    @Override // Y1.a
    public final void c() {
        ((HashSet) this.f3369g.f3355c).remove(this);
        this.f3369g = null;
    }

    @Override // Y1.a
    public final void e(n nVar) {
        this.f3369g = nVar;
        ((HashSet) nVar.f3355c).add(this);
    }

    @Override // Y1.a
    public final void f(n nVar) {
        this.f3369g = nVar;
        ((HashSet) nVar.f3355c).add(this);
    }

    public final HashMap h() {
        HashMap map = this.f3370h;
        PackageManager packageManager = this.f3368f;
        if (map == null) {
            this.f3370h = new HashMap();
            int i3 = Build.VERSION.SDK_INT;
            Intent type = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
            for (ResolveInfo resolveInfo : i3 >= 33 ? packageManager.queryIntentActivities(type, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(type, 0)) {
                String str = resolveInfo.activityInfo.name;
                resolveInfo.loadLabel(packageManager).toString();
                this.f3370h.put(str, resolveInfo);
            }
        }
        HashMap map2 = new HashMap();
        for (String str2 : this.f3370h.keySet()) {
            map2.put(str2, ((ResolveInfo) this.f3370h.get(str2)).loadLabel(packageManager).toString());
        }
        return map2;
    }

    @Override // X1.a
    public final void d(C c3) {
    }

    @Override // X1.a
    public final void g(C c3) {
    }
}

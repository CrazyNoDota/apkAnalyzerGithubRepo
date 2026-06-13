package p109e2;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.util.HashMap;
import java.util.HashSet;
import p033I1.C0271C;
import p047M1.C0515c;
import p066R1.AbstractActivityC0657d;
import p085X1.InterfaceC0833a;
import p088Y1.InterfaceC0863a;
import p108e1.C1338n;
import p183z1.C2186g;

/* JADX INFO: renamed from: e2.a */
/* JADX INFO: loaded from: classes.dex */
public class C1344a implements InterfaceC0833a, InterfaceC0863a {

    /* JADX INFO: renamed from: f */
    public final PackageManager f3518f;

    /* JADX INFO: renamed from: g */
    public C1338n f3519g;

    /* JADX INFO: renamed from: h */
    public HashMap f3520h;

    /* JADX INFO: renamed from: i */
    public final HashMap f3521i = new HashMap();

    public C1344a(C2186g c2186g) {
        this.f3518f = (PackageManager) c2186g.f5876g;
        c2186g.f5877h = this;
    }

    /* JADX INFO: renamed from: a */
    public final void m3028a(String str, String str2, boolean z3, C0515c c0515c) {
        if (this.f3519g == null) {
            c0515c.mo1060a("error", "Plugin not bound to an Activity", null);
            return;
        }
        HashMap map = this.f3520h;
        if (map == null) {
            c0515c.mo1060a("error", "Can not process text actions before calling queryTextActions", null);
            return;
        }
        ResolveInfo resolveInfo = (ResolveInfo) map.get(str);
        if (resolveInfo == null) {
            c0515c.mo1060a("error", "Text processing activity not found", null);
            return;
        }
        int iHashCode = c0515c.hashCode();
        this.f3521i.put(Integer.valueOf(iHashCode), c0515c);
        Intent intent = new Intent();
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent.setClassName(activityInfo.packageName, activityInfo.name);
        intent.setAction("android.intent.action.PROCESS_TEXT");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.PROCESS_TEXT", str2);
        intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z3);
        ((AbstractActivityC0657d) this.f3519g.f3502a).startActivityForResult(intent, iHashCode);
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: b */
    public final void mo1140b() {
        ((HashSet) this.f3519g.f3504c).remove(this);
        this.f3519g = null;
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: c */
    public final void mo1141c() {
        ((HashSet) this.f3519g.f3504c).remove(this);
        this.f3519g = null;
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: e */
    public final void mo1142e(C1338n c1338n) {
        this.f3519g = c1338n;
        ((HashSet) c1338n.f3504c).add(this);
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: f */
    public final void mo1143f(C1338n c1338n) {
        this.f3519g = c1338n;
        ((HashSet) c1338n.f3504c).add(this);
    }

    /* JADX INFO: renamed from: h */
    public final HashMap m3029h() {
        HashMap map = this.f3520h;
        PackageManager packageManager = this.f3518f;
        if (map == null) {
            this.f3520h = new HashMap();
            int i3 = Build.VERSION.SDK_INT;
            Intent type = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
            for (ResolveInfo resolveInfo : i3 >= 33 ? packageManager.queryIntentActivities(type, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(type, 0)) {
                String str = resolveInfo.activityInfo.name;
                resolveInfo.loadLabel(packageManager).toString();
                this.f3520h.put(str, resolveInfo);
            }
        }
        HashMap map2 = new HashMap();
        for (String str2 : this.f3520h.keySet()) {
            map2.put(str2, ((ResolveInfo) this.f3520h.get(str2)).loadLabel(packageManager).toString());
        }
        return map2;
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: d */
    public final void mo1064d(C0271C c0271c) {
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: g */
    public final void mo1065g(C0271C c0271c) {
    }
}

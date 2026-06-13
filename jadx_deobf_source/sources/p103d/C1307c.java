package p103d;

import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.EnumC0968e;
import androidx.lifecycle.InterfaceC0973j;
import androidx.lifecycle.InterfaceC0974k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p024G0.C0214f;
import p095b.C0996g;

/* JADX INFO: renamed from: d.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1307c implements InterfaceC0973j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f3437a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC1306b f3438b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0214f f3439c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0996g f3440d;

    public C1307c(C0996g c0996g, String str, InterfaceC1306b interfaceC1306b, C0214f c0214f) {
        this.f3440d = c0996g;
        this.f3437a = str;
        this.f3438b = interfaceC1306b;
        this.f3439c = c0214f;
    }

    @Override // androidx.lifecycle.InterfaceC0973j
    /* JADX INFO: renamed from: a */
    public final void mo1460a(InterfaceC0974k interfaceC0974k, EnumC0968e enumC0968e) {
        Integer num;
        boolean zEquals = EnumC0968e.ON_START.equals(enumC0968e);
        String str = this.f3437a;
        C0996g c0996g = this.f3440d;
        if (zEquals) {
            HashMap map = c0996g.f2844e;
            InterfaceC1306b interfaceC1306b = this.f3438b;
            map.put(str, new C1308d(this.f3439c, interfaceC1306b));
            HashMap map2 = c0996g.f2845f;
            if (map2.containsKey(str)) {
                Object obj = map2.get(str);
                map2.remove(str);
                interfaceC1306b.mo2204h(obj);
            }
            Bundle bundle = c0996g.f2846g;
            C1305a c1305a = (C1305a) bundle.getParcelable(str);
            if (c1305a != null) {
                bundle.remove(str);
                interfaceC1306b.mo2204h(new C1305a(c1305a.f3435a, c1305a.f3436b));
                return;
            }
            return;
        }
        if (EnumC0968e.ON_STOP.equals(enumC0968e)) {
            c0996g.f2844e.remove(str);
            return;
        }
        if (EnumC0968e.ON_DESTROY.equals(enumC0968e)) {
            if (!c0996g.f2843d.contains(str) && (num = (Integer) c0996g.f2841b.remove(str)) != null) {
                c0996g.f2840a.remove(num);
            }
            c0996g.f2844e.remove(str);
            HashMap map3 = c0996g.f2845f;
            if (map3.containsKey(str)) {
                Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + map3.get(str));
                map3.remove(str);
            }
            Bundle bundle2 = c0996g.f2846g;
            if (bundle2.containsKey(str)) {
                Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + bundle2.getParcelable(str));
                bundle2.remove(str);
            }
            HashMap map4 = c0996g.f2842c;
            C1309e c1309e = (C1309e) map4.get(str);
            if (c1309e != null) {
                ArrayList arrayList = c1309e.f3443b;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c1309e.f3442a.mo2118b((InterfaceC0973j) it.next());
                }
                arrayList.clear();
                map4.remove(str);
            }
        }
    }
}

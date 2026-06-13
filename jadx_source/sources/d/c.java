package d;

import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.j;
import androidx.lifecycle.k;
import b.C0170g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f3288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f3289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G0.f f3290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0170g f3291d;

    public c(C0170g c0170g, String str, b bVar, G0.f fVar) {
        this.f3291d = c0170g;
        this.f3288a = str;
        this.f3289b = bVar;
        this.f3290c = fVar;
    }

    @Override // androidx.lifecycle.j
    public final void a(k kVar, androidx.lifecycle.e eVar) {
        Integer num;
        boolean zEquals = androidx.lifecycle.e.ON_START.equals(eVar);
        String str = this.f3288a;
        C0170g c0170g = this.f3291d;
        if (zEquals) {
            HashMap map = c0170g.e;
            b bVar = this.f3289b;
            map.put(str, new d(this.f3290c, bVar));
            HashMap map2 = c0170g.f2712f;
            if (map2.containsKey(str)) {
                Object obj = map2.get(str);
                map2.remove(str);
                bVar.h(obj);
            }
            Bundle bundle = c0170g.f2713g;
            C0297a c0297a = (C0297a) bundle.getParcelable(str);
            if (c0297a != null) {
                bundle.remove(str);
                bVar.h(new C0297a(c0297a.f3286a, c0297a.f3287b));
                return;
            }
            return;
        }
        if (androidx.lifecycle.e.ON_STOP.equals(eVar)) {
            c0170g.e.remove(str);
            return;
        }
        if (androidx.lifecycle.e.ON_DESTROY.equals(eVar)) {
            if (!c0170g.f2711d.contains(str) && (num = (Integer) c0170g.f2709b.remove(str)) != null) {
                c0170g.f2708a.remove(num);
            }
            c0170g.e.remove(str);
            HashMap map3 = c0170g.f2712f;
            if (map3.containsKey(str)) {
                Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + map3.get(str));
                map3.remove(str);
            }
            Bundle bundle2 = c0170g.f2713g;
            if (bundle2.containsKey(str)) {
                Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + bundle2.getParcelable(str));
                bundle2.remove(str);
            }
            HashMap map4 = c0170g.f2710c;
            e eVar2 = (e) map4.get(str);
            if (eVar2 != null) {
                ArrayList arrayList = eVar2.f3294b;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    eVar2.f3293a.b((j) it.next());
                }
                arrayList.clear();
                map4.remove(str);
            }
        }
    }
}

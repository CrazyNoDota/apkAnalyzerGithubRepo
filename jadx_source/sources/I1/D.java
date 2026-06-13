package I1;

import android.content.SharedPreferences;
import android.util.Log;
import b.AbstractActivityC0175l;
import b.ExecutorC0174k;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import m2.C0560F;
import m2.C0576c;
import m2.C0577d;
import m2.C0580g;
import m2.C0583j;
import x0.C0726k;
import x1.C0727a;
import y0.C0736h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f517g;

    public /* synthetic */ D(int i3, Object obj) {
        this.f516f = i3;
        this.f517g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f516f) {
            case 0:
                E e = (E) this.f517g;
                synchronized (((ArrayDeque) e.f522j)) {
                    SharedPreferences.Editor editorEdit = ((SharedPreferences) e.f519g).edit();
                    String str = (String) e.f520h;
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) e.f522j).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append((String) e.f521i);
                    }
                    editorEdit.putString(str, sb.toString()).commit();
                    break;
                }
                return;
            case 1:
                StringBuilder sb2 = new StringBuilder("Service took too long to process intent: ");
                S s3 = (S) this.f517g;
                sb2.append(s3.f569a.getAction());
                sb2.append(" finishing.");
                Log.w("FirebaseMessaging", sb2.toString());
                s3.f570b.d(null);
                return;
            case 2:
                ((M1.c) this.f517g).c();
                return;
            case 3:
                ((V1.e) ((V1.c) this.f517g).f1887c).e.prefetchDefaultFontManager();
                return;
            case 4:
                androidx.lifecycle.t tVar = (androidx.lifecycle.t) this.f517g;
                A2.i.e(tVar, "this$0");
                int i3 = tVar.f2580g;
                androidx.lifecycle.m mVar = tVar.f2584k;
                if (i3 == 0) {
                    tVar.f2581h = true;
                    mVar.e(androidx.lifecycle.e.ON_PAUSE);
                }
                if (tVar.f2579f == 0 && tVar.f2581h) {
                    mVar.e(androidx.lifecycle.e.ON_STOP);
                    tVar.f2582i = true;
                    return;
                }
                return;
            case 5:
                ((AbstractActivityC0175l) this.f517g).invalidateOptionsMenu();
                return;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                ExecutorC0174k executorC0174k = (ExecutorC0174k) this.f517g;
                Runnable runnable = executorC0174k.f2719g;
                if (runnable != null) {
                    runnable.run();
                    executorC0174k.f2719g = null;
                    return;
                }
                return;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                ((io.flutter.plugin.platform.q) this.f517g).g(false);
                return;
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                C0577d c0577d = (C0577d) this.f517g;
                A2.i.e(c0577d, "this$0");
                if (c0577d.f4969j) {
                    return;
                }
                while (true) {
                    C0576c c0576c = (C0576c) c0577d.e.poll();
                    if (c0576c == null) {
                        c0577d.f4966g.postDelayed(c0577d.f4967h, c0577d.f4970k);
                        return;
                    }
                    HashMap map = c0577d.f4965f;
                    if (map instanceof B2.a) {
                        A2.t.c(map, "kotlin.collections.MutableMap");
                        throw null;
                    }
                    Long l3 = (Long) map.remove(c0576c);
                    if (l3 != null) {
                        c0577d.f4963c.remove(l3);
                        c0577d.f4964d.remove(l3);
                        long jLongValue = l3.longValue();
                        b0.n nVar = c0577d.f4961a;
                        C0583j c0583j = new C0583j(jLongValue);
                        C0580g c0580g = (C0580g) nVar.f2760f;
                        new C(c0580g.f4984a, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", (b2.l) C0580g.f4983b.a(), (G0.f) null).o(M0.a.v(l3), new C0042q(18, c0583j));
                    }
                }
                break;
            case 9:
                v vVar = ((u) ((Map.Entry) this.f517g).getKey()).f637a;
                if (vVar.b()) {
                    G g3 = FirebaseMessaging.f3269m;
                    ((FirebaseMessaging) vVar.e).k();
                    return;
                }
                return;
            case 10:
                ((C0.q) this.f517g).getClass();
                return;
            default:
                C0726k c0726k = (C0726k) this.f517g;
                c0726k.getClass();
                ((C0736h) c0726k.f5537d).g(new C0560F(26, c0726k));
                return;
        }
    }

    public /* synthetic */ D(Map.Entry entry, C0727a c0727a) {
        this.f516f = 9;
        this.f517g = entry;
    }
}

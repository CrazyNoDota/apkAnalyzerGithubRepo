package p033I1;

import android.content.SharedPreferences;
import android.util.Log;
import androidx.lifecycle.C0976m;
import androidx.lifecycle.C0983t;
import androidx.lifecycle.EnumC0968e;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugin.platform.C1495q;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p003A2.AbstractC0011i;
import p003A2.AbstractC0022t;
import p007B2.InterfaceC0076a;
import p009C0.C0111q;
import p024G0.C0214f;
import p045M.C0510k;
import p046M0.AbstractC0511a;
import p047M1.C0515c;
import p079V1.C0794e;
import p079V1.CallableC0792c;
import p095b.AbstractActivityC1001l;
import p095b.ExecutorC1000k;
import p096b0.C1021n;
import p098b2.InterfaceC1035l;
import p138m2.C1832F;
import p138m2.C1856c;
import p138m2.C1858d;
import p138m2.C1863g;
import p138m2.C1866j;
import p176x0.C2143k;
import p177x1.C2144a;
import p179y0.C2163h;

/* JADX INFO: renamed from: I1.D */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0272D implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f550f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f551g;

    public /* synthetic */ RunnableC0272D(int i3, Object obj) {
        this.f550f = i3;
        this.f551g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f550f) {
            case 0:
                C0273E c0273e = (C0273E) this.f551g;
                synchronized (((ArrayDeque) c0273e.f556j)) {
                    SharedPreferences.Editor editorEdit = ((SharedPreferences) c0273e.f553g).edit();
                    String str = (String) c0273e.f554h;
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) c0273e.f556j).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append((String) c0273e.f555i);
                    }
                    editorEdit.putString(str, sb.toString()).commit();
                    break;
                }
                return;
            case 1:
                StringBuilder sb2 = new StringBuilder("Service took too long to process intent: ");
                C0286S c0286s = (C0286S) this.f551g;
                sb2.append(c0286s.f605a.getAction());
                sb2.append(" finishing.");
                Log.w("FirebaseMessaging", sb2.toString());
                c0286s.f606b.m1497d(null);
                return;
            case 2:
                ((C0515c) this.f551g).mo1062c();
                return;
            case 3:
                ((C0794e) ((CallableC0792c) this.f551g).f1975c).f1982e.prefetchDefaultFontManager();
                return;
            case 4:
                C0983t c0983t = (C0983t) this.f551g;
                AbstractC0011i.m26e(c0983t, "this$0");
                int i3 = c0983t.f2707g;
                C0976m c0976m = c0983t.f2711k;
                if (i3 == 0) {
                    c0983t.f2708h = true;
                    c0976m.m2122e(EnumC0968e.ON_PAUSE);
                }
                if (c0983t.f2706f == 0 && c0983t.f2708h) {
                    c0976m.m2122e(EnumC0968e.ON_STOP);
                    c0983t.f2709i = true;
                    return;
                }
                return;
            case 5:
                ((AbstractActivityC1001l) this.f551g).invalidateOptionsMenu();
                return;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                ExecutorC1000k executorC1000k = (ExecutorC1000k) this.f551g;
                Runnable runnable = executorC1000k.f2852g;
                if (runnable != null) {
                    runnable.run();
                    executorC1000k.f2852g = null;
                    return;
                }
                return;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                ((C1495q) this.f551g).m3174g(false);
                return;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                C1858d c1858d = (C1858d) this.f551g;
                AbstractC0011i.m26e(c1858d, "this$0");
                if (c1858d.f5202j) {
                    return;
                }
                while (true) {
                    C1856c c1856c = (C1856c) c1858d.f5197e.poll();
                    if (c1856c == null) {
                        c1858d.f5199g.postDelayed(c1858d.f5200h, c1858d.f5203k);
                        return;
                    }
                    HashMap map = c1858d.f5198f;
                    if (map instanceof InterfaceC0076a) {
                        AbstractC0022t.m37c(map, "kotlin.collections.MutableMap");
                        throw null;
                    }
                    Long l3 = (Long) map.remove(c1856c);
                    if (l3 != null) {
                        c1858d.f5195c.remove(l3);
                        c1858d.f5196d.remove(l3);
                        long jLongValue = l3.longValue();
                        C1021n c1021n = c1858d.f5193a;
                        C1866j c1866j = new C1866j(jLongValue);
                        C1863g c1863g = (C1863g) c1021n.f2895f;
                        new C0271C(c1863g.f5217a, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", (InterfaceC1035l) C1863g.f5216b.m3808a(), (C0214f) null).m699o(AbstractC0511a.m1037v(l3), new C0304q(18, c1866j));
                    }
                }
                break;
            case 9:
                C0309v c0309v = ((C0308u) ((Map.Entry) this.f551g).getKey()).f675a;
                if (c0309v.m760b()) {
                    C0275G c0275g = FirebaseMessaging.f3417m;
                    ((FirebaseMessaging) c0309v.f680e).m2967k();
                    return;
                }
                return;
            case 10:
                ((C0111q) this.f551g).getClass();
                return;
            default:
                C2143k c2143k = (C2143k) this.f551g;
                c2143k.getClass();
                ((C2163h) c2143k.f5797d).m3996g(new C1832F(26, c2143k));
                return;
        }
    }

    public /* synthetic */ RunnableC0272D(Map.Entry entry, C2144a c2144a) {
        this.f550f = 9;
        this.f551g = entry;
    }
}

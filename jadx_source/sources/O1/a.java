package O1;

import C0.d;
import I1.C;
import M1.c;
import R1.AbstractActivityC0099d;
import android.content.Intent;
import android.util.Log;
import b2.C0184a;
import b2.g;
import b2.h;
import b2.m;
import b2.p;
import e1.n;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class a implements X1.a, m, Y1.a, p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f1335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f1336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f1337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n f1338i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f1339j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1340k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f1341l;

    @Override // b2.p
    public final boolean a(Intent intent) {
        return i(intent);
    }

    @Override // Y1.a
    public final void b() {
        n nVar = this.f1338i;
        if (nVar != null) {
            ((HashSet) nVar.f3356d).remove(this);
        }
        this.f1338i = null;
    }

    @Override // Y1.a
    public final void c() {
        b();
    }

    @Override // X1.a
    public final void d(C c3) {
        this.f1335f.P(null);
        this.f1336g.Q(null);
    }

    @Override // Y1.a
    public final void e(n nVar) {
        this.f1338i = nVar;
        ((HashSet) nVar.f3356d).add(this);
        i(((AbstractActivityC0099d) nVar.f3353a).getIntent());
    }

    @Override // Y1.a
    public final void f(n nVar) {
        this.f1338i = nVar;
        ((HashSet) nVar.f3356d).add(this);
    }

    @Override // X1.a
    public final void g(C c3) {
        d dVar = new d((g) c3.f513g, "com.llfbandit.app_links/messages");
        this.f1335f = dVar;
        dVar.P(this);
        d dVar2 = new d((g) c3.f513g);
        this.f1336g = dVar2;
        dVar2.Q(this);
    }

    @Override // b2.m
    public final void h(C0184a c0184a, c cVar) {
        if (((String) c0184a.f2767g).equals("getLatestLink")) {
            cVar.b(this.f1341l);
        } else if (((String) c0184a.f2767g).equals("getInitialLink")) {
            cVar.b(this.f1339j);
        } else {
            cVar.c();
        }
    }

    public final boolean i(Intent intent) {
        String dataString;
        if (intent == null) {
            return false;
        }
        Log.d("com.llfbandit.app_links", intent.toString());
        if ((intent.getFlags() & 1048576) == 1048576) {
            return false;
        }
        String action = intent.getAction();
        if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action) || "android.intent.action.SENDTO".equals(action)) {
            dataString = null;
        } else {
            dataString = intent.getDataString();
            if (dataString != null) {
                Log.d("com.llfbandit.app_links", "Handled intent: action: " + action + " / data: " + dataString);
            }
        }
        if (dataString == null) {
            return false;
        }
        if (this.f1339j == null) {
            this.f1339j = dataString;
        }
        this.f1341l = dataString;
        h hVar = this.f1337h;
        if (hVar != null) {
            this.f1340k = true;
            hVar.a(dataString);
        }
        return true;
    }
}

package p055O1;

import android.content.Intent;
import android.util.Log;
import java.util.HashSet;
import p009C0.C0098d;
import p033I1.C0271C;
import p047M1.C0515c;
import p066R1.AbstractActivityC0657d;
import p085X1.InterfaceC0833a;
import p088Y1.InterfaceC0863a;
import p098b2.C1024a;
import p098b2.C1031h;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1036m;
import p098b2.InterfaceC1039p;
import p108e1.C1338n;

/* JADX INFO: renamed from: O1.a */
/* JADX INFO: loaded from: classes.dex */
public class C0600a implements InterfaceC0833a, InterfaceC1036m, InterfaceC0863a, InterfaceC1039p {

    /* JADX INFO: renamed from: f */
    public C0098d f1389f;

    /* JADX INFO: renamed from: g */
    public C0098d f1390g;

    /* JADX INFO: renamed from: h */
    public C1031h f1391h;

    /* JADX INFO: renamed from: i */
    public C1338n f1392i;

    /* JADX INFO: renamed from: j */
    public String f1393j;

    /* JADX INFO: renamed from: k */
    public boolean f1394k = false;

    /* JADX INFO: renamed from: l */
    public String f1395l;

    @Override // p098b2.InterfaceC1039p
    /* JADX INFO: renamed from: a */
    public final boolean mo1139a(Intent intent) {
        return m1144i(intent);
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: b */
    public final void mo1140b() {
        C1338n c1338n = this.f1392i;
        if (c1338n != null) {
            ((HashSet) c1338n.f3505d).remove(this);
        }
        this.f1392i = null;
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: c */
    public final void mo1141c() {
        mo1140b();
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: d */
    public final void mo1064d(C0271C c0271c) {
        this.f1389f.m423P(null);
        this.f1390g.m424Q(null);
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: e */
    public final void mo1142e(C1338n c1338n) {
        this.f1392i = c1338n;
        ((HashSet) c1338n.f3505d).add(this);
        m1144i(((AbstractActivityC0657d) c1338n.f3502a).getIntent());
    }

    @Override // p088Y1.InterfaceC0863a
    /* JADX INFO: renamed from: f */
    public final void mo1143f(C1338n c1338n) {
        this.f1392i = c1338n;
        ((HashSet) c1338n.f3505d).add(this);
    }

    @Override // p085X1.InterfaceC0833a
    /* JADX INFO: renamed from: g */
    public final void mo1065g(C0271C c0271c) {
        C0098d c0098d = new C0098d((InterfaceC1030g) c0271c.f547g, "com.llfbandit.app_links/messages");
        this.f1389f = c0098d;
        c0098d.m423P(this);
        C0098d c0098d2 = new C0098d((InterfaceC1030g) c0271c.f547g);
        this.f1390g = c0098d2;
        c0098d2.m424Q(this);
    }

    @Override // p098b2.InterfaceC1036m
    /* JADX INFO: renamed from: h */
    public final void mo385h(C1024a c1024a, C0515c c0515c) {
        if (((String) c1024a.f2902g).equals("getLatestLink")) {
            c0515c.mo1061b(this.f1395l);
        } else if (((String) c1024a.f2902g).equals("getInitialLink")) {
            c0515c.mo1061b(this.f1393j);
        } else {
            c0515c.mo1062c();
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m1144i(Intent intent) {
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
        if (this.f1393j == null) {
            this.f1393j = dataString;
        }
        this.f1395l = dataString;
        C1031h c1031h = this.f1391h;
        if (c1031h != null) {
            this.f1394k = true;
            c1031h.m2238a(dataString);
        }
        return true;
    }
}

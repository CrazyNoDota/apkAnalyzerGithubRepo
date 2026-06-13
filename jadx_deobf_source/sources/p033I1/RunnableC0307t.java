package p033I1;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;
import p046M0.AbstractC0511a;
import p081W0.C0805i;
import p108e1.C1338n;
import p137m1.C1825g;
import p183z1.C2185f;

/* JADX INFO: renamed from: I1.t */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0307t implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f672f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ FirebaseMessaging f673g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C0805i f674h;

    public /* synthetic */ RunnableC0307t(FirebaseMessaging firebaseMessaging, C0805i c0805i, int i3) {
        this.f672f = i3;
        this.f673g = firebaseMessaging;
        this.f674h = c0805i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f672f) {
            case 0:
                C0805i c0805i = this.f674h;
                C0275G c0275g = FirebaseMessaging.f3417m;
                try {
                    c0805i.m1495b(this.f673g.m2960a());
                    return;
                } catch (Exception e) {
                    c0805i.m1494a(e);
                    return;
                }
            case 1:
                C0805i c0805i2 = this.f674h;
                C0275G c0275g2 = FirebaseMessaging.f3417m;
                FirebaseMessaging firebaseMessaging = this.f673g;
                firebaseMessaging.getClass();
                try {
                    ((C2185f) firebaseMessaging.f3421b).m4025a(C0311x.m763b(firebaseMessaging.f3420a));
                    c0805i2.m1495b(null);
                    return;
                } catch (Exception e3) {
                    c0805i2.m1494a(e3);
                    return;
                }
            default:
                FirebaseMessaging firebaseMessaging2 = this.f673g;
                C0805i c0805i3 = this.f674h;
                C0275G c0275g3 = FirebaseMessaging.f3417m;
                firebaseMessaging2.getClass();
                try {
                    C1338n c1338n = firebaseMessaging2.f3423d;
                    c1338n.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString("delete", "1");
                    AbstractC0511a.m1024b(c1338n.m3018l(c1338n.m3023r(C0311x.m763b((C1825g) c1338n.f3502a), "*", bundle)));
                    C0275G c0275gM2959e = FirebaseMessaging.m2959e(firebaseMessaging2.f3422c);
                    String strM2962f = firebaseMessaging2.m2962f();
                    String strM763b = C0311x.m763b(firebaseMessaging2.f3420a);
                    synchronized (c0275gM2959e) {
                        String strM710a = C0275G.m710a(strM2962f, strM763b);
                        SharedPreferences.Editor editorEdit = c0275gM2959e.f563a.edit();
                        editorEdit.remove(strM710a);
                        editorEdit.commit();
                    }
                    c0805i3.m1495b(null);
                    return;
                } catch (Exception e4) {
                    c0805i3.m1494a(e4);
                    return;
                }
        }
    }
}

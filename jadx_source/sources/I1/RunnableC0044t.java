package I1;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: renamed from: I1.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0044t implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ W0.i f636h;

    public /* synthetic */ RunnableC0044t(FirebaseMessaging firebaseMessaging, W0.i iVar, int i3) {
        this.f634f = i3;
        this.f635g = firebaseMessaging;
        this.f636h = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f634f) {
            case 0:
                W0.i iVar = this.f636h;
                G g3 = FirebaseMessaging.f3269m;
                try {
                    iVar.b(this.f635g.a());
                    return;
                } catch (Exception e) {
                    iVar.a(e);
                    return;
                }
            case 1:
                W0.i iVar2 = this.f636h;
                G g4 = FirebaseMessaging.f3269m;
                FirebaseMessaging firebaseMessaging = this.f635g;
                firebaseMessaging.getClass();
                try {
                    ((z1.f) firebaseMessaging.f3273b).a(x.b(firebaseMessaging.f3272a));
                    iVar2.b(null);
                    return;
                } catch (Exception e3) {
                    iVar2.a(e3);
                    return;
                }
            default:
                FirebaseMessaging firebaseMessaging2 = this.f635g;
                W0.i iVar3 = this.f636h;
                G g5 = FirebaseMessaging.f3269m;
                firebaseMessaging2.getClass();
                try {
                    e1.n nVar = firebaseMessaging2.f3275d;
                    nVar.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString("delete", "1");
                    M0.a.b(nVar.l(nVar.r(x.b((m1.g) nVar.f3353a), "*", bundle)));
                    G gE = FirebaseMessaging.e(firebaseMessaging2.f3274c);
                    String strF = firebaseMessaging2.f();
                    String strB = x.b(firebaseMessaging2.f3272a);
                    synchronized (gE) {
                        String strA = G.a(strF, strB);
                        SharedPreferences.Editor editorEdit = gE.f529a.edit();
                        editorEdit.remove(strA);
                        editorEdit.commit();
                    }
                    iVar3.b(null);
                    return;
                } catch (Exception e4) {
                    iVar3.a(e4);
                    return;
                }
        }
    }
}

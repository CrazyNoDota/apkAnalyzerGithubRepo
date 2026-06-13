package b;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import d.C0297a;
import java.util.ArrayList;
import java.util.HashMap;
import r.AbstractC0653b;

/* JADX INFO: renamed from: b.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0170g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2708a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f2709b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f2710c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f2711d = new ArrayList();
    public final transient HashMap e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f2712f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f2713g = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0175l f2714h;

    public C0170g(AbstractActivityC0175l abstractActivityC0175l) {
        this.f2714h = abstractActivityC0175l;
    }

    public final boolean a(int i3, int i4, Intent intent) {
        String str = (String) this.f2708a.get(Integer.valueOf(i3));
        if (str == null) {
            return false;
        }
        d.d dVar = (d.d) this.e.get(str);
        if (dVar != null) {
            d.b bVar = dVar.f3292a;
            if (this.f2711d.contains(str)) {
                bVar.h(new C0297a(i4, intent));
                this.f2711d.remove(str);
                return true;
            }
        }
        this.f2712f.remove(str);
        this.f2713g.putParcelable(str, new C0297a(i4, intent));
        return true;
    }

    public final void b(int i3, G0.f fVar, d.f fVar2) {
        Bundle bundle;
        AbstractActivityC0175l abstractActivityC0175l = this.f2714h;
        A2.i.e(abstractActivityC0175l, "context");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", fVar2);
        A2.i.d(intentPutExtra, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
        if (intentPutExtra.getExtras() != null && intentPutExtra.getExtras().getClassLoader() == null) {
            intentPutExtra.setExtrasClassLoader(abstractActivityC0175l.getClassLoader());
        }
        if (intentPutExtra.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = intentPutExtra.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentPutExtra.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentPutExtra.getAction())) {
            String[] stringArrayExtra = intentPutExtra.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            AbstractC0653b.a(abstractActivityC0175l, stringArrayExtra, i3);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentPutExtra.getAction())) {
            abstractActivityC0175l.startActivityForResult(intentPutExtra, i3, bundle);
            return;
        }
        d.f fVar3 = (d.f) intentPutExtra.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            abstractActivityC0175l.startIntentSenderForResult(fVar3.f3295a, i3, fVar3.f3296b, fVar3.f3297c, fVar3.f3298d, 0, bundle);
        } catch (IntentSender.SendIntentException e) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0169f(this, i3, e));
        }
    }
}

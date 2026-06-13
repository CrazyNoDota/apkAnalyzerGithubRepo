package p095b;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import p003A2.AbstractC0011i;
import p024G0.C0214f;
import p103d.C1305a;
import p103d.C1308d;
import p103d.C1310f;
import p103d.InterfaceC1306b;
import p155r.AbstractC2001b;

/* JADX INFO: renamed from: b.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0996g {

    /* JADX INFO: renamed from: a */
    public final HashMap f2840a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f2841b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f2842c = new HashMap();

    /* JADX INFO: renamed from: d */
    public ArrayList f2843d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final transient HashMap f2844e = new HashMap();

    /* JADX INFO: renamed from: f */
    public final HashMap f2845f = new HashMap();

    /* JADX INFO: renamed from: g */
    public final Bundle f2846g = new Bundle();

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractActivityC1001l f2847h;

    public C0996g(AbstractActivityC1001l abstractActivityC1001l) {
        this.f2847h = abstractActivityC1001l;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2183a(int i3, int i4, Intent intent) {
        String str = (String) this.f2840a.get(Integer.valueOf(i3));
        if (str == null) {
            return false;
        }
        C1308d c1308d = (C1308d) this.f2844e.get(str);
        if (c1308d != null) {
            InterfaceC1306b interfaceC1306b = c1308d.f3441a;
            if (this.f2843d.contains(str)) {
                interfaceC1306b.mo2204h(new C1305a(i4, intent));
                this.f2843d.remove(str);
                return true;
            }
        }
        this.f2845f.remove(str);
        this.f2846g.putParcelable(str, new C1305a(i4, intent));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m2184b(int i3, C0214f c0214f, C1310f c1310f) {
        Bundle bundle;
        AbstractActivityC1001l abstractActivityC1001l = this.f2847h;
        AbstractC0011i.m26e(abstractActivityC1001l, "context");
        Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c1310f);
        AbstractC0011i.m25d(intentPutExtra, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
        if (intentPutExtra.getExtras() != null && intentPutExtra.getExtras().getClassLoader() == null) {
            intentPutExtra.setExtrasClassLoader(abstractActivityC1001l.getClassLoader());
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
            AbstractC2001b.m3829a(abstractActivityC1001l, stringArrayExtra, i3);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentPutExtra.getAction())) {
            abstractActivityC1001l.startActivityForResult(intentPutExtra, i3, bundle);
            return;
        }
        C1310f c1310f2 = (C1310f) intentPutExtra.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            abstractActivityC1001l.startIntentSenderForResult(c1310f2.f3444a, i3, c1310f2.f3445b, c1310f2.f3446c, c1310f2.f3447d, 0, bundle);
        } catch (IntentSender.SendIntentException e) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0995f(this, i3, e));
        }
    }
}

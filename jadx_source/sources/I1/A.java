package I1;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f494d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Uri f503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f504o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Integer f505p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Integer f506q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Integer f507r;

    public A(C.k kVar) {
        String[] strArr;
        String[] strArr2;
        this.f491a = kVar.x("gcm.n.title");
        this.f492b = kVar.u("gcm.n.title");
        Object[] objArrT = kVar.t("gcm.n.title");
        if (objArrT == null) {
            strArr = null;
        } else {
            strArr = new String[objArrT.length];
            for (int i3 = 0; i3 < objArrT.length; i3++) {
                strArr[i3] = String.valueOf(objArrT[i3]);
            }
        }
        this.f493c = strArr;
        this.f494d = kVar.x("gcm.n.body");
        this.e = kVar.u("gcm.n.body");
        Object[] objArrT2 = kVar.t("gcm.n.body");
        if (objArrT2 == null) {
            strArr2 = null;
        } else {
            strArr2 = new String[objArrT2.length];
            for (int i4 = 0; i4 < objArrT2.length; i4++) {
                strArr2[i4] = String.valueOf(objArrT2[i4]);
            }
        }
        this.f495f = strArr2;
        this.f496g = kVar.x("gcm.n.icon");
        String strX = kVar.x("gcm.n.sound2");
        this.f498i = TextUtils.isEmpty(strX) ? kVar.x("gcm.n.sound") : strX;
        this.f499j = kVar.x("gcm.n.tag");
        this.f500k = kVar.x("gcm.n.color");
        this.f501l = kVar.x("gcm.n.click_action");
        this.f502m = kVar.x("gcm.n.android_channel_id");
        String strX2 = kVar.x("gcm.n.link_android");
        strX2 = TextUtils.isEmpty(strX2) ? kVar.x("gcm.n.link") : strX2;
        this.f503n = TextUtils.isEmpty(strX2) ? null : Uri.parse(strX2);
        this.f497h = kVar.x("gcm.n.image");
        this.f504o = kVar.x("gcm.n.ticker");
        this.f505p = kVar.m("gcm.n.notification_priority");
        this.f506q = kVar.m("gcm.n.visibility");
        this.f507r = kVar.m("gcm.n.notification_count");
        kVar.e("gcm.n.sticky");
        kVar.e("gcm.n.local_only");
        kVar.e("gcm.n.default_sound");
        kVar.e("gcm.n.default_vibrate_timings");
        kVar.e("gcm.n.default_light_settings");
        kVar.v();
        kVar.s();
        kVar.y();
    }
}

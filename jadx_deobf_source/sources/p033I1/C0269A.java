package p033I1;

import android.net.Uri;
import android.text.TextUtils;
import p008C.C0087k;

/* JADX INFO: renamed from: I1.A */
/* JADX INFO: loaded from: classes.dex */
public final class C0269A {

    /* JADX INFO: renamed from: a */
    public final String f524a;

    /* JADX INFO: renamed from: b */
    public final String f525b;

    /* JADX INFO: renamed from: c */
    public final String[] f526c;

    /* JADX INFO: renamed from: d */
    public final String f527d;

    /* JADX INFO: renamed from: e */
    public final String f528e;

    /* JADX INFO: renamed from: f */
    public final String[] f529f;

    /* JADX INFO: renamed from: g */
    public final String f530g;

    /* JADX INFO: renamed from: h */
    public final String f531h;

    /* JADX INFO: renamed from: i */
    public final String f532i;

    /* JADX INFO: renamed from: j */
    public final String f533j;

    /* JADX INFO: renamed from: k */
    public final String f534k;

    /* JADX INFO: renamed from: l */
    public final String f535l;

    /* JADX INFO: renamed from: m */
    public final String f536m;

    /* JADX INFO: renamed from: n */
    public final Uri f537n;

    /* JADX INFO: renamed from: o */
    public final String f538o;

    /* JADX INFO: renamed from: p */
    public final Integer f539p;

    /* JADX INFO: renamed from: q */
    public final Integer f540q;

    /* JADX INFO: renamed from: r */
    public final Integer f541r;

    public C0269A(C0087k c0087k) {
        String[] strArr;
        String[] strArr2;
        this.f524a = c0087k.m401x("gcm.n.title");
        this.f525b = c0087k.m398u("gcm.n.title");
        Object[] objArrM397t = c0087k.m397t("gcm.n.title");
        if (objArrM397t == null) {
            strArr = null;
        } else {
            strArr = new String[objArrM397t.length];
            for (int i3 = 0; i3 < objArrM397t.length; i3++) {
                strArr[i3] = String.valueOf(objArrM397t[i3]);
            }
        }
        this.f526c = strArr;
        this.f527d = c0087k.m401x("gcm.n.body");
        this.f528e = c0087k.m398u("gcm.n.body");
        Object[] objArrM397t2 = c0087k.m397t("gcm.n.body");
        if (objArrM397t2 == null) {
            strArr2 = null;
        } else {
            strArr2 = new String[objArrM397t2.length];
            for (int i4 = 0; i4 < objArrM397t2.length; i4++) {
                strArr2[i4] = String.valueOf(objArrM397t2[i4]);
            }
        }
        this.f529f = strArr2;
        this.f530g = c0087k.m401x("gcm.n.icon");
        String strM401x = c0087k.m401x("gcm.n.sound2");
        this.f532i = TextUtils.isEmpty(strM401x) ? c0087k.m401x("gcm.n.sound") : strM401x;
        this.f533j = c0087k.m401x("gcm.n.tag");
        this.f534k = c0087k.m401x("gcm.n.color");
        this.f535l = c0087k.m401x("gcm.n.click_action");
        this.f536m = c0087k.m401x("gcm.n.android_channel_id");
        String strM401x2 = c0087k.m401x("gcm.n.link_android");
        strM401x2 = TextUtils.isEmpty(strM401x2) ? c0087k.m401x("gcm.n.link") : strM401x2;
        this.f537n = TextUtils.isEmpty(strM401x2) ? null : Uri.parse(strM401x2);
        this.f531h = c0087k.m401x("gcm.n.image");
        this.f538o = c0087k.m401x("gcm.n.ticker");
        this.f539p = c0087k.m390m("gcm.n.notification_priority");
        this.f540q = c0087k.m390m("gcm.n.visibility");
        this.f541r = c0087k.m390m("gcm.n.notification_count");
        c0087k.m382e("gcm.n.sticky");
        c0087k.m382e("gcm.n.local_only");
        c0087k.m382e("gcm.n.default_sound");
        c0087k.m382e("gcm.n.default_vibrate_timings");
        c0087k.m382e("gcm.n.default_light_settings");
        c0087k.m399v();
        c0087k.m396s();
        c0087k.m402y();
    }
}

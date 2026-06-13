package p137m1;

import android.content.Context;
import android.text.TextUtils;
import java.util.Arrays;
import p024G0.AbstractC0223o;
import p039K0.AbstractC0444c;
import p183z1.C2186g;

/* JADX INFO: renamed from: m1.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1826h {

    /* JADX INFO: renamed from: a */
    public final String f5102a;

    /* JADX INFO: renamed from: b */
    public final String f5103b;

    /* JADX INFO: renamed from: c */
    public final String f5104c;

    /* JADX INFO: renamed from: d */
    public final String f5105d;

    /* JADX INFO: renamed from: e */
    public final String f5106e;

    /* JADX INFO: renamed from: f */
    public final String f5107f;

    /* JADX INFO: renamed from: g */
    public final String f5108g;

    public C1826h(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int i3 = AbstractC0444c.f1005a;
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalStateException("ApplicationId must be set.");
        }
        this.f5103b = str;
        this.f5102a = str2;
        this.f5104c = str3;
        this.f5105d = str4;
        this.f5106e = str5;
        this.f5107f = str6;
        this.f5108g = str7;
    }

    /* JADX INFO: renamed from: a */
    public static C1826h m3748a(Context context) {
        C2186g c2186g = new C2186g(context, 10);
        String strM4044v = c2186g.m4044v("google_app_id");
        if (TextUtils.isEmpty(strM4044v)) {
            return null;
        }
        return new C1826h(strM4044v, c2186g.m4044v("google_api_key"), c2186g.m4044v("firebase_database_url"), c2186g.m4044v("ga_trackingId"), c2186g.m4044v("gcm_defaultSenderId"), c2186g.m4044v("google_storage_bucket"), c2186g.m4044v("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1826h)) {
            return false;
        }
        C1826h c1826h = (C1826h) obj;
        return AbstractC0223o.m638h(this.f5103b, c1826h.f5103b) && AbstractC0223o.m638h(this.f5102a, c1826h.f5102a) && AbstractC0223o.m638h(this.f5104c, c1826h.f5104c) && AbstractC0223o.m638h(this.f5105d, c1826h.f5105d) && AbstractC0223o.m638h(this.f5106e, c1826h.f5106e) && AbstractC0223o.m638h(this.f5107f, c1826h.f5107f) && AbstractC0223o.m638h(this.f5108g, c1826h.f5108g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5103b, this.f5102a, this.f5104c, this.f5105d, this.f5106e, this.f5107f, this.f5108g});
    }

    public final String toString() {
        C2186g c2186g = new C2186g(this);
        c2186g.m4040l(this.f5103b, "applicationId");
        c2186g.m4040l(this.f5102a, "apiKey");
        c2186g.m4040l(this.f5104c, "databaseUrl");
        c2186g.m4040l(this.f5106e, "gcmSenderId");
        c2186g.m4040l(this.f5107f, "storageBucket");
        c2186g.m4040l(this.f5108g, "projectId");
        return c2186g.toString();
    }
}

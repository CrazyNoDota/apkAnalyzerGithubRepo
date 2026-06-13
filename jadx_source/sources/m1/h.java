package m1;

import G0.o;
import android.content.Context;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4875d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f4877g;

    public h(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int i3 = K0.c.f960a;
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalStateException("ApplicationId must be set.");
        }
        this.f4873b = str;
        this.f4872a = str2;
        this.f4874c = str3;
        this.f4875d = str4;
        this.e = str5;
        this.f4876f = str6;
        this.f4877g = str7;
    }

    public static h a(Context context) {
        z1.g gVar = new z1.g(context, 10);
        String strV = gVar.v("google_app_id");
        if (TextUtils.isEmpty(strV)) {
            return null;
        }
        return new h(strV, gVar.v("google_api_key"), gVar.v("firebase_database_url"), gVar.v("ga_trackingId"), gVar.v("gcm_defaultSenderId"), gVar.v("google_storage_bucket"), gVar.v("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o.h(this.f4873b, hVar.f4873b) && o.h(this.f4872a, hVar.f4872a) && o.h(this.f4874c, hVar.f4874c) && o.h(this.f4875d, hVar.f4875d) && o.h(this.e, hVar.e) && o.h(this.f4876f, hVar.f4876f) && o.h(this.f4877g, hVar.f4877g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4873b, this.f4872a, this.f4874c, this.f4875d, this.e, this.f4876f, this.f4877g});
    }

    public final String toString() {
        z1.g gVar = new z1.g(this);
        gVar.l(this.f4873b, "applicationId");
        gVar.l(this.f4872a, "apiKey");
        gVar.l(this.f4874c, "databaseUrl");
        gVar.l(this.e, "gcmSenderId");
        gVar.l(this.f4876f, "storageBucket");
        gVar.l(this.f4877g, "projectId");
        return gVar.toString();
    }
}

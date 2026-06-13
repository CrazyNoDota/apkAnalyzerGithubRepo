package p105d1;

import android.content.Context;
import android.preference.PreferenceManager;
import p084X0.C0822f;
import p128k.C1694s0;

/* JADX INFO: renamed from: d1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1320a {

    /* JADX INFO: renamed from: b */
    public static final Object f3471b = new Object();

    /* JADX INFO: renamed from: a */
    public final C0822f f3472a;

    public C1320a(C1694s0 c1694s0) {
        Context context = (Context) c1694s0.f4678f;
        String str = (String) c1694s0.f4679g;
        String str2 = (String) c1694s0.f4680h;
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            applicationContext.getSharedPreferences(str2, 0).edit();
        }
        this.f3472a = (C0822f) c1694s0.f4684l;
    }
}

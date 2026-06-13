package p175x;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: renamed from: x.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2128a {
    /* JADX INFO: renamed from: a */
    public static LocaleList m3978a(Configuration configuration) {
        return configuration.getLocales();
    }

    /* JADX INFO: renamed from: b */
    public static void m3979b(Configuration configuration, C2130c c2130c) {
        c2130c.getClass();
        configuration.setLocales(null);
    }
}

package x;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: renamed from: x.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0715a {
    public static LocaleList a(Configuration configuration) {
        return configuration.getLocales();
    }

    public static void b(Configuration configuration, c cVar) {
        cVar.getClass();
        configuration.setLocales(null);
    }
}

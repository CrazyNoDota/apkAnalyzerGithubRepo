package p139n;

import android.os.LocaleList;

/* JADX INFO: renamed from: n.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1884b {
    /* JADX INFO: renamed from: a */
    public static String m3761a() {
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        if (adjustedDefault.size() > 0) {
            return adjustedDefault.get(0).toLanguageTag();
        }
        return null;
    }
}

package p175x;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: x.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2129b {
    /* JADX INFO: renamed from: a */
    public static LocaleList m3980a(Locale... localeArr) {
        return new LocaleList(localeArr);
    }

    /* JADX INFO: renamed from: b */
    public static LocaleList m3981b() {
        return LocaleList.getAdjustedDefault();
    }

    /* JADX INFO: renamed from: c */
    public static LocaleList m3982c() {
        return LocaleList.getDefault();
    }
}

package p084X0;

import java.security.GeneralSecurityException;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p003A2.AbstractC0010h;
import p105d1.C1322c;

/* JADX INFO: renamed from: X0.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0825i {

    /* JADX INFO: renamed from: a */
    public static final CopyOnWriteArrayList f2033a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public static C1322c m1527a(String str) throws GeneralSecurityException {
        boolean zStartsWith;
        for (C1322c c1322c : f2033a) {
            synchronized (c1322c) {
                zStartsWith = str.toLowerCase(Locale.US).startsWith("android-keystore://");
            }
            if (zStartsWith) {
                return c1322c;
            }
        }
        throw new GeneralSecurityException(AbstractC0010h.m17l("No KMS client does support: ", str));
    }
}

package X0;

import d1.C0309c;
import java.security.GeneralSecurityException;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArrayList f1941a = new CopyOnWriteArrayList();

    public static C0309c a(String str) throws GeneralSecurityException {
        boolean zStartsWith;
        for (C0309c c0309c : f1941a) {
            synchronized (c0309c) {
                zStartsWith = str.toLowerCase(Locale.US).startsWith("android-keystore://");
            }
            if (zStartsWith) {
                return c0309c;
            }
        }
        throw new GeneralSecurityException(A2.h.l("No KMS client does support: ", str));
    }
}

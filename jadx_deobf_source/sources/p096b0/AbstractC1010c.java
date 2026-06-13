package p096b0;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: renamed from: b0.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1010c implements InterfaceC1011d {

    /* JADX INFO: renamed from: c */
    public static final HashSet f2884c = new HashSet();

    /* JADX INFO: renamed from: a */
    public final String f2885a;

    /* JADX INFO: renamed from: b */
    public final String f2886b;

    public AbstractC1010c(String str, String str2) {
        this.f2885a = str;
        this.f2886b = str2;
        f2884c.add(this);
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo2197a();

    /* JADX INFO: renamed from: b */
    public boolean mo2198b() {
        HashSet hashSet = AbstractC1008a.f2882a;
        String str = this.f2886b;
        if (!hashSet.contains(str)) {
            String str2 = Build.TYPE;
            if ("eng".equals(str2) || "userdebug".equals(str2)) {
                if (hashSet.contains(str + ":dev")) {
                }
            }
            return false;
        }
        return true;
    }
}

package b0;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f2750c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2752b;

    public c(String str, String str2) {
        this.f2751a = str;
        this.f2752b = str2;
        f2750c.add(this);
    }

    public abstract boolean a();

    public boolean b() {
        HashSet hashSet = AbstractC0182a.f2748a;
        String str = this.f2752b;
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

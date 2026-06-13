package p033I1;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: I1.K */
/* JADX INFO: loaded from: classes.dex */
public final class C0279K {

    /* JADX INFO: renamed from: b */
    public static WeakReference f574b;

    /* JADX INFO: renamed from: a */
    public C0273E f575a;

    /* JADX INFO: renamed from: a */
    public final synchronized C0278J m721a() {
        String str;
        C0278J c0278j;
        C0273E c0273e = this.f575a;
        synchronized (((ArrayDeque) c0273e.f556j)) {
            str = (String) ((ArrayDeque) c0273e.f556j).peek();
        }
        Pattern pattern = C0278J.f570d;
        c0278j = null;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("!", -1);
            if (strArrSplit.length == 2) {
                c0278j = new C0278J(strArrSplit[0], strArrSplit[1]);
            }
        }
        return c0278j;
    }
}

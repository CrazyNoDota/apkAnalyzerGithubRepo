package I1;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static WeakReference f540b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E f541a;

    public final synchronized J a() {
        String str;
        J j3;
        E e = this.f541a;
        synchronized (((ArrayDeque) e.f522j)) {
            str = (String) ((ArrayDeque) e.f522j).peek();
        }
        Pattern pattern = J.f536d;
        j3 = null;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("!", -1);
            if (strArrSplit.length == 2) {
                j3 = new J(strArrSplit[0], strArrSplit[1]);
            }
        }
        return j3;
    }
}

package p004B;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kz.oigroup.sapar.R;

/* JADX INFO: renamed from: B.A */
/* JADX INFO: loaded from: classes.dex */
public final class C0023A {

    /* JADX INFO: renamed from: d */
    public static final ArrayList f24d = new ArrayList();

    /* JADX INFO: renamed from: a */
    public WeakHashMap f25a;

    /* JADX INFO: renamed from: b */
    public SparseArray f26b;

    /* JADX INFO: renamed from: c */
    public WeakReference f27c;

    /* JADX INFO: renamed from: a */
    public final View m38a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f25a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View viewM38a = m38a(viewGroup.getChildAt(childCount));
                    if (viewM38a != null) {
                        return viewM38a;
                    }
                }
            }
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                arrayList.get(size).getClass();
                throw new ClassCastException();
            }
        }
        return null;
    }
}

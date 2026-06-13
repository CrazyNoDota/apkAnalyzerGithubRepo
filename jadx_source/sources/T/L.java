package T;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1712a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1713b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1714c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1715d;
    public final /* synthetic */ StaggeredGridLayoutManager e;

    public L(StaggeredGridLayoutManager staggeredGridLayoutManager, int i3) {
        this.e = staggeredGridLayoutManager;
        this.f1715d = i3;
    }

    public final int a(int i3) {
        int i4 = this.f1714c;
        if (i4 != Integer.MIN_VALUE) {
            return i4;
        }
        if (this.f1712a.size() == 0) {
            return i3;
        }
        View view = (View) this.f1712a.get(r3.size() - 1);
        H h3 = (H) view.getLayoutParams();
        this.f1714c = this.e.f2681j.e(view);
        h3.getClass();
        return this.f1714c;
    }
}

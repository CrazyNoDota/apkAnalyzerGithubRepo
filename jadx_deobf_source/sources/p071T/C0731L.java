package p071T;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* JADX INFO: renamed from: T.L */
/* JADX INFO: loaded from: classes.dex */
public final class C0731L {

    /* JADX INFO: renamed from: a */
    public final ArrayList f1790a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public int f1791b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c */
    public int f1792c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d */
    public final int f1793d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ StaggeredGridLayoutManager f1794e;

    public C0731L(StaggeredGridLayoutManager staggeredGridLayoutManager, int i3) {
        this.f1794e = staggeredGridLayoutManager;
        this.f1793d = i3;
    }

    /* JADX INFO: renamed from: a */
    public final int m1346a(int i3) {
        int i4 = this.f1792c;
        if (i4 != Integer.MIN_VALUE) {
            return i4;
        }
        if (this.f1790a.size() == 0) {
            return i3;
        }
        View view = (View) this.f1790a.get(r3.size() - 1);
        C0727H c0727h = (C0727H) view.getLayoutParams();
        this.f1792c = this.f1794e.f2812j.mo1149e(view);
        c0727h.getClass();
        return this.f1792c;
    }
}

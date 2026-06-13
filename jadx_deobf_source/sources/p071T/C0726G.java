package p071T;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import p004B.C0049b;
import p008C.C0086j;

/* JADX INFO: renamed from: T.G */
/* JADX INFO: loaded from: classes.dex */
public final class C0726G extends C0049b {

    /* JADX INFO: renamed from: d */
    public final RecyclerView f1774d;

    public C0726G(RecyclerView recyclerView) {
        this.f1774d = recyclerView;
        new C0725F(this);
    }

    @Override // p004B.C0049b
    /* JADX INFO: renamed from: a */
    public final void mo145a(View view, AccessibilityEvent accessibilityEvent) {
        super.mo145a(view, accessibilityEvent);
        accessibilityEvent.setClassName(RecyclerView.class.getName());
        if (!(view instanceof RecyclerView) || this.f1774d.m2161l()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo1365A(accessibilityEvent);
        }
    }

    @Override // p004B.C0049b
    /* JADX INFO: renamed from: b */
    public final void mo146b(View view, C0086j c0086j) {
        View.AccessibilityDelegate accessibilityDelegate = this.f65a;
        AccessibilityNodeInfo accessibilityNodeInfo = c0086j.f105a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = this.f1774d;
        if (recyclerView.m2161l() || recyclerView.getLayoutManager() == null) {
            return;
        }
        AbstractC0754t layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f1870b;
        C0760z c0760z = recyclerView2.f2782f;
        if (recyclerView2.canScrollVertically(-1) || layoutManager.f1870b.canScrollHorizontally(-1)) {
            accessibilityNodeInfo.addAction(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (layoutManager.f1870b.canScrollVertically(1) || layoutManager.f1870b.canScrollHorizontally(1)) {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        C0722C c0722c = recyclerView2.f2779c0;
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(layoutManager.mo1394x(c0760z, c0722c), layoutManager.mo1389q(c0760z, c0722c), false, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056 A[PHI: r0
      0x0056: PHI (r0v8 int) = (r0v4 int), (r0v12 int) binds: [B:27:0x0073, B:19:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p004B.C0049b
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo147c(android.view.View r4, int r5, android.os.Bundle r6) {
        /*
            r3 = this;
            boolean r4 = super.mo147c(r4, r5, r6)
            r6 = 1
            if (r4 == 0) goto L8
            return r6
        L8:
            androidx.recyclerview.widget.RecyclerView r4 = r3.f1774d
            boolean r0 = r4.m2161l()
            r1 = 0
            if (r0 != 0) goto L8d
            T.t r0 = r4.getLayoutManager()
            if (r0 == 0) goto L8d
            T.t r4 = r4.getLayoutManager()
            androidx.recyclerview.widget.RecyclerView r0 = r4.f1870b
            T.z r2 = r0.f2782f
            r2 = 4096(0x1000, float:5.74E-42)
            if (r5 == r2) goto L58
            r2 = 8192(0x2000, float:1.148E-41)
            if (r5 == r2) goto L2a
            r5 = r1
            r0 = r5
            goto L81
        L2a:
            r5 = -1
            boolean r0 = r0.canScrollVertically(r5)
            if (r0 == 0) goto L3f
            int r0 = r4.f1875g
            int r2 = r4.m1393u()
            int r0 = r0 - r2
            int r2 = r4.m1390r()
            int r0 = r0 - r2
            int r0 = -r0
            goto L40
        L3f:
            r0 = r1
        L40:
            androidx.recyclerview.widget.RecyclerView r2 = r4.f1870b
            boolean r5 = r2.canScrollHorizontally(r5)
            if (r5 == 0) goto L56
            int r5 = r4.f1874f
            int r2 = r4.m1391s()
            int r5 = r5 - r2
            int r2 = r4.m1392t()
            int r5 = r5 - r2
            int r5 = -r5
            goto L81
        L56:
            r5 = r1
            goto L81
        L58:
            boolean r5 = r0.canScrollVertically(r6)
            if (r5 == 0) goto L6c
            int r5 = r4.f1875g
            int r0 = r4.m1393u()
            int r5 = r5 - r0
            int r0 = r4.m1390r()
            int r5 = r5 - r0
            r0 = r5
            goto L6d
        L6c:
            r0 = r1
        L6d:
            androidx.recyclerview.widget.RecyclerView r5 = r4.f1870b
            boolean r5 = r5.canScrollHorizontally(r6)
            if (r5 == 0) goto L56
            int r5 = r4.f1874f
            int r2 = r4.m1391s()
            int r5 = r5 - r2
            int r2 = r4.m1392t()
            int r5 = r5 - r2
        L81:
            if (r0 != 0) goto L87
            if (r5 != 0) goto L87
            r6 = r1
            goto L8c
        L87:
            androidx.recyclerview.widget.RecyclerView r4 = r4.f1870b
            r4.m2167r(r5, r0)
        L8c:
            return r6
        L8d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p071T.C0726G.mo147c(android.view.View, int, android.os.Bundle):boolean");
    }
}

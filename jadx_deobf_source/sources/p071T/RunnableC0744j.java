package p071T;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import p070S2.C0717e;
import p175x.AbstractC2131d;

/* JADX INFO: renamed from: T.j */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0744j implements Runnable {

    /* JADX INFO: renamed from: j */
    public static final ThreadLocal f1850j = new ThreadLocal();

    /* JADX INFO: renamed from: k */
    public static final C0717e f1851k = new C0717e(1);

    /* JADX INFO: renamed from: f */
    public ArrayList f1852f;

    /* JADX INFO: renamed from: g */
    public long f1853g;

    /* JADX INFO: renamed from: h */
    public long f1854h;

    /* JADX INFO: renamed from: i */
    public ArrayList f1855i;

    /* JADX INFO: renamed from: a */
    public final void m1360a(RecyclerView recyclerView, int i3, int i4) {
        if (recyclerView.f2801r && this.f1853g == 0) {
            this.f1853g = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        C0742h c0742h = recyclerView.f2778b0;
        c0742h.f1842a = i3;
        c0742h.f1843b = i4;
    }

    /* JADX INFO: renamed from: b */
    public final void m1361b(long j3) {
        C0743i c0743i;
        RecyclerView recyclerView;
        ArrayList arrayList = this.f1852f;
        int size = arrayList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = (RecyclerView) arrayList.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                C0742h c0742h = recyclerView2.f2778b0;
                c0742h.f1844c = 0;
                i3 += c0742h.f1844c;
            }
        }
        ArrayList arrayList2 = this.f1855i;
        arrayList2.ensureCapacity(i3);
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i5);
            if (recyclerView3.getWindowVisibility() == 0) {
                C0742h c0742h2 = recyclerView3.f2778b0;
                Math.abs(c0742h2.f1842a);
                Math.abs(c0742h2.f1843b);
                if (c0742h2.f1844c * 2 > 0) {
                    if (arrayList2.size() <= 0) {
                        arrayList2.add(new C0743i());
                    }
                    throw null;
                }
            }
        }
        Collections.sort(arrayList2, f1851k);
        if (arrayList2.size() <= 0 || (recyclerView = (c0743i = (C0743i) arrayList2.get(0)).f1848d) == null) {
            return;
        }
        int i6 = c0743i.f1849e;
        if (recyclerView.f2788i.m413C() > 0) {
            RecyclerView.m2151j(recyclerView.f2788i.m412B(0));
            throw null;
        }
        C0760z c0760z = recyclerView.f2782f;
        try {
            recyclerView.f2755B++;
            c0760z.m1397a(i6);
            throw null;
        } catch (Throwable th) {
            int i7 = recyclerView.f2755B - 1;
            recyclerView.f2755B = i7;
            if (i7 < 1) {
                recyclerView.f2755B = 0;
            }
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i3 = AbstractC2131d.f5759a;
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.f1852f;
            if (arrayList.isEmpty()) {
                this.f1853g = 0L;
                Trace.endSection();
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i4 = 0; i4 < size; i4++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i4);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.f1853g = 0L;
                Trace.endSection();
            } else {
                m1361b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f1854h);
                this.f1853g = 0L;
                Trace.endSection();
            }
        } catch (Throwable th) {
            this.f1853g = 0L;
            int i5 = AbstractC2131d.f5759a;
            Trace.endSection();
            throw th;
        }
    }
}

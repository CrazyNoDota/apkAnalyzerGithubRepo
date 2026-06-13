package C0;

import B.B;
import T.C0104c;
import T.C0108g;
import T.s;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import k.AbstractC0480z;
import k.C0464i;
import m0.C0543d;
import m0.C0547h;
import m0.H;
import m0.t;
import m0.y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f112g;

    public /* synthetic */ c(int i3, Object obj) {
        this.f111f = i3;
        this.f112g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        C0464i c0464i;
        switch (this.f111f) {
            case 0:
                if (((W0.i) this.f112g).c(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 1:
                ((F0.k) this.f112g).h();
                return;
            case 2:
                E0.a aVar = ((F0.k) ((C.k) this.f112g).f99g).f284b;
                aVar.k(aVar.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 3:
                throw null;
            case 4:
                G.f fVar = (G.f) this.f112g;
                if (fVar.f338o) {
                    boolean z3 = fVar.f336m;
                    G.a aVar2 = fVar.f325a;
                    if (z3) {
                        fVar.f336m = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar2.e = jCurrentAnimationTimeMillis;
                        aVar2.f320g = -1L;
                        aVar2.f319f = jCurrentAnimationTimeMillis;
                        aVar2.f321h = 0.5f;
                    }
                    if ((aVar2.f320g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar2.f320g + ((long) aVar2.f322i)) || !fVar.e()) {
                        fVar.f338o = false;
                        return;
                    }
                    boolean z4 = fVar.f337n;
                    ListView listView = fVar.f327c;
                    if (z4) {
                        fVar.f337n = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        listView.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (aVar2.f319f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = aVar2.a(jCurrentAnimationTimeMillis2);
                    long j3 = jCurrentAnimationTimeMillis2 - aVar2.f319f;
                    aVar2.f319f = jCurrentAnimationTimeMillis2;
                    fVar.f340q.scrollListBy((int) (j3 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * aVar2.f318d));
                    Field field = B.f28a;
                    listView.postOnAnimation(this);
                    return;
                }
                return;
            case 5:
                ((O.k) this.f112g).i();
                throw null;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                C0108g c0108g = (C0108g) this.f112g;
                int i3 = c0108g.f1758v;
                ValueAnimator valueAnimator = c0108g.f1757u;
                if (i3 == 1) {
                    valueAnimator.cancel();
                } else if (i3 != 2) {
                    return;
                }
                c0108g.f1758v = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                s sVar = ((RecyclerView) this.f112g).f2635I;
                if (sVar != null) {
                    C0104c c0104c = (C0104c) sVar;
                    ArrayList arrayList = c0104c.e;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = c0104c.f1724g;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = c0104c.f1725h;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = c0104c.f1723f;
                    boolean zIsEmpty4 = arrayList4.isEmpty();
                    if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        it.next().getClass();
                        throw new ClassCastException();
                    }
                    arrayList.clear();
                    if (!zIsEmpty2) {
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.addAll(arrayList2);
                        ArrayList arrayList6 = c0104c.f1727j;
                        arrayList6.add(arrayList5);
                        arrayList2.clear();
                        if (!zIsEmpty) {
                            A2.h.o(arrayList5.get(0));
                            throw null;
                        }
                        Iterator it2 = arrayList5.iterator();
                        if (it2.hasNext()) {
                            A2.h.o(it2.next());
                            throw null;
                        }
                        arrayList5.clear();
                        arrayList6.remove(arrayList5);
                    }
                    if (!zIsEmpty3) {
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.addAll(arrayList3);
                        ArrayList arrayList8 = c0104c.f1728k;
                        arrayList8.add(arrayList7);
                        arrayList3.clear();
                        if (!zIsEmpty) {
                            A2.h.o(arrayList7.get(0));
                            throw null;
                        }
                        Iterator it3 = arrayList7.iterator();
                        if (it3.hasNext()) {
                            A2.h.o(it3.next());
                            throw null;
                        }
                        arrayList7.clear();
                        arrayList8.remove(arrayList7);
                    }
                    if (zIsEmpty4) {
                        return;
                    }
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.addAll(arrayList4);
                    ArrayList arrayList10 = c0104c.f1726i;
                    arrayList10.add(arrayList9);
                    arrayList4.clear();
                    if (!zIsEmpty || !zIsEmpty2 || !zIsEmpty3) {
                        Math.max(!zIsEmpty2 ? c0104c.f1782c : 0L, zIsEmpty3 ? 0L : c0104c.f1783d);
                        arrayList9.get(0).getClass();
                        throw new ClassCastException();
                    }
                    Iterator it4 = arrayList9.iterator();
                    if (it4.hasNext()) {
                        it4.next().getClass();
                        throw new ClassCastException();
                    }
                    arrayList9.clear();
                    arrayList10.remove(arrayList9);
                    return;
                }
                return;
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                ((StaggeredGridLayoutManager) this.f112g).J();
                return;
            case 9:
                V0.a aVar3 = (V0.a) this.f112g;
                synchronized (aVar3.f1863a) {
                    try {
                        if (aVar3.b()) {
                            Log.e("WakeLock", String.valueOf(aVar3.f1871j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                            aVar3.d();
                            if (aVar3.b()) {
                                aVar3.f1865c = 1;
                                aVar3.e();
                                return;
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 10:
                synchronized (((androidx.lifecycle.p) this.f112g).f2569a) {
                    obj = ((androidx.lifecycle.p) this.f112g).f2573f;
                    ((androidx.lifecycle.p) this.f112g).f2573f = androidx.lifecycle.p.f2566k;
                    break;
                }
                androidx.lifecycle.p pVar = (androidx.lifecycle.p) this.f112g;
                pVar.getClass();
                androidx.lifecycle.p.a("setValue");
                pVar.f2574g++;
                pVar.e = obj;
                pVar.b(null);
                return;
            case 11:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                } catch (NullPointerException e3) {
                    if (!TextUtils.equals(e3.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e3;
                    }
                    return;
                }
            case 12:
                AbstractC0480z abstractC0480z = (AbstractC0480z) this.f112g;
                abstractC0480z.f4507r = null;
                abstractC0480z.drawableStateChanged();
                return;
            case 13:
                ActionMenuView actionMenuView = ((Toolbar) this.f112g).f2309f;
                if (actionMenuView == null || (c0464i = actionMenuView.f2202x) == null) {
                    return;
                }
                c0464i.h();
                return;
            case 14:
                t tVar = (t) this.f112g;
                C0543d c0543d = tVar.f4833b;
                c0543d.t(0);
                C0547h c0547h = H.f4724l;
                c0543d.H(24, 6, c0547h);
                tVar.a(c0547h);
                return;
            default:
                Object obj2 = ((b0.n) this.f112g).f2760f;
                return;
        }
    }

    public c(F0.h hVar, y yVar) {
        this.f111f = 3;
        this.f112g = yVar;
    }

    public c(b0.n nVar, int i3) {
        this.f111f = 15;
        this.f112g = nVar;
    }
}

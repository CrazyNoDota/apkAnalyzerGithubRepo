package p009C0;

import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C0979p;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import p003A2.AbstractC0010h;
import p004B.AbstractC0024B;
import p008C.C0087k;
import p017E0.InterfaceC0150a;
import p021F0.AbstractDialogInterfaceOnCancelListenerC0173h;
import p021F0.C0176k;
import p023G.C0193a;
import p023G.ViewOnTouchListenerC0198f;
import p045M.C0510k;
import p053O.C0589k;
import p071T.AbstractC0753s;
import p071T.C0737c;
import p071T.C0741g;
import p078V0.C0788a;
import p081W0.C0805i;
import p096b0.C1021n;
import p128k.AbstractC1704z;
import p128k.C1673i;
import p136m0.AbstractC1790H;
import p136m0.C1796d;
import p136m0.C1800h;
import p136m0.C1817y;
import p136m0.ServiceConnectionC1812t;

/* JADX INFO: renamed from: C0.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0097c implements Runnable {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f120f;

    /* JADX INFO: renamed from: g */
    public final Object f121g;

    public /* synthetic */ RunnableC0097c(int i3, Object obj) {
        this.f120f = i3;
        this.f121g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        C1673i c1673i;
        switch (this.f120f) {
            case 0:
                if (((C0805i) this.f121g).m1496c(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 1:
                ((C0176k) this.f121g).m552h();
                return;
            case 2:
                InterfaceC0150a interfaceC0150a = ((C0176k) ((C0087k) this.f121g).f107g).f304b;
                interfaceC0150a.mo512k(interfaceC0150a.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 3:
                throw null;
            case 4:
                ViewOnTouchListenerC0198f viewOnTouchListenerC0198f = (ViewOnTouchListenerC0198f) this.f121g;
                if (viewOnTouchListenerC0198f.f362o) {
                    boolean z3 = viewOnTouchListenerC0198f.f360m;
                    C0193a c0193a = viewOnTouchListenerC0198f.f348a;
                    if (z3) {
                        viewOnTouchListenerC0198f.f360m = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        c0193a.f341e = jCurrentAnimationTimeMillis;
                        c0193a.f343g = -1L;
                        c0193a.f342f = jCurrentAnimationTimeMillis;
                        c0193a.f344h = 0.5f;
                    }
                    if ((c0193a.f343g > 0 && AnimationUtils.currentAnimationTimeMillis() > c0193a.f343g + ((long) c0193a.f345i)) || !viewOnTouchListenerC0198f.m591e()) {
                        viewOnTouchListenerC0198f.f362o = false;
                        return;
                    }
                    boolean z4 = viewOnTouchListenerC0198f.f361n;
                    ListView listView = viewOnTouchListenerC0198f.f350c;
                    if (z4) {
                        viewOnTouchListenerC0198f.f361n = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        listView.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (c0193a.f342f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fM578a = c0193a.m578a(jCurrentAnimationTimeMillis2);
                    long j3 = jCurrentAnimationTimeMillis2 - c0193a.f342f;
                    c0193a.f342f = jCurrentAnimationTimeMillis2;
                    viewOnTouchListenerC0198f.f364q.scrollListBy((int) (j3 * ((fM578a * 4.0f) + ((-4.0f) * fM578a * fM578a)) * c0193a.f340d));
                    Field field = AbstractC0024B.f28a;
                    listView.postOnAnimation(this);
                    return;
                }
                return;
            case 5:
                ((C0589k) this.f121g).m1133i();
                throw null;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                C0741g c0741g = (C0741g) this.f121g;
                int i3 = c0741g.f1840v;
                ValueAnimator valueAnimator = c0741g.f1839u;
                if (i3 == 1) {
                    valueAnimator.cancel();
                } else if (i3 != 2) {
                    return;
                }
                c0741g.f1840v = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                return;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                AbstractC0753s abstractC0753s = ((RecyclerView) this.f121g).f2762I;
                if (abstractC0753s != null) {
                    C0737c c0737c = (C0737c) abstractC0753s;
                    ArrayList arrayList = c0737c.f1803e;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = c0737c.f1805g;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = c0737c.f1806h;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = c0737c.f1804f;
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
                        ArrayList arrayList6 = c0737c.f1808j;
                        arrayList6.add(arrayList5);
                        arrayList2.clear();
                        if (!zIsEmpty) {
                            AbstractC0010h.m20o(arrayList5.get(0));
                            throw null;
                        }
                        Iterator it2 = arrayList5.iterator();
                        if (it2.hasNext()) {
                            AbstractC0010h.m20o(it2.next());
                            throw null;
                        }
                        arrayList5.clear();
                        arrayList6.remove(arrayList5);
                    }
                    if (!zIsEmpty3) {
                        ArrayList arrayList7 = new ArrayList();
                        arrayList7.addAll(arrayList3);
                        ArrayList arrayList8 = c0737c.f1809k;
                        arrayList8.add(arrayList7);
                        arrayList3.clear();
                        if (!zIsEmpty) {
                            AbstractC0010h.m20o(arrayList7.get(0));
                            throw null;
                        }
                        Iterator it3 = arrayList7.iterator();
                        if (it3.hasNext()) {
                            AbstractC0010h.m20o(it3.next());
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
                    ArrayList arrayList10 = c0737c.f1807i;
                    arrayList10.add(arrayList9);
                    arrayList4.clear();
                    if (!zIsEmpty || !zIsEmpty2 || !zIsEmpty3) {
                        Math.max(!zIsEmpty2 ? c0737c.f1867c : 0L, zIsEmpty3 ? 0L : c0737c.f1868d);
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
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                ((StaggeredGridLayoutManager) this.f121g).m2169J();
                return;
            case 9:
                C0788a c0788a = (C0788a) this.f121g;
                synchronized (c0788a.f1950a) {
                    try {
                        if (c0788a.m1472b()) {
                            Log.e("WakeLock", String.valueOf(c0788a.f1959j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                            c0788a.m1474d();
                            if (c0788a.m1472b()) {
                                c0788a.f1952c = 1;
                                c0788a.m1475e();
                                return;
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 10:
                synchronized (((C0979p) this.f121g).f2695a) {
                    obj = ((C0979p) this.f121g).f2700f;
                    ((C0979p) this.f121g).f2700f = C0979p.f2692k;
                    break;
                }
                C0979p c0979p = (C0979p) this.f121g;
                c0979p.getClass();
                C0979p.m2126a("setValue");
                c0979p.f2701g++;
                c0979p.f2699e = obj;
                c0979p.m2127b(null);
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
                AbstractC1704z abstractC1704z = (AbstractC1704z) this.f121g;
                abstractC1704z.f4719r = null;
                abstractC1704z.drawableStateChanged();
                return;
            case 13:
                ActionMenuView actionMenuView = ((Toolbar) this.f121g).f2423f;
                if (actionMenuView == null || (c1673i = actionMenuView.f2309x) == null) {
                    return;
                }
                c1673i.m3569h();
                return;
            case 14:
                ServiceConnectionC1812t serviceConnectionC1812t = (ServiceConnectionC1812t) this.f121g;
                C1796d c1796d = serviceConnectionC1812t.f5061b;
                c1796d.m3719t(0);
                C1800h c1800h = AbstractC1790H.f4943l;
                c1796d.m3704H(24, 6, c1800h);
                serviceConnectionC1812t.m3735a(c1800h);
                return;
            default:
                Object obj2 = ((C1021n) this.f121g).f2895f;
                return;
        }
    }

    public RunnableC0097c(AbstractDialogInterfaceOnCancelListenerC0173h abstractDialogInterfaceOnCancelListenerC0173h, C1817y c1817y) {
        this.f120f = 3;
        this.f121g = c1817y;
    }

    public RunnableC0097c(C1021n c1021n, int i3) {
        this.f120f = 15;
        this.f121g = c1021n;
    }
}

package p040K1;

import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.window.BackEvent;
import androidx.lifecycle.InterfaceC0974k;
import androidx.lifecycle.InterfaceC0980q;
import androidx.profileinstaller.ProfileInstallReceiver;
import io.flutter.embedding.engine.renderer.C1461j;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p008C.C0087k;
import p009C0.C0098d;
import p024G0.C0214f;
import p033I1.C0271C;
import p033I1.RunnableC0272D;
import p035J.C0424s;
import p035J.InterfaceC0413h;
import p044L2.InterfaceC0483d;
import p044L2.InterfaceC0484e;
import p045M.C0510k;
import p047M1.C0515c;
import p049N.C0540c;
import p053O.DialogInterfaceOnCancelListenerC0584f;
import p064R.InterfaceC0637e;
import p066R1.InterfaceC0652E;
import p066R1.SurfaceHolderCallback2C0653F;
import p071T.AbstractC0754t;
import p071T.C0755u;
import p071T.InterfaceC0733N;
import p073T1.C0765b;
import p073T1.C0773j;
import p094a2.C0884j;
import p098b2.C1024a;
import p098b2.C1033j;
import p098b2.C1034k;
import p098b2.C1042s;
import p098b2.InterfaceC1028e;
import p098b2.InterfaceC1029f;
import p098b2.InterfaceC1030g;
import p098b2.InterfaceC1035l;
import p098b2.InterfaceC1036m;
import p150p2.C1949h;
import p157r2.InterfaceC2042d;
import p160s2.EnumC2064a;
import p164t2.AbstractC2085f;
import p183z1.C2186g;
import p184z2.InterfaceC2203p;

/* JADX INFO: renamed from: K1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0448c implements InterfaceC0483d, InterfaceC0413h, InterfaceC0980q, InterfaceC0637e, InterfaceC0652E, InterfaceC0733N, InterfaceC1030g, InterfaceC1036m {

    /* JADX INFO: renamed from: h */
    public static volatile C0448c f1013h;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f1014f;

    /* JADX INFO: renamed from: g */
    public Object f1015g;

    public /* synthetic */ C0448c(int i3, Object obj) {
        this.f1014f = i3;
        this.f1015g = obj;
    }

    /* JADX INFO: renamed from: v */
    public static HashMap m916v(BackEvent backEvent) {
        HashMap map = new HashMap(3);
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        map.put("touchOffset", (Float.isNaN(touchX) || Float.isNaN(touchY)) ? null : Arrays.asList(Float.valueOf(touchX), Float.valueOf(touchY)));
        map.put("progress", Float.valueOf(backEvent.getProgress()));
        map.put("swipeEdge", Integer.valueOf(backEvent.getSwipeEdge()));
        return map;
    }

    /* JADX INFO: renamed from: w */
    public static int m917w(int i3, int i4) {
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            i5++;
            if (i5 == i4) {
                i6++;
                i5 = 0;
            } else if (i5 > i4) {
                i6++;
                i5 = 1;
            }
        }
        return i5 + 1 > i4 ? i6 + 1 : i6;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002e  */
    /* JADX INFO: renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void m918x(p098b2.C1024a r34, p047M1.C0515c r35) {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p040K1.C0448c.m918x(b2.a, M1.c):void");
    }

    /* JADX INFO: renamed from: y */
    private final void m919y(C1024a c1024a, C0515c c0515c) {
        String str = (String) c1024a.f2902g;
        str.getClass();
        C0884j c0884j = (C0884j) this.f1015g;
        if (!str.equals("get")) {
            if (!str.equals("put")) {
                c0515c.mo1062c();
                return;
            } else {
                c0884j.f2197b = (byte[]) c1024a.f2903h;
                c0515c.mo1061b(null);
                return;
            }
        }
        c0884j.f2201f = true;
        if (c0884j.f2200e || !c0884j.f2196a) {
            c0515c.mo1061b(C0884j.m1716a(c0884j.f2197b));
        } else {
            c0884j.f2199d = c0515c;
        }
    }

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: b */
    public void mo920b(String str, InterfaceC1028e interfaceC1028e, C0214f c0214f) {
        ((C0773j) this.f1015g).mo920b(str, interfaceC1028e, c0214f);
    }

    @Override // p064R.InterfaceC0637e
    /* JADX INFO: renamed from: c */
    public void mo492c(int i3, Serializable serializable) {
        String str;
        switch (i3) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i3 == 6 || i3 == 7 || i3 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f1015g).setResultCode(i3);
    }

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: e */
    public void mo921e(String str, ByteBuffer byteBuffer) {
        ((C0773j) this.f1015g).mo923s(str, byteBuffer, null);
    }

    @Override // p064R.InterfaceC0637e
    /* JADX INFO: renamed from: f */
    public void mo494f() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p044L2.InterfaceC0483d
    /* JADX INFO: renamed from: g */
    public Object mo384g(InterfaceC0484e interfaceC0484e, InterfaceC2042d interfaceC2042d) throws Throwable {
        Object objMo384g = ((C2186g) this.f1015g).mo384g(new C0424s(interfaceC0484e, 0), interfaceC2042d);
        return objMo384g == EnumC2064a.f5641f ? objMo384g : C1949h.f5410a;
    }

    @Override // p035J.InterfaceC0413h
    public InterfaceC0483d getData() {
        return ((InterfaceC0413h) this.f1015g).getData();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    @Override // p098b2.InterfaceC1036m
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo385h(p098b2.C1024a r23, p047M1.C0515c r24) {
        /*
            Method dump skipped, instruction units count: 1772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p040K1.C0448c.mo385h(b2.a, M1.c):void");
    }

    @Override // p071T.InterfaceC0733N
    /* JADX INFO: renamed from: i */
    public View mo386i(int i3) {
        return ((AbstractC0754t) this.f1015g).m1387o(i3);
    }

    @Override // p071T.InterfaceC0733N
    /* JADX INFO: renamed from: j */
    public int mo387j() {
        AbstractC0754t abstractC0754t = (AbstractC0754t) this.f1015g;
        return abstractC0754t.f1874f - abstractC0754t.m1392t();
    }

    @Override // p071T.InterfaceC0733N
    /* JADX INFO: renamed from: k */
    public int mo388k() {
        return ((AbstractC0754t) this.f1015g).m1391s();
    }

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: m */
    public C0214f mo922m(C1034k c1034k) {
        return ((C0773j) this.f1015g).mo922m(c1034k);
    }

    @Override // p071T.InterfaceC0733N
    /* JADX INFO: renamed from: n */
    public int mo391n(View view) {
        C0755u c0755u = (C0755u) view.getLayoutParams();
        ((AbstractC0754t) this.f1015g).getClass();
        return view.getRight() + ((C0755u) view.getLayoutParams()).f1876a.right + ((ViewGroup.MarginLayoutParams) c0755u).rightMargin;
    }

    @Override // p035J.InterfaceC0413h
    /* JADX INFO: renamed from: o */
    public Object mo895o(InterfaceC2203p interfaceC2203p, AbstractC2085f abstractC2085f) {
        return ((InterfaceC0413h) this.f1015g).mo895o(new C0540c(interfaceC2203p, null), abstractC2085f);
    }

    @Override // p066R1.InterfaceC0652E
    /* JADX INFO: renamed from: p */
    public void mo393p() {
        ((SurfaceHolderCallback2C0653F) this.f1015g).f1532b = null;
    }

    @Override // p071T.InterfaceC0733N
    /* JADX INFO: renamed from: q */
    public int mo394q(View view) {
        C0755u c0755u = (C0755u) view.getLayoutParams();
        ((AbstractC0754t) this.f1015g).getClass();
        return (view.getLeft() - ((C0755u) view.getLayoutParams()).f1876a.left) - ((ViewGroup.MarginLayoutParams) c0755u).leftMargin;
    }

    @Override // p066R1.InterfaceC0652E
    /* JADX INFO: renamed from: r */
    public void mo395r(C1461j c1461j) {
        ((SurfaceHolderCallback2C0653F) this.f1015g).f1532b = c1461j;
    }

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: s */
    public void mo923s(String str, ByteBuffer byteBuffer, InterfaceC1029f interfaceC1029f) {
        ((C0773j) this.f1015g).mo923s(str, byteBuffer, interfaceC1029f);
    }

    @Override // androidx.lifecycle.InterfaceC0980q
    /* JADX INFO: renamed from: t */
    public void mo924t(Object obj) {
        if (((InterfaceC0974k) obj) != null) {
            DialogInterfaceOnCancelListenerC0584f dialogInterfaceOnCancelListenerC0584f = (DialogInterfaceOnCancelListenerC0584f) this.f1015g;
            if (dialogInterfaceOnCancelListenerC0584f.f1358q) {
                dialogInterfaceOnCancelListenerC0584f.getClass();
                throw new IllegalStateException("Fragment " + dialogInterfaceOnCancelListenerC0584f + " did not return a View from onCreateView() or this was called before onCreateView().");
            }
        }
    }

    @Override // p098b2.InterfaceC1030g
    /* JADX INFO: renamed from: u */
    public void mo925u(String str, InterfaceC1028e interfaceC1028e) {
        ((C0773j) this.f1015g).mo920b(str, interfaceC1028e, null);
    }

    public C0448c(int i3) {
        this.f1014f = i3;
        switch (i3) {
            case 2:
                break;
            case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                this.f1015g = new AtomicBoolean(false);
                break;
            case 15:
                this.f1015g = new SparseIntArray();
                break;
            case 29:
                this.f1015g = new LinkedHashMap();
                break;
            default:
                this.f1015g = new HashSet();
                break;
        }
    }

    public C0448c(C0765b c0765b, int i3) {
        this.f1014f = i3;
        switch (i3) {
            case 21:
                new C0098d(c0765b, "flutter/mousecursor", C1042s.f2916a, 19).m423P(new C0087k(20, this));
                break;
            case 22:
            case 23:
            case 24:
            default:
                C0214f c0214f = new C0214f(10);
                C0098d c0098d = new C0098d(c0765b, "flutter/backgesture", C1042s.f2916a, 19);
                this.f1015g = c0098d;
                c0098d.m423P(c0214f);
                break;
            case 25:
                new C0098d(c0765b, "flutter/scribe", C1034k.f2912a, 19).m423P(new C0087k(24, this));
                break;
            case 26:
                new C0098d(c0765b, "flutter/sensitivecontent", C1042s.f2916a, 19).m423P(new C0087k(25, this));
                break;
            case 27:
                new C0098d(c0765b, "flutter/spellcheck", C1042s.f2916a, 19).m423P(new C0087k(26, this));
                break;
        }
    }

    public C0448c(InterfaceC1030g interfaceC1030g) {
        this.f1014f = 19;
        this.f1015g = new C0271C(interfaceC1030g, "flutter/keyevent", (InterfaceC1035l) C1033j.f2911a, (C0214f) null);
    }

    public C0448c(RunnableC0272D runnableC0272D) {
        this.f1014f = 1;
        this.f1015g = new CopyOnWriteArrayList();
        new HashMap();
    }

    @Override // p066R1.InterfaceC0652E
    /* JADX INFO: renamed from: a */
    public void mo381a() {
    }
}

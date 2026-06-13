package K1;

import G0.f;
import I1.C;
import I1.D;
import J.C0087s;
import J.InterfaceC0077h;
import L2.d;
import M.k;
import R.e;
import R1.E;
import R1.F;
import T.N;
import T.t;
import T.u;
import T1.j;
import a2.C0131j;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.window.BackEvent;
import androidx.lifecycle.q;
import androidx.profileinstaller.ProfileInstallReceiver;
import b2.C0184a;
import b2.g;
import b2.l;
import b2.m;
import b2.s;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p2.C0638h;
import r2.InterfaceC0670d;
import s2.EnumC0678a;
import z2.p;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d, InterfaceC0077h, q, e, E, N, g, m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile c f968h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f970g;

    public /* synthetic */ c(int i3, Object obj) {
        this.f969f = i3;
        this.f970g = obj;
    }

    public static HashMap v(BackEvent backEvent) {
        HashMap map = new HashMap(3);
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        map.put("touchOffset", (Float.isNaN(touchX) || Float.isNaN(touchY)) ? null : Arrays.asList(Float.valueOf(touchX), Float.valueOf(touchY)));
        map.put("progress", Float.valueOf(backEvent.getProgress()));
        map.put("swipeEdge", Integer.valueOf(backEvent.getSwipeEdge()));
        return map;
    }

    public static int w(int i3, int i4) {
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void x(b2.C0184a r34, M1.c r35) {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.c.x(b2.a, M1.c):void");
    }

    private final void y(C0184a c0184a, M1.c cVar) {
        String str = (String) c0184a.f2767g;
        str.getClass();
        C0131j c0131j = (C0131j) this.f970g;
        if (!str.equals("get")) {
            if (!str.equals("put")) {
                cVar.c();
                return;
            } else {
                c0131j.f2095b = (byte[]) c0184a.f2768h;
                cVar.b(null);
                return;
            }
        }
        c0131j.f2098f = true;
        if (c0131j.e || !c0131j.f2094a) {
            cVar.b(C0131j.a(c0131j.f2095b));
        } else {
            c0131j.f2097d = cVar;
        }
    }

    @Override // b2.g
    public void b(String str, b2.e eVar, f fVar) {
        ((j) this.f970g).b(str, eVar, fVar);
    }

    @Override // R.e
    public void c(int i3, Serializable serializable) {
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
            case k.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case k.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case k.BYTES_FIELD_NUMBER /* 8 */:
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
        ((ProfileInstallReceiver) this.f970g).setResultCode(i3);
    }

    @Override // b2.g
    public void e(String str, ByteBuffer byteBuffer) {
        ((j) this.f970g).s(str, byteBuffer, null);
    }

    @Override // R.e
    public void f() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // L2.d
    public Object g(L2.e eVar, InterfaceC0670d interfaceC0670d) throws Throwable {
        Object objG = ((z1.g) this.f970g).g(new C0087s(eVar, 0), interfaceC0670d);
        return objG == EnumC0678a.f5389f ? objG : C0638h.f5170a;
    }

    @Override // J.InterfaceC0077h
    public d getData() {
        return ((InterfaceC0077h) this.f970g).getData();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    @Override // b2.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h(b2.C0184a r23, M1.c r24) {
        /*
            Method dump skipped, instruction units count: 1772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.c.h(b2.a, M1.c):void");
    }

    @Override // T.N
    public View i(int i3) {
        return ((t) this.f970g).o(i3);
    }

    @Override // T.N
    public int j() {
        t tVar = (t) this.f970g;
        return tVar.f1788f - tVar.t();
    }

    @Override // T.N
    public int k() {
        return ((t) this.f970g).s();
    }

    @Override // b2.g
    public f m(b2.k kVar) {
        return ((j) this.f970g).m(kVar);
    }

    @Override // T.N
    public int n(View view) {
        u uVar = (u) view.getLayoutParams();
        ((t) this.f970g).getClass();
        return view.getRight() + ((u) view.getLayoutParams()).f1790a.right + ((ViewGroup.MarginLayoutParams) uVar).rightMargin;
    }

    @Override // J.InterfaceC0077h
    public Object o(p pVar, t2.f fVar) {
        return ((InterfaceC0077h) this.f970g).o(new N.c(pVar, null), fVar);
    }

    @Override // R1.E
    public void p() {
        ((F) this.f970g).f1470b = null;
    }

    @Override // T.N
    public int q(View view) {
        u uVar = (u) view.getLayoutParams();
        ((t) this.f970g).getClass();
        return (view.getLeft() - ((u) view.getLayoutParams()).f1790a.left) - ((ViewGroup.MarginLayoutParams) uVar).leftMargin;
    }

    @Override // R1.E
    public void r(io.flutter.embedding.engine.renderer.j jVar) {
        ((F) this.f970g).f1470b = jVar;
    }

    @Override // b2.g
    public void s(String str, ByteBuffer byteBuffer, b2.f fVar) {
        ((j) this.f970g).s(str, byteBuffer, fVar);
    }

    @Override // androidx.lifecycle.q
    public void t(Object obj) {
        if (((androidx.lifecycle.k) obj) != null) {
            O.f fVar = (O.f) this.f970g;
            if (fVar.f1306q) {
                fVar.getClass();
                throw new IllegalStateException("Fragment " + fVar + " did not return a View from onCreateView() or this was called before onCreateView().");
            }
        }
    }

    @Override // b2.g
    public void u(String str, b2.e eVar) {
        ((j) this.f970g).b(str, eVar, null);
    }

    public c(int i3) {
        this.f969f = i3;
        switch (i3) {
            case 2:
                break;
            case k.DOUBLE_FIELD_NUMBER /* 7 */:
                this.f970g = new AtomicBoolean(false);
                break;
            case 15:
                this.f970g = new SparseIntArray();
                break;
            case 29:
                this.f970g = new LinkedHashMap();
                break;
            default:
                this.f970g = new HashSet();
                break;
        }
    }

    public c(T1.b bVar, int i3) {
        this.f969f = i3;
        switch (i3) {
            case 21:
                new C0.d(bVar, "flutter/mousecursor", s.f2781a, 19).P(new C.k(20, this));
                break;
            case 22:
            case 23:
            case 24:
            default:
                f fVar = new f(10);
                C0.d dVar = new C0.d(bVar, "flutter/backgesture", s.f2781a, 19);
                this.f970g = dVar;
                dVar.P(fVar);
                break;
            case 25:
                new C0.d(bVar, "flutter/scribe", b2.k.f2777a, 19).P(new C.k(24, this));
                break;
            case 26:
                new C0.d(bVar, "flutter/sensitivecontent", s.f2781a, 19).P(new C.k(25, this));
                break;
            case 27:
                new C0.d(bVar, "flutter/spellcheck", s.f2781a, 19).P(new C.k(26, this));
                break;
        }
    }

    public c(g gVar) {
        this.f969f = 19;
        this.f970g = new C(gVar, "flutter/keyevent", (l) b2.j.f2776a, (f) null);
    }

    public c(D d3) {
        this.f969f = 1;
        this.f970g = new CopyOnWriteArrayList();
        new HashMap();
    }

    @Override // R1.E
    public void a() {
    }
}

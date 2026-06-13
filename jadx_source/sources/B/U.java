package B;

import android.os.Build;
import android.view.View;
import java.util.Objects;
import u.C0697c;

/* JADX INFO: loaded from: classes.dex */
public class U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f55b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f56a;

    static {
        int i3 = Build.VERSION.SDK_INT;
        (i3 >= 30 ? new L() : i3 >= 29 ? new K() : new I()).b().f57a.a().f57a.b().f57a.c();
    }

    public U(W w) {
        this.f56a = w;
    }

    public W a() {
        return this.f56a;
    }

    public W b() {
        return this.f56a;
    }

    public W c() {
        return this.f56a;
    }

    public C0006g e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u3 = (U) obj;
        return l() == u3.l() && k() == u3.k() && Objects.equals(i(), u3.i()) && Objects.equals(g(), u3.g()) && Objects.equals(e(), u3.e());
    }

    public C0697c f() {
        return i();
    }

    public C0697c g() {
        return C0697c.e;
    }

    public C0697c h() {
        return i();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(l()), Boolean.valueOf(k()), i(), g(), e());
    }

    public C0697c i() {
        return C0697c.e;
    }

    public C0697c j() {
        return i();
    }

    public boolean k() {
        return false;
    }

    public boolean l() {
        return false;
    }

    public boolean m(int i3) {
        return true;
    }

    public void d(View view) {
    }

    public void n(C0697c[] c0697cArr) {
    }

    public void o(W w) {
    }

    public void p(C0697c c0697c) {
    }
}

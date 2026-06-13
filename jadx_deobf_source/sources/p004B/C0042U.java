package p004B;

import android.os.Build;
import android.view.View;
import java.util.Objects;
import p165u.C2088c;

/* JADX INFO: renamed from: B.U */
/* JADX INFO: loaded from: classes.dex */
public class C0042U {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f57b = 0;

    /* JADX INFO: renamed from: a */
    public final C0044W f58a;

    static {
        int i3 = Build.VERSION.SDK_INT;
        (i3 >= 30 ? new C0034L() : i3 >= 29 ? new C0033K() : new C0031I()).mo55b().f59a.mo106a().f59a.mo101b().f59a.mo102c();
    }

    public C0042U(C0044W c0044w) {
        this.f58a = c0044w;
    }

    /* JADX INFO: renamed from: a */
    public C0044W mo106a() {
        return this.f58a;
    }

    /* JADX INFO: renamed from: b */
    public C0044W mo101b() {
        return this.f58a;
    }

    /* JADX INFO: renamed from: c */
    public C0044W mo102c() {
        return this.f58a;
    }

    /* JADX INFO: renamed from: e */
    public C0054g mo107e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0042U)) {
            return false;
        }
        C0042U c0042u = (C0042U) obj;
        return mo94l() == c0042u.mo94l() && mo104k() == c0042u.mo104k() && Objects.equals(mo93i(), c0042u.mo93i()) && Objects.equals(mo103g(), c0042u.mo103g()) && Objects.equals(mo107e(), c0042u.mo107e());
    }

    /* JADX INFO: renamed from: f */
    public C2088c mo108f() {
        return mo93i();
    }

    /* JADX INFO: renamed from: g */
    public C2088c mo103g() {
        return C2088c.f5668e;
    }

    /* JADX INFO: renamed from: h */
    public C2088c mo109h() {
        return mo93i();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(mo94l()), Boolean.valueOf(mo104k()), mo93i(), mo103g(), mo107e());
    }

    /* JADX INFO: renamed from: i */
    public C2088c mo93i() {
        return C2088c.f5668e;
    }

    /* JADX INFO: renamed from: j */
    public C2088c mo110j() {
        return mo93i();
    }

    /* JADX INFO: renamed from: k */
    public boolean mo104k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo94l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo95m(int i3) {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public void mo92d(View view) {
    }

    /* JADX INFO: renamed from: n */
    public void mo96n(C2088c[] c2088cArr) {
    }

    /* JADX INFO: renamed from: o */
    public void mo97o(C0044W c0044w) {
    }

    /* JADX INFO: renamed from: p */
    public void mo105p(C2088c c2088c) {
    }
}

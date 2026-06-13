package p047M1;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Objects;
import p009C0.C0098d;
import p033I1.RunnableC0272D;
import p033I1.RunnableC0300m;
import p073T1.C0770g;
import p094a2.C0884j;
import p098b2.C1024a;
import p098b2.InterfaceC1037n;
import p098b2.InterfaceC1038o;

/* JADX INFO: renamed from: M1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0515c implements InterfaceC1037n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1210a;

    /* JADX INFO: renamed from: b */
    public final Object f1211b;

    /* JADX INFO: renamed from: c */
    public final Object f1212c;

    public /* synthetic */ C0515c(Object obj, int i3, Object obj2) {
        this.f1210a = i3;
        this.f1212c = obj;
        this.f1211b = obj2;
    }

    @Override // p098b2.InterfaceC1037n
    /* JADX INFO: renamed from: a */
    public final void mo1060a(String str, String str2, Object obj) {
        switch (this.f1210a) {
            case 0:
                ((Handler) this.f1212c).post(new RunnableC0514b(this, str, str2, obj, 0));
                break;
            case 1:
                Log.e("RestorationChannel", "Error " + str + " while sending restoration data to framework: " + str2);
                break;
            default:
                ((C0770g) this.f1211b).mo1254a(((InterfaceC1038o) ((C0098d) ((C1024a) this.f1212c).f2903h).f126i).mo2246f(str, str2, obj));
                break;
        }
    }

    @Override // p098b2.InterfaceC1037n
    /* JADX INFO: renamed from: b */
    public final void mo1061b(Object obj) {
        switch (this.f1210a) {
            case 0:
                ((Handler) this.f1212c).post(new RunnableC0300m(this, 2, obj));
                break;
            case 1:
                ((C0884j) this.f1212c).f2197b = (byte[]) this.f1211b;
                break;
            default:
                ((C0770g) this.f1211b).mo1254a(((InterfaceC1038o) ((C0098d) ((C1024a) this.f1212c).f2903h).f126i).mo2241a(obj));
                break;
        }
    }

    @Override // p098b2.InterfaceC1037n
    /* JADX INFO: renamed from: c */
    public final void mo1062c() {
        switch (this.f1210a) {
            case 0:
                Handler handler = (Handler) this.f1212c;
                C0515c c0515c = (C0515c) this.f1211b;
                Objects.requireNonNull(c0515c);
                handler.post(new RunnableC0272D(2, c0515c));
                break;
            case 1:
                break;
            default:
                ((C0770g) this.f1211b).mo1254a(null);
                break;
        }
    }

    public C0515c(C0515c c0515c) {
        this.f1210a = 0;
        this.f1212c = new Handler(Looper.getMainLooper());
        this.f1211b = c0515c;
    }

    /* JADX INFO: renamed from: d */
    private final void m1059d() {
    }
}

package M1;

import I1.D;
import I1.RunnableC0038m;
import T1.g;
import a2.C0131j;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import b2.C0184a;
import b2.n;
import b2.o;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1162c;

    public /* synthetic */ c(Object obj, int i3, Object obj2) {
        this.f1160a = i3;
        this.f1162c = obj;
        this.f1161b = obj2;
    }

    @Override // b2.n
    public final void a(String str, String str2, Object obj) {
        switch (this.f1160a) {
            case 0:
                ((Handler) this.f1162c).post(new b(this, str, str2, obj, 0));
                break;
            case 1:
                Log.e("RestorationChannel", "Error " + str + " while sending restoration data to framework: " + str2);
                break;
            default:
                ((g) this.f1161b).a(((o) ((C0.d) ((C0184a) this.f1162c).f2768h).f117i).f(str, str2, obj));
                break;
        }
    }

    @Override // b2.n
    public final void b(Object obj) {
        switch (this.f1160a) {
            case 0:
                ((Handler) this.f1162c).post(new RunnableC0038m(this, 2, obj));
                break;
            case 1:
                ((C0131j) this.f1162c).f2095b = (byte[]) this.f1161b;
                break;
            default:
                ((g) this.f1161b).a(((o) ((C0.d) ((C0184a) this.f1162c).f2768h).f117i).a(obj));
                break;
        }
    }

    @Override // b2.n
    public final void c() {
        switch (this.f1160a) {
            case 0:
                Handler handler = (Handler) this.f1162c;
                c cVar = (c) this.f1161b;
                Objects.requireNonNull(cVar);
                handler.post(new D(2, cVar));
                break;
            case 1:
                break;
            default:
                ((g) this.f1161b).a(null);
                break;
        }
    }

    public c(c cVar) {
        this.f1160a = 0;
        this.f1162c = new Handler(Looper.getMainLooper());
        this.f1161b = cVar;
    }

    private final void d() {
    }
}

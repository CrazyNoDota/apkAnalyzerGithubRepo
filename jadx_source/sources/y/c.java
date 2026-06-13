package y;

import I1.E;
import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f5541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f5542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E f5543d;
    public final /* synthetic */ int e;

    public /* synthetic */ c(String str, Context context, E e, int i3, int i4) {
        this.f5540a = i4;
        this.f5541b = str;
        this.f5542c = context;
        this.f5543d = e;
        this.e = i3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f5540a) {
            case 0:
                return f.a(this.f5541b, this.f5542c, this.f5543d, this.e);
            default:
                try {
                    return f.a(this.f5541b, this.f5542c, this.f5543d, this.e);
                } catch (Throwable unused) {
                    return new e(-3);
                }
        }
    }
}

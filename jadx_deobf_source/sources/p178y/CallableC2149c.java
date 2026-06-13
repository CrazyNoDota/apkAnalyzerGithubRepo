package p178y;

import android.content.Context;
import java.util.concurrent.Callable;
import p033I1.C0273E;

/* JADX INFO: renamed from: y.c */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC2149c implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5800a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f5801b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f5802c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0273E f5803d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f5804e;

    public /* synthetic */ CallableC2149c(String str, Context context, C0273E c0273e, int i3, int i4) {
        this.f5800a = i4;
        this.f5801b = str;
        this.f5802c = context;
        this.f5803d = c0273e;
        this.f5804e = i3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f5800a) {
            case 0:
                return AbstractC2152f.m3988a(this.f5801b, this.f5802c, this.f5803d, this.f5804e);
            default:
                try {
                    return AbstractC2152f.m3988a(this.f5801b, this.f5802c, this.f5803d, this.f5804e);
                } catch (Throwable unused) {
                    return new C2151e(-3);
                }
        }
    }
}

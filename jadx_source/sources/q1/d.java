package q1;

import b0.n;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f5255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Runnable f5256h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f5257i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f5258j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f5259k;

    public /* synthetic */ d(g gVar, Runnable runnable, long j3, long j4, TimeUnit timeUnit, int i3) {
        this.f5254f = i3;
        this.f5255g = gVar;
        this.f5256h = runnable;
        this.f5257i = j3;
        this.f5258j = j4;
        this.f5259k = timeUnit;
    }

    @Override // q1.h
    public final ScheduledFuture a(n nVar) {
        switch (this.f5254f) {
            case 0:
                g gVar = this.f5255g;
                gVar.getClass();
                return gVar.f5268g.scheduleAtFixedRate(new e(gVar, this.f5256h, nVar, 0), this.f5257i, this.f5258j, this.f5259k);
            default:
                g gVar2 = this.f5255g;
                gVar2.getClass();
                return gVar2.f5268g.scheduleWithFixedDelay(new e(gVar2, this.f5256h, nVar, 2), this.f5257i, this.f5258j, this.f5259k);
        }
    }
}

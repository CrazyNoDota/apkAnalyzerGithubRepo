package q1;

import b0.n;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f5260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f5261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Runnable f5262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n f5263i;

    public /* synthetic */ e(g gVar, Runnable runnable, n nVar, int i3) {
        this.f5260f = i3;
        this.f5261g = gVar;
        this.f5262h = runnable;
        this.f5263i = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5260f) {
            case 0:
                g gVar = this.f5261g;
                gVar.getClass();
                final n nVar = this.f5263i;
                final Runnable runnable = this.f5262h;
                final int i3 = 0;
                gVar.f5267f.execute(new Runnable() { // from class: q1.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i3) {
                            case 0:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e) {
                                    nVar.k(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable.run();
                                    return;
                                } catch (Exception e3) {
                                    nVar.k(e3);
                                    return;
                                }
                            default:
                                Runnable runnable2 = runnable;
                                n nVar2 = nVar;
                                try {
                                    runnable2.run();
                                    i iVar = (i) nVar2.f2760f;
                                    iVar.getClass();
                                    if (p.g.f5104k.c(iVar, null, p.g.f5105l)) {
                                        p.g.d(iVar);
                                        return;
                                    }
                                    return;
                                } catch (Exception e4) {
                                    nVar2.k(e4);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                g gVar2 = this.f5261g;
                gVar2.getClass();
                final n nVar2 = this.f5263i;
                final Runnable runnable2 = this.f5262h;
                final int i4 = 2;
                gVar2.f5267f.execute(new Runnable() { // from class: q1.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i4) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    nVar2.k(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e3) {
                                    nVar2.k(e3);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable2;
                                n nVar22 = nVar2;
                                try {
                                    runnable22.run();
                                    i iVar = (i) nVar22.f2760f;
                                    iVar.getClass();
                                    if (p.g.f5104k.c(iVar, null, p.g.f5105l)) {
                                        p.g.d(iVar);
                                        return;
                                    }
                                    return;
                                } catch (Exception e4) {
                                    nVar22.k(e4);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                g gVar3 = this.f5261g;
                gVar3.getClass();
                final n nVar3 = this.f5263i;
                final Runnable runnable3 = this.f5262h;
                final int i5 = 1;
                gVar3.f5267f.execute(new Runnable() { // from class: q1.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        switch (i5) {
                            case 0:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e) {
                                    nVar3.k(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e3) {
                                    nVar3.k(e3);
                                    return;
                                }
                            default:
                                Runnable runnable22 = runnable3;
                                n nVar22 = nVar3;
                                try {
                                    runnable22.run();
                                    i iVar = (i) nVar22.f2760f;
                                    iVar.getClass();
                                    if (p.g.f5104k.c(iVar, null, p.g.f5105l)) {
                                        p.g.d(iVar);
                                        return;
                                    }
                                    return;
                                } catch (Exception e4) {
                                    nVar22.k(e4);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}

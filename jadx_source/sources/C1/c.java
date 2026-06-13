package C1;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f156g;

    public /* synthetic */ c(d dVar, int i3) {
        this.f155f = i3;
        this.f156g = dVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        D1.b bVarB;
        D1.b bVarG;
        switch (this.f155f) {
            case 0:
                this.f156g.a();
                return;
            case 1:
                this.f156g.a();
                return;
            default:
                d dVar = this.f156g;
                dVar.getClass();
                Object obj = d.f157m;
                synchronized (obj) {
                    try {
                        m1.g gVar = dVar.f158a;
                        gVar.a();
                        z1.g gVarK = z1.g.k(gVar.f4863a);
                        try {
                            bVarB = dVar.f160c.B();
                            if (gVarK != null) {
                                gVarK.C();
                            }
                        } catch (Throwable th) {
                            if (gVarK != null) {
                                gVarK.C();
                            }
                            throw th;
                        }
                    } finally {
                    }
                }
                try {
                    int i3 = bVarB.f218b;
                    if (i3 == 5) {
                        bVarG = dVar.g(bVarB);
                    } else {
                        if (i3 == 3) {
                            bVarG = dVar.g(bVarB);
                        } else if (!dVar.f161d.a(bVarB)) {
                            return;
                        } else {
                            bVarG = dVar.b(bVarB);
                        }
                    }
                    synchronized (obj) {
                        try {
                            m1.g gVar2 = dVar.f158a;
                            gVar2.a();
                            z1.g gVarK2 = z1.g.k(gVar2.f4863a);
                            try {
                                dVar.f160c.y(bVarG);
                                if (gVarK2 != null) {
                                    gVarK2.C();
                                }
                            } catch (Throwable th2) {
                                if (gVarK2 != null) {
                                    gVarK2.C();
                                }
                                throw th2;
                            }
                        } finally {
                        }
                    }
                    synchronized (dVar) {
                        try {
                            if (dVar.f167k.size() != 0 && !TextUtils.equals(bVarB.f217a, bVarG.f217a)) {
                                Iterator it = dVar.f167k.iterator();
                                if (it.hasNext()) {
                                    if (it.next() != null) {
                                        throw new ClassCastException();
                                    }
                                    throw null;
                                }
                            }
                        } finally {
                        }
                    }
                    if (bVarG.f218b == 4) {
                        String str = bVarG.f217a;
                        synchronized (dVar) {
                            dVar.f166j = str;
                        }
                    }
                    int i4 = bVarG.f218b;
                    if (i4 == 5) {
                        dVar.h(new f());
                        return;
                    } else if (i4 == 2 || i4 == 1) {
                        dVar.h(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        dVar.i(bVarG);
                        return;
                    }
                } catch (f e) {
                    dVar.h(e);
                    return;
                }
        }
    }
}

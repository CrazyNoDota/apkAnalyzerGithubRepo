package p156r0;

import java.io.Closeable;
import p096b0.C1022o;
import p146o2.InterfaceC1913a;
import p179y0.C2163h;
import p179y0.InterfaceC2159d;

/* JADX INFO: renamed from: r0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2033j implements Closeable {

    /* JADX INFO: renamed from: f */
    public InterfaceC1913a f5600f;

    /* JADX INFO: renamed from: g */
    public C1022o f5601g;

    /* JADX INFO: renamed from: h */
    public InterfaceC1913a f5602h;

    /* JADX INFO: renamed from: i */
    public C1022o f5603i;

    /* JADX INFO: renamed from: j */
    public InterfaceC1913a f5604j;

    /* JADX INFO: renamed from: k */
    public InterfaceC1913a f5605k;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((C2163h) ((InterfaceC2159d) this.f5604j.get())).close();
    }
}

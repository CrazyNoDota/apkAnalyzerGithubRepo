package w1;

import t1.C0688b;
import t1.C0689c;
import t1.InterfaceC0693g;

/* JADX INFO: loaded from: classes.dex */
public final class h implements InterfaceC0693g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5495a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5496b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0689c f5497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f5498d;

    public h(f fVar) {
        this.f5498d = fVar;
    }

    @Override // t1.InterfaceC0693g
    public final InterfaceC0693g a(String str) {
        if (this.f5495a) {
            throw new C0688b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f5495a = true;
        this.f5498d.b(this.f5497c, str, this.f5496b);
        return this;
    }

    @Override // t1.InterfaceC0693g
    public final InterfaceC0693g b(boolean z3) {
        if (this.f5495a) {
            throw new C0688b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f5495a = true;
        this.f5498d.a(this.f5497c, z3 ? 1 : 0, this.f5496b);
        return this;
    }
}

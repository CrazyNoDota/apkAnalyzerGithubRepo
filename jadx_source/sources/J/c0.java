package J;

import a.AbstractC0119a;
import r2.C0668b;
import r2.C0676j;
import r2.InterfaceC0673g;
import r2.InterfaceC0674h;
import r2.InterfaceC0675i;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements InterfaceC0673g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c0 f844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O f845g;

    public c0(c0 c0Var, O o3) {
        A2.i.e(o3, "instance");
        this.f844f = c0Var;
        this.f845g = o3;
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0675i c(InterfaceC0674h interfaceC0674h) {
        return AbstractC0119a.m0(this, interfaceC0674h);
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0675i d(InterfaceC0675i interfaceC0675i) {
        A2.i.e(interfaceC0675i, "context");
        return interfaceC0675i == C0676j.f5373f ? this : (InterfaceC0675i) interfaceC0675i.e(this, C0668b.f5368i);
    }

    @Override // r2.InterfaceC0675i
    public final Object e(Object obj, z2.p pVar) {
        return pVar.i(obj, this);
    }

    public final void f(O o3) {
        if (this.f845g == o3) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        c0 c0Var = this.f844f;
        if (c0Var != null) {
            c0Var.f(o3);
        }
    }

    @Override // r2.InterfaceC0673g
    public final InterfaceC0674h getKey() {
        return b0.f841f;
    }

    @Override // r2.InterfaceC0675i
    public final InterfaceC0673g n(InterfaceC0674h interfaceC0674h) {
        return AbstractC0119a.c0(this, interfaceC0674h);
    }
}

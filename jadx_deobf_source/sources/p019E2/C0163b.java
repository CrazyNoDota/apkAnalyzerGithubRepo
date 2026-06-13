package p019E2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p007B2.InterfaceC0076a;

/* JADX INFO: renamed from: E2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0163b implements Iterator, InterfaceC0076a {

    /* JADX INFO: renamed from: f */
    public final int f269f;

    /* JADX INFO: renamed from: g */
    public final int f270g;

    /* JADX INFO: renamed from: h */
    public boolean f271h;

    /* JADX INFO: renamed from: i */
    public int f272i;

    public C0163b(int i3, int i4, int i5) {
        this.f269f = i5;
        this.f270g = i4;
        boolean z3 = false;
        if (i5 <= 0 ? i3 >= i4 : i3 <= i4) {
            z3 = true;
        }
        this.f271h = z3;
        this.f272i = z3 ? i3 : i4;
    }

    /* JADX INFO: renamed from: a */
    public final int m533a() {
        int i3 = this.f272i;
        if (i3 != this.f270g) {
            this.f272i = this.f269f + i3;
        } else {
            if (!this.f271h) {
                throw new NoSuchElementException();
            }
            this.f271h = false;
        }
        return i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f271h;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(m533a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.play_billing.C1134a1;
import com.google.crypto.tink.shaded.protobuf.C1273h;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0924d implements Iterator {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f2581f = 0;

    /* JADX INFO: renamed from: g */
    public int f2582g = 0;

    /* JADX INFO: renamed from: h */
    public final int f2583h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object f2584i;

    public C0924d(C1134a1 c1134a1) {
        this.f2584i = c1134a1;
        this.f2583h = c1134a1.mo2412i();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2581f) {
            case 0:
                if (this.f2582g < this.f2583h) {
                }
                break;
            case 1:
                if (this.f2582g < this.f2583h) {
                }
                break;
            default:
                if (this.f2582g < this.f2583h) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2581f) {
            case 0:
                int i3 = this.f2582g;
                if (i3 >= this.f2583h) {
                    throw new NoSuchElementException();
                }
                this.f2582g = i3 + 1;
                return Byte.valueOf(((C0930g) this.f2584i).mo1944l(i3));
            case 1:
                int i4 = this.f2582g;
                if (i4 >= this.f2583h) {
                    throw new NoSuchElementException();
                }
                this.f2582g = i4 + 1;
                return Byte.valueOf(((C1134a1) this.f2584i).mo2411h(i4));
            default:
                int i5 = this.f2582g;
                if (i5 >= this.f2583h) {
                    throw new NoSuchElementException();
                }
                this.f2582g = i5 + 1;
                return Byte.valueOf(((C1273h) this.f2584i).mo2804m(i5));
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2581f) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C0924d(C0930g c0930g) {
        this.f2584i = c0930g;
        this.f2583h = c0930g.size();
    }

    public C0924d(C1273h c1273h) {
        this.f2584i = c1273h;
        this.f2583h = c1273h.size();
    }
}

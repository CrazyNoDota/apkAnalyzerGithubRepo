package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.play_billing.C0197a1;
import com.google.crypto.tink.shaded.protobuf.C0279h;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0140d implements Iterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2461f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2462g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2463h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f2464i;

    public C0140d(C0197a1 c0197a1) {
        this.f2464i = c0197a1;
        this.f2463h = c0197a1.i();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2461f) {
            case 0:
                if (this.f2462g < this.f2463h) {
                }
                break;
            case 1:
                if (this.f2462g < this.f2463h) {
                }
                break;
            default:
                if (this.f2462g < this.f2463h) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2461f) {
            case 0:
                int i3 = this.f2462g;
                if (i3 >= this.f2463h) {
                    throw new NoSuchElementException();
                }
                this.f2462g = i3 + 1;
                return Byte.valueOf(((C0143g) this.f2464i).l(i3));
            case 1:
                int i4 = this.f2462g;
                if (i4 >= this.f2463h) {
                    throw new NoSuchElementException();
                }
                this.f2462g = i4 + 1;
                return Byte.valueOf(((C0197a1) this.f2464i).h(i4));
            default:
                int i5 = this.f2462g;
                if (i5 >= this.f2463h) {
                    throw new NoSuchElementException();
                }
                this.f2462g = i5 + 1;
                return Byte.valueOf(((C0279h) this.f2464i).m(i5));
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2461f) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C0140d(C0143g c0143g) {
        this.f2464i = c0143g;
        this.f2463h = c0143g.size();
    }

    public C0140d(C0279h c0279h) {
        this.f2464i = c0279h;
        this.f2463h = c0279h.size();
    }
}

package p059P2;

import android.view.KeyCharacterMap;

/* JADX INFO: renamed from: P2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0614i {

    /* JADX INFO: renamed from: a */
    public int f1428a;

    public C0614i() {
        this.f1428a = 0;
    }

    /* JADX INFO: renamed from: a */
    public Character m1171a(int i3) {
        char c3 = (char) i3;
        if ((Integer.MIN_VALUE & i3) != 0) {
            int i4 = i3 & Integer.MAX_VALUE;
            int i5 = this.f1428a;
            if (i5 != 0) {
                this.f1428a = KeyCharacterMap.getDeadChar(i5, i4);
            } else {
                this.f1428a = i4;
            }
        } else {
            int i6 = this.f1428a;
            if (i6 != 0) {
                int deadChar = KeyCharacterMap.getDeadChar(i6, i3);
                if (deadChar > 0) {
                    c3 = (char) deadChar;
                }
                this.f1428a = 0;
            }
        }
        return Character.valueOf(c3);
    }

    public C0614i(int i3) {
        this.f1428a = i3;
    }
}

package io.flutter.view;

import I1.C;
import android.graphics.Rect;
import android.opengl.Matrix;
import android.text.SpannableString;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f3981A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public String f3982B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f3983C;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f3986F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f3987G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f3988H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f3989I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public float f3990J;
    public String K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f3991L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f3992M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public float f3993N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public float f3994O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f3995P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float[] f3996Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public f f3997R;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public ArrayList f4000U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public e f4001V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public e f4002W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public float[] f4004Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f4006a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float[] f4007a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Rect f4009b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4011d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4017k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f4018l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4019m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4020n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f4021o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f4022p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f4023q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f4024r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f4025s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f4026t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f4027u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f4028v;
    public ArrayList w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f4029x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList f4030y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f4031z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4008b = -1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f3984D = -1;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f3985E = false;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final ArrayList f3998S = new ArrayList();

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final ArrayList f3999T = new ArrayList();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f4003X = true;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f4005Z = true;

    public f(g gVar) {
        this.f4006a = gVar;
    }

    public static ArrayList C(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
        int i3 = byteBuffer.getInt();
        if (i3 == -1) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = byteBuffer.getInt();
            int i6 = byteBuffer.getInt();
            int i7 = M.j.c(2)[byteBuffer.getInt()];
            int iB = M.j.b(i7);
            if (iB == 0) {
                byteBuffer.getInt();
                i iVar = new i();
                iVar.f4057a = i5;
                iVar.f4058b = i6;
                iVar.f4059c = i7;
                arrayList.add(iVar);
            } else if (iB == 1) {
                ByteBuffer byteBuffer2 = byteBufferArr[byteBuffer.getInt()];
                h hVar = new h();
                hVar.f4057a = i5;
                hVar.f4058b = i6;
                hVar.f4059c = i7;
                hVar.f4056d = StandardCharsets.UTF_8.decode(byteBuffer2).toString();
                arrayList.add(hVar);
            }
        }
        return arrayList;
    }

    public static void G(float[] fArr, float[] fArr2, float[] fArr3) {
        Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr3, 0);
        float f2 = fArr[3];
        fArr[0] = fArr[0] / f2;
        fArr[1] = fArr[1] / f2;
        fArr[2] = fArr[2] / f2;
        fArr[3] = 0.0f;
    }

    public static Rect d(f fVar) {
        return fVar.f4009b0;
    }

    public static boolean j(f fVar, d dVar) {
        return (fVar.f4011d & dVar.f3976f) != 0;
    }

    public static SpannableString r(f fVar) {
        C c3 = new C();
        c3.f512f = fVar.f4024r;
        c3.f513g = fVar.f4025s;
        c3.f514h = fVar.A();
        return c3.b();
    }

    public static CharSequence s(f fVar) {
        C c3 = new C();
        c3.f512f = fVar.f4022p;
        c3.f513g = fVar.f4023q;
        c3.f515i = fVar.f3981A;
        c3.f514h = fVar.A();
        SpannableString spannableStringB = c3.b();
        C c4 = new C();
        c4.f512f = fVar.f4029x;
        c4.f513g = fVar.f4030y;
        c4.f514h = fVar.A();
        CharSequence[] charSequenceArr = {spannableStringB, c4.b()};
        CharSequence charSequenceConcat = null;
        for (int i3 = 0; i3 < 2; i3++) {
            CharSequence charSequence = charSequenceArr[i3];
            if (charSequence != null && charSequence.length() > 0) {
                charSequenceConcat = (charSequenceConcat == null || charSequenceConcat.length() == 0) ? charSequence : TextUtils.concat(charSequenceConcat, ", ", charSequence);
            }
        }
        return charSequenceConcat;
    }

    public static CharSequence t(f fVar) {
        C c3 = new C();
        c3.f512f = fVar.f4024r;
        c3.f513g = fVar.f4025s;
        c3.f514h = fVar.A();
        SpannableString spannableStringB = c3.b();
        C c4 = new C();
        c4.f512f = fVar.f4022p;
        c4.f513g = fVar.f4023q;
        c4.f515i = fVar.f3981A;
        c4.f514h = fVar.A();
        SpannableString spannableStringB2 = c4.b();
        C c5 = new C();
        c5.f512f = fVar.f4029x;
        c5.f513g = fVar.f4030y;
        c5.f514h = fVar.A();
        CharSequence[] charSequenceArr = {spannableStringB, spannableStringB2, c5.b()};
        CharSequence charSequenceConcat = null;
        for (int i3 = 0; i3 < 3; i3++) {
            CharSequence charSequence = charSequenceArr[i3];
            if (charSequence != null && charSequence.length() > 0) {
                charSequenceConcat = (charSequenceConcat == null || charSequenceConcat.length() == 0) ? charSequence : TextUtils.concat(charSequenceConcat, ", ", charSequence);
            }
        }
        return charSequenceConcat;
    }

    public static boolean y(f fVar, d dVar) {
        return (fVar.f3987G & dVar.f3976f) != 0;
    }

    public final String A() {
        String str = this.f3982B;
        return (str == null || str.isEmpty()) ? this.f4006a.f4044m : this.f3982B;
    }

    public final String B() {
        String str;
        if (D(13) && (str = this.f4022p) != null && !str.isEmpty()) {
            return this.f4022p;
        }
        Iterator it = this.f3998S.iterator();
        while (it.hasNext()) {
            String strB = ((f) it.next()).B();
            if (strB != null && !strB.isEmpty()) {
                return strB;
            }
        }
        return null;
    }

    public final boolean D(int i3) {
        return (this.f4010c & ((long) A2.h.f(i3))) != 0;
    }

    public final f E(float[] fArr, boolean z3) {
        float f2 = fArr[3];
        boolean z4 = false;
        float f3 = fArr[0] / f2;
        float f4 = fArr[1] / f2;
        if (f3 < this.f3992M || f3 >= this.f3994O || f4 < this.f3993N || f4 >= this.f3995P) {
            return null;
        }
        float[] fArr2 = new float[4];
        for (f fVar : this.f3999T) {
            if (!fVar.D(14)) {
                if (fVar.f4003X) {
                    fVar.f4003X = false;
                    if (fVar.f4004Y == null) {
                        fVar.f4004Y = new float[16];
                    }
                    if (!Matrix.invertM(fVar.f4004Y, 0, fVar.f3996Q, 0)) {
                        Arrays.fill(fVar.f4004Y, 0.0f);
                    }
                }
                Matrix.multiplyMV(fArr2, 0, fVar.f4004Y, 0, fArr, 0);
                f fVarE = fVar.E(fArr2, z3);
                if (fVarE != null) {
                    return fVarE;
                }
            }
        }
        if (z3 && this.f4015i != -1) {
            z4 = true;
        }
        if (F() || z4) {
            return this;
        }
        return null;
    }

    public final boolean F() {
        String str;
        String str2;
        String str3;
        if (D(12)) {
            return false;
        }
        if (D(22)) {
            return true;
        }
        int i3 = this.f4011d;
        int i4 = g.f4032z;
        return ((i3 & (-61)) == 0 && (this.f4010c & ((long) 10682871)) == 0 && ((str = this.f4022p) == null || str.isEmpty()) && (((str2 = this.f4024r) == null || str2.isEmpty()) && ((str3 = this.f4029x) == null || str3.isEmpty()))) ? false : true;
    }

    public final void H(float[] fArr, HashSet hashSet, boolean z3) {
        hashSet.add(this);
        if (this.f4005Z) {
            z3 = true;
        }
        if (z3) {
            if (this.f4007a0 == null) {
                this.f4007a0 = new float[16];
            }
            if (this.f3996Q == null) {
                this.f3996Q = new float[16];
            }
            Matrix.multiplyMM(this.f4007a0, 0, fArr, 0, this.f3996Q, 0);
            float[] fArr2 = {this.f3992M, this.f3993N, 0.0f, 1.0f};
            float[] fArr3 = new float[4];
            float[] fArr4 = new float[4];
            float[] fArr5 = new float[4];
            float[] fArr6 = new float[4];
            G(fArr3, this.f4007a0, fArr2);
            fArr2[0] = this.f3994O;
            fArr2[1] = this.f3993N;
            G(fArr4, this.f4007a0, fArr2);
            fArr2[0] = this.f3994O;
            fArr2[1] = this.f3995P;
            G(fArr5, this.f4007a0, fArr2);
            fArr2[0] = this.f3992M;
            fArr2[1] = this.f3995P;
            G(fArr6, this.f4007a0, fArr2);
            if (this.f4009b0 == null) {
                this.f4009b0 = new Rect();
            }
            this.f4009b0.set(Math.round(Math.min(fArr3[0], Math.min(fArr4[0], Math.min(fArr5[0], fArr6[0])))), Math.round(Math.min(fArr3[1], Math.min(fArr4[1], Math.min(fArr5[1], fArr6[1])))), Math.round(Math.max(fArr3[0], Math.max(fArr4[0], Math.max(fArr5[0], fArr6[0])))), Math.round(Math.max(fArr3[1], Math.max(fArr4[1], Math.max(fArr5[1], fArr6[1])))));
            this.f4005Z = false;
        }
        int i3 = -1;
        for (f fVar : this.f3998S) {
            fVar.f3984D = i3;
            i3 = fVar.f4008b;
            fVar.H(this.f4007a0, hashSet, z3);
        }
    }

    public final void z(ArrayList arrayList) {
        if (D(12)) {
            arrayList.add(this);
        }
        Iterator it = this.f3998S.iterator();
        while (it.hasNext()) {
            ((f) it.next()).z(arrayList);
        }
    }
}

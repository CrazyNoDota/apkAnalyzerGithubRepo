package io.flutter.view;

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
import p003A2.AbstractC0010h;
import p033I1.C0271C;
import p045M.AbstractC0509j;

/* JADX INFO: renamed from: io.flutter.view.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1511f {

    /* JADX INFO: renamed from: A */
    public String f4163A;

    /* JADX INFO: renamed from: B */
    public String f4164B;

    /* JADX INFO: renamed from: C */
    public int f4165C;

    /* JADX INFO: renamed from: F */
    public long f4168F;

    /* JADX INFO: renamed from: G */
    public int f4169G;

    /* JADX INFO: renamed from: H */
    public int f4170H;

    /* JADX INFO: renamed from: I */
    public int f4171I;

    /* JADX INFO: renamed from: J */
    public float f4172J;

    /* JADX INFO: renamed from: K */
    public String f4173K;

    /* JADX INFO: renamed from: L */
    public String f4174L;

    /* JADX INFO: renamed from: M */
    public float f4175M;

    /* JADX INFO: renamed from: N */
    public float f4176N;

    /* JADX INFO: renamed from: O */
    public float f4177O;

    /* JADX INFO: renamed from: P */
    public float f4178P;

    /* JADX INFO: renamed from: Q */
    public float[] f4179Q;

    /* JADX INFO: renamed from: R */
    public C1511f f4180R;

    /* JADX INFO: renamed from: U */
    public ArrayList f4183U;

    /* JADX INFO: renamed from: V */
    public C1510e f4184V;

    /* JADX INFO: renamed from: W */
    public C1510e f4185W;

    /* JADX INFO: renamed from: Y */
    public float[] f4187Y;

    /* JADX INFO: renamed from: a */
    public final C1512g f4189a;

    /* JADX INFO: renamed from: a0 */
    public float[] f4190a0;

    /* JADX INFO: renamed from: b0 */
    public Rect f4192b0;

    /* JADX INFO: renamed from: c */
    public long f4193c;

    /* JADX INFO: renamed from: d */
    public int f4194d;

    /* JADX INFO: renamed from: e */
    public int f4195e;

    /* JADX INFO: renamed from: f */
    public int f4196f;

    /* JADX INFO: renamed from: g */
    public int f4197g;

    /* JADX INFO: renamed from: h */
    public int f4198h;

    /* JADX INFO: renamed from: i */
    public int f4199i;

    /* JADX INFO: renamed from: j */
    public int f4200j;

    /* JADX INFO: renamed from: k */
    public int f4201k;

    /* JADX INFO: renamed from: l */
    public float f4202l;

    /* JADX INFO: renamed from: m */
    public float f4203m;

    /* JADX INFO: renamed from: n */
    public float f4204n;

    /* JADX INFO: renamed from: o */
    public String f4205o;

    /* JADX INFO: renamed from: p */
    public String f4206p;

    /* JADX INFO: renamed from: q */
    public ArrayList f4207q;

    /* JADX INFO: renamed from: r */
    public String f4208r;

    /* JADX INFO: renamed from: s */
    public ArrayList f4209s;

    /* JADX INFO: renamed from: t */
    public String f4210t;

    /* JADX INFO: renamed from: u */
    public ArrayList f4211u;

    /* JADX INFO: renamed from: v */
    public String f4212v;

    /* JADX INFO: renamed from: w */
    public ArrayList f4213w;

    /* JADX INFO: renamed from: x */
    public String f4214x;

    /* JADX INFO: renamed from: y */
    public ArrayList f4215y;

    /* JADX INFO: renamed from: z */
    public String f4216z;

    /* JADX INFO: renamed from: b */
    public int f4191b = -1;

    /* JADX INFO: renamed from: D */
    public int f4166D = -1;

    /* JADX INFO: renamed from: E */
    public boolean f4167E = false;

    /* JADX INFO: renamed from: S */
    public final ArrayList f4181S = new ArrayList();

    /* JADX INFO: renamed from: T */
    public final ArrayList f4182T = new ArrayList();

    /* JADX INFO: renamed from: X */
    public boolean f4186X = true;

    /* JADX INFO: renamed from: Z */
    public boolean f4188Z = true;

    public C1511f(C1512g c1512g) {
        this.f4189a = c1512g;
    }

    /* JADX INFO: renamed from: C */
    public static ArrayList m3189C(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) {
        int i3 = byteBuffer.getInt();
        if (i3 == -1) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = byteBuffer.getInt();
            int i6 = byteBuffer.getInt();
            int i7 = AbstractC0509j.m990c(2)[byteBuffer.getInt()];
            int iM989b = AbstractC0509j.m989b(i7);
            if (iM989b == 0) {
                byteBuffer.getInt();
                C1514i c1514i = new C1514i();
                c1514i.f4244a = i5;
                c1514i.f4245b = i6;
                c1514i.f4246c = i7;
                arrayList.add(c1514i);
            } else if (iM989b == 1) {
                ByteBuffer byteBuffer2 = byteBufferArr[byteBuffer.getInt()];
                C1513h c1513h = new C1513h();
                c1513h.f4244a = i5;
                c1513h.f4245b = i6;
                c1513h.f4246c = i7;
                c1513h.f4243d = StandardCharsets.UTF_8.decode(byteBuffer2).toString();
                arrayList.add(c1513h);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G */
    public static void m3190G(float[] fArr, float[] fArr2, float[] fArr3) {
        Matrix.multiplyMV(fArr, 0, fArr2, 0, fArr3, 0);
        float f2 = fArr[3];
        fArr[0] = fArr[0] / f2;
        fArr[1] = fArr[1] / f2;
        fArr[2] = fArr[2] / f2;
        fArr[3] = 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public static Rect m3194d(C1511f c1511f) {
        return c1511f.f4192b0;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m3200j(C1511f c1511f, EnumC1509d enumC1509d) {
        return (c1511f.f4194d & enumC1509d.f4157f) != 0;
    }

    /* JADX INFO: renamed from: r */
    public static SpannableString m3208r(C1511f c1511f) {
        C0271C c0271c = new C0271C();
        c0271c.f546f = c1511f.f4208r;
        c0271c.f547g = c1511f.f4209s;
        c0271c.f548h = c1511f.m3216A();
        return c0271c.m687b();
    }

    /* JADX INFO: renamed from: s */
    public static CharSequence m3209s(C1511f c1511f) {
        C0271C c0271c = new C0271C();
        c0271c.f546f = c1511f.f4206p;
        c0271c.f547g = c1511f.f4207q;
        c0271c.f549i = c1511f.f4163A;
        c0271c.f548h = c1511f.m3216A();
        SpannableString spannableStringM687b = c0271c.m687b();
        C0271C c0271c2 = new C0271C();
        c0271c2.f546f = c1511f.f4214x;
        c0271c2.f547g = c1511f.f4215y;
        c0271c2.f548h = c1511f.m3216A();
        CharSequence[] charSequenceArr = {spannableStringM687b, c0271c2.m687b()};
        CharSequence charSequenceConcat = null;
        for (int i3 = 0; i3 < 2; i3++) {
            CharSequence charSequence = charSequenceArr[i3];
            if (charSequence != null && charSequence.length() > 0) {
                charSequenceConcat = (charSequenceConcat == null || charSequenceConcat.length() == 0) ? charSequence : TextUtils.concat(charSequenceConcat, ", ", charSequence);
            }
        }
        return charSequenceConcat;
    }

    /* JADX INFO: renamed from: t */
    public static CharSequence m3210t(C1511f c1511f) {
        C0271C c0271c = new C0271C();
        c0271c.f546f = c1511f.f4208r;
        c0271c.f547g = c1511f.f4209s;
        c0271c.f548h = c1511f.m3216A();
        SpannableString spannableStringM687b = c0271c.m687b();
        C0271C c0271c2 = new C0271C();
        c0271c2.f546f = c1511f.f4206p;
        c0271c2.f547g = c1511f.f4207q;
        c0271c2.f549i = c1511f.f4163A;
        c0271c2.f548h = c1511f.m3216A();
        SpannableString spannableStringM687b2 = c0271c2.m687b();
        C0271C c0271c3 = new C0271C();
        c0271c3.f546f = c1511f.f4214x;
        c0271c3.f547g = c1511f.f4215y;
        c0271c3.f548h = c1511f.m3216A();
        CharSequence[] charSequenceArr = {spannableStringM687b, spannableStringM687b2, c0271c3.m687b()};
        CharSequence charSequenceConcat = null;
        for (int i3 = 0; i3 < 3; i3++) {
            CharSequence charSequence = charSequenceArr[i3];
            if (charSequence != null && charSequence.length() > 0) {
                charSequenceConcat = (charSequenceConcat == null || charSequenceConcat.length() == 0) ? charSequence : TextUtils.concat(charSequenceConcat, ", ", charSequence);
            }
        }
        return charSequenceConcat;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m3215y(C1511f c1511f, EnumC1509d enumC1509d) {
        return (c1511f.f4169G & enumC1509d.f4157f) != 0;
    }

    /* JADX INFO: renamed from: A */
    public final String m3216A() {
        String str = this.f4164B;
        return (str == null || str.isEmpty()) ? this.f4189a.f4230m : this.f4164B;
    }

    /* JADX INFO: renamed from: B */
    public final String m3217B() {
        String str;
        if (m3218D(13) && (str = this.f4206p) != null && !str.isEmpty()) {
            return this.f4206p;
        }
        Iterator it = this.f4181S.iterator();
        while (it.hasNext()) {
            String strM3217B = ((C1511f) it.next()).m3217B();
            if (strM3217B != null && !strM3217B.isEmpty()) {
                return strM3217B;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m3218D(int i3) {
        return (this.f4193c & ((long) AbstractC0010h.m11f(i3))) != 0;
    }

    /* JADX INFO: renamed from: E */
    public final C1511f m3219E(float[] fArr, boolean z3) {
        float f2 = fArr[3];
        boolean z4 = false;
        float f3 = fArr[0] / f2;
        float f4 = fArr[1] / f2;
        if (f3 < this.f4175M || f3 >= this.f4177O || f4 < this.f4176N || f4 >= this.f4178P) {
            return null;
        }
        float[] fArr2 = new float[4];
        for (C1511f c1511f : this.f4182T) {
            if (!c1511f.m3218D(14)) {
                if (c1511f.f4186X) {
                    c1511f.f4186X = false;
                    if (c1511f.f4187Y == null) {
                        c1511f.f4187Y = new float[16];
                    }
                    if (!Matrix.invertM(c1511f.f4187Y, 0, c1511f.f4179Q, 0)) {
                        Arrays.fill(c1511f.f4187Y, 0.0f);
                    }
                }
                Matrix.multiplyMV(fArr2, 0, c1511f.f4187Y, 0, fArr, 0);
                C1511f c1511fM3219E = c1511f.m3219E(fArr2, z3);
                if (c1511fM3219E != null) {
                    return c1511fM3219E;
                }
            }
        }
        if (z3 && this.f4199i != -1) {
            z4 = true;
        }
        if (m3220F() || z4) {
            return this;
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m3220F() {
        String str;
        String str2;
        String str3;
        if (m3218D(12)) {
            return false;
        }
        if (m3218D(22)) {
            return true;
        }
        int i3 = this.f4194d;
        int i4 = C1512g.f4217z;
        return ((i3 & (-61)) == 0 && (this.f4193c & ((long) 10682871)) == 0 && ((str = this.f4206p) == null || str.isEmpty()) && (((str2 = this.f4208r) == null || str2.isEmpty()) && ((str3 = this.f4214x) == null || str3.isEmpty()))) ? false : true;
    }

    /* JADX INFO: renamed from: H */
    public final void m3221H(float[] fArr, HashSet hashSet, boolean z3) {
        hashSet.add(this);
        if (this.f4188Z) {
            z3 = true;
        }
        if (z3) {
            if (this.f4190a0 == null) {
                this.f4190a0 = new float[16];
            }
            if (this.f4179Q == null) {
                this.f4179Q = new float[16];
            }
            Matrix.multiplyMM(this.f4190a0, 0, fArr, 0, this.f4179Q, 0);
            float[] fArr2 = {this.f4175M, this.f4176N, 0.0f, 1.0f};
            float[] fArr3 = new float[4];
            float[] fArr4 = new float[4];
            float[] fArr5 = new float[4];
            float[] fArr6 = new float[4];
            m3190G(fArr3, this.f4190a0, fArr2);
            fArr2[0] = this.f4177O;
            fArr2[1] = this.f4176N;
            m3190G(fArr4, this.f4190a0, fArr2);
            fArr2[0] = this.f4177O;
            fArr2[1] = this.f4178P;
            m3190G(fArr5, this.f4190a0, fArr2);
            fArr2[0] = this.f4175M;
            fArr2[1] = this.f4178P;
            m3190G(fArr6, this.f4190a0, fArr2);
            if (this.f4192b0 == null) {
                this.f4192b0 = new Rect();
            }
            this.f4192b0.set(Math.round(Math.min(fArr3[0], Math.min(fArr4[0], Math.min(fArr5[0], fArr6[0])))), Math.round(Math.min(fArr3[1], Math.min(fArr4[1], Math.min(fArr5[1], fArr6[1])))), Math.round(Math.max(fArr3[0], Math.max(fArr4[0], Math.max(fArr5[0], fArr6[0])))), Math.round(Math.max(fArr3[1], Math.max(fArr4[1], Math.max(fArr5[1], fArr6[1])))));
            this.f4188Z = false;
        }
        int i3 = -1;
        for (C1511f c1511f : this.f4181S) {
            c1511f.f4166D = i3;
            i3 = c1511f.f4191b;
            c1511f.m3221H(this.f4190a0, hashSet, z3);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m3222z(ArrayList arrayList) {
        if (m3218D(12)) {
            arrayList.add(this);
        }
        Iterator it = this.f4181S.iterator();
        while (it.hasNext()) {
            ((C1511f) it.next()).m3222z(arrayList);
        }
    }
}

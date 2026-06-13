package a2;

import org.json.JSONObject;

/* JADX INFO: renamed from: a2.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0136o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2122d;
    public final int e;

    public C0136o(String str, int i3, int i4, int i5, int i6) {
        if (!(i3 == -1 && i4 == -1) && (i3 < 0 || i4 < 0)) {
            throw new IndexOutOfBoundsException("invalid selection: (" + String.valueOf(i3) + ", " + String.valueOf(i4) + ")");
        }
        if (!(i5 == -1 && i6 == -1) && (i5 < 0 || i5 > i6)) {
            throw new IndexOutOfBoundsException("invalid composing range: (" + String.valueOf(i5) + ", " + String.valueOf(i6) + ")");
        }
        if (i6 > str.length()) {
            throw new IndexOutOfBoundsException("invalid composing start: " + String.valueOf(i5));
        }
        if (i3 > str.length()) {
            throw new IndexOutOfBoundsException("invalid selection start: " + String.valueOf(i3));
        }
        if (i4 > str.length()) {
            throw new IndexOutOfBoundsException("invalid selection end: " + String.valueOf(i4));
        }
        this.f2119a = str;
        this.f2120b = i3;
        this.f2121c = i4;
        this.f2122d = i5;
        this.e = i6;
    }

    public static C0136o a(JSONObject jSONObject) {
        return new C0136o(jSONObject.getString("text"), jSONObject.getInt("selectionBase"), jSONObject.getInt("selectionExtent"), jSONObject.getInt("composingBase"), jSONObject.getInt("composingExtent"));
    }
}

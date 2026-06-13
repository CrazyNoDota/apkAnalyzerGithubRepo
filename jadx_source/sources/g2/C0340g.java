package g2;

import i2.C0376f;
import i2.C0379i;
import i2.C0382l;
import i2.C0389s;
import i2.C0393w;
import i2.C0395y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: g2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0340g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z1.g f3486c;

    public /* synthetic */ C0340g(ArrayList arrayList, z1.g gVar, int i3) {
        this.f3484a = i3;
        this.f3485b = arrayList;
        this.f3486c = gVar;
    }

    public final void a(Object obj) {
        switch (this.f3484a) {
            case 0:
                ArrayList arrayList = this.f3485b;
                arrayList.add(0, null);
                this.f3486c.f(arrayList);
                break;
            case 1:
                ArrayList arrayList2 = this.f3485b;
                arrayList2.add(0, null);
                this.f3486c.f(arrayList2);
                break;
            case 2:
                ArrayList arrayList3 = this.f3485b;
                arrayList3.add(0, null);
                this.f3486c.f(arrayList3);
                break;
            case 3:
                ArrayList arrayList4 = this.f3485b;
                arrayList4.add(0, (l) obj);
                this.f3486c.f(arrayList4);
                break;
            case 4:
                ArrayList arrayList5 = this.f3485b;
                arrayList5.add(0, (List) obj);
                this.f3486c.f(arrayList5);
                break;
            case 5:
                ArrayList arrayList6 = this.f3485b;
                arrayList6.add(0, (k) obj);
                this.f3486c.f(arrayList6);
                break;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                ArrayList arrayList7 = this.f3485b;
                arrayList7.add(0, (C0376f) obj);
                this.f3486c.f(arrayList7);
                break;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                ArrayList arrayList8 = this.f3485b;
                arrayList8.add(0, (C0382l) obj);
                this.f3486c.f(arrayList8);
                break;
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                ArrayList arrayList9 = this.f3485b;
                arrayList9.add(0, (C0379i) obj);
                this.f3486c.f(arrayList9);
                break;
            case 9:
                ArrayList arrayList10 = this.f3485b;
                arrayList10.add(0, (C0382l) obj);
                this.f3486c.f(arrayList10);
                break;
            case 10:
                ArrayList arrayList11 = this.f3485b;
                arrayList11.add(0, (C0382l) obj);
                this.f3486c.f(arrayList11);
                break;
            case 11:
                ArrayList arrayList12 = this.f3485b;
                arrayList12.add(0, (C0395y) obj);
                this.f3486c.f(arrayList12);
                break;
            case 12:
                ArrayList arrayList13 = this.f3485b;
                arrayList13.add(0, (C0393w) obj);
                this.f3486c.f(arrayList13);
                break;
            case 13:
                ArrayList arrayList14 = this.f3485b;
                arrayList14.add(0, (C0389s) obj);
                this.f3486c.f(arrayList14);
                break;
            case 14:
                ArrayList arrayList15 = this.f3485b;
                arrayList15.add(0, (C0382l) obj);
                this.f3486c.f(arrayList15);
                break;
            default:
                ArrayList arrayList16 = this.f3485b;
                arrayList16.add(0, (C0382l) obj);
                this.f3486c.f(arrayList16);
                break;
        }
    }
}

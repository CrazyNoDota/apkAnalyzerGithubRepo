package p026G2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p046M0.AbstractC0511a;
import p154q2.C1996l;

/* JADX INFO: renamed from: G2.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0238c extends AbstractC0239d {
    /* JADX INFO: renamed from: N */
    public static List m658N(InterfaceC0237b interfaceC0237b) {
        Iterator it = interfaceC0237b.iterator();
        if (!it.hasNext()) {
            return C1996l.f5533f;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC0511a.m1037v(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}

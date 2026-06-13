package p140n0;

import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: renamed from: n0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1886a implements FilenameFilter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f5263a;

    public C1886a(String str) {
        this.f5263a = str;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith(this.f5263a);
    }
}

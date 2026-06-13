package p053O;

import android.util.Log;
import java.io.PrintWriter;
import java.util.ArrayList;
import p045M.C0510k;

/* JADX INFO: renamed from: O.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0579a {

    /* JADX INFO: renamed from: a */
    public final ArrayList f1335a;

    /* JADX INFO: renamed from: b */
    public final C0589k f1336b;

    /* JADX INFO: renamed from: c */
    public boolean f1337c;

    /* JADX INFO: renamed from: d */
    public int f1338d;

    public C0579a(C0589k c0589k) {
        c0589k.getClass();
        this.f1335a = new ArrayList();
        this.f1338d = -1;
        this.f1336b = c0589k;
    }

    /* JADX INFO: renamed from: a */
    public final int m1117a(boolean z3) {
        String str;
        if (this.f1337c) {
            throw new IllegalStateException("commit already called");
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C0592n());
            printWriter.print("  ");
            printWriter.print("mName=");
            printWriter.print((String) null);
            printWriter.print(" mIndex=");
            printWriter.print(this.f1338d);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f1337c);
            ArrayList arrayList = this.f1335a;
            if (!arrayList.isEmpty()) {
                printWriter.print("  ");
                printWriter.println("Operations:");
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    C0591m c0591m = (C0591m) arrayList.get(i3);
                    switch (c0591m.f1374a) {
                        case 0:
                            str = "NULL";
                            break;
                        case 1:
                            str = "ADD";
                            break;
                        case 2:
                            str = "REPLACE";
                            break;
                        case 3:
                            str = "REMOVE";
                            break;
                        case 4:
                            str = "HIDE";
                            break;
                        case 5:
                            str = "SHOW";
                            break;
                        case C0510k.STRING_SET_FIELD_NUMBER /* 6 */:
                            str = "DETACH";
                            break;
                        case C0510k.DOUBLE_FIELD_NUMBER /* 7 */:
                            str = "ATTACH";
                            break;
                        case C0510k.BYTES_FIELD_NUMBER /* 8 */:
                            str = "SET_PRIMARY_NAV";
                            break;
                        case 9:
                            str = "UNSET_PRIMARY_NAV";
                            break;
                        case 10:
                            str = "OP_SET_MAX_LIFECYCLE";
                            break;
                        default:
                            str = "cmd=" + c0591m.f1374a;
                            break;
                    }
                    printWriter.print("  ");
                    printWriter.print("  Op #");
                    printWriter.print(i3);
                    printWriter.print(": ");
                    printWriter.print(str);
                    printWriter.print(" ");
                    printWriter.println(c0591m.f1375b);
                    if (c0591m.f1376c != 0 || c0591m.f1377d != 0) {
                        printWriter.print("  ");
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(c0591m.f1376c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(c0591m.f1377d));
                    }
                    if (c0591m.f1378e != 0 || c0591m.f1379f != 0) {
                        printWriter.print("  ");
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(c0591m.f1378e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(c0591m.f1379f));
                    }
                }
            }
            printWriter.close();
        }
        this.f1337c = true;
        C0589k c0589k = this.f1336b;
        this.f1338d = -1;
        if (!z3) {
            c0589k.getClass();
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        }
        synchronized (c0589k.f1366a) {
            if (!z3) {
                throw new IllegalStateException("Activity has been destroyed");
            }
        }
        return this.f1338d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f1338d >= 0) {
            sb.append(" #");
            sb.append(this.f1338d);
        }
        sb.append("}");
        return sb.toString();
    }
}

package G0;

import I1.C;
import I1.C0032g;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import b2.C0184a;
import com.google.firebase.components.ComponentRegistrar;
import i2.C0372b;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import kz.oigroup.sapar.R;
import p1.C0630a;

/* JADX INFO: loaded from: classes.dex */
public final class f implements A0.a, Q.a, R.e, b2.m, k1.k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static f f377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static f f378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static f f379i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f380f;

    public /* synthetic */ f(int i3) {
        this.f380f = i3;
    }

    public static void e(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static C0184a j(Context context, String[] strArr, String str, C c3) {
        String[] strArrO = o(context);
        int length = strArrO.length;
        int i3 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i3 >= length) {
                return null;
            }
            String str2 = strArrO[i3];
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                if (i4 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i4 = i5;
                }
            }
            if (zipFile != null) {
                int i6 = 0;
                while (true) {
                    int i7 = i6 + 1;
                    if (i6 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c4 = File.separatorChar;
                            sb.append(c4);
                            sb.append(str3);
                            sb.append(c4);
                            sb.append(str);
                            String string = sb.toString();
                            c3.i("Looking for %s in APK %s...", string, str2);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                C0184a c0184a = new C0184a(14, false);
                                c0184a.f2767g = zipFile;
                                c0184a.f2768h = entry;
                                return c0184a;
                            }
                        }
                        i6 = i7;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i3++;
        }
    }

    public static R2.l k(String str, boolean z3) {
        A2.i.e(str, "<this>");
        R2.b bVar = S2.b.f1662a;
        R2.a aVar = new R2.a();
        aVar.p(str);
        return S2.b.d(aVar, z3);
    }

    public static R2.l l(File file) {
        String str = R2.l.f1593g;
        String string = file.toString();
        A2.i.d(string, "toString()");
        return k(string, false);
    }

    public static String[] m(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c3 = File.separatorChar;
        sb.append(c3);
        sb.append("([^\\");
        sb.append(c3);
        sb.append("]*)");
        sb.append(c3);
        sb.append(str);
        Pattern patternCompile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : o(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static String[] o(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    @Override // A0.a
    public long a() {
        return System.currentTimeMillis();
    }

    @Override // k1.k
    public Object b(String str, Provider provider) {
        switch (this.f380f) {
            case 14:
                return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
            default:
                return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
        }
    }

    @Override // R.e
    public void c(int i3, Serializable serializable) {
        String str;
        switch (i3) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case M.k.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case M.k.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case M.k.BYTES_FIELD_NUMBER /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i3 == 6 || i3 == 7 || i3 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // Q.a
    public CharSequence d(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        editTextPreference.getClass();
        if (TextUtils.isEmpty(null)) {
            return editTextPreference.f2602f.getString(R.string.not_set);
        }
        return null;
    }

    @Override // R.e
    public void f() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    public String g(List list) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(list);
            objectOutputStream.flush();
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // b2.m
    public void h(C0184a c0184a, M1.c cVar) {
        cVar.b(null);
    }

    public void i(C0372b c0372b) {
        switch (this.f380f) {
            case 12:
                Log.e("IN_APP_PURCHASE", "userSelectedalternativeBilling handler error: " + c0372b);
                break;
            default:
                Log.e("IN_APP_PURCHASE", "onPurchaseUpdated handler error: " + c0372b);
                break;
        }
    }

    public List n(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (C0630a c0630a : componentRegistrar.getComponents()) {
            String str = c0630a.f5123a;
            if (str != null) {
                C0032g c0032g = new C0032g(str, 3, c0630a);
                c0630a = new C0630a(str, c0630a.f5124b, c0630a.f5125c, c0630a.f5126d, c0630a.e, c0032g, c0630a.f5128g);
            }
            arrayList.add(c0630a);
        }
        return arrayList;
    }
}

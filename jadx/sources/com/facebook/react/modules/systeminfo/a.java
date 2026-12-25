package com.facebook.react.modules.systeminfo;

import Ma.v;
import Na.O;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.facebook.react.AbstractC2080m;
import com.facebook.react.AbstractC2082o;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import p026bb.I;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f29758a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f29759b = a.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f29760c;

    private a() {
    }

    public static final String a(int i10) {
        return "adb reverse tcp:" + i10 + " tcp:" + i10;
    }

    public static final String b(Context context) {
        n.g(context, "context");
        return a(f29758a.d(context));
    }

    private final int d(Context context) {
        return context.getResources().getInteger(AbstractC2080m.f29617a);
    }

    public static final String e() {
        if (f29758a.k()) {
            String str = Build.MODEL;
            n.d(str);
            return str;
        }
        return Build.MODEL + " - " + Build.VERSION.RELEASE + " - API " + Build.VERSION.SDK_INT;
    }

    public static final Map f(Context context) {
        String packageName;
        String string;
        if (context != null) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i10 = applicationInfo.labelRes;
            packageName = context.getPackageName();
            if (i10 == 0) {
                string = applicationInfo.nonLocalizedLabel.toString();
            } else {
                string = context.getString(i10);
                n.d(string);
            }
        } else {
            packageName = null;
            string = null;
        }
        return O.l(v.a("appDisplayName", string), v.a("appIdentifier", packageName), v.a("platform", "android"), v.a("deviceName", Build.MODEL), v.a("reactNativeVersion", f29758a.h()));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    private final synchronized String g() {
        BufferedReader bufferedReader;
        Throwable th;
        Process processExec;
        Exception e10;
        String str;
        String str2 = f29760c;
        if (str2 != null) {
            n.d(str2);
            return str2;
        }
        try {
            try {
                processExec = Runtime.getRuntime().exec(new String[]{"/system/bin/getprop", "metro.host"});
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream(), Charset.forName("UTF-8")));
                    String str3 = "";
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            str3 = line;
                        } catch (Exception e11) {
                            e10 = e11;
                            p146k4.a.J(f29759b, "Failed to query for metro.host prop:", e10);
                            f29760c = "";
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (processExec != null) {
                            }
                            str = f29760c;
                            if (str == null) {
                                str = "";
                            }
                            return str;
                        }
                    }
                    f29760c = str3;
                    bufferedReader.close();
                } catch (Exception e12) {
                    bufferedReader = null;
                    e10 = e12;
                } catch (Throwable th2) {
                    bufferedReader = null;
                    th = th2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (processExec != null) {
                        processExec.destroy();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e13) {
            bufferedReader = null;
            e10 = e13;
            processExec = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            processExec = null;
        }
        processExec.destroy();
        str = f29760c;
        if (str == null) {
            str = "";
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x002f  */
    private final String h() {
        String str;
        Map map = b.f29762b;
        Object obj = map.get("major");
        Object obj2 = map.get("minor");
        Object obj3 = map.get("patch");
        Object obj4 = map.get("prerelease");
        if (obj4 != null) {
            str = "-" + obj4;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        return obj + "." + obj2 + "." + obj3 + str;
    }

    public static final String i(Context context) {
        n.g(context, "context");
        a aVar = f29758a;
        return aVar.j(context, aVar.d(context));
    }

    private final String j(Context context, int i10) {
        String strG;
        if (g().length() > 0) {
            strG = g();
        } else if (k()) {
            strG = "10.0.3.2";
        } else {
            strG = l() ? "10.0.2.2" : "localhost";
        }
        I i11 = I.f27321a;
        String str = String.format(Locale.US, "%s:%d", Arrays.copyOf(new Object[]{strG, Integer.valueOf(i10)}, 2));
        n.f(str, "format(...)");
        return str;
    }

    private final boolean k() {
        String str = Build.FINGERPRINT;
        n.f(str, "FINGERPRINT");
        return q.T(str, "vbox", false, 2, null);
    }

    private final boolean l() {
        String str = Build.FINGERPRINT;
        n.f(str, "FINGERPRINT");
        if (q.T(str, "generic", false, 2, null)) {
            return true;
        }
        n.f(str, "FINGERPRINT");
        return q.N(str, "google/sdk_gphone", false, 2, null);
    }

    public final String c(Context context) {
        n.g(context, "context");
        return context.getResources().getString(AbstractC2082o.f29791G) + ":" + d(context);
    }
}

package G1;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: G1.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0899v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f6227b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f6228c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f6226a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f6229d = a.f6230a;

    /* JADX INFO: renamed from: G1.v$a */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f6230a = new C0078a();

        /* JADX INFO: renamed from: G1.v$a$a, reason: collision with other inner class name */
        class C0078a implements a {
            C0078a() {
            }

            @Override // G1.AbstractC0899v.a
            public void a(String str, String str2, Throwable th) {
                Log.d(str, AbstractC0899v.a(str2, th));
            }

            @Override // G1.AbstractC0899v.a
            public void b(String str, String str2, Throwable th) {
                Log.w(str, AbstractC0899v.a(str2, th));
            }

            @Override // G1.AbstractC0899v.a
            public void c(String str, String str2, Throwable th) {
                Log.e(str, AbstractC0899v.a(str2, th));
            }

            @Override // G1.AbstractC0899v.a
            public void d(String str, String str2, Throwable th) {
                Log.i(str, AbstractC0899v.a(str2, th));
            }
        }

        void a(String str, String str2, Throwable th);

        void b(String str, String str2, Throwable th);

        void c(String str, String str2, Throwable th);

        void d(String str, String str2, Throwable th);
    }

    public static String a(String str, Throwable th) {
        String strF = f(th);
        if (TextUtils.isEmpty(strF)) {
            return str;
        }
        return str + "\n  " + strF.replace("\n", "\n  ") + '\n';
    }

    public static void b(String str, String str2) {
        synchronized (f6226a) {
            try {
                if (f6227b == 0) {
                    f6229d.a(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c(String str, String str2, Throwable th) {
        synchronized (f6226a) {
            try {
                if (f6227b == 0) {
                    f6229d.a(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void d(String str, String str2) {
        synchronized (f6226a) {
            try {
                if (f6227b <= 3) {
                    f6229d.c(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void e(String str, String str2, Throwable th) {
        synchronized (f6226a) {
            try {
                if (f6227b <= 3) {
                    f6229d.c(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String f(Throwable th) {
        if (th == null) {
            return null;
        }
        synchronized (f6226a) {
            try {
                if (h(th)) {
                    return "UnknownHostException (no network)";
                }
                if (f6228c) {
                    return Log.getStackTraceString(th).trim().replace("\t", "    ");
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void g(String str, String str2) {
        synchronized (f6226a) {
            try {
                if (f6227b <= 1) {
                    f6229d.d(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean h(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static void i(String str, String str2) {
        synchronized (f6226a) {
            try {
                if (f6227b <= 2) {
                    f6229d.b(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void j(String str, String str2, Throwable th) {
        synchronized (f6226a) {
            try {
                if (f6227b <= 2) {
                    f6229d.b(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

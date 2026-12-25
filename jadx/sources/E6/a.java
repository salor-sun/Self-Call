package E6;

import com.facebook.systrace.TraceListener;
import kotlin.enums.EnumEntries;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4599a = new a();

    /* JADX INFO: renamed from: E6.a$a, reason: collision with other inner class name */
    public enum EnumC0056a {
        THREAD('t'),
        PROCESS('p'),
        GLOBAL('g');


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f4604v = Ta.a.a(a());

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final char f4605q;

        EnumC0056a(char c10) {
            this.f4605q = c10;
        }
    }

    private a() {
    }

    public static final void a(long j10, String str, int i10) {
        n.g(str, "sectionName");
        p018b3.a.a(str, i10);
    }

    public static final void b(long j10, String str, int i10, long j11) {
        n.g(str, "sectionName");
        a(j10, str, i10);
    }

    public static final void c(long j10, String str) {
        n.g(str, "sectionName");
        p018b3.a.c(str);
    }

    public static final void d(long j10, String str, String[] strArr, int i10) {
        n.g(str, "sectionName");
        n.g(strArr, "args");
        p018b3.a.c(str + "|" + f4599a.e(strArr, i10));
    }

    private final String e(String[] strArr, int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 1; i11 < i10; i11 += 2) {
            String str = strArr[i11 - 1];
            String str2 = strArr[i11];
            sb2.append(str);
            sb2.append('=');
            sb2.append(str2);
            if (i11 < i10 - 1) {
                sb2.append(';');
            }
        }
        String string = sb2.toString();
        n.f(string, "toString(...)");
        return string;
    }

    public static final void f(long j10, String str, int i10) {
        n.g(str, "sectionName");
        g(j10, str, i10);
    }

    public static final void g(long j10, String str, int i10) {
        n.g(str, "sectionName");
        p018b3.a.d(str, i10);
    }

    public static final void h(long j10, String str, int i10, long j11) {
        n.g(str, "sectionName");
        g(j10, str, i10);
    }

    public static final void i(long j10) {
        p018b3.a.f();
    }

    public static final boolean j(long j10) {
        return false;
    }

    public static final void l(long j10, String str, int i10) {
        n.g(str, "sectionName");
        a(j10, str, i10);
    }

    public static final void m(long j10, String str, int i10) {
        n.g(str, "counterName");
        p018b3.a.j(str, i10);
    }

    public static final void o(long j10, String str, Runnable runnable) {
        n.g(str, "sectionName");
        n.g(runnable, "block");
        c(j10, str);
        try {
            runnable.run();
        } finally {
            i(j10);
        }
    }

    public static final void k(TraceListener traceListener) {
    }

    public static final void p(TraceListener traceListener) {
    }

    public static final void n(long j10, String str, EnumC0056a enumC0056a) {
    }
}

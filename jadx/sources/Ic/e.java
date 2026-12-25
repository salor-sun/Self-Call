package Ic;

import Hc.C;
import Hc.E;
import Hc.InterfaceC0921e;
import Hc.r;
import Hc.t;
import Hc.u;
import Hc.z;
import Ma.AbstractC1151c;
import Ma.D;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Na.N;
import Wc.C1573h;
import Wc.C1576k;
import Wc.InterfaceC1574i;
import Wc.InterfaceC1575j;
import Wc.O;
import Wc.Y;
import Wc.a0;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p026bb.AbstractC1945c;
import p026bb.I;
import p026bb.n;
import p111hb.f;
import p111hb.g;
import p308vc.C3086d;
import p308vc.o;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f7741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f7742b = t.f7113r.i(new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final E f7743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C f7744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final O f7745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final TimeZone f7746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final o f7747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f7748h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f7749i;

    static {
        byte[] bArr = new byte[0];
        f7741a = bArr;
        f7743c = E.a.f(E.f6831q, bArr, null, 1, null);
        f7744d = C.a.l(C.f6795a, bArr, null, 0, 0, 7, null);
        O.a aVar = O.f18282t;
        C1576k.a aVar2 = C1576k.f18363t;
        f7745e = aVar.d(aVar2.e("efbbbf"), aVar2.e("feff"), aVar2.e("fffe"), aVar2.e("0000ffff"), aVar2.e("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        n.d(timeZone);
        f7746f = timeZone;
        f7747g = new o("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f7748h = false;
        String name = z.class.getName();
        n.f(name, "OkHttpClient::class.java.name");
        f7749i = q.A0(q.z0(name, "okhttp3."), "Client");
    }

    public static /* synthetic */ int A(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return z(str, i10, i11);
    }

    public static final int B(String str, int i10, int i11) {
        n.g(str, "<this>");
        int i12 = i11 - 1;
        if (i10 <= i12) {
            while (true) {
                char cCharAt = str.charAt(i12);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i12 + 1;
                }
                if (i12 != i10) {
                    i12--;
                }
            }
        }
        return i10;
    }

    public static /* synthetic */ int C(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return B(str, i10, i11);
    }

    public static final int D(String str, int i10) {
        n.g(str, "<this>");
        int length = str.length();
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i10;
            }
            i10++;
        }
        return str.length();
    }

    public static final String[] E(String[] strArr, String[] strArr2, Comparator comparator) {
        n.g(strArr, "<this>");
        n.g(strArr2, "other");
        n.g(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean F(Qc.a aVar, File file) throws IOException {
        n.g(aVar, "<this>");
        n.g(file, "file");
        Y yF = aVar.f(file);
        try {
            try {
                aVar.h(file);
                Xa.c.a(yF, null);
                return true;
            } catch (IOException unused) {
                D d10 = D.f10906a;
                Xa.c.a(yF, null);
                aVar.h(file);
                return false;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(yF, th);
                throw th2;
            }
        }
    }

    public static final boolean G(Socket socket, InterfaceC1575j interfaceC1575j) {
        n.g(socket, "<this>");
        n.g(interfaceC1575j, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !interfaceC1575j.t0();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final boolean H(String str) {
        n.g(str, "name");
        return q.y(str, "Authorization", true) || q.y(str, "Cookie", true) || q.y(str, "Proxy-Authorization", true) || q.y(str, "Set-Cookie", true);
    }

    public static final int I(char c10) {
        if ('0' <= c10 && c10 < ':') {
            return c10 - '0';
        }
        if ('a' <= c10 && c10 < 'g') {
            return c10 - 'W';
        }
        if ('A' > c10 || c10 >= 'G') {
            return -1;
        }
        return c10 - '7';
    }

    public static final Charset J(InterfaceC1575j interfaceC1575j, Charset charset) {
        n.g(interfaceC1575j, "<this>");
        n.g(charset, "default");
        int iX = interfaceC1575j.X(f7745e);
        if (iX == -1) {
            return charset;
        }
        if (iX == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            n.f(charset2, "UTF_8");
            return charset2;
        }
        if (iX == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            n.f(charset3, "UTF_16BE");
            return charset3;
        }
        if (iX == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            n.f(charset4, "UTF_16LE");
            return charset4;
        }
        if (iX == 3) {
            return C3086d.f44782a.a();
        }
        if (iX == 4) {
            return C3086d.f44782a.b();
        }
        throw new AssertionError();
    }

    public static final int K(InterfaceC1575j interfaceC1575j) {
        n.g(interfaceC1575j, "<this>");
        return d(interfaceC1575j.readByte(), 255) | (d(interfaceC1575j.readByte(), 255) << 16) | (d(interfaceC1575j.readByte(), 255) << 8);
    }

    public static final int L(C1573h c1573h, byte b10) throws EOFException {
        n.g(c1573h, "<this>");
        int i10 = 0;
        while (!c1573h.t0() && c1573h.S(0L) == b10) {
            i10++;
            c1573h.readByte();
        }
        return i10;
    }

    public static final boolean M(a0 a0Var, int i10, TimeUnit timeUnit) {
        n.g(a0Var, "<this>");
        n.g(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = a0Var.g().e() ? a0Var.g().c() - jNanoTime : Long.MAX_VALUE;
        a0Var.g().d(Math.min(jC, timeUnit.toNanos(i10)) + jNanoTime);
        try {
            C1573h c1573h = new C1573h();
            while (a0Var.x(c1573h, 8192L) != -1) {
                c1573h.j();
            }
            if (jC == Long.MAX_VALUE) {
                a0Var.g().a();
                return true;
            }
            a0Var.g().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                a0Var.g().a();
                return false;
            }
            a0Var.g().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                a0Var.g().a();
            } else {
                a0Var.g().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final ThreadFactory N(final String str, final boolean z10) {
        n.g(str, "name");
        return new ThreadFactory() { // from class: Ic.d
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return e.O(str, z10, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread O(String str, boolean z10, Runnable runnable) {
        n.g(str, "$name");
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z10);
        return thread;
    }

    public static final List P(t tVar) {
        n.g(tVar, "<this>");
        f fVarQ = g.q(0, tVar.size());
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(fVarQ, 10));
        Iterator it = fVarQ.iterator();
        while (it.hasNext()) {
            int iNextInt = ((N) it).nextInt();
            arrayList.add(new Pc.c(tVar.n(iNextInt), tVar.r(iNextInt)));
        }
        return arrayList;
    }

    public static final t Q(List list) {
        n.g(list, "<this>");
        t.a aVar = new t.a();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pc.c cVar = (Pc.c) it.next();
            aVar.c(cVar.a().P(), cVar.b().P());
        }
        return aVar.e();
    }

    public static final String R(int i10) {
        String hexString = Integer.toHexString(i10);
        n.f(hexString, "toHexString(this)");
        return hexString;
    }

    public static final String S(long j10) {
        String hexString = Long.toHexString(j10);
        n.f(hexString, "toHexString(this)");
        return hexString;
    }

    public static final String T(u uVar, boolean z10) {
        String strH;
        n.g(uVar, "<this>");
        if (q.T(uVar.h(), ":", false, 2, null)) {
            strH = '[' + uVar.h() + ']';
        } else {
            strH = uVar.h();
        }
        if (!z10 && uVar.m() == u.f7116k.c(uVar.q())) {
            return strH;
        }
        return strH + ':' + uVar.m();
    }

    public static /* synthetic */ String U(u uVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return T(uVar, z10);
    }

    public static final List V(List list) {
        n.g(list, "<this>");
        List listUnmodifiableList = Collections.unmodifiableList(AbstractC1199u.W0(list));
        n.f(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final Map W(Map map) {
        n.g(map, "<this>");
        if (map.isEmpty()) {
            return Na.O.i();
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        n.f(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        return mapUnmodifiableMap;
    }

    public static final long X(String str, long j10) {
        n.g(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j10;
        }
    }

    public static final int Y(String str, int i10) {
        if (str != null) {
            try {
                long j10 = Long.parseLong(str);
                if (j10 > 2147483647L) {
                    return Integer.MAX_VALUE;
                }
                if (j10 < 0) {
                    return 0;
                }
                return (int) j10;
            } catch (NumberFormatException unused) {
            }
        }
        return i10;
    }

    public static final String Z(String str, int i10, int i11) {
        n.g(str, "<this>");
        int iZ = z(str, i10, i11);
        String strSubstring = str.substring(iZ, B(str, iZ, i11));
        n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String a0(String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        return Z(str, i10, i11);
    }

    public static final Throwable b0(Exception exc, List list) {
        n.g(exc, "<this>");
        n.g(list, "suppressed");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1151c.a(exc, (Exception) it.next());
        }
        return exc;
    }

    public static final void c(List list, Object obj) {
        n.g(list, "<this>");
        if (list.contains(obj)) {
            return;
        }
        list.add(obj);
    }

    public static final void c0(InterfaceC1574i interfaceC1574i, int i10) {
        n.g(interfaceC1574i, "<this>");
        interfaceC1574i.writeByte((i10 >>> 16) & 255);
        interfaceC1574i.writeByte((i10 >>> 8) & 255);
        interfaceC1574i.writeByte(i10 & 255);
    }

    public static final int d(byte b10, int i10) {
        return b10 & i10;
    }

    public static final int e(short s10, int i10) {
        return s10 & i10;
    }

    public static final long f(int i10, long j10) {
        return ((long) i10) & j10;
    }

    public static final r.c g(final r rVar) {
        n.g(rVar, "<this>");
        return new r.c() { // from class: Ic.c
            @Override // Hc.r.c
            public final r a(InterfaceC0921e interfaceC0921e) {
                return e.h(rVar, interfaceC0921e);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r h(r rVar, InterfaceC0921e interfaceC0921e) {
        n.g(rVar, "$this_asFactory");
        n.g(interfaceC0921e, "it");
        return rVar;
    }

    public static final boolean i(String str) {
        n.g(str, "<this>");
        return f7747g.d(str);
    }

    public static final boolean j(u uVar, u uVar2) {
        n.g(uVar, "<this>");
        n.g(uVar2, "other");
        return n.c(uVar.h(), uVar2.h()) && uVar.m() == uVar2.m() && n.c(uVar.q(), uVar2.q());
    }

    public static final int k(String str, long j10, TimeUnit timeUnit) {
        n.g(str, "name");
        if (j10 < 0) {
            throw new IllegalStateException((str + " < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j10);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException((str + " too large.").toString());
        }
        if (millis != 0 || j10 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException((str + " too small.").toString());
    }

    public static final void l(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void m(Closeable closeable) {
        n.g(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void n(Socket socket) {
        n.g(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (!n.c(e11.getMessage(), "bio == null")) {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    public static final String[] o(String[] strArr, String str) {
        n.g(strArr, "<this>");
        n.g(str, "value");
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length + 1);
        n.f(objArrCopyOf, "copyOf(this, newSize)");
        String[] strArr2 = (String[]) objArrCopyOf;
        strArr2[AbstractC1193n.X(strArr2)] = str;
        return strArr2;
    }

    public static final int p(String str, char c10, int i10, int i11) {
        n.g(str, "<this>");
        while (i10 < i11) {
            if (str.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static final int q(String str, String str2, int i10, int i11) {
        n.g(str, "<this>");
        n.g(str2, "delimiters");
        while (i10 < i11) {
            if (q.S(str2, str.charAt(i10), false, 2, null)) {
                return i10;
            }
            i10++;
        }
        return i11;
    }

    public static /* synthetic */ int r(String str, char c10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = str.length();
        }
        return p(str, c10, i10, i11);
    }

    public static final boolean s(a0 a0Var, int i10, TimeUnit timeUnit) {
        n.g(a0Var, "<this>");
        n.g(timeUnit, "timeUnit");
        try {
            return M(a0Var, i10, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String t(String str, Object... objArr) {
        n.g(str, "format");
        n.g(objArr, "args");
        I i10 = I.f27321a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        n.f(str2, "format(locale, format, *args)");
        return str2;
    }

    public static final boolean u(String[] strArr, String[] strArr2, Comparator comparator) {
        n.g(strArr, "<this>");
        n.g(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                Iterator itA = AbstractC1945c.a(strArr2);
                while (itA.hasNext()) {
                    if (comparator.compare(str, (String) itA.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long v(Hc.D d10) {
        n.g(d10, "<this>");
        String strB = d10.S().b("Content-Length");
        if (strB != null) {
            return X(strB, -1L);
        }
        return -1L;
    }

    public static final List w(Object... objArr) {
        n.g(objArr, "elements");
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(AbstractC1199u.o(Arrays.copyOf(objArr2, objArr2.length)));
        n.f(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int x(String[] strArr, String str, Comparator comparator) {
        n.g(strArr, "<this>");
        n.g(str, "value");
        n.g(comparator, "comparator");
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (comparator.compare(strArr[i10], str) == 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int y(String str) {
        n.g(str, "<this>");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (n.h(cCharAt, 31) <= 0 || n.h(cCharAt, 127) >= 0) {
                return i10;
            }
        }
        return -1;
    }

    public static final int z(String str, int i10, int i11) {
        n.g(str, "<this>");
        while (i10 < i11) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i10;
            }
            i10++;
        }
        return i11;
    }
}

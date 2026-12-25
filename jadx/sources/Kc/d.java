package Kc;

import Ma.D;
import Ma.g;
import Rc.j;
import Wc.InterfaceC1574i;
import Wc.InterfaceC1575j;
import Wc.K;
import Wc.Y;
import Wc.a0;
import Wc.r;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p026bb.p;
import p308vc.o;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Closeable, Flushable {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final a f8350L = new a(null);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final String f8351M = "journal";

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final String f8352N = "journal.tmp";

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final String f8353O = "journal.bkp";

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final String f8354P = "libcore.io.DiskLruCache";

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final String f8355Q = "1";

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final long f8356R = -1;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final o f8357S = new o("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final String f8358T = "CLEAN";

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final String f8359U = "DIRTY";

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final String f8360V = "REMOVE";

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final String f8361W = "READ";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final LinkedHashMap f8362A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f8363B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f8364C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f8365D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f8366E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f8367F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f8368G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f8369H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private long f8370I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Lc.d f8371J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final e f8372K;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Qc.a f8373q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final File f8374r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f8375s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f8376t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f8377u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final File f8378v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final File f8379w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final File f8380x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f8381y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private InterfaceC1574i f8382z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f8383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f8384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f8385c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f8386d;

        static final class a extends p implements Function1 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ d f8387r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ b f8388s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, b bVar) {
                super(1);
                this.f8387r = dVar;
                this.f8388s = bVar;
            }

            public final void a(IOException iOException) {
                n.g(iOException, "it");
                d dVar = this.f8387r;
                b bVar = this.f8388s;
                synchronized (dVar) {
                    bVar.c();
                    D d10 = D.f10906a;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                a((IOException) obj);
                return D.f10906a;
            }
        }

        public b(d dVar, c cVar) {
            n.g(cVar, "entry");
            this.f8386d = dVar;
            this.f8383a = cVar;
            this.f8384b = cVar.g() ? null : new boolean[dVar.W()];
        }

        public final void a() {
            d dVar = this.f8386d;
            synchronized (dVar) {
                try {
                    if (this.f8385c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (n.c(this.f8383a.b(), this)) {
                        dVar.B(this, false);
                    }
                    this.f8385c = true;
                    D d10 = D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b() {
            d dVar = this.f8386d;
            synchronized (dVar) {
                try {
                    if (this.f8385c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (n.c(this.f8383a.b(), this)) {
                        dVar.B(this, true);
                    }
                    this.f8385c = true;
                    D d10 = D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void c() {
            if (n.c(this.f8383a.b(), this)) {
                if (this.f8386d.f8365D) {
                    this.f8386d.B(this, false);
                } else {
                    this.f8383a.q(true);
                }
            }
        }

        public final c d() {
            return this.f8383a;
        }

        public final boolean[] e() {
            return this.f8384b;
        }

        public final Y f(int i10) {
            d dVar = this.f8386d;
            synchronized (dVar) {
                if (this.f8385c) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!n.c(this.f8383a.b(), this)) {
                    return K.b();
                }
                if (!this.f8383a.g()) {
                    boolean[] zArr = this.f8384b;
                    n.d(zArr);
                    zArr[i10] = true;
                }
                try {
                    return new Kc.e(dVar.U().f((File) this.f8383a.c().get(i10)), new a(dVar, this));
                } catch (FileNotFoundException unused) {
                    return K.b();
                }
            }
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f8390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f8391c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f8392d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8393e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f8394f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b f8395g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f8396h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f8397i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ d f8398j;

        public static final class a extends r {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private boolean f8399r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ d f8400s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ c f8401t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(a0 a0Var, d dVar, c cVar) {
                super(a0Var);
                this.f8400s = dVar;
                this.f8401t = cVar;
            }

            @Override // Wc.r, Wc.a0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                super.close();
                if (this.f8399r) {
                    return;
                }
                this.f8399r = true;
                d dVar = this.f8400s;
                c cVar = this.f8401t;
                synchronized (dVar) {
                    try {
                        cVar.n(cVar.f() - 1);
                        if (cVar.f() == 0 && cVar.i()) {
                            dVar.B0(cVar);
                        }
                        D d10 = D.f10906a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public c(d dVar, String str) {
            n.g(str, "key");
            this.f8398j = dVar;
            this.f8389a = str;
            this.f8390b = new long[dVar.W()];
            this.f8391c = new ArrayList();
            this.f8392d = new ArrayList();
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            int iW = dVar.W();
            for (int i10 = 0; i10 < iW; i10++) {
                sb2.append(i10);
                this.f8391c.add(new File(this.f8398j.T(), sb2.toString()));
                sb2.append(".tmp");
                this.f8392d.add(new File(this.f8398j.T(), sb2.toString()));
                sb2.setLength(length);
            }
        }

        private final Void j(List list) throws IOException {
            throw new IOException("unexpected journal line: " + list);
        }

        private final a0 k(int i10) {
            a0 a0VarE = this.f8398j.U().e((File) this.f8391c.get(i10));
            if (this.f8398j.f8365D) {
                return a0VarE;
            }
            this.f8396h++;
            return new a(a0VarE, this.f8398j, this);
        }

        public final List a() {
            return this.f8391c;
        }

        public final b b() {
            return this.f8395g;
        }

        public final List c() {
            return this.f8392d;
        }

        public final String d() {
            return this.f8389a;
        }

        public final long[] e() {
            return this.f8390b;
        }

        public final int f() {
            return this.f8396h;
        }

        public final boolean g() {
            return this.f8393e;
        }

        public final long h() {
            return this.f8397i;
        }

        public final boolean i() {
            return this.f8394f;
        }

        public final void l(b bVar) {
            this.f8395g = bVar;
        }

        public final void m(List list) throws IOException {
            n.g(list, "strings");
            if (list.size() != this.f8398j.W()) {
                j(list);
                throw new g();
            }
            try {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f8390b[i10] = Long.parseLong((String) list.get(i10));
                }
            } catch (NumberFormatException unused) {
                j(list);
                throw new g();
            }
        }

        public final void n(int i10) {
            this.f8396h = i10;
        }

        public final void o(boolean z10) {
            this.f8393e = z10;
        }

        public final void p(long j10) {
            this.f8397i = j10;
        }

        public final void q(boolean z10) {
            this.f8394f = z10;
        }

        public final C0136d r() {
            d dVar = this.f8398j;
            if (Ic.e.f7748h && !Thread.holdsLock(dVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + dVar);
            }
            if (!this.f8393e) {
                return null;
            }
            if (!this.f8398j.f8365D && (this.f8395g != null || this.f8394f)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.f8390b.clone();
            try {
                int iW = this.f8398j.W();
                for (int i10 = 0; i10 < iW; i10++) {
                    arrayList.add(k(i10));
                }
                return new C0136d(this.f8398j, this.f8389a, this.f8397i, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Ic.e.m((a0) it.next());
                }
                try {
                    this.f8398j.B0(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }

        public final void s(InterfaceC1574i interfaceC1574i) {
            n.g(interfaceC1574i, "writer");
            for (long j10 : this.f8390b) {
                interfaceC1574i.writeByte(32).h0(j10);
            }
        }
    }

    /* JADX INFO: renamed from: Kc.d$d, reason: collision with other inner class name */
    public final class C0136d implements Closeable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f8402q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final long f8403r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final List f8404s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final long[] f8405t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ d f8406u;

        public C0136d(d dVar, String str, long j10, List list, long[] jArr) {
            n.g(str, "key");
            n.g(list, "sources");
            n.g(jArr, "lengths");
            this.f8406u = dVar;
            this.f8402q = str;
            this.f8403r = j10;
            this.f8404s = list;
            this.f8405t = jArr;
        }

        public final b a() {
            return this.f8406u.J(this.f8402q, this.f8403r);
        }

        public final a0 b(int i10) {
            return (a0) this.f8404s.get(i10);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator it = this.f8404s.iterator();
            while (it.hasNext()) {
                Ic.e.m((a0) it.next());
            }
        }
    }

    public static final class e extends Lc.a {
        e(String str) {
            super(str, false, 2, null);
        }

        @Override // Lc.a
        public long f() {
            d dVar = d.this;
            synchronized (dVar) {
                if (!dVar.f8366E || dVar.S()) {
                    return -1L;
                }
                try {
                    dVar.M0();
                } catch (IOException unused) {
                    dVar.f8368G = true;
                }
                try {
                    if (dVar.a0()) {
                        dVar.v0();
                        dVar.f8363B = 0;
                    }
                } catch (IOException unused2) {
                    dVar.f8369H = true;
                    dVar.f8382z = K.c(K.b());
                }
                return -1L;
            }
        }
    }

    static final class f extends p implements Function1 {
        f() {
            super(1);
        }

        public final void a(IOException iOException) {
            n.g(iOException, "it");
            d dVar = d.this;
            if (!Ic.e.f7748h || Thread.holdsLock(dVar)) {
                d.this.f8364C = true;
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((IOException) obj);
            return D.f10906a;
        }
    }

    public d(Qc.a aVar, File file, int i10, int i11, long j10, Lc.e eVar) {
        n.g(aVar, "fileSystem");
        n.g(file, "directory");
        n.g(eVar, "taskRunner");
        this.f8373q = aVar;
        this.f8374r = file;
        this.f8375s = i10;
        this.f8376t = i11;
        this.f8377u = j10;
        this.f8362A = new LinkedHashMap(0, 0.75f, true);
        this.f8371J = eVar.i();
        this.f8372K = new e(Ic.e.f7749i + " Cache");
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.f8378v = new File(file, f8351M);
        this.f8379w = new File(file, f8352N);
        this.f8380x = new File(file, f8353O);
    }

    private final boolean G0() {
        for (c cVar : this.f8362A.values()) {
            if (!cVar.i()) {
                n.f(cVar, "toEvict");
                B0(cVar);
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ b M(d dVar, String str, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = f8356R;
        }
        return dVar.J(str, j10);
    }

    private final void N0(String str) {
        if (f8357S.d(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a0() {
        int i10 = this.f8363B;
        return i10 >= 2000 && i10 >= this.f8362A.size();
    }

    private final InterfaceC1574i b0() {
        return K.c(new Kc.e(this.f8373q.c(this.f8378v), new f()));
    }

    private final void o0() {
        this.f8373q.h(this.f8379w);
        Iterator it = this.f8362A.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            n.f(next, "i.next()");
            c cVar = (c) next;
            int i10 = 0;
            if (cVar.b() == null) {
                int i11 = this.f8376t;
                while (i10 < i11) {
                    this.f8381y += cVar.e()[i10];
                    i10++;
                }
            } else {
                cVar.l(null);
                int i12 = this.f8376t;
                while (i10 < i12) {
                    this.f8373q.h((File) cVar.a().get(i10));
                    this.f8373q.h((File) cVar.c().get(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    private final void p0() throws IOException {
        InterfaceC1575j interfaceC1575jD = K.d(this.f8373q.e(this.f8378v));
        try {
            String strV = interfaceC1575jD.V();
            String strV2 = interfaceC1575jD.V();
            String strV3 = interfaceC1575jD.V();
            String strV4 = interfaceC1575jD.V();
            String strV5 = interfaceC1575jD.V();
            if (!n.c(f8354P, strV) || !n.c(f8355Q, strV2) || !n.c(String.valueOf(this.f8375s), strV3) || !n.c(String.valueOf(this.f8376t), strV4) || strV5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strV + ", " + strV2 + ", " + strV4 + ", " + strV5 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    r0(interfaceC1575jD.V());
                    i10++;
                } catch (EOFException unused) {
                    this.f8363B = i10 - this.f8362A.size();
                    if (interfaceC1575jD.t0()) {
                        this.f8382z = b0();
                    } else {
                        v0();
                    }
                    D d10 = D.f10906a;
                    Xa.c.a(interfaceC1575jD, null);
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(interfaceC1575jD, th);
                throw th2;
            }
        }
    }

    private final void r0(String str) throws IOException {
        String strSubstring;
        int iF0 = q.f0(str, ' ', 0, false, 6, null);
        if (iF0 == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = iF0 + 1;
        int iF1 = q.f0(str, ' ', i10, false, 4, null);
        if (iF1 == -1) {
            strSubstring = str.substring(i10);
            n.f(strSubstring, "this as java.lang.String).substring(startIndex)");
            String str2 = f8360V;
            if (iF0 == str2.length() && q.N(str, str2, false, 2, null)) {
                this.f8362A.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iF1);
            n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        c cVar = (c) this.f8362A.get(strSubstring);
        if (cVar == null) {
            cVar = new c(this, strSubstring);
            this.f8362A.put(strSubstring, cVar);
        }
        if (iF1 != -1) {
            String str3 = f8358T;
            if (iF0 == str3.length() && q.N(str, str3, false, 2, null)) {
                String strSubstring2 = str.substring(iF1 + 1);
                n.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                List listI0 = q.I0(strSubstring2, new char[]{' '}, false, 0, 6, null);
                cVar.o(true);
                cVar.l(null);
                cVar.m(listI0);
                return;
            }
        }
        if (iF1 == -1) {
            String str4 = f8359U;
            if (iF0 == str4.length() && q.N(str, str4, false, 2, null)) {
                cVar.l(new b(this, cVar));
                return;
            }
        }
        if (iF1 == -1) {
            String str5 = f8361W;
            if (iF0 == str5.length() && q.N(str, str5, false, 2, null)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    private final synchronized void z() {
        if (this.f8367F) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized void B(b bVar, boolean z10) {
        n.g(bVar, "editor");
        c cVarD = bVar.d();
        if (!n.c(cVarD.b(), bVar)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z10 && !cVarD.g()) {
            int i10 = this.f8376t;
            for (int i11 = 0; i11 < i10; i11++) {
                boolean[] zArrE = bVar.e();
                n.d(zArrE);
                if (!zArrE[i11]) {
                    bVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                }
                if (!this.f8373q.b((File) cVarD.c().get(i11))) {
                    bVar.a();
                    return;
                }
            }
        }
        int i12 = this.f8376t;
        for (int i13 = 0; i13 < i12; i13++) {
            File file = (File) cVarD.c().get(i13);
            if (!z10 || cVarD.i()) {
                this.f8373q.h(file);
            } else if (this.f8373q.b(file)) {
                File file2 = (File) cVarD.a().get(i13);
                this.f8373q.g(file, file2);
                long j10 = cVarD.e()[i13];
                long jD = this.f8373q.d(file2);
                cVarD.e()[i13] = jD;
                this.f8381y = (this.f8381y - j10) + jD;
            }
        }
        cVarD.l(null);
        if (cVarD.i()) {
            B0(cVarD);
            return;
        }
        this.f8363B++;
        InterfaceC1574i interfaceC1574i = this.f8382z;
        n.d(interfaceC1574i);
        if (cVarD.g() || z10) {
            cVarD.o(true);
            interfaceC1574i.O(f8358T).writeByte(32);
            interfaceC1574i.O(cVarD.d());
            cVarD.s(interfaceC1574i);
            interfaceC1574i.writeByte(10);
            if (z10) {
                long j11 = this.f8370I;
                this.f8370I = 1 + j11;
                cVarD.p(j11);
            }
        } else {
            this.f8362A.remove(cVarD.d());
            interfaceC1574i.O(f8360V).writeByte(32);
            interfaceC1574i.O(cVarD.d());
            interfaceC1574i.writeByte(10);
        }
        interfaceC1574i.flush();
        if (this.f8381y > this.f8377u || a0()) {
            Lc.d.j(this.f8371J, this.f8372K, 0L, 2, null);
        }
    }

    public final boolean B0(c cVar) {
        InterfaceC1574i interfaceC1574i;
        n.g(cVar, "entry");
        if (!this.f8365D) {
            if (cVar.f() > 0 && (interfaceC1574i = this.f8382z) != null) {
                interfaceC1574i.O(f8359U);
                interfaceC1574i.writeByte(32);
                interfaceC1574i.O(cVar.d());
                interfaceC1574i.writeByte(10);
                interfaceC1574i.flush();
            }
            if (cVar.f() > 0 || cVar.b() != null) {
                cVar.q(true);
                return true;
            }
        }
        b bVarB = cVar.b();
        if (bVarB != null) {
            bVarB.c();
        }
        int i10 = this.f8376t;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f8373q.h((File) cVar.a().get(i11));
            this.f8381y -= cVar.e()[i11];
            cVar.e()[i11] = 0;
        }
        this.f8363B++;
        InterfaceC1574i interfaceC1574i2 = this.f8382z;
        if (interfaceC1574i2 != null) {
            interfaceC1574i2.O(f8360V);
            interfaceC1574i2.writeByte(32);
            interfaceC1574i2.O(cVar.d());
            interfaceC1574i2.writeByte(10);
        }
        this.f8362A.remove(cVar.d());
        if (a0()) {
            Lc.d.j(this.f8371J, this.f8372K, 0L, 2, null);
        }
        return true;
    }

    public final void E() {
        close();
        this.f8373q.a(this.f8374r);
    }

    public final synchronized b J(String str, long j10) {
        n.g(str, "key");
        Y();
        z();
        N0(str);
        c cVar = (c) this.f8362A.get(str);
        if (j10 != f8356R && (cVar == null || cVar.h() != j10)) {
            return null;
        }
        if ((cVar != null ? cVar.b() : null) != null) {
            return null;
        }
        if (cVar != null && cVar.f() != 0) {
            return null;
        }
        if (!this.f8368G && !this.f8369H) {
            InterfaceC1574i interfaceC1574i = this.f8382z;
            n.d(interfaceC1574i);
            interfaceC1574i.O(f8359U).writeByte(32).O(str).writeByte(10);
            interfaceC1574i.flush();
            if (this.f8364C) {
                return null;
            }
            if (cVar == null) {
                cVar = new c(this, str);
                this.f8362A.put(str, cVar);
            }
            b bVar = new b(this, cVar);
            cVar.l(bVar);
            return bVar;
        }
        Lc.d.j(this.f8371J, this.f8372K, 0L, 2, null);
        return null;
    }

    public final void M0() {
        while (this.f8381y > this.f8377u) {
            if (!G0()) {
                return;
            }
        }
        this.f8368G = false;
    }

    public final synchronized C0136d P(String str) {
        n.g(str, "key");
        Y();
        z();
        N0(str);
        c cVar = (c) this.f8362A.get(str);
        if (cVar == null) {
            return null;
        }
        C0136d c0136dR = cVar.r();
        if (c0136dR == null) {
            return null;
        }
        this.f8363B++;
        InterfaceC1574i interfaceC1574i = this.f8382z;
        n.d(interfaceC1574i);
        interfaceC1574i.O(f8361W).writeByte(32).O(str).writeByte(10);
        if (a0()) {
            Lc.d.j(this.f8371J, this.f8372K, 0L, 2, null);
        }
        return c0136dR;
    }

    public final boolean S() {
        return this.f8367F;
    }

    public final File T() {
        return this.f8374r;
    }

    public final Qc.a U() {
        return this.f8373q;
    }

    public final int W() {
        return this.f8376t;
    }

    public final synchronized void Y() {
        try {
            if (Ic.e.f7748h && !Thread.holdsLock(this)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
            }
            if (this.f8366E) {
                return;
            }
            if (this.f8373q.b(this.f8380x)) {
                if (this.f8373q.b(this.f8378v)) {
                    this.f8373q.h(this.f8380x);
                } else {
                    this.f8373q.g(this.f8380x, this.f8378v);
                }
            }
            this.f8365D = Ic.e.F(this.f8373q, this.f8380x);
            if (this.f8373q.b(this.f8378v)) {
                try {
                    p0();
                    o0();
                    this.f8366E = true;
                    return;
                } catch (IOException e10) {
                    j.f15613a.g().k("DiskLruCache " + this.f8374r + " is corrupt: " + e10.getMessage() + ", removing", 5, e10);
                    try {
                        E();
                        this.f8367F = false;
                        v0();
                        this.f8366E = true;
                    } catch (Throwable th) {
                        this.f8367F = false;
                        throw th;
                    }
                }
            }
            v0();
            this.f8366E = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        b bVarB;
        try {
            if (this.f8366E && !this.f8367F) {
                Collection collectionValues = this.f8362A.values();
                n.f(collectionValues, "lruEntries.values");
                for (c cVar : (c[]) collectionValues.toArray(new c[0])) {
                    if (cVar.b() != null && (bVarB = cVar.b()) != null) {
                        bVarB.c();
                    }
                }
                M0();
                InterfaceC1574i interfaceC1574i = this.f8382z;
                n.d(interfaceC1574i);
                interfaceC1574i.close();
                this.f8382z = null;
                this.f8367F = true;
                return;
            }
            this.f8367F = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.f8366E) {
            z();
            M0();
            InterfaceC1574i interfaceC1574i = this.f8382z;
            n.d(interfaceC1574i);
            interfaceC1574i.flush();
        }
    }

    public final synchronized void v0() {
        try {
            InterfaceC1574i interfaceC1574i = this.f8382z;
            if (interfaceC1574i != null) {
                interfaceC1574i.close();
            }
            InterfaceC1574i interfaceC1574iC = K.c(this.f8373q.f(this.f8379w));
            try {
                interfaceC1574iC.O(f8354P).writeByte(10);
                interfaceC1574iC.O(f8355Q).writeByte(10);
                interfaceC1574iC.h0(this.f8375s).writeByte(10);
                interfaceC1574iC.h0(this.f8376t).writeByte(10);
                interfaceC1574iC.writeByte(10);
                for (c cVar : this.f8362A.values()) {
                    if (cVar.b() != null) {
                        interfaceC1574iC.O(f8359U).writeByte(32);
                        interfaceC1574iC.O(cVar.d());
                        interfaceC1574iC.writeByte(10);
                    } else {
                        interfaceC1574iC.O(f8358T).writeByte(32);
                        interfaceC1574iC.O(cVar.d());
                        cVar.s(interfaceC1574iC);
                        interfaceC1574iC.writeByte(10);
                    }
                }
                D d10 = D.f10906a;
                Xa.c.a(interfaceC1574iC, null);
                if (this.f8373q.b(this.f8378v)) {
                    this.f8373q.g(this.f8378v, this.f8380x);
                }
                this.f8373q.g(this.f8379w, this.f8378v);
                this.f8373q.h(this.f8380x);
                this.f8382z = b0();
                this.f8364C = false;
                this.f8369H = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(interfaceC1574iC, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final synchronized boolean x0(String str) {
        n.g(str, "key");
        Y();
        z();
        N0(str);
        c cVar = (c) this.f8362A.get(str);
        if (cVar == null) {
            return false;
        }
        boolean zB0 = B0(cVar);
        if (zB0 && this.f8381y <= this.f8377u) {
            this.f8368G = false;
        }
        return zB0;
    }
}

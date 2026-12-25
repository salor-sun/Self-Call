package p089g3;

import Ma.AbstractC1151c;
import Ma.D;
import Ma.r;
import Sa.m;
import Wc.AbstractC1580o;
import Wc.AbstractC1581p;
import Wc.InterfaceC1574i;
import Wc.InterfaceC1575j;
import Wc.K;
import Wc.Q;
import Wc.Y;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.o;
import p308vc.q;
import p313w3.AbstractC3092c;
import p313w3.j;
import p336xc.AbstractC3149k;
import p336xc.J;
import p336xc.N;
import p336xc.O;
import p336xc.Q0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements AutoCloseable {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final a f35759J = new a(null);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final o f35760K = new o("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f35761A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f35762B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private InterfaceC1574i f35763C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f35764D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f35765E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f35766F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f35767G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f35768H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final e f35769I;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Q f35770q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f35771r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f35772s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f35773t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Q f35774u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Q f35775v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Q f35776w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Map f35777x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final N f35778y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Object f35779z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0471c f35780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f35781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean[] f35782c;

        public b(C0471c c0471c) {
            this.f35780a = c0471c;
            this.f35782c = new boolean[c.this.f35773t];
        }

        private final void d(boolean z10) {
            Object obj = c.this.f35779z;
            c cVar = c.this;
            synchronized (obj) {
                try {
                    if (this.f35781b) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (n.c(this.f35780a.b(), this)) {
                        cVar.U(this, z10);
                    }
                    this.f35781b = true;
                    D d10 = D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void a() {
            d(false);
        }

        public final void b() {
            d(true);
        }

        public final d c() {
            d dVarA0;
            Object obj = c.this.f35779z;
            c cVar = c.this;
            synchronized (obj) {
                b();
                dVarA0 = cVar.a0(this.f35780a.d());
            }
            return dVarA0;
        }

        public final void e() {
            if (n.c(this.f35780a.b(), this)) {
                this.f35780a.m(true);
            }
        }

        public final Q f(int i10) {
            Q q10;
            Object obj = c.this.f35779z;
            c cVar = c.this;
            synchronized (obj) {
                if (this.f35781b) {
                    throw new IllegalStateException("editor is closed");
                }
                this.f35782c[i10] = true;
                Object obj2 = this.f35780a.c().get(i10);
                j.b(cVar.f35769I, (Q) obj2, false, 2, null);
                q10 = (Q) obj2;
            }
            return q10;
        }

        public final C0471c g() {
            return this.f35780a;
        }

        public final boolean[] h() {
            return this.f35782c;
        }
    }

    /* JADX INFO: renamed from: g3.c$c, reason: collision with other inner class name */
    public final class C0471c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f35784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f35785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList f35786c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ArrayList f35787d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f35788e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f35789f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b f35790g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f35791h;

        public C0471c(String str) {
            this.f35784a = str;
            this.f35785b = new long[c.this.f35773t];
            this.f35786c = new ArrayList(c.this.f35773t);
            this.f35787d = new ArrayList(c.this.f35773t);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            int i10 = c.this.f35773t;
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append(i11);
                this.f35786c.add(c.this.f35770q.p(sb2.toString()));
                sb2.append(".tmp");
                this.f35787d.add(c.this.f35770q.p(sb2.toString()));
                sb2.setLength(length);
            }
        }

        public final ArrayList a() {
            return this.f35786c;
        }

        public final b b() {
            return this.f35790g;
        }

        public final ArrayList c() {
            return this.f35787d;
        }

        public final String d() {
            return this.f35784a;
        }

        public final long[] e() {
            return this.f35785b;
        }

        public final int f() {
            return this.f35791h;
        }

        public final boolean g() {
            return this.f35788e;
        }

        public final boolean h() {
            return this.f35789f;
        }

        public final void i(b bVar) {
            this.f35790g = bVar;
        }

        public final void j(List list) throws IOException {
            if (list.size() != c.this.f35773t) {
                throw new IOException("unexpected journal line: " + list);
            }
            try {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f35785b[i10] = Long.parseLong((String) list.get(i10));
                }
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + list);
            }
        }

        public final void k(int i10) {
            this.f35791h = i10;
        }

        public final void l(boolean z10) {
            this.f35788e = z10;
        }

        public final void m(boolean z10) {
            this.f35789f = z10;
        }

        public final d n() {
            if (!this.f35788e || this.f35790g != null || this.f35789f) {
                return null;
            }
            ArrayList arrayList = this.f35786c;
            c cVar = c.this;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (!cVar.f35769I.j((Q) arrayList.get(i10))) {
                    try {
                        cVar.M0(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            this.f35791h++;
            return c.this.new d(this);
        }

        public final void o(InterfaceC1574i interfaceC1574i) {
            for (long j10 : this.f35785b) {
                interfaceC1574i.writeByte(32).h0(j10);
            }
        }
    }

    public final class d implements AutoCloseable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final C0471c f35793q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f35794r;

        public d(C0471c c0471c) {
            this.f35793q = c0471c;
        }

        public final b a() {
            b bVarY;
            Object obj = c.this.f35779z;
            c cVar = c.this;
            synchronized (obj) {
                close();
                bVarY = cVar.Y(this.f35793q.d());
            }
            return bVarY;
        }

        public final Q b(int i10) {
            if (this.f35794r) {
                throw new IllegalStateException("snapshot is closed");
            }
            return (Q) this.f35793q.a().get(i10);
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            if (this.f35794r) {
                return;
            }
            this.f35794r = true;
            Object obj = c.this.f35779z;
            c cVar = c.this;
            synchronized (obj) {
                try {
                    C0471c c0471c = this.f35793q;
                    c0471c.k(c0471c.f() - 1);
                    if (this.f35793q.f() == 0 && this.f35793q.h()) {
                        cVar.M0(this.f35793q);
                    }
                    D d10 = D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class e extends AbstractC1581p {
        e(AbstractC1580o abstractC1580o) {
            super(abstractC1580o);
        }

        @Override // Wc.AbstractC1581p, Wc.AbstractC1580o
        public Y p(Q q10, boolean z10) {
            Q qM = q10.m();
            if (qM != null) {
                d(qM);
            }
            return super.p(q10, z10);
        }
    }

    static final class f extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f35796u;

        f(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return c.this.new f(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f35796u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            Object obj2 = c.this.f35779z;
            c cVar = c.this;
            synchronized (obj2) {
                if (!cVar.f35765E || cVar.f35766F) {
                    return D.f10906a;
                }
                try {
                    cVar.Q0();
                } catch (IOException unused) {
                    cVar.f35767G = true;
                }
                try {
                    if (cVar.o0()) {
                        cVar.V0();
                    }
                } catch (IOException unused2) {
                    cVar.f35768H = true;
                    cVar.f35763C = K.c(K.b());
                }
                return D.f10906a;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((f) m(n10, eVar)).t(D.f10906a);
        }
    }

    public c(AbstractC1580o abstractC1580o, Q q10, J j10, long j11, int i10, int i11) {
        this.f35770q = q10;
        this.f35771r = j11;
        this.f35772s = i10;
        this.f35773t = i11;
        if (j11 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.f35774u = q10.p("journal");
        this.f35775v = q10.p("journal.tmp");
        this.f35776w = q10.p("journal.bkp");
        this.f35777x = AbstractC3092c.b(0, 0.0f, 3, null);
        this.f35778y = O.a(Q0.b(null, 1, null).R0(J.Y0(j10, 1, null, 2, null)));
        this.f35779z = new Object();
        this.f35769I = new e(abstractC1580o);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    private final void B0() throws Throwable {
        InterfaceC1575j interfaceC1575jD = K.d(this.f35769I.q(this.f35774u));
        try {
            String strV = interfaceC1575jD.V();
            String strV2 = interfaceC1575jD.V();
            String strV3 = interfaceC1575jD.V();
            String strV4 = interfaceC1575jD.V();
            String strV5 = interfaceC1575jD.V();
            if (!n.c("libcore.io.DiskLruCache", strV) || !n.c("1", strV2) || !n.c(String.valueOf(this.f35772s), strV3) || !n.c(String.valueOf(this.f35773t), strV4) || strV5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strV + ", " + strV2 + ", " + strV3 + ", " + strV4 + ", " + strV5 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    G0(interfaceC1575jD.V());
                    i10++;
                } catch (EOFException unused) {
                    this.f35762B = i10 - this.f35777x.size();
                    if (interfaceC1575jD.t0()) {
                        this.f35763C = r0();
                    } else {
                        V0();
                    }
                    D d10 = D.f10906a;
                    if (interfaceC1575jD != null) {
                        try {
                            interfaceC1575jD.close();
                        } catch (Throwable th) {
                            th = th;
                            if (th != null) {
                                throw th;
                            }
                        }
                    }
                    th = null;
                    if (th != null) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (interfaceC1575jD != null) {
                try {
                    interfaceC1575jD.close();
                } catch (Throwable th3) {
                    AbstractC1151c.a(th, th3);
                }
            }
            if (th != null) {
                throw th;
            }
        }
    }

    private final void G0(String str) throws IOException {
        String strSubstring;
        int iF0 = q.f0(str, ' ', 0, false, 6, null);
        if (iF0 == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = iF0 + 1;
        int iF1 = q.f0(str, ' ', i10, false, 4, null);
        if (iF1 == -1) {
            strSubstring = str.substring(i10);
            n.f(strSubstring, "substring(...)");
            if (iF0 == 6 && q.N(str, "REMOVE", false, 2, null)) {
                this.f35777x.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iF1);
            n.f(strSubstring, "substring(...)");
        }
        Map map = this.f35777x;
        Object c0471c = map.get(strSubstring);
        if (c0471c == null) {
            c0471c = new C0471c(strSubstring);
            map.put(strSubstring, c0471c);
        }
        C0471c c0471c2 = (C0471c) c0471c;
        if (iF1 != -1 && iF0 == 5 && q.N(str, "CLEAN", false, 2, null)) {
            String strSubstring2 = str.substring(iF1 + 1);
            n.f(strSubstring2, "substring(...)");
            List listI0 = q.I0(strSubstring2, new char[]{' '}, false, 0, 6, null);
            c0471c2.l(true);
            c0471c2.i(null);
            c0471c2.j(listI0);
            return;
        }
        if (iF1 == -1 && iF0 == 5 && q.N(str, "DIRTY", false, 2, null)) {
            c0471c2.i(new b(c0471c2));
            return;
        }
        if (iF1 == -1 && iF0 == 4 && q.N(str, "READ", false, 2, null)) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean M0(C0471c c0471c) {
        InterfaceC1574i interfaceC1574i;
        if (c0471c.f() > 0 && (interfaceC1574i = this.f35763C) != null) {
            interfaceC1574i.O("DIRTY");
            interfaceC1574i.writeByte(32);
            interfaceC1574i.O(c0471c.d());
            interfaceC1574i.writeByte(10);
            interfaceC1574i.flush();
        }
        if (c0471c.f() > 0 || c0471c.b() != null) {
            c0471c.m(true);
            return true;
        }
        int i10 = this.f35773t;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f35769I.h((Q) c0471c.a().get(i11));
            this.f35761A -= c0471c.e()[i11];
            c0471c.e()[i11] = 0;
        }
        this.f35762B++;
        InterfaceC1574i interfaceC1574i2 = this.f35763C;
        if (interfaceC1574i2 != null) {
            interfaceC1574i2.O("REMOVE");
            interfaceC1574i2.writeByte(32);
            interfaceC1574i2.O(c0471c.d());
            interfaceC1574i2.writeByte(10);
            interfaceC1574i2.flush();
        }
        this.f35777x.remove(c0471c.d());
        if (o0()) {
            p0();
        }
        return true;
    }

    private final boolean N0() {
        for (C0471c c0471c : this.f35777x.values()) {
            if (!c0471c.h()) {
                M0(c0471c);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0() {
        while (this.f35761A > this.f35771r) {
            if (!N0()) {
                return;
            }
        }
        this.f35767G = false;
    }

    private final void R0(String str) {
        if (f35760K.d(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    private final void T() {
        if (this.f35766F) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U(b bVar, boolean z10) {
        synchronized (this.f35779z) {
            C0471c c0471cG = bVar.g();
            if (!n.c(c0471cG.b(), bVar)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z10 || c0471cG.h()) {
                int i10 = this.f35773t;
                for (int i11 = 0; i11 < i10; i11++) {
                    this.f35769I.h((Q) c0471cG.c().get(i11));
                }
            } else {
                int i12 = this.f35773t;
                for (int i13 = 0; i13 < i12; i13++) {
                    if (bVar.h()[i13] && !this.f35769I.j((Q) c0471cG.c().get(i13))) {
                        bVar.a();
                        return;
                    }
                }
                int i14 = this.f35773t;
                for (int i15 = 0; i15 < i14; i15++) {
                    Q q10 = (Q) c0471cG.c().get(i15);
                    Q q11 = (Q) c0471cG.a().get(i15);
                    if (this.f35769I.j(q10)) {
                        this.f35769I.c(q10, q11);
                    } else {
                        j.b(this.f35769I, (Q) c0471cG.a().get(i15), false, 2, null);
                    }
                    long j10 = c0471cG.e()[i15];
                    Long lD = this.f35769I.l(q11).d();
                    long jLongValue = lD != null ? lD.longValue() : 0L;
                    c0471cG.e()[i15] = jLongValue;
                    this.f35761A = (this.f35761A - j10) + jLongValue;
                }
            }
            c0471cG.i(null);
            if (c0471cG.h()) {
                M0(c0471cG);
                return;
            }
            this.f35762B++;
            InterfaceC1574i interfaceC1574i = this.f35763C;
            n.d(interfaceC1574i);
            if (z10 || c0471cG.g()) {
                c0471cG.l(true);
                interfaceC1574i.O("CLEAN");
                interfaceC1574i.writeByte(32);
                interfaceC1574i.O(c0471cG.d());
                c0471cG.o(interfaceC1574i);
                interfaceC1574i.writeByte(10);
            } else {
                this.f35777x.remove(c0471cG.d());
                interfaceC1574i.O("REMOVE");
                interfaceC1574i.writeByte(32);
                interfaceC1574i.O(c0471cG.d());
                interfaceC1574i.writeByte(10);
            }
            interfaceC1574i.flush();
            if (this.f35761A > this.f35771r || o0()) {
                p0();
            }
            D d10 = D.f10906a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V0() {
        Throwable th;
        synchronized (this.f35779z) {
            try {
                InterfaceC1574i interfaceC1574i = this.f35763C;
                if (interfaceC1574i != null) {
                    interfaceC1574i.close();
                }
                InterfaceC1574i interfaceC1574iC = K.c(this.f35769I.p(this.f35775v, false));
                try {
                    interfaceC1574iC.O("libcore.io.DiskLruCache").writeByte(10);
                    interfaceC1574iC.O("1").writeByte(10);
                    interfaceC1574iC.h0(this.f35772s).writeByte(10);
                    interfaceC1574iC.h0(this.f35773t).writeByte(10);
                    interfaceC1574iC.writeByte(10);
                    for (C0471c c0471c : this.f35777x.values()) {
                        if (c0471c.b() != null) {
                            interfaceC1574iC.O("DIRTY");
                            interfaceC1574iC.writeByte(32);
                            interfaceC1574iC.O(c0471c.d());
                            interfaceC1574iC.writeByte(10);
                        } else {
                            interfaceC1574iC.O("CLEAN");
                            interfaceC1574iC.writeByte(32);
                            interfaceC1574iC.O(c0471c.d());
                            c0471c.o(interfaceC1574iC);
                            interfaceC1574iC.writeByte(10);
                        }
                    }
                    D d10 = D.f10906a;
                    if (interfaceC1574iC != null) {
                        try {
                            interfaceC1574iC.close();
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    th = null;
                } catch (Throwable th3) {
                    if (interfaceC1574iC != null) {
                        try {
                            interfaceC1574iC.close();
                        } catch (Throwable th4) {
                            AbstractC1151c.a(th3, th4);
                        }
                    }
                    th = th3;
                }
                if (th != null) {
                    throw th;
                }
                if (this.f35769I.j(this.f35774u)) {
                    this.f35769I.c(this.f35774u, this.f35776w);
                    this.f35769I.c(this.f35775v, this.f35774u);
                    this.f35769I.h(this.f35776w);
                } else {
                    this.f35769I.c(this.f35775v, this.f35774u);
                }
                this.f35763C = r0();
                this.f35762B = 0;
                this.f35764D = false;
                this.f35768H = false;
                D d11 = D.f10906a;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    private final void W() throws IOException {
        close();
        j.c(this.f35769I, this.f35770q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o0() {
        return this.f35762B >= 2000;
    }

    private final void p0() {
        AbstractC3149k.d(this.f35778y, null, null, new f(null), 3, null);
    }

    private final InterfaceC1574i r0() {
        return K.c(new p089g3.d(this.f35769I.a(this.f35774u), new Function1() { // from class: g3.b
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return c.v0(this.f35758q, (IOException) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D v0(c cVar, IOException iOException) {
        cVar.f35764D = true;
        return D.f10906a;
    }

    private final void x0() {
        Iterator it = this.f35777x.values().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            C0471c c0471c = (C0471c) it.next();
            int i10 = 0;
            if (c0471c.b() == null) {
                int i11 = this.f35773t;
                while (i10 < i11) {
                    j10 += c0471c.e()[i10];
                    i10++;
                }
            } else {
                c0471c.i(null);
                int i12 = this.f35773t;
                while (i10 < i12) {
                    this.f35769I.h((Q) c0471c.a().get(i10));
                    this.f35769I.h((Q) c0471c.c().get(i10));
                    i10++;
                }
                it.remove();
            }
        }
        this.f35761A = j10;
    }

    public final b Y(String str) {
        synchronized (this.f35779z) {
            T();
            R0(str);
            b0();
            C0471c c0471c = (C0471c) this.f35777x.get(str);
            if ((c0471c != null ? c0471c.b() : null) != null) {
                return null;
            }
            if (c0471c != null && c0471c.f() != 0) {
                return null;
            }
            if (!this.f35767G && !this.f35768H) {
                InterfaceC1574i interfaceC1574i = this.f35763C;
                n.d(interfaceC1574i);
                interfaceC1574i.O("DIRTY");
                interfaceC1574i.writeByte(32);
                interfaceC1574i.O(str);
                interfaceC1574i.writeByte(10);
                interfaceC1574i.flush();
                if (this.f35764D) {
                    return null;
                }
                if (c0471c == null) {
                    c0471c = new C0471c(str);
                    this.f35777x.put(str, c0471c);
                }
                b bVar = new b(c0471c);
                c0471c.i(bVar);
                return bVar;
            }
            p0();
            return null;
        }
    }

    public final d a0(String str) {
        d dVarN;
        synchronized (this.f35779z) {
            T();
            R0(str);
            b0();
            C0471c c0471c = (C0471c) this.f35777x.get(str);
            if (c0471c != null && (dVarN = c0471c.n()) != null) {
                this.f35762B++;
                InterfaceC1574i interfaceC1574i = this.f35763C;
                n.d(interfaceC1574i);
                interfaceC1574i.O("READ");
                interfaceC1574i.writeByte(32);
                interfaceC1574i.O(str);
                interfaceC1574i.writeByte(10);
                interfaceC1574i.flush();
                if (o0()) {
                    p0();
                }
                return dVarN;
            }
            return null;
        }
    }

    public final void b0() {
        synchronized (this.f35779z) {
            try {
                if (this.f35765E) {
                    return;
                }
                this.f35769I.h(this.f35775v);
                if (this.f35769I.j(this.f35776w)) {
                    if (this.f35769I.j(this.f35774u)) {
                        this.f35769I.h(this.f35776w);
                    } else {
                        this.f35769I.c(this.f35776w, this.f35774u);
                    }
                }
                if (this.f35769I.j(this.f35774u)) {
                    try {
                        B0();
                        x0();
                        this.f35765E = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            W();
                            this.f35766F = false;
                            V0();
                            this.f35765E = true;
                            D d10 = D.f10906a;
                        } catch (Throwable th) {
                            this.f35766F = false;
                            throw th;
                        }
                    }
                }
                V0();
                this.f35765E = true;
                D d11 = D.f10906a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.f35779z) {
            try {
                if (this.f35765E && !this.f35766F) {
                    for (C0471c c0471c : (C0471c[]) this.f35777x.values().toArray(new C0471c[0])) {
                        b bVarB = c0471c.b();
                        if (bVarB != null) {
                            bVarB.e();
                        }
                    }
                    Q0();
                    O.d(this.f35778y, null, 1, null);
                    InterfaceC1574i interfaceC1574i = this.f35763C;
                    n.d(interfaceC1574i);
                    interfaceC1574i.close();
                    this.f35763C = null;
                    this.f35766F = true;
                    D d10 = D.f10906a;
                    return;
                }
                this.f35766F = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

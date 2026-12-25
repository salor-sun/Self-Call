package Hc;

import Wc.C1573h;
import Wc.C1576k;
import Wc.InterfaceC1574i;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends C {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f7145g = new b(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f7146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f7147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x f7148j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x f7149k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final x f7150l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f7151m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f7152n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final byte[] f7153o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1576k f7154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f7155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f7156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x f7157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f7158f;

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(StringBuilder sb2, String str) {
            p026bb.n.g(sb2, "<this>");
            p026bb.n.g(str, "key");
            sb2.append('\"');
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt == '\n') {
                    sb2.append("%0A");
                } else if (cCharAt == '\r') {
                    sb2.append("%0D");
                } else if (cCharAt == '\"') {
                    sb2.append("%22");
                } else {
                    sb2.append(cCharAt);
                }
            }
            sb2.append('\"');
        }

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f7162c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t f7163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C f7164b;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final c a(t tVar, C c10) {
                p026bb.n.g(c10, "body");
                DefaultConstructorMarker defaultConstructorMarker = null;
                if ((tVar != null ? tVar.b("Content-Type") : null) != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((tVar != null ? tVar.b("Content-Length") : null) == null) {
                    return new c(tVar, c10, defaultConstructorMarker);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            public final c b(String str, String str2) {
                p026bb.n.g(str, "name");
                p026bb.n.g(str2, "value");
                return c(str, null, C.a.k(C.f6795a, str2, null, 1, null));
            }

            public final c c(String str, String str2, C c10) {
                p026bb.n.g(str, "name");
                p026bb.n.g(c10, "body");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("form-data; name=");
                b bVar = y.f7145g;
                bVar.a(sb2, str);
                if (str2 != null) {
                    sb2.append("; filename=");
                    bVar.a(sb2, str2);
                }
                String string = sb2.toString();
                p026bb.n.f(string, "StringBuilder().apply(builderAction).toString()");
                return a(new t.a().d("Content-Disposition", string).e(), c10);
            }

            private a() {
            }
        }

        public /* synthetic */ c(t tVar, C c10, DefaultConstructorMarker defaultConstructorMarker) {
            this(tVar, c10);
        }

        public final C a() {
            return this.f7164b;
        }

        public final t b() {
            return this.f7163a;
        }

        private c(t tVar, C c10) {
            this.f7163a = tVar;
            this.f7164b = c10;
        }
    }

    static {
        x.a aVar = x.f7138e;
        f7146h = aVar.b("multipart/mixed");
        f7147i = aVar.b("multipart/alternative");
        f7148j = aVar.b("multipart/digest");
        f7149k = aVar.b("multipart/parallel");
        f7150l = aVar.b("multipart/form-data");
        f7151m = new byte[]{58, 32};
        f7152n = new byte[]{13, 10};
        f7153o = new byte[]{45, 45};
    }

    public y(C1576k c1576k, x xVar, List list) {
        p026bb.n.g(c1576k, "boundaryByteString");
        p026bb.n.g(xVar, "type");
        p026bb.n.g(list, "parts");
        this.f7154b = c1576k;
        this.f7155c = xVar;
        this.f7156d = list;
        this.f7157e = x.f7138e.b(xVar + "; boundary=" + g());
        this.f7158f = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long h(InterfaceC1574i interfaceC1574i, boolean z10) throws EOFException {
        C1573h c1573h;
        if (z10) {
            interfaceC1574i = new C1573h();
            c1573h = interfaceC1574i;
        } else {
            c1573h = 0;
        }
        int size = this.f7156d.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = (c) this.f7156d.get(i10);
            t tVarB = cVar.b();
            C cA = cVar.a();
            p026bb.n.d(interfaceC1574i);
            interfaceC1574i.write(f7153o);
            interfaceC1574i.S0(this.f7154b);
            interfaceC1574i.write(f7152n);
            if (tVarB != null) {
                int size2 = tVarB.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    interfaceC1574i.O(tVarB.n(i11)).write(f7151m).O(tVarB.r(i11)).write(f7152n);
                }
            }
            x xVarB = cA.b();
            if (xVarB != null) {
                interfaceC1574i.O("Content-Type: ").O(xVarB.toString()).write(f7152n);
            }
            long jA = cA.a();
            if (jA != -1) {
                interfaceC1574i.O("Content-Length: ").h0(jA).write(f7152n);
            } else if (z10) {
                p026bb.n.d(c1573h);
                c1573h.j();
                return -1L;
            }
            byte[] bArr = f7152n;
            interfaceC1574i.write(bArr);
            if (z10) {
                j10 += jA;
            } else {
                cA.f(interfaceC1574i);
            }
            interfaceC1574i.write(bArr);
        }
        p026bb.n.d(interfaceC1574i);
        byte[] bArr2 = f7153o;
        interfaceC1574i.write(bArr2);
        interfaceC1574i.S0(this.f7154b);
        interfaceC1574i.write(bArr2);
        interfaceC1574i.write(f7152n);
        if (!z10) {
            return j10;
        }
        p026bb.n.d(c1573h);
        long size3 = j10 + c1573h.size();
        c1573h.j();
        return size3;
    }

    @Override // Hc.C
    public long a() throws EOFException {
        long j10 = this.f7158f;
        if (j10 != -1) {
            return j10;
        }
        long jH = h(null, true);
        this.f7158f = jH;
        return jH;
    }

    @Override // Hc.C
    public x b() {
        return this.f7157e;
    }

    @Override // Hc.C
    public void f(InterfaceC1574i interfaceC1574i) throws EOFException {
        p026bb.n.g(interfaceC1574i, "sink");
        h(interfaceC1574i, false);
    }

    public final String g() {
        return this.f7154b.P();
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C1576k f7159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private x f7160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f7161c;

        public a(String str) {
            p026bb.n.g(str, "boundary");
            this.f7159a = C1576k.f18363t.g(str);
            this.f7160b = y.f7146h;
            this.f7161c = new ArrayList();
        }

        public final a a(String str, String str2) {
            p026bb.n.g(str, "name");
            p026bb.n.g(str2, "value");
            d(c.f7162c.b(str, str2));
            return this;
        }

        public final a b(String str, String str2, C c10) {
            p026bb.n.g(str, "name");
            p026bb.n.g(c10, "body");
            d(c.f7162c.c(str, str2, c10));
            return this;
        }

        public final a c(t tVar, C c10) {
            p026bb.n.g(c10, "body");
            d(c.f7162c.a(tVar, c10));
            return this;
        }

        public final a d(c cVar) {
            p026bb.n.g(cVar, "part");
            this.f7161c.add(cVar);
            return this;
        }

        public final y e() {
            if (this.f7161c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new y(this.f7159a, this.f7160b, Ic.e.V(this.f7161c));
        }

        public final a f(x xVar) {
            p026bb.n.g(xVar, "type");
            if (p026bb.n.c(xVar.f(), "multipart")) {
                this.f7160b = xVar;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + xVar).toString());
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i10 & 1) != 0) {
                str = UUID.randomUUID().toString();
                p026bb.n.f(str, "randomUUID().toString()");
            }
            this(str);
        }
    }
}

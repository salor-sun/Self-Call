package Xc;

import Ma.AbstractC1151c;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import Wc.AbstractC1578m;
import Wc.AbstractC1580o;
import Wc.InterfaceC1575j;
import Wc.K;
import Wc.Q;
import Wc.d0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.C;
import p026bb.D;
import p026bb.n;
import p026bb.p;
import p026bb.z;
import p308vc.AbstractC3083a;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {

    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Pa.a.d(((i) obj).b(), ((i) obj2).b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class b extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f18754r = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(i iVar) {
            n.g(iVar, "it");
            return Boolean.TRUE;
        }
    }

    static final class c extends p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ z f18755r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ long f18756s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ C f18757t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ InterfaceC1575j f18758u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ C f18759v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ C f18760w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ D f18761x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ D f18762y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ D f18763z;

        static final class a extends p implements Function2 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ D f18764r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ InterfaceC1575j f18765s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ D f18766t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ D f18767u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(D d10, InterfaceC1575j interfaceC1575j, D d11, D d12) {
                super(2);
                this.f18764r = d10;
                this.f18765s = interfaceC1575j;
                this.f18766t = d11;
                this.f18767u = d12;
            }

            public final void a(int i10, long j10) throws IOException {
                if (i10 == 1) {
                    D d10 = this.f18764r;
                    if (d10.f27317q != null) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
                    }
                    if (j10 != 24) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                    }
                    d10.f27317q = Long.valueOf(this.f18765s.d0());
                    this.f18766t.f27317q = Long.valueOf(this.f18765s.d0());
                    this.f18767u.f27317q = Long.valueOf(this.f18765s.d0());
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws IOException {
                a(((Number) obj).intValue(), ((Number) obj2).longValue());
                return Ma.D.f10906a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(z zVar, long j10, C c10, InterfaceC1575j interfaceC1575j, C c11, C c12, D d10, D d11, D d12) {
            super(2);
            this.f18755r = zVar;
            this.f18756s = j10;
            this.f18757t = c10;
            this.f18758u = interfaceC1575j;
            this.f18759v = c11;
            this.f18760w = c12;
            this.f18761x = d10;
            this.f18762y = d11;
            this.f18763z = d12;
        }

        public final void a(int i10, long j10) throws IOException {
            if (i10 != 1) {
                if (i10 != 10) {
                    return;
                }
                if (j10 < 4) {
                    throw new IOException("bad zip: NTFS extra too short");
                }
                this.f18758u.skip(4L);
                InterfaceC1575j interfaceC1575j = this.f18758u;
                j.j(interfaceC1575j, (int) (j10 - 4), new a(this.f18761x, interfaceC1575j, this.f18762y, this.f18763z));
                return;
            }
            z zVar = this.f18755r;
            if (zVar.f27359q) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            zVar.f27359q = true;
            if (j10 < this.f18756s) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            C c10 = this.f18757t;
            long jD0 = c10.f27316q;
            if (jD0 == 4294967295L) {
                jD0 = this.f18758u.d0();
            }
            c10.f27316q = jD0;
            C c11 = this.f18759v;
            c11.f27316q = c11.f27316q == 4294967295L ? this.f18758u.d0() : 0L;
            C c12 = this.f18760w;
            c12.f27316q = c12.f27316q == 4294967295L ? this.f18758u.d0() : 0L;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws IOException {
            a(((Number) obj).intValue(), ((Number) obj2).longValue());
            return Ma.D.f10906a;
        }
    }

    static final class d extends p implements Function2 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ InterfaceC1575j f18768r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ D f18769s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ D f18770t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ D f18771u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(InterfaceC1575j interfaceC1575j, D d10, D d11, D d12) {
            super(2);
            this.f18768r = interfaceC1575j;
            this.f18769s = d10;
            this.f18770t = d11;
            this.f18771u = d12;
        }

        public final void a(int i10, long j10) throws IOException {
            if (i10 == 21589) {
                if (j10 < 1) {
                    throw new IOException("bad zip: extended timestamp extra too short");
                }
                byte b10 = this.f18768r.readByte();
                boolean z10 = (b10 & 1) == 1;
                boolean z11 = (b10 & 2) == 2;
                boolean z12 = (b10 & 4) == 4;
                InterfaceC1575j interfaceC1575j = this.f18768r;
                long j11 = z10 ? 5L : 1L;
                if (z11) {
                    j11 += 4;
                }
                if (z12) {
                    j11 += 4;
                }
                if (j10 < j11) {
                    throw new IOException("bad zip: extended timestamp extra too short");
                }
                if (z10) {
                    this.f18769s.f27317q = Integer.valueOf(interfaceC1575j.I0());
                }
                if (z11) {
                    this.f18770t.f27317q = Integer.valueOf(this.f18768r.I0());
                }
                if (z12) {
                    this.f18771u.f27317q = Integer.valueOf(this.f18768r.I0());
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws IOException {
            a(((Number) obj).intValue(), ((Number) obj2).longValue());
            return Ma.D.f10906a;
        }
    }

    private static final Map b(List list) {
        Q qE = Q.a.e(Q.f18287r, "/", false, 1, null);
        Map mapM = O.m(v.a(qE, new i(qE, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null)));
        for (i iVar : AbstractC1199u.N0(list, new a())) {
            if (((i) mapM.put(iVar.b(), iVar)) == null) {
                while (true) {
                    Q qM = iVar.b().m();
                    if (qM == null) {
                        break;
                    }
                    i iVar2 = (i) mapM.get(qM);
                    if (iVar2 != null) {
                        iVar2.c().add(iVar.b());
                        break;
                    }
                    i iVar3 = new i(qM, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                    mapM.put(qM, iVar3);
                    iVar3.c().add(iVar.b());
                    iVar = iVar3;
                }
            }
        }
        return mapM;
    }

    public static final Long c(int i10, int i11) {
        if (i11 == -1) {
            return null;
        }
        return Long.valueOf(k.a(((i10 >> 9) & 127) + 1980, (i10 >> 5) & 15, i10 & 31, (i11 >> 11) & 31, (i11 >> 5) & 63, (i11 & 31) << 1));
    }

    public static final long d(long j10) {
        return (j10 / ((long) 10000)) - 11644473600000L;
    }

    private static final String e(int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("0x");
        String string = Integer.toString(i10, AbstractC3083a.a(16));
        n.f(string, "toString(...)");
        sb2.append(string);
        return sb2.toString();
    }

    public static final d0 f(Q q10, AbstractC1580o abstractC1580o, Function1 function1) {
        Throwable th;
        Throwable th2;
        Throwable th3;
        n.g(q10, "zipPath");
        n.g(abstractC1580o, "fileSystem");
        n.g(function1, "predicate");
        AbstractC1578m abstractC1578mN = abstractC1580o.n(q10);
        try {
            long size = abstractC1578mN.size() - ((long) 22);
            if (size < 0) {
                throw new IOException("not a zip: size=" + abstractC1578mN.size());
            }
            long jMax = Math.max(size - 65536, 0L);
            do {
                InterfaceC1575j interfaceC1575jD = K.d(abstractC1578mN.B(size));
                try {
                    if (interfaceC1575jD.I0() == 101010256) {
                        f fVarI = i(interfaceC1575jD);
                        String strJ0 = interfaceC1575jD.j0(fVarI.b());
                        interfaceC1575jD.close();
                        long j10 = size - ((long) 20);
                        Throwable th4 = null;
                        if (j10 > 0) {
                            InterfaceC1575j interfaceC1575jD2 = K.d(abstractC1578mN.B(j10));
                            try {
                                if (interfaceC1575jD2.I0() == 117853008) {
                                    int iI0 = interfaceC1575jD2.I0();
                                    long jD0 = interfaceC1575jD2.d0();
                                    if (interfaceC1575jD2.I0() != 1 || iI0 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    InterfaceC1575j interfaceC1575jD3 = K.d(abstractC1578mN.B(jD0));
                                    try {
                                        int iI1 = interfaceC1575jD3.I0();
                                        if (iI1 != 101075792) {
                                            throw new IOException("bad zip: expected " + e(101075792) + " but was " + e(iI1));
                                        }
                                        fVarI = m(interfaceC1575jD3, fVarI);
                                        Ma.D d10 = Ma.D.f10906a;
                                        if (interfaceC1575jD3 != null) {
                                            try {
                                                interfaceC1575jD3.close();
                                            } catch (Throwable th5) {
                                                th3 = th5;
                                            }
                                        }
                                        th3 = null;
                                        if (th3 != null) {
                                            throw th3;
                                        }
                                    } catch (Throwable th6) {
                                        if (interfaceC1575jD3 != null) {
                                            try {
                                                interfaceC1575jD3.close();
                                            } catch (Throwable th7) {
                                                try {
                                                    AbstractC1151c.a(th6, th7);
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    fVarI = fVarI;
                                                    if (interfaceC1575jD2 != null) {
                                                        try {
                                                            interfaceC1575jD2.close();
                                                        } catch (Throwable th9) {
                                                            AbstractC1151c.a(th, th9);
                                                        }
                                                    }
                                                    th2 = th;
                                                }
                                            }
                                        }
                                        th3 = th6;
                                        fVarI = fVarI;
                                    }
                                }
                                Ma.D d11 = Ma.D.f10906a;
                                if (interfaceC1575jD2 != null) {
                                    try {
                                        interfaceC1575jD2.close();
                                    } catch (Throwable th10) {
                                        th2 = th10;
                                    }
                                }
                                th2 = null;
                            } catch (Throwable th11) {
                                th = th11;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        InterfaceC1575j interfaceC1575jD4 = K.d(abstractC1578mN.B(fVarI.a()));
                        try {
                            long jC = fVarI.c();
                            for (long j11 = 0; j11 < jC; j11++) {
                                i iVarH = h(interfaceC1575jD4);
                                if (iVarH.i() >= fVarI.a()) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                if (((Boolean) function1.c(iVarH)).booleanValue()) {
                                    arrayList.add(iVarH);
                                }
                            }
                            Ma.D d12 = Ma.D.f10906a;
                            if (interfaceC1575jD4 != null) {
                                try {
                                    interfaceC1575jD4.close();
                                } catch (Throwable th12) {
                                    th4 = th12;
                                }
                            }
                        } catch (Throwable th13) {
                            if (interfaceC1575jD4 != null) {
                                try {
                                    interfaceC1575jD4.close();
                                } catch (Throwable th14) {
                                    AbstractC1151c.a(th13, th14);
                                }
                            }
                            th4 = th13;
                        }
                        if (th4 != null) {
                            throw th4;
                        }
                        d0 d0Var = new d0(q10, abstractC1580o, b(arrayList), strJ0);
                        if (abstractC1578mN != null) {
                            try {
                                abstractC1578mN.close();
                            } catch (Throwable unused) {
                            }
                        }
                        return d0Var;
                    }
                    interfaceC1575jD.close();
                    size--;
                } catch (Throwable th15) {
                    interfaceC1575jD.close();
                    throw th15;
                }
            } while (size >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th16) {
            if (abstractC1578mN == null) {
                throw th16;
            }
            try {
                abstractC1578mN.close();
                throw th16;
            } catch (Throwable th17) {
                AbstractC1151c.a(th16, th17);
                throw th16;
            }
        }
    }

    public static /* synthetic */ d0 g(Q q10, AbstractC1580o abstractC1580o, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = b.f18754r;
        }
        return f(q10, abstractC1580o, function1);
    }

    public static final i h(InterfaceC1575j interfaceC1575j) throws IOException {
        n.g(interfaceC1575j, "<this>");
        int iI0 = interfaceC1575j.I0();
        if (iI0 != 33639248) {
            throw new IOException("bad zip: expected " + e(33639248) + " but was " + e(iI0));
        }
        interfaceC1575j.skip(4L);
        short sC0 = interfaceC1575j.c0();
        int i10 = sC0 & 65535;
        if ((sC0 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + e(i10));
        }
        int iC0 = interfaceC1575j.c0() & 65535;
        int iC1 = interfaceC1575j.c0() & 65535;
        int iC2 = interfaceC1575j.c0() & 65535;
        long jI0 = ((long) interfaceC1575j.I0()) & 4294967295L;
        C c10 = new C();
        c10.f27316q = ((long) interfaceC1575j.I0()) & 4294967295L;
        C c11 = new C();
        c11.f27316q = ((long) interfaceC1575j.I0()) & 4294967295L;
        int iC3 = interfaceC1575j.c0() & 65535;
        int iC4 = interfaceC1575j.c0() & 65535;
        int iC5 = interfaceC1575j.c0() & 65535;
        interfaceC1575j.skip(8L);
        C c12 = new C();
        c12.f27316q = ((long) interfaceC1575j.I0()) & 4294967295L;
        String strJ0 = interfaceC1575j.j0(iC3);
        if (q.S(strJ0, (char) 0, false, 2, null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j10 = c11.f27316q == 4294967295L ? 8 : 0L;
        if (c10.f27316q == 4294967295L) {
            j10 += (long) 8;
        }
        if (c12.f27316q == 4294967295L) {
            j10 += (long) 8;
        }
        long j11 = j10;
        D d10 = new D();
        D d11 = new D();
        D d12 = new D();
        z zVar = new z();
        j(interfaceC1575j, iC4, new c(zVar, j11, c11, interfaceC1575j, c10, c12, d10, d11, d12));
        if (j11 <= 0 || zVar.f27359q) {
            return new i(Q.a.e(Q.f18287r, "/", false, 1, null).p(strJ0), q.x(strJ0, "/", false, 2, null), interfaceC1575j.j0(iC5), jI0, c10.f27316q, c11.f27316q, iC0, c12.f27316q, iC2, iC1, (Long) d10.f27317q, (Long) d11.f27317q, (Long) d12.f27317q, null, null, null, 57344, null);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    private static final f i(InterfaceC1575j interfaceC1575j) throws IOException {
        int iC0 = interfaceC1575j.c0() & 65535;
        int iC1 = interfaceC1575j.c0() & 65535;
        long jC0 = interfaceC1575j.c0() & 65535;
        if (jC0 != (interfaceC1575j.c0() & 65535) || iC0 != 0 || iC1 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        interfaceC1575j.skip(4L);
        return new f(jC0, 4294967295L & ((long) interfaceC1575j.I0()), interfaceC1575j.c0() & 65535);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(InterfaceC1575j interfaceC1575j, int i10, Function2 function2) throws IOException {
        long j10 = i10;
        while (j10 != 0) {
            if (j10 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iC0 = interfaceC1575j.c0() & 65535;
            long jC0 = ((long) interfaceC1575j.c0()) & 65535;
            long j11 = j10 - ((long) 4);
            if (j11 < jC0) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            interfaceC1575j.g0(jC0);
            long size = interfaceC1575j.f().size();
            function2.w(Integer.valueOf(iC0), Long.valueOf(jC0));
            long size2 = (interfaceC1575j.f().size() + jC0) - size;
            if (size2 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + iC0);
            }
            if (size2 > 0) {
                interfaceC1575j.f().skip(size2);
            }
            j10 = j11 - jC0;
        }
    }

    public static final i k(InterfaceC1575j interfaceC1575j, i iVar) throws IOException {
        n.g(interfaceC1575j, "<this>");
        n.g(iVar, "centralDirectoryZipEntry");
        i iVarL = l(interfaceC1575j, iVar);
        n.d(iVarL);
        return iVarL;
    }

    private static final i l(InterfaceC1575j interfaceC1575j, i iVar) throws IOException {
        int iI0 = interfaceC1575j.I0();
        if (iI0 != 67324752) {
            throw new IOException("bad zip: expected " + e(67324752) + " but was " + e(iI0));
        }
        interfaceC1575j.skip(2L);
        short sC0 = interfaceC1575j.c0();
        int i10 = sC0 & 65535;
        if ((sC0 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + e(i10));
        }
        interfaceC1575j.skip(18L);
        long jC0 = ((long) interfaceC1575j.c0()) & 65535;
        int iC0 = interfaceC1575j.c0() & 65535;
        interfaceC1575j.skip(jC0);
        if (iVar == null) {
            interfaceC1575j.skip(iC0);
            return null;
        }
        D d10 = new D();
        D d11 = new D();
        D d12 = new D();
        j(interfaceC1575j, iC0, new d(interfaceC1575j, d10, d11, d12));
        return iVar.a((Integer) d10.f27317q, (Integer) d11.f27317q, (Integer) d12.f27317q);
    }

    private static final f m(InterfaceC1575j interfaceC1575j, f fVar) throws IOException {
        interfaceC1575j.skip(12L);
        int iI0 = interfaceC1575j.I0();
        int iI1 = interfaceC1575j.I0();
        long jD0 = interfaceC1575j.d0();
        if (jD0 != interfaceC1575j.d0() || iI0 != 0 || iI1 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        interfaceC1575j.skip(8L);
        return new f(jD0, interfaceC1575j.d0(), fVar.b());
    }

    public static final void n(InterfaceC1575j interfaceC1575j) throws IOException {
        n.g(interfaceC1575j, "<this>");
        l(interfaceC1575j, null);
    }
}

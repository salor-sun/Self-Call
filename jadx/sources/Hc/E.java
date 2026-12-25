package Hc;

import Wc.C1573h;
import Wc.InterfaceC1575j;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p308vc.C3086d;

/* JADX INFO: loaded from: classes2.dex */
public abstract class E implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f6831q = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: Hc.E$a$a, reason: collision with other inner class name */
        public static final class C0093a extends E {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ x f6832r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ long f6833s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ InterfaceC1575j f6834t;

            C0093a(x xVar, long j10, InterfaceC1575j interfaceC1575j) {
                this.f6832r = xVar;
                this.f6833s = j10;
                this.f6834t = interfaceC1575j;
            }

            @Override // Hc.E
            public InterfaceC1575j P0() {
                return this.f6834t;
            }

            @Override // Hc.E
            public long j() {
                return this.f6833s;
            }

            @Override // Hc.E
            public x m() {
                return this.f6832r;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ E e(a aVar, InterfaceC1575j interfaceC1575j, x xVar, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            if ((i10 & 2) != 0) {
                j10 = -1;
            }
            return aVar.b(interfaceC1575j, xVar, j10);
        }

        public static /* synthetic */ E f(a aVar, byte[] bArr, x xVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            return aVar.d(bArr, xVar);
        }

        public final E a(x xVar, long j10, InterfaceC1575j interfaceC1575j) {
            p026bb.n.g(interfaceC1575j, "content");
            return b(interfaceC1575j, xVar, j10);
        }

        public final E b(InterfaceC1575j interfaceC1575j, x xVar, long j10) {
            p026bb.n.g(interfaceC1575j, "<this>");
            return new C0093a(xVar, j10, interfaceC1575j);
        }

        public final E c(String str, x xVar) {
            p026bb.n.g(str, "<this>");
            Charset charset = C3086d.f44783b;
            if (xVar != null) {
                Charset charsetD = x.d(xVar, null, 1, null);
                if (charsetD == null) {
                    xVar = x.f7138e.c(xVar + "; charset=utf-8");
                } else {
                    charset = charsetD;
                }
            }
            C1573h c1573hB1 = new C1573h().b1(str, charset);
            return b(c1573hB1, xVar, c1573hB1.size());
        }

        public final E d(byte[] bArr, x xVar) {
            p026bb.n.g(bArr, "<this>");
            return b(new C1573h().write(bArr), xVar, bArr.length);
        }

        private a() {
        }
    }

    private final Charset e() {
        Charset charsetC;
        x xVarM = m();
        return (xVarM == null || (charsetC = xVarM.c(C3086d.f44783b)) == null) ? C3086d.f44783b : charsetC;
    }

    public abstract InterfaceC1575j P0();

    public final InputStream a() {
        return P0().q();
    }

    public final byte[] b() throws IOException {
        long j10 = j();
        if (j10 > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + j10);
        }
        InterfaceC1575j interfaceC1575jP0 = P0();
        try {
            byte[] bArrS0 = interfaceC1575jP0.s0();
            Xa.c.a(interfaceC1575jP0, null);
            int length = bArrS0.length;
            if (j10 == -1 || j10 == length) {
                return bArrS0;
            }
            throw new IOException("Content-Length (" + j10 + ") and stream length (" + length + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(interfaceC1575jP0, th);
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Ic.e.m(P0());
    }

    public abstract long j();

    public abstract x m();

    public final String o() throws IOException {
        InterfaceC1575j interfaceC1575jP0 = P0();
        try {
            String strC0 = interfaceC1575jP0.C0(Ic.e.J(interfaceC1575jP0, e()));
            Xa.c.a(interfaceC1575jP0, null);
            return strC0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(interfaceC1575jP0, th);
                throw th2;
            }
        }
    }
}

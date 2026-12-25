package Hc;

import Wc.C1576k;
import Wc.InterfaceC1574i;
import Wc.K;
import Wc.a0;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p308vc.C3086d;

/* JADX INFO: loaded from: classes2.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f6795a = new a(null);

    public static final class a {

        /* JADX INFO: renamed from: Hc.C$a$a, reason: collision with other inner class name */
        public static final class C0092a extends C {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x f6796b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ File f6797c;

            C0092a(x xVar, File file) {
                this.f6796b = xVar;
                this.f6797c = file;
            }

            @Override // Hc.C
            public long a() {
                return this.f6797c.length();
            }

            @Override // Hc.C
            public x b() {
                return this.f6796b;
            }

            @Override // Hc.C
            public void f(InterfaceC1574i interfaceC1574i) throws IOException {
                p026bb.n.g(interfaceC1574i, "sink");
                a0 a0VarK = K.k(this.f6797c);
                try {
                    interfaceC1574i.K(a0VarK);
                    Xa.c.a(a0VarK, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Xa.c.a(a0VarK, th);
                        throw th2;
                    }
                }
            }
        }

        public static final class b extends C {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x f6798b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ C1576k f6799c;

            b(x xVar, C1576k c1576k) {
                this.f6798b = xVar;
                this.f6799c = c1576k;
            }

            @Override // Hc.C
            public long a() {
                return this.f6799c.J();
            }

            @Override // Hc.C
            public x b() {
                return this.f6798b;
            }

            @Override // Hc.C
            public void f(InterfaceC1574i interfaceC1574i) {
                p026bb.n.g(interfaceC1574i, "sink");
                interfaceC1574i.S0(this.f6799c);
            }
        }

        public static final class c extends C {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x f6800b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f6801c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ byte[] f6802d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f6803e;

            c(x xVar, int i10, byte[] bArr, int i11) {
                this.f6800b = xVar;
                this.f6801c = i10;
                this.f6802d = bArr;
                this.f6803e = i11;
            }

            @Override // Hc.C
            public long a() {
                return this.f6801c;
            }

            @Override // Hc.C
            public x b() {
                return this.f6800b;
            }

            @Override // Hc.C
            public void f(InterfaceC1574i interfaceC1574i) {
                p026bb.n.g(interfaceC1574i, "sink");
                interfaceC1574i.write(this.f6802d, this.f6803e, this.f6801c);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ C i(a aVar, x xVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                i10 = 0;
            }
            if ((i12 & 8) != 0) {
                i11 = bArr.length;
            }
            return aVar.c(xVar, bArr, i10, i11);
        }

        public static /* synthetic */ C j(a aVar, C1576k c1576k, x xVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            return aVar.d(c1576k, xVar);
        }

        public static /* synthetic */ C k(a aVar, String str, x xVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            return aVar.f(str, xVar);
        }

        public static /* synthetic */ C l(a aVar, byte[] bArr, x xVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                xVar = null;
            }
            if ((i12 & 2) != 0) {
                i10 = 0;
            }
            if ((i12 & 4) != 0) {
                i11 = bArr.length;
            }
            return aVar.h(bArr, xVar, i10, i11);
        }

        public final C a(x xVar, C1576k c1576k) {
            p026bb.n.g(c1576k, "content");
            return d(c1576k, xVar);
        }

        public final C b(x xVar, String str) {
            p026bb.n.g(str, "content");
            return f(str, xVar);
        }

        public final C c(x xVar, byte[] bArr, int i10, int i11) {
            p026bb.n.g(bArr, "content");
            return h(bArr, xVar, i10, i11);
        }

        public final C d(C1576k c1576k, x xVar) {
            p026bb.n.g(c1576k, "<this>");
            return new b(xVar, c1576k);
        }

        public final C e(File file, x xVar) {
            p026bb.n.g(file, "<this>");
            return new C0092a(xVar, file);
        }

        public final C f(String str, x xVar) {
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
            byte[] bytes = str.getBytes(charset);
            p026bb.n.f(bytes, "this as java.lang.String).getBytes(charset)");
            return h(bytes, xVar, 0, bytes.length);
        }

        public final C g(byte[] bArr) {
            p026bb.n.g(bArr, "<this>");
            return l(this, bArr, null, 0, 0, 7, null);
        }

        public final C h(byte[] bArr, x xVar, int i10, int i11) {
            p026bb.n.g(bArr, "<this>");
            Ic.e.l(bArr.length, i10, i11);
            return new c(xVar, i11, bArr, i10);
        }

        private a() {
        }
    }

    public static final C c(byte[] bArr) {
        return f6795a.g(bArr);
    }

    public abstract long a();

    public abstract x b();

    public boolean d() {
        return false;
    }

    public boolean e() {
        return false;
    }

    public abstract void f(InterfaceC1574i interfaceC1574i);
}

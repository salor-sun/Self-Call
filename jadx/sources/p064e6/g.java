package p064e6;

import Hc.C;
import Hc.x;
import Wc.AbstractC1568c;
import Wc.InterfaceC1574i;
import Wc.Y;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f34588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f34589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f34590d;

    public g(C c10, f fVar) {
        n.g(c10, "requestBody");
        n.g(fVar, "progressListener");
        this.f34588b = c10;
        this.f34589c = fVar;
    }

    private final Y h(InterfaceC1574i interfaceC1574i) {
        return AbstractC1568c.a().d(new a(interfaceC1574i.p()));
    }

    @Override // Hc.C
    public long a() {
        if (this.f34590d == 0) {
            this.f34590d = this.f34588b.a();
        }
        return this.f34590d;
    }

    @Override // Hc.C
    public x b() {
        return this.f34588b.b();
    }

    @Override // Hc.C
    public void f(InterfaceC1574i interfaceC1574i) {
        n.g(interfaceC1574i, "sink");
        InterfaceC1574i interfaceC1574iA = AbstractC1568c.a().a(h(interfaceC1574i));
        a();
        this.f34588b.f(interfaceC1574iA);
        interfaceC1574iA.flush();
    }

    public static final class a extends FilterOutputStream {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f34591q;

        a(OutputStream outputStream) {
            super(outputStream);
        }

        public final void a() {
            long j10 = this.f34591q;
            long jA = g.this.a();
            g.this.f34589c.a(j10, jA, j10 == jA);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            n.g(bArr, "data");
            super.write(bArr, i10, i11);
            this.f34591q += (long) i11;
            a();
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i10) throws IOException {
            super.write(i10);
            this.f34591q++;
            a();
        }
    }
}

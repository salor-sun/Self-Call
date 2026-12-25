package Vc;

import Wc.C1573h;
import Wc.C1576k;
import Wc.InterfaceC1574i;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Closeable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final byte[] f18105A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C1573h.a f18106B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f18107q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC1574i f18108r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Random f18109s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f18110t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f18111u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f18112v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final C1573h f18113w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final C1573h f18114x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f18115y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private a f18116z;

    public h(boolean z10, InterfaceC1574i interfaceC1574i, Random random, boolean z11, boolean z12, long j10) {
        n.g(interfaceC1574i, "sink");
        n.g(random, "random");
        this.f18107q = z10;
        this.f18108r = interfaceC1574i;
        this.f18109s = random;
        this.f18110t = z11;
        this.f18111u = z12;
        this.f18112v = j10;
        this.f18113w = new C1573h();
        this.f18114x = interfaceC1574i.f();
        this.f18105A = z10 ? new byte[4] : null;
        this.f18106B = z10 ? new C1573h.a() : null;
    }

    private final void b(int i10, C1576k c1576k) throws IOException {
        if (this.f18115y) {
            throw new IOException("closed");
        }
        int iJ = c1576k.J();
        if (iJ > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.f18114x.writeByte(i10 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        if (this.f18107q) {
            this.f18114x.writeByte(iJ | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            Random random = this.f18109s;
            byte[] bArr = this.f18105A;
            n.d(bArr);
            random.nextBytes(bArr);
            this.f18114x.write(this.f18105A);
            if (iJ > 0) {
                long size = this.f18114x.size();
                this.f18114x.S0(c1576k);
                C1573h c1573h = this.f18114x;
                C1573h.a aVar = this.f18106B;
                n.d(aVar);
                c1573h.b0(aVar);
                this.f18106B.j(size);
                f.f18088a.b(this.f18106B, this.f18105A);
                this.f18106B.close();
            }
        } else {
            this.f18114x.writeByte(iJ);
            this.f18114x.S0(c1576k);
        }
        this.f18108r.flush();
    }

    public final void a(int i10, C1576k c1576k) {
        C1576k c1576kP0 = C1576k.f18364u;
        if (i10 != 0 || c1576k != null) {
            if (i10 != 0) {
                f.f18088a.c(i10);
            }
            C1573h c1573h = new C1573h();
            c1573h.writeShort(i10);
            if (c1576k != null) {
                c1573h.S0(c1576k);
            }
            c1576kP0 = c1573h.p0();
        }
        try {
            b(8, c1576kP0);
        } finally {
            this.f18115y = true;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        a aVar = this.f18116z;
        if (aVar != null) {
            aVar.close();
        }
    }

    public final void e(int i10, C1576k c1576k) throws IOException {
        n.g(c1576k, "data");
        if (this.f18115y) {
            throw new IOException("closed");
        }
        this.f18113w.S0(c1576k);
        int i11 = i10 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        if (this.f18110t && c1576k.J() >= this.f18112v) {
            a aVar = this.f18116z;
            if (aVar == null) {
                aVar = new a(this.f18111u);
                this.f18116z = aVar;
            }
            aVar.a(this.f18113w);
            i11 = i10 | 192;
        }
        long size = this.f18113w.size();
        this.f18114x.writeByte(i11);
        int i12 = this.f18107q ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT : 0;
        if (size <= 125) {
            this.f18114x.writeByte(i12 | ((int) size));
        } else if (size <= 65535) {
            this.f18114x.writeByte(i12 | 126);
            this.f18114x.writeShort((int) size);
        } else {
            this.f18114x.writeByte(i12 | 127);
            this.f18114x.Y0(size);
        }
        if (this.f18107q) {
            Random random = this.f18109s;
            byte[] bArr = this.f18105A;
            n.d(bArr);
            random.nextBytes(bArr);
            this.f18114x.write(this.f18105A);
            if (size > 0) {
                C1573h c1573h = this.f18113w;
                C1573h.a aVar2 = this.f18106B;
                n.d(aVar2);
                c1573h.b0(aVar2);
                this.f18106B.j(0L);
                f.f18088a.b(this.f18106B, this.f18105A);
                this.f18106B.close();
            }
        }
        this.f18114x.C(this.f18113w, size);
        this.f18108r.y();
    }

    public final void j(C1576k c1576k) throws IOException {
        n.g(c1576k, "payload");
        b(9, c1576k);
    }

    public final void m(C1576k c1576k) throws IOException {
        n.g(c1576k, "payload");
        b(10, c1576k);
    }
}

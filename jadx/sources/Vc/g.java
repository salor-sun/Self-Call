package Vc;

import Wc.C1573h;
import Wc.C1576k;
import Wc.InterfaceC1575j;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements Closeable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f18089A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C1573h f18090B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final C1573h f18091C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private c f18092D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final byte[] f18093E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final C1573h.a f18094F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f18095q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC1575j f18096r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final a f18097s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f18098t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f18099u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f18100v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f18101w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f18102x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f18103y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f18104z;

    public interface a {
        void a(String str);

        void b(C1576k c1576k);

        void c(C1576k c1576k);

        void e(C1576k c1576k);

        void g(int i10, String str);
    }

    public g(boolean z10, InterfaceC1575j interfaceC1575j, a aVar, boolean z11, boolean z12) {
        n.g(interfaceC1575j, "source");
        n.g(aVar, "frameCallback");
        this.f18095q = z10;
        this.f18096r = interfaceC1575j;
        this.f18097s = aVar;
        this.f18098t = z11;
        this.f18099u = z12;
        this.f18090B = new C1573h();
        this.f18091C = new C1573h();
        this.f18093E = z10 ? null : new byte[4];
        this.f18094F = z10 ? null : new C1573h.a();
    }

    private final void b() throws ProtocolException, EOFException {
        short s10;
        String strJ0;
        long j10 = this.f18102x;
        if (j10 > 0) {
            this.f18096r.Q(this.f18090B, j10);
            if (!this.f18095q) {
                C1573h c1573h = this.f18090B;
                C1573h.a aVar = this.f18094F;
                n.d(aVar);
                c1573h.b0(aVar);
                this.f18094F.j(0L);
                f fVar = f.f18088a;
                C1573h.a aVar2 = this.f18094F;
                byte[] bArr = this.f18093E;
                n.d(bArr);
                fVar.b(aVar2, bArr);
                this.f18094F.close();
            }
        }
        switch (this.f18101w) {
            case 8:
                long size = this.f18090B.size();
                if (size == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (size != 0) {
                    s10 = this.f18090B.readShort();
                    strJ0 = this.f18090B.J0();
                    String strA = f.f18088a.a(s10);
                    if (strA != null) {
                        throw new ProtocolException(strA);
                    }
                } else {
                    s10 = 1005;
                    strJ0 = "";
                }
                this.f18097s.g(s10, strJ0);
                this.f18100v = true;
                return;
            case 9:
                this.f18097s.b(this.f18090B.p0());
                return;
            case 10:
                this.f18097s.c(this.f18090B.p0());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Ic.e.R(this.f18101w));
        }
    }

    private final void e() throws IOException {
        boolean z10;
        if (this.f18100v) {
            throw new IOException("closed");
        }
        long jH = this.f18096r.g().h();
        this.f18096r.g().b();
        try {
            int iD = Ic.e.d(this.f18096r.readByte(), 255);
            this.f18096r.g().g(jH, TimeUnit.NANOSECONDS);
            int i10 = iD & 15;
            this.f18101w = i10;
            boolean z11 = (iD & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
            this.f18103y = z11;
            boolean z12 = (iD & 8) != 0;
            this.f18104z = z12;
            if (z12 && !z11) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z13 = (iD & 64) != 0;
            if (i10 == 1 || i10 == 2) {
                if (!z13) {
                    z10 = false;
                } else {
                    if (!this.f18098t) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z10 = true;
                }
                this.f18089A = z10;
            } else if (z13) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((iD & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((iD & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            int iD2 = Ic.e.d(this.f18096r.readByte(), 255);
            boolean z14 = (iD2 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
            if (z14 == this.f18095q) {
                throw new ProtocolException(this.f18095q ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j10 = iD2 & 127;
            this.f18102x = j10;
            if (j10 == 126) {
                this.f18102x = Ic.e.e(this.f18096r.readShort(), 65535);
            } else if (j10 == 127) {
                long j11 = this.f18096r.readLong();
                this.f18102x = j11;
                if (j11 < 0) {
                    throw new ProtocolException("Frame length 0x" + Ic.e.S(this.f18102x) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.f18104z && this.f18102x > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z14) {
                InterfaceC1575j interfaceC1575j = this.f18096r;
                byte[] bArr = this.f18093E;
                n.d(bArr);
                interfaceC1575j.readFully(bArr);
            }
        } catch (Throwable th) {
            this.f18096r.g().g(jH, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private final void j() throws IOException {
        while (!this.f18100v) {
            long j10 = this.f18102x;
            if (j10 > 0) {
                this.f18096r.Q(this.f18091C, j10);
                if (!this.f18095q) {
                    C1573h c1573h = this.f18091C;
                    C1573h.a aVar = this.f18094F;
                    n.d(aVar);
                    c1573h.b0(aVar);
                    this.f18094F.j(this.f18091C.size() - this.f18102x);
                    f fVar = f.f18088a;
                    C1573h.a aVar2 = this.f18094F;
                    byte[] bArr = this.f18093E;
                    n.d(bArr);
                    fVar.b(aVar2, bArr);
                    this.f18094F.close();
                }
            }
            if (this.f18103y) {
                return;
            }
            o();
            if (this.f18101w != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + Ic.e.R(this.f18101w));
            }
        }
        throw new IOException("closed");
    }

    private final void m() throws IOException {
        int i10 = this.f18101w;
        if (i10 != 1 && i10 != 2) {
            throw new ProtocolException("Unknown opcode: " + Ic.e.R(i10));
        }
        j();
        if (this.f18089A) {
            c cVar = this.f18092D;
            if (cVar == null) {
                cVar = new c(this.f18099u);
                this.f18092D = cVar;
            }
            cVar.a(this.f18091C);
        }
        if (i10 == 1) {
            this.f18097s.a(this.f18091C.J0());
        } else {
            this.f18097s.e(this.f18091C.p0());
        }
    }

    private final void o() throws IOException {
        while (!this.f18100v) {
            e();
            if (!this.f18104z) {
                return;
            } else {
                b();
            }
        }
    }

    public final void a() {
        e();
        if (this.f18104z) {
            b();
        } else {
            m();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        c cVar = this.f18092D;
        if (cVar != null) {
            cVar.close();
        }
    }
}

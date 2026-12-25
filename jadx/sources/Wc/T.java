package Wc;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class T implements InterfaceC1574i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Y f18296q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C1573h f18297r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f18298s;

    public T(Y y10) {
        p026bb.n.g(y10, "sink");
        this.f18296q = y10;
        this.f18297r = new C1573h();
    }

    @Override // Wc.Y
    public void C(C1573h c1573h, long j10) {
        p026bb.n.g(c1573h, "source");
        if (this.f18298s) {
            throw new IllegalStateException("closed");
        }
        this.f18297r.C(c1573h, j10);
        G();
    }

    @Override // Wc.InterfaceC1574i
    public InterfaceC1574i E0(long j10) {
        if (this.f18298s) {
            throw new IllegalStateException("closed");
        }
        this.f18297r.E0(j10);
        return G();
    }

    @Override // Wc.InterfaceC1574i
    public InterfaceC1574i G() {
        if (this.f18298s) {
            throw new IllegalStateException("closed");
        }
        long jO = this.f18297r.o();
        if (jO > 0) {
            this.f18296q.C(this.f18297r, jO);
        }
        return this;
    }

    @Override // Wc.InterfaceC1574i
    public long K(a0 a0Var) {
        p026bb.n.g(a0Var, "source");
        long j10 = 0;
        while (true) {
            long jX = a0Var.x(this.f18297r, 8192L);
            if (jX == -1) {
                return j10;
            }
            j10 += jX;
            G();
        }
    }

    @Override // Wc.InterfaceC1574i
    public InterfaceC1574i O(String str) {
        p026bb.n.g(str, "string");
        if (this.f18298s) {
            throw new IllegalStateException("closed");
        }
        this.f18297r.O(str);
        return G();
    }

    @Override // Wc.InterfaceC1574i
    public InterfaceC1574i S0(C1576k c1576k) {
        p026bb.n.g(c1576k, "byteString");
        if (this.f18298s) {
            throw new IllegalStateException("closed");
        }
        this.f18297r.S0(c1576k);
        return G();
    }

    @Override // Wc.Y, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f18298s) {
            return;
        }
        if (this.f18297r.size() > 0) {
            Y y10 = this.f18296q;
            C1573h c1573h = this.f18297r;
            y10.C(c1573h, c1573h.size());
        }
        th = null;
        try {
            this.f18296q.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f18298s = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // Wc.InterfaceC1574i
    public C1573h f() {
        return this.f18297r;
    }

    @Override // Wc.InterfaceC1574i, Wc.Y, java.io.Flushable
    public void flush() {
        if (this.f18298s) {
            throw new IllegalStateException("closed");
        }
        if (this.f18297r.size() > 0) {
            Y y10 = this.f18296q;
            C1573h c1573h = this.f18297r;
            y10.C(c1573h, c1573h.size());
        }
        this.f18296q.flush();
    }

    @Override // Wc.Y
    public b0 g() {
        return this.f18296q.g();
    }

    @Override // Wc.InterfaceC1574i
    public InterfaceC1574i h0(long j10) {
        if (this.f18298s) {
            throw new IllegalStateException("closed");
        }
        this.f18297r.h0(j10);
        return G();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f18298s;
    }

    @Override // Wc.InterfaceC1574i
    public OutputStream p() {
        return new a();
    }

    public String toString() {
        return "buffer(" + this.f18296q + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        p026bb.n.g(byteBuffer, "source");
        if (this.f18298s) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f18297r.write(byteBuffer);
        G();
        return iWrite;
    }

    @Override // Wc.InterfaceC1574i
    public InterfaceC1574i writeByte(int i10) {
        if (this.f18298s) {
            throw new IllegalStateException("closed");
        }
        this.f18297r.writeByte(i10);
        return G();
    }

    @Override // Wc.InterfaceC1574i
    public InterfaceC1574i writeInt(int i10) {
        if (this.f18298s) {
            throw new IllegalStateException("closed");
        }
        this.f18297r.writeInt(i10);
        return G();
    }

    @Override // Wc.InterfaceC1574i
    public InterfaceC1574i writeShort(int i10) {
        if (this.f18298s) {
            throw new IllegalStateException("closed");
        }
        this.f18297r.writeShort(i10);
        return G();
    }

    @Override // Wc.InterfaceC1574i
    public InterfaceC1574i y() {
        if (this.f18298s) {
            throw new IllegalStateException("closed");
        }
        long size = this.f18297r.size();
        if (size > 0) {
            this.f18296q.C(this.f18297r, size);
        }
        return this;
    }

    public static final class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            T.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            T t10 = T.this;
            if (t10.f18298s) {
                return;
            }
            t10.flush();
        }

        public String toString() {
            return T.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            T t10 = T.this;
            if (t10.f18298s) {
                throw new IOException("closed");
            }
            t10.f18297r.writeByte((byte) i10);
            T.this.G();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            p026bb.n.g(bArr, "data");
            T t10 = T.this;
            if (!t10.f18298s) {
                t10.f18297r.write(bArr, i10, i11);
                T.this.G();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // Wc.InterfaceC1574i
    public InterfaceC1574i write(byte[] bArr) {
        p026bb.n.g(bArr, "source");
        if (!this.f18298s) {
            this.f18297r.write(bArr);
            return G();
        }
        throw new IllegalStateException("closed");
    }

    @Override // Wc.InterfaceC1574i
    public InterfaceC1574i write(byte[] bArr, int i10, int i11) {
        p026bb.n.g(bArr, "source");
        if (!this.f18298s) {
            this.f18297r.write(bArr, i10, i11);
            return G();
        }
        throw new IllegalStateException("closed");
    }
}

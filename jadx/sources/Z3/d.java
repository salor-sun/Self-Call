package Z3;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Queue f19514s = l.g(0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private InputStream f19515q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private IOException f19516r;

    d() {
    }

    public static d b(InputStream inputStream) {
        d dVar;
        Queue queue = f19514s;
        synchronized (queue) {
            dVar = (d) queue.poll();
        }
        if (dVar == null) {
            dVar = new d();
        }
        dVar.j(inputStream);
        return dVar;
    }

    public IOException a() {
        return this.f19516r;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f19515q.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f19515q.close();
    }

    public void e() {
        this.f19516r = null;
        this.f19515q = null;
        Queue queue = f19514s;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    void j(InputStream inputStream) {
        this.f19515q = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f19515q.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f19515q.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f19515q.read();
        } catch (IOException e10) {
            this.f19516r = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f19515q.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        try {
            return this.f19515q.skip(j10);
        } catch (IOException e10) {
            this.f19516r = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f19515q.read(bArr);
        } catch (IOException e10) {
            this.f19516r = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f19515q.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f19516r = e10;
            throw e10;
        }
    }
}

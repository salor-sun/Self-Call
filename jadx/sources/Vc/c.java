package Vc;

import Wc.C1573h;
import Wc.C1585u;
import Wc.a0;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f18036q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C1573h f18037r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Inflater f18038s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C1585u f18039t;

    public c(boolean z10) {
        this.f18036q = z10;
        C1573h c1573h = new C1573h();
        this.f18037r = c1573h;
        Inflater inflater = new Inflater(true);
        this.f18038s = inflater;
        this.f18039t = new C1585u((a0) c1573h, inflater);
    }

    public final void a(C1573h c1573h) throws IOException {
        n.g(c1573h, "buffer");
        if (this.f18037r.size() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f18036q) {
            this.f18038s.reset();
        }
        this.f18037r.K(c1573h);
        this.f18037r.writeInt(65535);
        long bytesRead = this.f18038s.getBytesRead() + this.f18037r.size();
        do {
            this.f18039t.a(c1573h, Long.MAX_VALUE);
        } while (this.f18038s.getBytesRead() < bytesRead);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18039t.close();
    }
}

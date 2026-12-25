package p089g3;

import Wc.C1573h;
import Wc.Y;
import Wc.b0;
import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Y {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Y f35798q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Function1 f35799r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f35800s;

    public d(Y y10, Function1 function1) {
        this.f35798q = y10;
        this.f35799r = function1;
    }

    @Override // Wc.Y
    public void C(C1573h c1573h, long j10) throws EOFException {
        if (this.f35800s) {
            c1573h.skip(j10);
            return;
        }
        try {
            this.f35798q.C(c1573h, j10);
        } catch (IOException e10) {
            this.f35800s = true;
            this.f35799r.c(e10);
        }
    }

    @Override // Wc.Y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f35798q.close();
        } catch (IOException e10) {
            this.f35800s = true;
            this.f35799r.c(e10);
        }
    }

    @Override // Wc.Y, java.io.Flushable
    public void flush() {
        try {
            this.f35798q.flush();
        } catch (IOException e10) {
            this.f35800s = true;
            this.f35799r.c(e10);
        }
    }

    @Override // Wc.Y
    public b0 g() {
        return this.f35798q.g();
    }
}

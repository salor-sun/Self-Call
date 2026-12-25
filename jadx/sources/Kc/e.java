package Kc;

import Wc.AbstractC1582q;
import Wc.C1573h;
import Wc.Y;
import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public class e extends AbstractC1582q {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Function1 f8409r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f8410s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Y y10, Function1 function1) {
        super(y10);
        n.g(y10, "delegate");
        n.g(function1, "onException");
        this.f8409r = function1;
    }

    @Override // Wc.AbstractC1582q, Wc.Y
    public void C(C1573h c1573h, long j10) throws EOFException {
        n.g(c1573h, "source");
        if (this.f8410s) {
            c1573h.skip(j10);
            return;
        }
        try {
            super.C(c1573h, j10);
        } catch (IOException e10) {
            this.f8410s = true;
            this.f8409r.c(e10);
        }
    }

    @Override // Wc.AbstractC1582q, Wc.Y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f8410s) {
            return;
        }
        try {
            super.close();
        } catch (IOException e10) {
            this.f8410s = true;
            this.f8409r.c(e10);
        }
    }

    @Override // Wc.AbstractC1582q, Wc.Y, java.io.Flushable
    public void flush() {
        if (this.f8410s) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e10) {
            this.f8410s = true;
            this.f8409r.c(e10);
        }
    }
}

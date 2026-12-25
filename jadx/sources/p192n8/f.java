package p192n8;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p150k8.e;
import p150k8.h;
import p150k8.i;
import p150k8.k;
import p262s8.c;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends c {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final Writer f39732F = new a();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final k f39733G = new k("closed");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final List f39734C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private String f39735D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private p150k8.f f39736E;

    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    public f() {
        super(f39732F);
        this.f39734C = new ArrayList();
        this.f39736E = h.f38526q;
    }

    private p150k8.f R0() {
        List list = this.f39734C;
        return (p150k8.f) list.get(list.size() - 1);
    }

    private void V0(p150k8.f fVar) {
        if (this.f39735D != null) {
            if (!fVar.n() || u()) {
                ((i) R0()).q(this.f39735D, fVar);
            }
            this.f39735D = null;
            return;
        }
        if (this.f39734C.isEmpty()) {
            this.f39736E = fVar;
            return;
        }
        p150k8.f fVarR0 = R0();
        if (!(fVarR0 instanceof e)) {
            throw new IllegalStateException();
        }
        ((e) fVarR0).q(fVar);
    }

    @Override // p262s8.c
    public c B0(Number number) {
        if (number == null) {
            return P();
        }
        if (!B()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        V0(new k(number));
        return this;
    }

    @Override // p262s8.c
    public c G0(String str) {
        if (str == null) {
            return P();
        }
        V0(new k(str));
        return this;
    }

    @Override // p262s8.c
    public c J(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f39734C.isEmpty() || this.f39735D != null) {
            throw new IllegalStateException();
        }
        if (!(R0() instanceof i)) {
            throw new IllegalStateException();
        }
        this.f39735D = str;
        return this;
    }

    @Override // p262s8.c
    public c M0(boolean z10) {
        V0(new k(Boolean.valueOf(z10)));
        return this;
    }

    @Override // p262s8.c
    public c P() {
        V0(h.f38526q);
        return this;
    }

    public p150k8.f Q0() {
        if (this.f39734C.isEmpty()) {
            return this.f39736E;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f39734C);
    }

    @Override // p262s8.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f39734C.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f39734C.add(f39733G);
    }

    @Override // p262s8.c
    public c e() {
        e eVar = new e();
        V0(eVar);
        this.f39734C.add(eVar);
        return this;
    }

    @Override // p262s8.c
    public c j() {
        i iVar = new i();
        V0(iVar);
        this.f39734C.add(iVar);
        return this;
    }

    @Override // p262s8.c
    public c o() {
        if (this.f39734C.isEmpty() || this.f39735D != null) {
            throw new IllegalStateException();
        }
        if (!(R0() instanceof e)) {
            throw new IllegalStateException();
        }
        List list = this.f39734C;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p262s8.c
    public c r0(double d10) {
        if (B() || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
            V0(new k(Double.valueOf(d10)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d10);
    }

    @Override // p262s8.c
    public c s() {
        if (this.f39734C.isEmpty() || this.f39735D != null) {
            throw new IllegalStateException();
        }
        if (!(R0() instanceof i)) {
            throw new IllegalStateException();
        }
        List list = this.f39734C;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p262s8.c
    public c v0(long j10) {
        V0(new k(Long.valueOf(j10)));
        return this;
    }

    @Override // p262s8.c
    public c x0(Boolean bool) {
        if (bool == null) {
            return P();
        }
        V0(new k(bool));
        return this;
    }

    @Override // p262s8.c, java.io.Flushable
    public void flush() {
    }
}

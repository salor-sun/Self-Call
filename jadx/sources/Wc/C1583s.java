package Wc;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Wc.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1583s extends b0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b0 f18393f;

    public C1583s(b0 b0Var) {
        p026bb.n.g(b0Var, "delegate");
        this.f18393f = b0Var;
    }

    @Override // Wc.b0
    public b0 a() {
        return this.f18393f.a();
    }

    @Override // Wc.b0
    public b0 b() {
        return this.f18393f.b();
    }

    @Override // Wc.b0
    public long c() {
        return this.f18393f.c();
    }

    @Override // Wc.b0
    public b0 d(long j10) {
        return this.f18393f.d(j10);
    }

    @Override // Wc.b0
    public boolean e() {
        return this.f18393f.e();
    }

    @Override // Wc.b0
    public void f() throws InterruptedIOException {
        this.f18393f.f();
    }

    @Override // Wc.b0
    public b0 g(long j10, TimeUnit timeUnit) {
        p026bb.n.g(timeUnit, "unit");
        return this.f18393f.g(j10, timeUnit);
    }

    @Override // Wc.b0
    public long h() {
        return this.f18393f.h();
    }

    public final b0 i() {
        return this.f18393f;
    }

    public final C1583s j(b0 b0Var) {
        p026bb.n.g(b0Var, "delegate");
        this.f18393f = b0Var;
        return this;
    }
}

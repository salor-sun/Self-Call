package p031c2;

import java.util.List;
import p003a2.e;
import p003a2.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class C implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A f27625a;

    public C(A a10) {
        this.f27625a = a10;
    }

    @Override // p031c2.A
    public boolean a(int i10, long j10) {
        return this.f27625a.a(i10, j10);
    }

    @Override // p031c2.A
    public boolean b(long j10, e eVar, List list) {
        return this.f27625a.b(j10, eVar, list);
    }

    @Override // p031c2.A
    public int c() {
        return this.f27625a.c();
    }

    @Override // p031c2.A
    public void disable() {
        this.f27625a.disable();
    }

    @Override // p031c2.A
    public void enable() {
        this.f27625a.enable();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C) {
            return this.f27625a.equals(((C) obj).f27625a);
        }
        return false;
    }

    @Override // p031c2.E
    public int f(int i10) {
        return this.f27625a.f(i10);
    }

    @Override // p031c2.A
    public boolean g(int i10, long j10) {
        return this.f27625a.g(i10, j10);
    }

    @Override // p031c2.A
    public void h(float f10) {
        this.f27625a.h(f10);
    }

    public int hashCode() {
        return this.f27625a.hashCode();
    }

    @Override // p031c2.A
    public Object i() {
        return this.f27625a.i();
    }

    @Override // p031c2.A
    public void j() {
        this.f27625a.j();
    }

    @Override // p031c2.E
    public int k(int i10) {
        return this.f27625a.k(i10);
    }

    @Override // p031c2.E
    public int length() {
        return this.f27625a.length();
    }

    @Override // p031c2.A
    public void m(boolean z10) {
        this.f27625a.m(z10);
    }

    @Override // p031c2.A
    public int n(long j10, List list) {
        return this.f27625a.n(j10, list);
    }

    @Override // p031c2.A
    public int o() {
        return this.f27625a.o();
    }

    @Override // p031c2.A
    public int q() {
        return this.f27625a.q();
    }

    @Override // p031c2.A
    public void r(long j10, long j11, long j12, List list, n[] nVarArr) {
        this.f27625a.r(j10, j11, j12, list, nVarArr);
    }

    @Override // p031c2.A
    public void s() {
        this.f27625a.s();
    }

    public A t() {
        return this.f27625a;
    }
}

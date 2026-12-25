package Ec;

import Cc.AbstractC0714l;
import p336xc.J;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends f {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final c f4818y = new c();

    private c() {
        super(j.f4830c, j.f4831d, j.f4832e, j.f4828a);
    }

    @Override // p336xc.J
    public J X0(int i10, String str) {
        AbstractC0714l.a(i10);
        return i10 >= j.f4830c ? AbstractC0714l.b(this, str) : super.X0(i10, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p336xc.J
    public String toString() {
        return "Dispatchers.Default";
    }
}

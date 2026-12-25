package Ec;

import Cc.E;
import Cc.G;
import java.util.concurrent.Executor;
import p336xc.AbstractC3158o0;
import p336xc.J;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AbstractC3158o0 implements Executor {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b f4816t = new b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final J f4817u = J.Y0(k.f4834s, G.e("kotlinx.coroutines.io.parallelism", p111hb.g.e(64, E.a()), 0, 0, 12, null), null, 2, null);

    private b() {
    }

    @Override // p336xc.J
    public void V0(Qa.i iVar, Runnable runnable) {
        f4817u.V0(iVar, runnable);
    }

    @Override // p336xc.J
    public J X0(int i10, String str) {
        return k.f4834s.X0(i10, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        V0(Qa.j.f13810q, runnable);
    }

    @Override // p336xc.J
    public String toString() {
        return "Dispatchers.IO";
    }
}

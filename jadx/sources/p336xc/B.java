package p336xc;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public class B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f45271b = AtomicIntegerFieldUpdater.newUpdater(B.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f45272a;

    public B(Throwable th, boolean z10) {
        this.f45272a = th;
        this._handled$volatile = z10 ? 1 : 0;
    }

    public final boolean a() {
        return f45271b.get(this) != 0;
    }

    public final boolean c() {
        return f45271b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return S.a(this) + '[' + this.f45272a + ']';
    }

    public /* synthetic */ B(Throwable th, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, (i10 & 2) != 0 ? false : z10);
    }
}

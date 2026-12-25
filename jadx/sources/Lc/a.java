package Lc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f9235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f9236d;

    public a(String str, boolean z10) {
        n.g(str, "name");
        this.f9233a = str;
        this.f9234b = z10;
        this.f9236d = -1L;
    }

    public final boolean a() {
        return this.f9234b;
    }

    public final String b() {
        return this.f9233a;
    }

    public final long c() {
        return this.f9236d;
    }

    public final d d() {
        return this.f9235c;
    }

    public final void e(d dVar) {
        n.g(dVar, "queue");
        d dVar2 = this.f9235c;
        if (dVar2 == dVar) {
            return;
        }
        if (dVar2 != null) {
            throw new IllegalStateException("task is in multiple queues");
        }
        this.f9235c = dVar;
    }

    public abstract long f();

    public final void g(long j10) {
        this.f9236d = j10;
    }

    public String toString() {
        return this.f9233a;
    }

    public /* synthetic */ a(String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? true : z10);
    }
}

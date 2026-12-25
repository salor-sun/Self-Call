package p003a2;

import D1.C0739v;
import G1.AbstractC0879a;
import I1.f;
import I1.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f19800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f19801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f19802m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int[] f19803n;

    public a(f fVar, n nVar, C0739v c0739v, int i10, Object obj, long j10, long j11, long j12, long j13, long j14) {
        super(fVar, nVar, c0739v, i10, obj, j10, j11, j14);
        this.f19800k = j12;
        this.f19801l = j13;
    }

    public final int i(int i10) {
        return ((int[]) AbstractC0879a.i(this.f19803n))[i10];
    }

    protected final c j() {
        return (c) AbstractC0879a.i(this.f19802m);
    }

    public void k(c cVar) {
        this.f19802m = cVar;
        this.f19803n = cVar.a();
    }
}

package p003a2;

import D1.C0739v;
import G1.AbstractC0879a;
import I1.A;
import I1.f;
import I1.n;
import Z1.C1614y;
import android.net.Uri;
import java.util.Map;
import p046d2.m;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements m.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19830a = C1614y.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f19831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0739v f19833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f19835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f19836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f19837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final A f19838i;

    public e(f fVar, n nVar, int i10, C0739v c0739v, int i11, Object obj, long j10, long j11) {
        this.f19838i = new A(fVar);
        this.f19831b = (n) AbstractC0879a.e(nVar);
        this.f19832c = i10;
        this.f19833d = c0739v;
        this.f19834e = i11;
        this.f19835f = obj;
        this.f19836g = j10;
        this.f19837h = j11;
    }

    public final long a() {
        return this.f19838i.p();
    }

    public final long d() {
        return this.f19837h - this.f19836g;
    }

    public final Map e() {
        return this.f19838i.r();
    }

    public final Uri f() {
        return this.f19838i.q();
    }
}

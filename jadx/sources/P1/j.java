package P1;

import D1.C0739v;
import G1.AbstractC0879a;
import android.net.Uri;
import java.util.Collections;
import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0739v f12698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC1937u f12699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f12701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f12702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f12703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i f12704h;

    public static class c extends j {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Uri f12706i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f12707j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String f12708k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final i f12709l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final m f12710m;

        public c(long j10, C0739v c0739v, List list, k.e eVar, List list2, List list3, List list4, String str, long j11) {
            super(j10, c0739v, list, eVar, list2, list3, list4);
            this.f12706i = Uri.parse(((P1.b) list.get(0)).f12643a);
            i iVarC = eVar.c();
            this.f12709l = iVarC;
            this.f12708k = str;
            this.f12707j = j11;
            this.f12710m = iVarC != null ? null : new m(new i(null, 0L, j11));
        }

        @Override // P1.j
        public String k() {
            return this.f12708k;
        }

        @Override // P1.j
        public O1.f l() {
            return this.f12710m;
        }

        @Override // P1.j
        public i m() {
            return this.f12709l;
        }
    }

    public static j o(long j10, C0739v c0739v, List list, k kVar, List list2, List list3, List list4, String str) {
        if (kVar instanceof k.e) {
            return new c(j10, c0739v, list, (k.e) kVar, list2, list3, list4, str, -1L);
        }
        if (kVar instanceof k.a) {
            return new b(j10, c0739v, list, (k.a) kVar, list2, list3, list4);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    public abstract String k();

    public abstract O1.f l();

    public abstract i m();

    public i n() {
        return this.f12704h;
    }

    private j(long j10, C0739v c0739v, List list, k kVar, List list2, List list3, List list4) {
        AbstractC0879a.a(!list.isEmpty());
        this.f12697a = j10;
        this.f12698b = c0739v;
        this.f12699c = AbstractC1937u.z(list);
        this.f12701e = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.f12702f = list3;
        this.f12703g = list4;
        this.f12704h = kVar.a(this);
        this.f12700d = kVar.b();
    }

    public static class b extends j implements O1.f {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final k.a f12705i;

        public b(long j10, C0739v c0739v, List list, k.a aVar, List list2, List list3, List list4) {
            super(j10, c0739v, list, aVar, list2, list3, list4);
            this.f12705i = aVar;
        }

        @Override // O1.f
        public long a(long j10, long j11) {
            return this.f12705i.h(j10, j11);
        }

        @Override // O1.f
        public long b(long j10, long j11) {
            return this.f12705i.d(j10, j11);
        }

        @Override // O1.f
        public long c(long j10) {
            return this.f12705i.j(j10);
        }

        @Override // O1.f
        public long d(long j10, long j11) {
            return this.f12705i.f(j10, j11);
        }

        @Override // O1.f
        public i e(long j10) {
            return this.f12705i.k(this, j10);
        }

        @Override // O1.f
        public long f(long j10, long j11) {
            return this.f12705i.i(j10, j11);
        }

        @Override // O1.f
        public long g(long j10) {
            return this.f12705i.g(j10);
        }

        @Override // O1.f
        public boolean h() {
            return this.f12705i.l();
        }

        @Override // O1.f
        public long i() {
            return this.f12705i.e();
        }

        @Override // O1.f
        public long j(long j10, long j11) {
            return this.f12705i.c(j10, j11);
        }

        @Override // P1.j
        public String k() {
            return null;
        }

        @Override // P1.j
        public i m() {
            return null;
        }

        @Override // P1.j
        public O1.f l() {
            return this;
        }
    }
}

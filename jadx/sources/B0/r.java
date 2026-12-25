package B0;

import Na.AbstractC1199u;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Comparable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final r f989A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final r f990B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final r f991C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final r f992D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final r f993E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final r f994F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static final r f995G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static final r f996H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private static final r f997I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final r f998J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final List f999K;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f1000r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final r f1001s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final r f1002t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final r f1003u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final r f1004v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final r f1005w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final r f1006x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final r f1007y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final r f1008z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f1009q;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final r a() {
            return r.f992D;
        }

        public final r b() {
            return r.f994F;
        }

        public final r c() {
            return r.f993E;
        }

        public final r d() {
            return r.f1006x;
        }

        private a() {
        }
    }

    static {
        r rVar = new r(100);
        f1001s = rVar;
        r rVar2 = new r(200);
        f1002t = rVar2;
        r rVar3 = new r(300);
        f1003u = rVar3;
        r rVar4 = new r(400);
        f1004v = rVar4;
        r rVar5 = new r(500);
        f1005w = rVar5;
        r rVar6 = new r(600);
        f1006x = rVar6;
        r rVar7 = new r(700);
        f1007y = rVar7;
        r rVar8 = new r(800);
        f1008z = rVar8;
        r rVar9 = new r(900);
        f989A = rVar9;
        f990B = rVar;
        f991C = rVar2;
        f992D = rVar3;
        f993E = rVar4;
        f994F = rVar5;
        f995G = rVar6;
        f996H = rVar7;
        f997I = rVar8;
        f998J = rVar9;
        f999K = AbstractC1199u.o(rVar, rVar2, rVar3, rVar4, rVar5, rVar6, rVar7, rVar8, rVar9);
    }

    public r(int i10) {
        this.f1009q = i10;
        boolean z10 = false;
        if (1 <= i10 && i10 < 1001) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        D0.a.a("Font weight can be in range [1, 1000]. Current value: " + i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && this.f1009q == ((r) obj).f1009q;
    }

    public int hashCode() {
        return this.f1009q;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(r rVar) {
        return p026bb.n.h(this.f1009q, rVar.f1009q);
    }

    public final int l() {
        return this.f1009q;
    }

    public String toString() {
        return "FontWeight(weight=" + this.f1009q + ')';
    }
}

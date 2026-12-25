package androidx.compose.ui.layout;

import Ma.D;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p198o0.I;

/* JADX INFO: loaded from: classes.dex */
public final class r extends I.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f22044b = new r();

    static final class a extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a f22045r = new a();

        a() {
            super(1);
        }

        public final void a(m.a aVar) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((m.a) obj);
            return D.f10906a;
        }
    }

    static final class b extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ m f22046r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(m mVar) {
            super(1);
            this.f22046r = mVar;
        }

        public final void a(m.a aVar) {
            m.a.V(aVar, this.f22046r, 0, 0, 0.0f, null, 12, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((m.a) obj);
            return D.f10906a;
        }
    }

    static final class c extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ List f22047r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List list) {
            super(1);
            this.f22047r = list;
        }

        public final void a(m.a aVar) {
            List list = this.f22047r;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                m.a.V(aVar, (m) list.get(i10), 0, 0, 0.0f, null, 12, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((m.a) obj);
            return D.f10906a;
        }
    }

    private r() {
        super("Undefined intrinsics block and it is required");
    }

    @Override // p170m0.s
    public p170m0.t d(j jVar, List list, long j10) {
        int size = list.size();
        if (size == 0) {
            return j.k0(jVar, K0.b.n(j10), K0.b.m(j10), null, a.f22045r, 4, null);
        }
        if (size == 1) {
            m mVarU = ((p170m0.r) list.get(0)).U(j10);
            return j.k0(jVar, K0.c.g(j10, mVarU.C0()), K0.c.f(j10, mVarU.t0()), null, new b(mVarU), 4, null);
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size2; i10++) {
            m mVarU2 = ((p170m0.r) list.get(i10)).U(j10);
            iMax = Math.max(mVarU2.C0(), iMax);
            iMax2 = Math.max(mVarU2.t0(), iMax2);
            arrayList.add(mVarU2);
        }
        return j.k0(jVar, K0.c.g(j10, iMax), K0.c.f(j10, iMax2), null, new c(arrayList), 4, null);
    }
}

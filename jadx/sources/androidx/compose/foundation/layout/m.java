package androidx.compose.foundation.layout;

import Ma.D;
import androidx.compose.ui.platform.I0;
import androidx.compose.ui.platform.J0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final FillElement f21594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final FillElement f21595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FillElement f21596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final WrapContentElement f21597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final WrapContentElement f21598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final WrapContentElement f21599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final WrapContentElement f21600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final WrapContentElement f21601h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final WrapContentElement f21602i;

    public static final class a extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ float f21603r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ float f21604s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ float f21605t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ float f21606u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f10, float f11, float f12, float f13) {
            super(1);
            this.f21603r = f10;
            this.f21604s = f11;
            this.f21605t = f12;
            this.f21606u = f13;
        }

        public final void a(J0 j10) {
            throw null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            android.support.v4.media.session.b.a(obj);
            a(null);
            return D.f10906a;
        }
    }

    public static final class b extends p026bb.p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ float f21607r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f10) {
            super(1);
            this.f21607r = f10;
        }

        public final void a(J0 j10) {
            throw null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            android.support.v4.media.session.b.a(obj);
            a(null);
            return D.f10906a;
        }
    }

    static {
        FillElement.Companion aVar = FillElement.INSTANCE;
        f21594a = aVar.c(1.0f);
        f21595b = aVar.a(1.0f);
        f21596c = aVar.b(1.0f);
        WrapContentElement.Companion aVar2 = WrapContentElement.INSTANCE;
        T.d.a aVar3 = T.d.f16442a;
        f21597d = aVar2.h(aVar3.f(), false);
        f21598e = aVar2.h(aVar3.j(), false);
        f21599f = aVar2.d(aVar3.h(), false);
        f21600g = aVar2.d(aVar3.k(), false);
        f21601h = aVar2.f(aVar3.d(), false);
        f21602i = aVar2.f(aVar3.n(), false);
    }

    public static final androidx.compose.ui.e a(androidx.compose.ui.e eVar, float f10, float f11) {
        return eVar.c(new UnspecifiedConstraintsElement(f10, f11, null));
    }

    public static final androidx.compose.ui.e b(androidx.compose.ui.e eVar, float f10) {
        return eVar.c(f10 == 1.0f ? f21596c : FillElement.INSTANCE.b(f10));
    }

    public static /* synthetic */ androidx.compose.ui.e c(androidx.compose.ui.e eVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return b(eVar, f10);
    }

    public static final androidx.compose.ui.e d(androidx.compose.ui.e eVar, float f10) {
        return eVar.c(f10 == 1.0f ? f21594a : FillElement.INSTANCE.c(f10));
    }

    public static /* synthetic */ androidx.compose.ui.e e(androidx.compose.ui.e eVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return d(eVar, f10);
    }

    public static final androidx.compose.ui.e f(androidx.compose.ui.e eVar, float f10, float f11, float f12, float f13) {
        return eVar.c(new SizeElement(f10, f11, f12, f13, true, I0.b() ? new a(f10, f11, f12, f13) : I0.a(), null));
    }

    public static /* synthetic */ androidx.compose.ui.e g(androidx.compose.ui.e eVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = K0.h.f8075r.a();
        }
        if ((i10 & 2) != 0) {
            f11 = K0.h.f8075r.a();
        }
        if ((i10 & 4) != 0) {
            f12 = K0.h.f8075r.a();
        }
        if ((i10 & 8) != 0) {
            f13 = K0.h.f8075r.a();
        }
        return f(eVar, f10, f11, f12, f13);
    }

    public static final androidx.compose.ui.e h(androidx.compose.ui.e eVar, float f10) {
        return eVar.c(new SizeElement(f10, 0.0f, f10, 0.0f, true, I0.b() ? new b(f10) : I0.a(), 10, null));
    }
}

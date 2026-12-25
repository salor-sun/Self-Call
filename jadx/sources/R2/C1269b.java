package R2;

import G1.AbstractC0879a;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.List;
import java.util.Objects;
import p023b8.AbstractC1937u;

/* JADX INFO: renamed from: R2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1269b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f14870j = G1.Y.G0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f14871k = G1.Y.G0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f14872l = G1.Y.G0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f14873m = G1.Y.G0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f14874n = G1.Y.G0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f14875o = G1.Y.G0(5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f14876p = G1.Y.G0(6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f14877q = G1.Y.G0(7);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f14878r = G1.Y.G0(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O6 f14879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f14883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f14884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f14885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p066e8.e f14886h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f14887i;

    /* JADX INFO: renamed from: R2.b$b, reason: collision with other inner class name */
    public static final class C0207b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f14888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private O6 f14889b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14890c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f14891d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Uri f14892e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CharSequence f14893f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bundle f14894g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f14895h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private p066e8.e f14896i;

        public C0207b(int i10) {
            this(i10, C1269b.h(i10));
        }

        public C1269b a() {
            AbstractC0879a.h((this.f14889b == null) != (this.f14890c == -1), "Exactly one of sessionCommand and playerCommand should be set");
            if (this.f14896i == null) {
                this.f14896i = p066e8.e.h(C1269b.g(this.f14890c, this.f14888a));
            }
            return new C1269b(this.f14889b, this.f14890c, this.f14888a, this.f14891d, this.f14892e, this.f14893f, this.f14894g, this.f14895h, this.f14896i);
        }

        public C0207b b(CharSequence charSequence) {
            this.f14893f = charSequence;
            return this;
        }

        public C0207b c(boolean z10) {
            this.f14895h = z10;
            return this;
        }

        public C0207b d(Bundle bundle) {
            this.f14894g = new Bundle(bundle);
            return this;
        }

        public C0207b e(Uri uri) {
            AbstractC0879a.b(Objects.equals(uri.getScheme(), "content") || Objects.equals(uri.getScheme(), "android.resource"), "Only content or resource Uris are supported for CommandButton");
            this.f14892e = uri;
            return this;
        }

        public C0207b f(int i10) {
            AbstractC0879a.b(this.f14889b == null, "sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.");
            this.f14890c = i10;
            return this;
        }

        public C0207b g(O6 o10) {
            AbstractC0879a.f(o10, "sessionCommand should not be null.");
            AbstractC0879a.b(this.f14890c == -1, "playerCommands is already set. Only one of sessionCommand and playerCommand should be set.");
            this.f14889b = o10;
            return this;
        }

        public C0207b h(int... iArr) {
            AbstractC0879a.a(iArr.length != 0);
            this.f14896i = p066e8.e.b(iArr);
            return this;
        }

        C0207b(int i10, int i11) {
            this.f14888a = i10;
            this.f14891d = i11;
            this.f14893f = "";
            this.f14894g = Bundle.EMPTY;
            this.f14890c = -1;
            this.f14895h = true;
        }
    }

    static boolean a(List list, int i10) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (((C1269b) list.get(i11)).f14886h.c(0) == i10) {
                return true;
            }
        }
        return false;
    }

    static AbstractC1937u d(List list, P6 p10, D1.N.b bVar) {
        AbstractC1937u.a aVar = new AbstractC1937u.a();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C1269b c1269b = (C1269b) list.get(i10);
            if (j(c1269b, p10, bVar)) {
                aVar.a(c1269b);
            } else {
                aVar.a(c1269b.b(false));
            }
        }
        return aVar.k();
    }

    public static C1269b e(Bundle bundle, int i10) {
        Bundle bundle2 = bundle.getBundle(f14870j);
        O6 o6A = bundle2 == null ? null : O6.a(bundle2);
        int i11 = bundle.getInt(f14871k, -1);
        int i12 = bundle.getInt(f14872l, 0);
        CharSequence charSequence = bundle.getCharSequence(f14873m, "");
        Bundle bundle3 = bundle.getBundle(f14874n);
        boolean z10 = i10 < 3 || bundle.getBoolean(f14875o, true);
        Uri uri = (Uri) bundle.getParcelable(f14876p);
        int i13 = bundle.getInt(f14877q, 0);
        int[] intArray = bundle.getIntArray(f14878r);
        C0207b c0207b = new C0207b(i13, i12);
        if (o6A != null) {
            c0207b.g(o6A);
        }
        if (i11 != -1) {
            c0207b.f(i11);
        }
        if (uri != null && (Objects.equals(uri.getScheme(), "content") || Objects.equals(uri.getScheme(), "android.resource"))) {
            c0207b.e(uri);
        }
        C0207b c0207bB = c0207b.b(charSequence);
        if (bundle3 == null) {
            bundle3 = Bundle.EMPTY;
        }
        C0207b c0207bC = c0207bB.d(bundle3).c(z10);
        if (intArray == null) {
            intArray = new int[]{6};
        }
        return c0207bC.h(intArray).a();
    }

    static AbstractC1937u f(List list, boolean z10, boolean z11) {
        O6 o10;
        O6 o11;
        int iC;
        if (list.isEmpty()) {
            return AbstractC1937u.F();
        }
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < list.size(); i12++) {
            C1269b c1269b = (C1269b) list.get(i12);
            if (c1269b.f14887i && (o11 = c1269b.f14879a) != null && o11.f14646a == 0) {
                for (int i13 = 0; i13 < c1269b.f14886h.f() && (iC = c1269b.f14886h.c(i13)) != 6; i13++) {
                    if (z10 && i10 == -1 && iC == 2) {
                        i10 = i12;
                        break;
                    }
                    if (z11 && i11 == -1 && iC == 3) {
                        i11 = i12;
                        break;
                    }
                }
            }
        }
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        if (i10 != -1) {
            aVarS.a(((C1269b) list.get(i10)).c(p066e8.e.h(2)));
        }
        if (i11 != -1) {
            aVarS.a(((C1269b) list.get(i11)).c(p066e8.e.h(3)));
        }
        for (int i14 = 0; i14 < list.size(); i14++) {
            C1269b c1269b2 = (C1269b) list.get(i14);
            if (c1269b2.f14887i && (o10 = c1269b2.f14879a) != null && o10.f14646a == 0 && i14 != i10 && i14 != i11 && c1269b2.f14886h.a(6)) {
                aVarS.a(c1269b2.c(p066e8.e.h(6)));
            }
        }
        return aVarS.k();
    }

    public static int g(int i10, int i11) {
        if (i10 == 1 || i11 == 57399 || i11 == 57396) {
            return 1;
        }
        if (i10 == 11 || i10 == 7 || i10 == 6 || i11 == 57413 || i11 == 57376 || i11 == 57410 || i11 == 57435 || i11 == 57433 || i11 == 1040473 || i11 == 57434) {
            return 2;
        }
        return (i10 == 12 || i10 == 9 || i10 == 8 || i11 == 57412 || i11 == 57375 || i11 == 63220 || i11 == 57432 || i11 == 57430 || i11 == 1040470 || i11 == 57431) ? 3 : 6;
    }

    public static int h(int i10) {
        switch (i10) {
            case 57369:
                return K6.f14485a;
            case 57370:
                return K6.f14487b;
            case 57372:
                return K6.f14501i;
            case 57375:
                return K6.f14505k;
            case 57376:
                return K6.f14477S;
            case 57396:
                return K6.f14525u;
            case 57399:
                return K6.f14527v;
            case 57403:
                return K6.f14463E;
            case 57408:
                return K6.f14474P;
            case 57409:
                return K6.f14476R;
            case 57410:
                return K6.f14484Z;
            case 57411:
                return K6.f14481W;
            case 57412:
                return K6.f14523t;
            case 57413:
                return K6.f14468J;
            case 57415:
                return K6.f14508l0;
            case 57416:
                return K6.f14510m0;
            case 57421:
                return K6.f14524t0;
            case 57423:
                return K6.f14526u0;
            case 57424:
                return K6.f14528v0;
            case 57430:
                return K6.f14496f0;
            case 57431:
                return K6.f14500h0;
            case 57432:
                return K6.f14502i0;
            case 57433:
                return K6.f14486a0;
            case 57434:
                return K6.f14490c0;
            case 57435:
                return K6.f14492d0;
            case 57436:
                return K6.f14470L;
            case 57446:
                return K6.f14471M;
            case 57447:
                return K6.f14472N;
            case 57448:
                return K6.f14529w;
            case 57573:
                return K6.f14507l;
            case 57669:
                return K6.f14465G;
            case 57671:
                return K6.f14467I;
            case 57675:
                return K6.f14489c;
            case 57683:
                return K6.f14511n;
            case 57691:
                return K6.f14517q;
            case 58409:
                return K6.f14469K;
            case 58654:
                return K6.f14473O;
            case 58919:
                return K6.f14514o0;
            case 59405:
                return K6.f14479U;
            case 59448:
                return K6.f14506k0;
            case 59494:
                return K6.f14493e;
            case 59500:
                return K6.f14497g;
            case 59517:
                return K6.f14515p;
            case 59576:
                return K6.f14478T;
            case 59611:
                return K6.f14518q0;
            case 59612:
                return K6.f14522s0;
            case 60288:
                return K6.f14464F;
            case 61298:
                return K6.f14512n0;
            case 61389:
                return K6.f14533z;
            case 61512:
                return K6.f14483Y;
            case 61916:
                return K6.f14503j;
            case 62688:
                return K6.f14460B;
            case 62689:
                return K6.f14459A;
            case 62690:
                return K6.f14531x;
            case 62699:
                return K6.f14462D;
            case 63220:
                return K6.f14494e0;
            case 1040448:
                return K6.f14475Q;
            case 1040451:
                return K6.f14482X;
            case 1040452:
                return K6.f14480V;
            case 1040470:
                return K6.f14498g0;
            case 1040473:
                return K6.f14488b0;
            case 1040711:
                return K6.f14466H;
            case 1040712:
                return K6.f14519r;
            case 1040713:
                return K6.f14521s;
            case 1040723:
                return K6.f14509m;
            case 1042488:
                return K6.f14504j0;
            case 1042534:
                return K6.f14491d;
            case 1042540:
                return K6.f14495f;
            case 1042557:
                return K6.f14513o;
            case 1042651:
                return K6.f14516p0;
            case 1042652:
                return K6.f14520r0;
            case 1045728:
                return K6.f14461C;
            case 1045730:
                return K6.f14532y;
            default:
                return 0;
        }
    }

    static AbstractC1937u i(List list, D1.N.b bVar, Bundle bundle) {
        if (list.isEmpty()) {
            return AbstractC1937u.F();
        }
        boolean zD = bVar.d(7, 6);
        boolean zD2 = bVar.d(9, 8);
        boolean z10 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z11 = bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        int i10 = (zD || z10) ? -1 : 0;
        int i11 = (zD2 || z11) ? -1 : i10 == 0 ? 1 : 0;
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        for (int i12 = 0; i12 < list.size(); i12++) {
            C1269b c1269b = (C1269b) list.get(i12);
            if (i12 == i10) {
                if (i11 == -1) {
                    aVarS.a(c1269b.c(p066e8.e.i(2, 6)));
                } else {
                    aVarS.a(c1269b.c(p066e8.e.j(2, 3, 6)));
                }
            } else if (i12 == i11) {
                aVarS.a(c1269b.c(p066e8.e.i(3, 6)));
            } else {
                aVarS.a(c1269b.c(p066e8.e.h(6)));
            }
        }
        return aVarS.k();
    }

    static boolean j(C1269b c1269b, P6 p10, D1.N.b bVar) {
        O6 o10 = c1269b.f14879a;
        if (o10 != null && p10.c(o10)) {
            return true;
        }
        int i10 = c1269b.f14880b;
        return i10 != -1 && bVar.c(i10);
    }

    C1269b b(boolean z10) {
        return this.f14887i == z10 ? this : new C1269b(this.f14879a, this.f14880b, this.f14881c, this.f14882d, this.f14883e, this.f14884f, new Bundle(this.f14885g), z10, this.f14886h);
    }

    C1269b c(p066e8.e eVar) {
        return this.f14886h.equals(eVar) ? this : new C1269b(this.f14879a, this.f14880b, this.f14881c, this.f14882d, this.f14883e, this.f14884f, new Bundle(this.f14885g), this.f14887i, eVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1269b)) {
            return false;
        }
        C1269b c1269b = (C1269b) obj;
        return Objects.equals(this.f14879a, c1269b.f14879a) && this.f14880b == c1269b.f14880b && this.f14881c == c1269b.f14881c && this.f14882d == c1269b.f14882d && Objects.equals(this.f14883e, c1269b.f14883e) && TextUtils.equals(this.f14884f, c1269b.f14884f) && this.f14887i == c1269b.f14887i && this.f14886h.equals(c1269b.f14886h);
    }

    public int hashCode() {
        return Objects.hash(this.f14879a, Integer.valueOf(this.f14880b), Integer.valueOf(this.f14881c), Integer.valueOf(this.f14882d), this.f14884f, Boolean.valueOf(this.f14887i), this.f14883e, this.f14886h);
    }

    public Bundle k() {
        Bundle bundle = new Bundle();
        O6 o10 = this.f14879a;
        if (o10 != null) {
            bundle.putBundle(f14870j, o10.b());
        }
        int i10 = this.f14880b;
        if (i10 != -1) {
            bundle.putInt(f14871k, i10);
        }
        int i11 = this.f14881c;
        if (i11 != 0) {
            bundle.putInt(f14877q, i11);
        }
        int i12 = this.f14882d;
        if (i12 != 0) {
            bundle.putInt(f14872l, i12);
        }
        CharSequence charSequence = this.f14884f;
        if (charSequence != "") {
            bundle.putCharSequence(f14873m, charSequence);
        }
        if (!this.f14885g.isEmpty()) {
            bundle.putBundle(f14874n, this.f14885g);
        }
        Uri uri = this.f14883e;
        if (uri != null) {
            bundle.putParcelable(f14876p, uri);
        }
        boolean z10 = this.f14887i;
        if (!z10) {
            bundle.putBoolean(f14875o, z10);
        }
        if (this.f14886h.f() == 1 && this.f14886h.c(0) == 6) {
            return bundle;
        }
        bundle.putIntArray(f14878r, this.f14886h.k());
        return bundle;
    }

    private C1269b(O6 o10, int i10, int i11, int i12, Uri uri, CharSequence charSequence, Bundle bundle, boolean z10, p066e8.e eVar) {
        this.f14879a = o10;
        this.f14880b = i10;
        this.f14881c = i11;
        this.f14882d = i12;
        this.f14883e = uri;
        this.f14884f = charSequence;
        this.f14885g = new Bundle(bundle);
        this.f14887i = z10;
        this.f14886h = eVar;
    }
}

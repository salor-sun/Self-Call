package R2;

import G1.AbstractC0879a;
import G1.AbstractC0886h;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import java.util.ArrayList;
import p023b8.AbstractC1937u;

/* JADX INFO: renamed from: R2.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1357m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f15154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PendingIntent f15155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P6 f15156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D1.N.b f15157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D1.N.b f15158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f15159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bundle f15160i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final H6 f15161j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AbstractC1937u f15162k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AbstractC1937u f15163l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MediaSession.Token f15164m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AbstractC1937u f15165n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f15140o = G1.Y.G0(0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f15141p = G1.Y.G0(1);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f15142q = G1.Y.G0(2);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f15143r = G1.Y.G0(9);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f15144s = G1.Y.G0(14);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f15145t = G1.Y.G0(13);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f15146u = G1.Y.G0(3);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f15147v = G1.Y.G0(4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f15148w = G1.Y.G0(5);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f15149x = G1.Y.G0(6);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f15150y = G1.Y.G0(11);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f15151z = G1.Y.G0(7);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final String f15137A = G1.Y.G0(8);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final String f15138B = G1.Y.G0(10);

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final String f15139C = G1.Y.G0(12);

    /* JADX INFO: renamed from: R2.m$b */
    private final class b extends Binder {
        private b() {
        }

        public C1357m a() {
            return C1357m.this;
        }
    }

    public C1357m(int i10, int i11, r rVar, PendingIntent pendingIntent, AbstractC1937u abstractC1937u, AbstractC1937u abstractC1937u2, AbstractC1937u abstractC1937u3, P6 p10, D1.N.b bVar, D1.N.b bVar2, Bundle bundle, Bundle bundle2, H6 h10, MediaSession.Token token) {
        this.f15152a = i10;
        this.f15153b = i11;
        this.f15154c = rVar;
        this.f15155d = pendingIntent;
        this.f15162k = abstractC1937u;
        this.f15163l = abstractC1937u2;
        this.f15165n = abstractC1937u3;
        this.f15156e = p10;
        this.f15157f = bVar;
        this.f15158g = bVar2;
        this.f15159h = bundle;
        this.f15160i = bundle2;
        this.f15161j = h10;
        this.f15164m = token;
    }

    public static C1357m d(Bundle bundle) {
        IBinder binder = bundle.getBinder(f15138B);
        if (binder instanceof b) {
            return ((b) binder).a();
        }
        int i10 = bundle.getInt(f15140o, 0);
        final int i11 = bundle.getInt(f15137A, 0);
        IBinder iBinder = (IBinder) AbstractC0879a.e(U0.i.a(bundle, f15141p));
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(f15142q);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f15143r);
        AbstractC1937u abstractC1937uD = parcelableArrayList != null ? AbstractC0886h.d(new p009a8.e() { // from class: R2.j
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return C1269b.e((Bundle) obj, i11);
            }
        }, parcelableArrayList) : AbstractC1937u.F();
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f15144s);
        AbstractC1937u abstractC1937uD2 = parcelableArrayList2 != null ? AbstractC0886h.d(new p009a8.e() { // from class: R2.k
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return C1269b.e((Bundle) obj, i11);
            }
        }, parcelableArrayList2) : AbstractC1937u.F();
        ArrayList parcelableArrayList3 = bundle.getParcelableArrayList(f15145t);
        AbstractC1937u abstractC1937uD3 = parcelableArrayList3 != null ? AbstractC0886h.d(new p009a8.e() { // from class: R2.l
            @Override // p009a8.e
            public final Object apply(Object obj) {
                return C1269b.e((Bundle) obj, i11);
            }
        }, parcelableArrayList3) : AbstractC1937u.F();
        Bundle bundle2 = bundle.getBundle(f15146u);
        P6 p6E = bundle2 == null ? P6.f14661b : P6.e(bundle2);
        Bundle bundle3 = bundle.getBundle(f15148w);
        D1.N.b bVarE = bundle3 == null ? D1.N.b.f2945b : D1.N.b.e(bundle3);
        Bundle bundle4 = bundle.getBundle(f15147v);
        D1.N.b bVarE2 = bundle4 == null ? D1.N.b.f2945b : D1.N.b.e(bundle4);
        Bundle bundle5 = bundle.getBundle(f15149x);
        Bundle bundle6 = bundle.getBundle(f15150y);
        Bundle bundle7 = bundle.getBundle(f15151z);
        H6 h6B = bundle7 == null ? H6.f14301F : H6.B(bundle7, i11);
        MediaSession.Token token = (MediaSession.Token) bundle.getParcelable(f15139C);
        Bundle bundle8 = bundle6;
        r rVarT = r.a.t(iBinder);
        if (bundle5 == null) {
            bundle5 = Bundle.EMPTY;
        }
        Bundle bundle9 = bundle5;
        if (bundle8 == null) {
            bundle8 = Bundle.EMPTY;
        }
        return new C1357m(i10, i11, rVarT, pendingIntent, abstractC1937uD, abstractC1937uD2, abstractC1937uD3, p6E, bVarE2, bVarE, bundle9, bundle8, h6B, token);
    }

    public Bundle e(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(f15140o, this.f15152a);
        U0.i.b(bundle, f15141p, this.f15154c.asBinder());
        bundle.putParcelable(f15142q, this.f15155d);
        if (!this.f15162k.isEmpty()) {
            bundle.putParcelableArrayList(f15143r, AbstractC0886h.h(this.f15162k, new C1325i()));
        }
        if (!this.f15163l.isEmpty()) {
            if (i10 >= 7) {
                bundle.putParcelableArrayList(f15144s, AbstractC0886h.h(this.f15163l, new C1325i()));
            } else {
                bundle.putParcelableArrayList(f15143r, AbstractC0886h.h(C1269b.f(this.f15163l, true, true), new C1325i()));
            }
        }
        if (!this.f15165n.isEmpty()) {
            bundle.putParcelableArrayList(f15145t, AbstractC0886h.h(this.f15165n, new C1325i()));
        }
        bundle.putBundle(f15146u, this.f15156e.f());
        bundle.putBundle(f15147v, this.f15157f.h());
        bundle.putBundle(f15148w, this.f15158g.h());
        bundle.putBundle(f15149x, this.f15159h);
        bundle.putBundle(f15150y, this.f15160i);
        bundle.putBundle(f15151z, this.f15161j.A(G6.f(this.f15157f, this.f15158g), false, false).E(i10));
        bundle.putInt(f15137A, this.f15153b);
        MediaSession.Token token = this.f15164m;
        if (token != null) {
            bundle.putParcelable(f15139C, token);
        }
        return bundle;
    }

    public Bundle f() {
        Bundle bundle = new Bundle();
        bundle.putBinder(f15138B, new b());
        return bundle;
    }
}

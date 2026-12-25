package p247r7;

import A7.f;
import A7.g;
import android.content.Context;
import p191n7.a;
import p191n7.e;
import p205o7.AbstractC2731n;
import p205o7.InterfaceC2729l;
import p219p7.C2810q;
import p219p7.C2812t;
import p219p7.InterfaceC2811s;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends e implements InterfaceC2811s {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a.g f42468k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a.AbstractC0527a f42469l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final a f42470m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f42471n = 0;

    static {
        a.g gVar = new a.g();
        f42468k = gVar;
        c cVar = new c();
        f42469l = cVar;
        f42470m = new a("ClientTelemetry.API", cVar, gVar);
    }

    public d(Context context, C2812t c2812t) {
        super(context, f42470m, c2812t, e.a.f39714c);
    }

    @Override // p219p7.InterfaceC2811s
    public final f a(final C2810q c2810q) {
        AbstractC2731n.a aVarA = AbstractC2731n.a();
        aVarA.d(p303v7.d.f44613a);
        aVarA.c(false);
        aVarA.b(new InterfaceC2729l() { // from class: r7.b
            @Override // p205o7.InterfaceC2729l
            public final void accept(Object obj, Object obj2) {
                int i10 = d.f42471n;
                ((a) ((e) obj).B()).o2(c2810q);
                ((g) obj2).b(null);
            }
        });
        return c(aVarA.a());
    }
}

package p342y4;

import B4.a;
import android.content.Context;
import java.util.Set;
import p104h4.i;
import p132j4.n;
import p133j5.C2581t;
import p133j5.y;

/* JADX INFO: loaded from: classes.dex */
public class g implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f45714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2581t f45715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f45716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f45717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f45718e;

    public g(Context context, b bVar) {
        this(context, y.l(), bVar);
    }

    @Override // p132j4.n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f get() {
        return new f(this.f45714a, this.f45716c, this.f45715b, this.f45717d, this.f45718e).K(null);
    }

    public g(Context context, y yVar, b bVar) {
        this(context, yVar, null, null, bVar);
    }

    public g(Context context, y yVar, Set set, Set set2, b bVar) {
        this.f45714a = context;
        C2581t c2581tJ = yVar.j();
        this.f45715b = c2581tJ;
        if (bVar != null && bVar.d() != null) {
            this.f45716c = bVar.d();
        } else {
            this.f45716c = new h();
        }
        this.f45716c.a(context.getResources(), a.b(), yVar.b(context), yVar.q(), i.z(), c2581tJ.o(), bVar != null ? bVar.a() : null, bVar != null ? bVar.b() : null);
        this.f45717d = set;
        this.f45718e = set2;
        if (bVar != null) {
            bVar.c();
        }
    }
}

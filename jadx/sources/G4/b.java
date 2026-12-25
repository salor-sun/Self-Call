package G4;

import F4.q;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import java.util.Iterator;
import java.util.List;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final q f6341t = q.f5535h;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final q f6342u = q.f5536i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f6343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f6346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q f6347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f6348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private q f6349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Drawable f6350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private q f6351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f6352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private q f6353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private q f6354l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Matrix f6355m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private PointF f6356n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorFilter f6357o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f6358p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f6359q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f6360r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private d f6361s;

    public b(Resources resources) {
        this.f6343a = resources;
        s();
    }

    private void s() {
        this.f6344b = 300;
        this.f6345c = 0.0f;
        this.f6346d = null;
        q qVar = f6341t;
        this.f6347e = qVar;
        this.f6348f = null;
        this.f6349g = qVar;
        this.f6350h = null;
        this.f6351i = qVar;
        this.f6352j = null;
        this.f6353k = qVar;
        this.f6354l = f6342u;
        this.f6355m = null;
        this.f6356n = null;
        this.f6357o = null;
        this.f6358p = null;
        this.f6359q = null;
        this.f6360r = null;
        this.f6361s = null;
    }

    public static b t(Resources resources) {
        return new b(resources);
    }

    private void v() {
        List list = this.f6359q;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                k.g((Drawable) it.next());
            }
        }
    }

    public a a() {
        v();
        return new a(this);
    }

    public ColorFilter b() {
        return this.f6357o;
    }

    public PointF c() {
        return this.f6356n;
    }

    public q d() {
        return this.f6354l;
    }

    public Drawable e() {
        return this.f6358p;
    }

    public int f() {
        return this.f6344b;
    }

    public Drawable g() {
        return this.f6350h;
    }

    public q h() {
        return this.f6351i;
    }

    public List i() {
        return this.f6359q;
    }

    public Drawable j() {
        return this.f6346d;
    }

    public q k() {
        return this.f6347e;
    }

    public Drawable l() {
        return this.f6360r;
    }

    public Drawable m() {
        return this.f6352j;
    }

    public q n() {
        return this.f6353k;
    }

    public Resources o() {
        return this.f6343a;
    }

    public Drawable p() {
        return this.f6348f;
    }

    public q q() {
        return this.f6349g;
    }

    public d r() {
        return this.f6361s;
    }

    public b u(d dVar) {
        this.f6361s = dVar;
        return this;
    }
}

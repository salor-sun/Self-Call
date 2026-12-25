package P4;

import java.util.Date;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f12828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Date f12829b;

    public m(j jVar, Date date) {
        n.g(jVar, "frameLoader");
        n.g(date, "insertedTime");
        this.f12828a = jVar;
        this.f12829b = date;
    }

    public final j a() {
        return this.f12828a;
    }

    public final Date b() {
        return this.f12829b;
    }
}

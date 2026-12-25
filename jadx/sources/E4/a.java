package E4;

import C4.c;
import android.graphics.drawable.Animatable;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b f4570r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f4571s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f4572t = -1;

    public a(b bVar) {
        this.f4570r = bVar;
    }

    @Override // C4.c, C4.d
    public void l(String str, Object obj, Animatable animatable) {
        n.g(str, "id");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f4572t = jCurrentTimeMillis;
        b bVar = this.f4570r;
        if (bVar != null) {
            bVar.a(jCurrentTimeMillis - this.f4571s);
        }
    }

    @Override // C4.c, C4.d
    public void q(String str, Object obj) {
        n.g(str, "id");
        this.f4571s = System.currentTimeMillis();
    }
}

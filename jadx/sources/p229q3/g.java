package p229q3;

import p061e3.l;
import p061e3.m;
import p243r3.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l.c f41993a = new l.c(p243r3.g.a(4096, 4096));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l.c f41994b = new l.c(Boolean.FALSE);

    public static final boolean a(o oVar) {
        return ((Boolean) m.b(oVar, f41994b)).booleanValue();
    }

    public static final f b(f fVar) {
        return (f) m.a(fVar, f41993a);
    }

    public static final f c(o oVar) {
        return (f) m.b(oVar, f41993a);
    }
}

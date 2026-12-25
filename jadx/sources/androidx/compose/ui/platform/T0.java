package androidx.compose.ui.platform;

import java.util.List;
import p225q.AbstractC2869n;

/* JADX INFO: loaded from: classes.dex */
public final class T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p296v0.l f22347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p225q.G f22348b;

    public T0(p296v0.s sVar, AbstractC2869n abstractC2869n) {
        this.f22347a = sVar.y();
        this.f22348b = new p225q.G(sVar.v().size());
        List listV = sVar.v();
        int size = listV.size();
        for (int i10 = 0; i10 < size; i10++) {
            p296v0.s sVar2 = (p296v0.s) listV.get(i10);
            if (abstractC2869n.a(sVar2.q())) {
                this.f22348b.g(sVar2.q());
            }
        }
    }

    public final p225q.G a() {
        return this.f22348b;
    }

    public final p296v0.l b() {
        return this.f22347a;
    }
}

package Wb;

import java.util.List;
import p126ic.S;
import p251rb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends C1562b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final S f18280c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(List list, S s10) {
        super(list, new y(s10));
        p026bb.n.g(list, "value");
        p026bb.n.g(s10, "type");
        this.f18280c = s10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S c(S s10, H h10) {
        p026bb.n.g(h10, "it");
        return s10;
    }

    public final S e() {
        return this.f18280c;
    }
}

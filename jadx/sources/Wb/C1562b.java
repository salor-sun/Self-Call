package Wb;

import java.util.List;
import kotlin.jvm.functions.Function1;
import p126ic.S;
import p251rb.H;

/* JADX INFO: renamed from: Wb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1562b extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f18253b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1562b(List list, Function1 function1) {
        super(list);
        p026bb.n.g(list, "value");
        p026bb.n.g(function1, "computeType");
        this.f18253b = function1;
    }

    @Override // Wb.g
    public S a(H h10) {
        p026bb.n.g(h10, "module");
        S s10 = (S) this.f18253b.c(h10);
        if (!p209ob.i.d0(s10) && !p209ob.i.r0(s10)) {
            p209ob.i.E0(s10);
        }
        return s10;
    }
}

package p205o7;

import A7.g;
import p177m7.C2663c;
import p191n7.a;

/* JADX INFO: loaded from: classes2.dex */
final class O extends AbstractC2731n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ AbstractC2731n.a f40569d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    O(AbstractC2731n.a aVar, C2663c[] c2663cArr, boolean z10, int i10) {
        super(c2663cArr, z10, i10);
        this.f40569d = aVar;
    }

    @Override // p205o7.AbstractC2731n
    protected final void b(a.b bVar, g gVar) {
        this.f40569d.f40628a.accept(bVar, gVar);
    }
}

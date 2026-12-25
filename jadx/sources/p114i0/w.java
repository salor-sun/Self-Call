package p114i0;

/* JADX INFO: loaded from: classes.dex */
public final class w extends AbstractC2510f {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final String f37508H;

    public w(x xVar, boolean z10) {
        super(xVar, z10, null, 4, null);
        this.f37508H = "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // p114i0.AbstractC2510f
    public void O1(x xVar) {
        z zVarV1 = V1();
        if (zVarV1 != null) {
            zVarV1.b(xVar);
        }
    }

    @Override // p114i0.AbstractC2510f
    public boolean W1(int i10) {
        L.a aVar = L.f37405a;
        return (L.g(i10, aVar.c()) || L.g(i10, aVar.a())) ? false : true;
    }

    @Override // p198o0.F0
    /* JADX INFO: renamed from: b2, reason: merged with bridge method [inline-methods] */
    public String I() {
        return this.f37508H;
    }
}

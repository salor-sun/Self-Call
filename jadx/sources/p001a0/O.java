package p001a0;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.m;
import kotlin.jvm.functions.Function1;
import p026bb.p;
import p170m0.r;
import p170m0.t;
import p198o0.AbstractC2691d0;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.D;
import p198o0.x0;
import p296v0.C;

/* JADX INFO: loaded from: classes.dex */
public final class O extends e.c implements D, x0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Function1 f19723E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final boolean f19724F;

    static final class a extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ m f19725r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ O f19726s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m mVar, O o10) {
            super(1);
            this.f19725r = mVar;
            this.f19726s = o10;
        }

        public final void a(m.a aVar) {
            m.a.Y(aVar, this.f19725r, 0, 0, 0.0f, this.f19726s.M1(), 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((m.a) obj);
            return Ma.D.f10906a;
        }
    }

    public O(Function1 function1) {
        this.f19723E = function1;
    }

    public final Function1 M1() {
        return this.f19723E;
    }

    public final void N1() {
        AbstractC2691d0 abstractC2691d0S2 = AbstractC2703k.i(this, AbstractC2695f0.a(2)).s2();
        if (abstractC2691d0S2 != null) {
            abstractC2691d0S2.h3(this.f19723E, true);
        }
    }

    public final void O1(Function1 function1) {
        this.f19723E = function1;
    }

    @Override // p198o0.D
    public t d0(j jVar, r rVar, long j10) {
        m mVarU = rVar.U(j10);
        return j.k0(jVar, mVarU.C0(), mVarU.t0(), null, new a(mVarU, this), 4, null);
    }

    @Override // androidx.compose.ui.e.c
    public boolean r1() {
        return false;
    }

    public String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f19723E + ')';
    }

    @Override // p198o0.x0
    public boolean z() {
        return this.f19724F;
    }

    @Override // p198o0.x0
    public void P(C c10) {
    }
}

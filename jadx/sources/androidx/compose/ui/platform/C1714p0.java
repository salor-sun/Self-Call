package androidx.compose.ui.platform;

import G.AbstractC0807b1;
import G.AbstractC0867w;
import G.InterfaceC0838m;
import G.InterfaceC0869w1;
import G.InterfaceC0877z0;
import G.W1;
import android.content.Context;
import android.util.AttributeSet;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: androidx.compose.ui.platform.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1714p0 extends AbstractC1683a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final InterfaceC0877z0 f22493y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f22494z;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.p0$a */
    static final class a extends p026bb.p implements Function2 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f22496s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10) {
            super(2);
            this.f22496s = i10;
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            C1714p0.this.a(interfaceC0838m, AbstractC0807b1.a(this.f22496s | 1));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return Ma.D.f10906a;
        }
    }

    public /* synthetic */ C1714p0(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    protected static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // androidx.compose.ui.platform.AbstractC1683a
    public void a(InterfaceC0838m interfaceC0838m, int i10) {
        int i11;
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(420213850);
        if ((i10 & 6) == 0) {
            i11 = (interfaceC0838mJ.E(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (interfaceC0838mJ.p((i11 & 3) != 2, i11 & 1)) {
            if (AbstractC0867w.L()) {
                AbstractC0867w.U(420213850, i11, -1, "androidx.compose.ui.platform.ComposeView.Content (ComposeView.android.kt:429)");
            }
            Function2 function2 = (Function2) this.f22493y.getValue();
            if (function2 == null) {
                interfaceC0838mJ.X(-1238798753);
            } else {
                interfaceC0838mJ.X(98586082);
                function2.w(interfaceC0838mJ, 0);
            }
            interfaceC0838mJ.P();
            if (AbstractC0867w.L()) {
                AbstractC0867w.T();
            }
        } else {
            interfaceC0838mJ.M();
        }
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new a(i10));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C1714p0.class.getName();
    }

    @Override // androidx.compose.ui.platform.AbstractC1683a
    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f22494z;
    }

    public final void setContent(Function2 function2) {
        this.f22494z = true;
        this.f22493y.setValue(function2);
        if (isAttachedToWindow()) {
            d();
        }
    }

    public C1714p0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f22493y = W1.d(null, null, 2, null);
    }
}

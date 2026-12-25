package androidx.compose.foundation;

import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.P;
import p001a0.Z;
import p001a0.x0;
import p198o0.AbstractC2712u;
import p198o0.X;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Landroidx/compose/foundation/BackgroundElement;", "Lo0/X;", "Landroidx/compose/foundation/d;", "La0/Z;", "color", "La0/P;", "brush", "", "alpha", "La0/x0;", "shape", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/J0;", "LMa/D;", "inspectorInfo", "<init>", "(JLa0/P;FLa0/x0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "g", "()Landroidx/compose/foundation/d;", "node", "h", "(Landroidx/compose/foundation/d;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "J", "c", "La0/P;", "d", "F", "e", "La0/x0;", "f", "Lkotlin/jvm/functions/Function1;", "foundation_release"}, k = 1, mv = {2, BuildConfig.EXOPACKAGE_FLAGS, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
final class BackgroundElement extends X {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long color;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final P brush;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float alpha;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final x0 shape;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Function1 inspectorInfo;

    public /* synthetic */ BackgroundElement(long j10, P p10, float f10, x0 x0Var, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, p10, f10, x0Var, function1);
    }

    public boolean equals(Object other) {
        BackgroundElement backgroundElement = other instanceof BackgroundElement ? (BackgroundElement) other : null;
        return backgroundElement != null && Z.m(this.color, backgroundElement.color) && p026bb.n.c(this.brush, backgroundElement.brush) && this.alpha == backgroundElement.alpha && p026bb.n.c(this.shape, backgroundElement.shape);
    }

    @Override // p198o0.X
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public d e() {
        return new d(this.color, this.brush, this.alpha, this.shape, null);
    }

    @Override // p198o0.X
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void f(d node) {
        node.S1(this.color);
        node.R1(this.brush);
        node.e(this.alpha);
        node.Z(this.shape);
        AbstractC2712u.a(node);
    }

    public int hashCode() {
        int iS = Z.s(this.color) * 31;
        P p10 = this.brush;
        return ((((iS + (p10 != null ? p10.hashCode() : 0)) * 31) + Float.hashCode(this.alpha)) * 31) + this.shape.hashCode();
    }

    public /* synthetic */ BackgroundElement(long j10, P p10, float f10, x0 x0Var, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Z.f19739b.e() : j10, (i10 & 2) != 0 ? null : p10, f10, x0Var, function1, null);
    }

    private BackgroundElement(long j10, P p10, float f10, x0 x0Var, Function1 function1) {
        this.color = j10;
        this.brush = p10;
        this.alpha = f10;
        this.shape = x0Var;
        this.inspectorInfo = function1;
    }
}

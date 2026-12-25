package androidx.compose.foundation.layout;

import K0.r;
import K0.t;
import androidx.compose.foundation.layout.WrapContentElement;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p198o0.X;
import p337y.w;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "Lo0/X;", "Landroidx/compose/foundation/layout/s;", "Ly/w;", "direction", "", "unbounded", "Lkotlin/Function2;", "LK0/r;", "LK0/t;", "LK0/n;", "alignmentCallback", "", "align", "", "inspectorName", "<init>", "(Ly/w;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V", "g", "()Landroidx/compose/foundation/layout/s;", "node", "LMa/D;", "h", "(Landroidx/compose/foundation/layout/s;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "Ly/w;", "c", "Z", "d", "Lkotlin/jvm/functions/Function2;", "e", "Ljava/lang/Object;", "f", "Ljava/lang/String;", "a", "foundation-layout"}, k = 1, mv = {2, BuildConfig.EXOPACKAGE_FLAGS, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class WrapContentElement extends X {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final w direction;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean unbounded;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Function2 alignmentCallback;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Object align;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String inspectorName;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.WrapContentElement$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final K0.n e(T.d.c cVar, K0.r rVar, t tVar) {
            return K0.n.c(K0.n.d((((long) 0) << 32) | (4294967295L & ((long) cVar.a(0, (int) (rVar.h() & 4294967295L))))));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final K0.n g(T.d dVar, K0.r rVar, t tVar) {
            return K0.n.c(dVar.a(K0.r.f8097b.a(), rVar.h(), tVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final K0.n i(T.d.b bVar, K0.r rVar, t tVar) {
            return K0.n.c(K0.n.d((((long) bVar.a(0, (int) (rVar.h() >> 32), tVar)) << 32) | (((long) 0) & 4294967295L)));
        }

        public final WrapContentElement d(final T.d.c cVar, boolean z10) {
            return new WrapContentElement(w.Vertical, z10, new Function2() { // from class: y.T
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return WrapContentElement.Companion.e(cVar, (r) obj, (t) obj2);
                }
            }, cVar, "wrapContentHeight");
        }

        public final WrapContentElement f(final T.d dVar, boolean z10) {
            return new WrapContentElement(w.Both, z10, new Function2() { // from class: y.U
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return WrapContentElement.Companion.g(dVar, (r) obj, (t) obj2);
                }
            }, dVar, "wrapContentSize");
        }

        public final WrapContentElement h(final T.d.b bVar, boolean z10) {
            return new WrapContentElement(w.Horizontal, z10, new Function2() { // from class: y.S
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return WrapContentElement.Companion.i(bVar, (r) obj, (t) obj2);
                }
            }, bVar, "wrapContentWidth");
        }

        private Companion() {
        }
    }

    public WrapContentElement(w wVar, boolean z10, Function2 function2, Object obj, String str) {
        this.direction = wVar;
        this.unbounded = z10;
        this.alignmentCallback = function2;
        this.align = obj;
        this.inspectorName = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || WrapContentElement.class != other.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) other;
        return this.direction == wrapContentElement.direction && this.unbounded == wrapContentElement.unbounded && p026bb.n.c(this.align, wrapContentElement.align);
    }

    @Override // p198o0.X
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public s e() {
        return new s(this.direction, this.unbounded, this.alignmentCallback);
    }

    @Override // p198o0.X
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void f(s node) {
        node.P1(this.direction);
        node.Q1(this.unbounded);
        node.O1(this.alignmentCallback);
    }

    public int hashCode() {
        return (((this.direction.hashCode() * 31) + Boolean.hashCode(this.unbounded)) * 31) + this.align.hashCode();
    }
}

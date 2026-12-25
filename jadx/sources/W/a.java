package W;

import K0.t;
import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.E;
import p001a0.S;

/* JADX INFO: loaded from: classes.dex */
public final class a extends View.DragShadowBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K0.d f18117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f18119c;

    public /* synthetic */ a(K0.d dVar, long j10, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, j10, function1);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(Canvas canvas) {
        p029c0.a aVar = new p029c0.a();
        K0.d dVar = this.f18117a;
        long j10 = this.f18118b;
        t tVar = t.Ltr;
        S sA = E.a(canvas);
        Function1 function1 = this.f18119c;
        p029c0.a.C0375a c0375aZ = aVar.z();
        K0.d dVarA = c0375aZ.a();
        t tVarB = c0375aZ.b();
        S sC = c0375aZ.c();
        long jD = c0375aZ.d();
        p029c0.a.C0375a c0375aZ2 = aVar.z();
        c0375aZ2.j(dVar);
        c0375aZ2.k(tVar);
        c0375aZ2.i(sA);
        c0375aZ2.l(j10);
        sA.l();
        function1.c(aVar);
        sA.g();
        p029c0.a.C0375a c0375aZ3 = aVar.z();
        c0375aZ3.j(dVarA);
        c0375aZ3.k(tVarB);
        c0375aZ3.i(sC);
        c0375aZ3.l(jD);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(Point point, Point point2) {
        K0.d dVar = this.f18117a;
        point.set(dVar.i0(dVar.M0(Float.intBitsToFloat((int) (this.f18118b >> 32)))), dVar.i0(dVar.M0(Float.intBitsToFloat((int) (this.f18118b & 4294967295L)))));
        point2.set(point.x / 2, point.y / 2);
    }

    private a(K0.d dVar, long j10, Function1 function1) {
        this.f18117a = dVar;
        this.f18118b = j10;
        this.f18119c = function1;
    }
}

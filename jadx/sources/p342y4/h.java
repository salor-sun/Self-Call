package p342y4;

import B4.a;
import android.content.res.Resources;
import java.util.concurrent.Executor;
import p105h5.x;
import p132j4.f;
import p132j4.n;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f45719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f45720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p189n5.a f45721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p189n5.a f45722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Executor f45723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private x f45724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f45725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private n f45726h;

    public void a(Resources resources, a aVar, p189n5.a aVar2, p189n5.a aVar3, Executor executor, x xVar, f fVar, n nVar) {
        this.f45719a = resources;
        this.f45720b = aVar;
        this.f45721c = aVar2;
        this.f45722d = aVar3;
        this.f45723e = executor;
        this.f45724f = xVar;
        this.f45725g = fVar;
        this.f45726h = nVar;
    }

    protected e b(Resources resources, a aVar, p189n5.a aVar2, p189n5.a aVar3, Executor executor, x xVar, f fVar) {
        return new e(resources, aVar, aVar2, aVar3, executor, xVar, fVar);
    }

    public e c() {
        e eVarB = b(this.f45719a, this.f45720b, this.f45721c, this.f45722d, this.f45723e, this.f45724f, this.f45725g);
        n nVar = this.f45726h;
        if (nVar != null) {
            eVarB.B0(((Boolean) nVar.get()).booleanValue());
        }
        return eVarB;
    }
}

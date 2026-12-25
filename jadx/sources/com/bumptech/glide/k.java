package com.bumptech.glide;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.request.ThumbnailRequestCoordinator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class k extends V3.a implements Cloneable {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    protected static final V3.f f28373e0 = (V3.f) ((V3.f) ((V3.f) new V3.f().h(F3.j.f5273c)).V(h.LOW)).d0(true);

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final Context f28374Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final l f28375R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final Class f28376S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final c f28377T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final e f28378U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private m f28379V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Object f28380W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private List f28381X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private k f28382Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private k f28383Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private Float f28384a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f28385b0 = true;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f28386c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f28387d0;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f28389b;

        static {
            int[] iArr = new int[h.values().length];
            f28389b = iArr;
            try {
                iArr[h.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28389b[h.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28389b[h.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28389b[h.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f28388a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f28388a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f28388a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f28388a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f28388a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f28388a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f28388a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f28388a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    protected k(c cVar, l lVar, Class cls, Context context) {
        this.f28377T = cVar;
        this.f28375R = lVar;
        this.f28376S = cls;
        this.f28374Q = context;
        this.f28379V = lVar.t(cls);
        this.f28378U = cVar.j();
        q0(lVar.r());
        c(lVar.s());
    }

    private V3.c l0(W3.d dVar, V3.e eVar, V3.a aVar, Executor executor) {
        return m0(new Object(), dVar, eVar, null, this.f28379V, aVar.x(), aVar.u(), aVar.t(), aVar, executor);
    }

    private V3.c m0(Object obj, W3.d dVar, V3.e eVar, com.bumptech.glide.request.b bVar, m mVar, h hVar, int i10, int i11, V3.a aVar, Executor executor) {
        com.bumptech.glide.request.a aVar2;
        com.bumptech.glide.request.b bVar2;
        if (this.f28383Z != null) {
            aVar2 = new com.bumptech.glide.request.a(obj, bVar);
            bVar2 = aVar2;
        } else {
            aVar2 = null;
            bVar2 = bVar;
        }
        V3.c cVarN0 = n0(obj, dVar, eVar, bVar2, mVar, hVar, i10, i11, aVar, executor);
        if (aVar2 == null) {
            return cVarN0;
        }
        int iU = this.f28383Z.u();
        int iT = this.f28383Z.t();
        if (Z3.l.u(i10, i11) && !this.f28383Z.Q()) {
            iU = aVar.u();
            iT = aVar.t();
        }
        k kVar = this.f28383Z;
        com.bumptech.glide.request.a aVar3 = aVar2;
        aVar3.e(cVarN0, kVar.m0(obj, dVar, eVar, aVar3, kVar.f28379V, kVar.x(), iU, iT, this.f28383Z, executor));
        return aVar3;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private V3.c n0(Object obj, W3.d dVar, V3.e eVar, com.bumptech.glide.request.b bVar, m mVar, h hVar, int i10, int i11, V3.a aVar, Executor executor) {
        k kVar = this.f28382Y;
        if (kVar == null) {
            if (this.f28384a0 == null) {
                return y0(obj, dVar, eVar, aVar, bVar, mVar, hVar, i10, i11, executor);
            }
            ThumbnailRequestCoordinator thumbnailRequestCoordinator = new ThumbnailRequestCoordinator(obj, bVar);
            thumbnailRequestCoordinator.setRequests(y0(obj, dVar, eVar, aVar, thumbnailRequestCoordinator, mVar, hVar, i10, i11, executor), y0(obj, dVar, eVar, aVar.clone().c0(this.f28384a0.floatValue()), thumbnailRequestCoordinator, mVar, p0(hVar), i10, i11, executor));
            return thumbnailRequestCoordinator;
        }
        if (this.f28387d0) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        m mVar2 = kVar.f28385b0 ? mVar : kVar.f28379V;
        h hVarX = kVar.K() ? this.f28382Y.x() : p0(hVar);
        int iU = this.f28382Y.u();
        int iT = this.f28382Y.t();
        if (Z3.l.u(i10, i11) && !this.f28382Y.Q()) {
            iU = aVar.u();
            iT = aVar.t();
        }
        ThumbnailRequestCoordinator thumbnailRequestCoordinator2 = new ThumbnailRequestCoordinator(obj, bVar);
        V3.c cVarY0 = y0(obj, dVar, eVar, aVar, thumbnailRequestCoordinator2, mVar, hVar, i10, i11, executor);
        this.f28387d0 = true;
        k kVar2 = this.f28382Y;
        V3.c cVarM0 = kVar2.m0(obj, dVar, eVar, thumbnailRequestCoordinator2, mVar2, hVarX, iU, iT, kVar2, executor);
        this.f28387d0 = false;
        thumbnailRequestCoordinator2.setRequests(cVarY0, cVarM0);
        return thumbnailRequestCoordinator2;
    }

    private h p0(h hVar) {
        int i10 = a.f28389b[hVar.ordinal()];
        if (i10 == 1) {
            return h.NORMAL;
        }
        if (i10 == 2) {
            return h.HIGH;
        }
        if (i10 == 3 || i10 == 4) {
            return h.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + x());
    }

    private void q0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j0((V3.e) it.next());
        }
    }

    private W3.d s0(W3.d dVar, V3.e eVar, V3.a aVar, Executor executor) {
        Z3.k.d(dVar);
        if (!this.f28386c0) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        V3.c cVarL0 = l0(dVar, eVar, aVar, executor);
        V3.c cVarB = dVar.b();
        if (cVarL0.isEquivalentTo(cVarB) && !u0(aVar, cVarB)) {
            if (!((V3.c) Z3.k.d(cVarB)).isRunning()) {
                cVarB.begin();
            }
            return dVar;
        }
        this.f28375R.p(dVar);
        dVar.m(cVarL0);
        this.f28375R.A(dVar, cVarL0);
        return dVar;
    }

    private boolean u0(V3.a aVar, V3.c cVar) {
        return !aVar.I() && cVar.isComplete();
    }

    private k x0(Object obj) {
        if (G()) {
            return clone().x0(obj);
        }
        this.f28380W = obj;
        this.f28386c0 = true;
        return (k) Z();
    }

    private V3.c y0(Object obj, W3.d dVar, V3.e eVar, V3.a aVar, com.bumptech.glide.request.b bVar, m mVar, h hVar, int i10, int i11, Executor executor) {
        Context context = this.f28374Q;
        e eVar2 = this.f28378U;
        return V3.h.t(context, eVar2, obj, this.f28380W, this.f28376S, aVar, i10, i11, hVar, dVar, eVar, this.f28381X, bVar, eVar2.e(), mVar.d(), executor);
    }

    public V3.b A0(int i10, int i11) {
        V3.d dVar = new V3.d(i10, i11);
        return (V3.b) t0(dVar, dVar, Z3.e.a());
    }

    public k B0(k kVar) {
        if (G()) {
            return clone().B0(kVar);
        }
        this.f28382Y = kVar;
        return (k) Z();
    }

    @Override // V3.a
    public boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (super.equals(kVar) && Objects.equals(this.f28376S, kVar.f28376S) && this.f28379V.equals(kVar.f28379V) && Objects.equals(this.f28380W, kVar.f28380W) && Objects.equals(this.f28381X, kVar.f28381X) && Objects.equals(this.f28382Y, kVar.f28382Y) && Objects.equals(this.f28383Z, kVar.f28383Z) && Objects.equals(this.f28384a0, kVar.f28384a0) && this.f28385b0 == kVar.f28385b0 && this.f28386c0 == kVar.f28386c0) {
                return true;
            }
        }
        return false;
    }

    @Override // V3.a
    public int hashCode() {
        return Z3.l.q(this.f28386c0, Z3.l.q(this.f28385b0, Z3.l.p(this.f28384a0, Z3.l.p(this.f28383Z, Z3.l.p(this.f28382Y, Z3.l.p(this.f28381X, Z3.l.p(this.f28380W, Z3.l.p(this.f28379V, Z3.l.p(this.f28376S, super.hashCode())))))))));
    }

    public k j0(V3.e eVar) {
        if (G()) {
            return clone().j0(eVar);
        }
        if (eVar != null) {
            if (this.f28381X == null) {
                this.f28381X = new ArrayList();
            }
            this.f28381X.add(eVar);
        }
        return (k) Z();
    }

    @Override // V3.a
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public k c(V3.a aVar) {
        Z3.k.d(aVar);
        return (k) super.c(aVar);
    }

    @Override // V3.a
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public k clone() {
        k kVar = (k) super.clone();
        kVar.f28379V = kVar.f28379V.clone();
        if (kVar.f28381X != null) {
            kVar.f28381X = new ArrayList(kVar.f28381X);
        }
        k kVar2 = kVar.f28382Y;
        if (kVar2 != null) {
            kVar.f28382Y = kVar2.clone();
        }
        k kVar3 = kVar.f28383Z;
        if (kVar3 != null) {
            kVar.f28383Z = kVar3.clone();
        }
        return kVar;
    }

    public W3.d r0(W3.d dVar) {
        return t0(dVar, null, Z3.e.b());
    }

    W3.d t0(W3.d dVar, V3.e eVar, Executor executor) {
        return s0(dVar, eVar, this, executor);
    }

    public k v0(V3.e eVar) {
        if (G()) {
            return clone().v0(eVar);
        }
        this.f28381X = null;
        return j0(eVar);
    }

    public k w0(Object obj) {
        return x0(obj);
    }

    public V3.b z0() {
        return A0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}

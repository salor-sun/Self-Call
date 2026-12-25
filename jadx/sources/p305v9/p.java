package p305v9;

import L9.c;
import Ma.D;
import Ma.r;
import Qa.e;
import Sa.d;
import Sa.m;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.k;
import expo.modules.image.Image;
import expo.modules.image.records.ImageLoadOptions;
import expo.modules.image.records.SourceMap;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p336xc.AbstractC3145i;
import p336xc.C3134c0;
import p336xc.J;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f44735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SourceMap f44736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ImageLoadOptions f44737c;

    static final class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f44738t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f44740v;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f44738t = obj;
            this.f44740v |= Integer.MIN_VALUE;
            return p.this.b(this);
        }
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f44741u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Context f44742v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Object f44743w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ p f44744x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, Object obj, p pVar, e eVar) {
            super(2, eVar);
            this.f44742v = context;
            this.f44743w = obj;
            this.f44744x = pVar;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return new b(this.f44742v, this.f44743w, this.f44744x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f44741u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return ((k) com.bumptech.glide.c.v(this.f44742v).n().w0(this.f44743w).e()).A0(this.f44744x.f44737c.getMaxWidth(), this.f44744x.f44737c.getMaxHeight()).get();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    public p(c cVar, SourceMap sourceMap, ImageLoadOptions imageLoadOptions) {
        n.g(cVar, "appContext");
        n.g(sourceMap, "source");
        n.g(imageLoadOptions, "options");
        this.f44735a = cVar;
        this.f44736b = sourceMap;
        this.f44737c = imageLoadOptions;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(e eVar) throws o, T9.k {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f44740v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f44740v = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object objF = aVar.f44738t;
        Object objE = Ra.b.e();
        int i11 = aVar.f44740v;
        try {
            if (i11 == 0) {
                r.b(objF);
                Context contextY = this.f44735a.y();
                if (contextY == null) {
                    throw new T9.k();
                }
                k kVarCreateGlideModelProvider = this.f44736b.createGlideModelProvider(contextY);
                Object objA = kVarCreateGlideModelProvider != null ? kVarCreateGlideModelProvider.a() : null;
                J jB = C3134c0.b();
                b bVar = new b(contextY, objA, this, null);
                aVar.f44740v = 1;
                objF = AbstractC3145i.f(jB, bVar, aVar);
                if (objF == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objF);
            }
            Drawable drawable = (Drawable) objF;
            n.d(drawable);
            return new Image(drawable);
        } catch (Exception e10) {
            throw new o(e10);
        }
    }
}

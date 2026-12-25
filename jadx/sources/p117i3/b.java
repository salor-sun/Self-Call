package p117i3;

import Ma.r;
import Na.AbstractC1193n;
import Qa.e;
import Sa.d;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.List;
import p026bb.E;
import p061e3.j;
import p061e3.u;
import p229q3.f;
import p229q3.i;
import p229q3.o;
import p243r3.c;
import p313w3.AbstractC3091b;
import p313w3.F;
import p313w3.g;
import p313w3.s;
import p336xc.AbstractC3179z0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    static final class a extends d {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        /* synthetic */ Object f37610A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        int f37611B;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f37612t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f37613u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f37614v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f37615w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f37616x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f37617y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f37618z;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f37610A = obj;
            this.f37611B |= Integer.MIN_VALUE;
            return b.b(null, null, null, null, null, this);
        }
    }

    private static final Bitmap a(Drawable drawable, o oVar, List list, s sVar) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Bitmap.Config configC = AbstractC3091b.c(bitmap);
            if (AbstractC1193n.M(F.e(), configC)) {
                return bitmap;
            }
            if (sVar != null) {
                s.a aVar = s.a.Info;
                if (sVar.a().compareTo(aVar) <= 0) {
                    sVar.b("EngineInterceptor", aVar, "Converting bitmap with config " + configC + " to apply transformations: " + list + '.', null);
                }
            }
        } else if (sVar != null) {
            s.a aVar2 = s.a.Info;
            if (sVar.a().compareTo(aVar2) <= 0) {
                sVar.b("EngineInterceptor", aVar2, "Converting drawable of type " + E.b(drawable.getClass()).z() + " to apply transformations: " + list + '.', null);
            }
        }
        return g.f44903a.a(drawable, i.g(oVar), oVar.k(), oVar.j(), oVar.i() == c.INEXACT);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object b(i3.a.b bVar, f fVar, o oVar, j jVar, s sVar, e eVar) {
        a aVar;
        List listL;
        o oVar2;
        Bitmap bitmapA;
        f fVar2;
        j jVar2;
        int size;
        int i10;
        i3.a.b bVar2;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i11 = aVar.f37611B;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f37611B = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f37610A;
        Ra.b.e();
        int i12 = aVar.f37611B;
        if (i12 == 0) {
            r.b(obj);
            listL = i.l(fVar);
            if (listL.isEmpty()) {
                return bVar;
            }
            Drawable drawableA = u.a(bVar.e(), fVar.c().getResources());
            if (!(drawableA instanceof BitmapDrawable) && !i.a(fVar)) {
                if (sVar != null) {
                    s.a aVar2 = s.a.Info;
                    if (sVar.a().compareTo(aVar2) <= 0) {
                        sVar.b("EngineInterceptor", aVar2, "allowConversionToBitmap=false, skipping transformations for type " + E.b(bVar.e().getClass()).z() + '.', null);
                    }
                }
                return bVar;
            }
            oVar2 = oVar;
            bitmapA = a(drawableA, oVar2, listL, sVar);
            fVar2 = fVar;
            jVar2 = jVar;
            jVar2.p(fVar2, bitmapA);
            size = listL.size();
            i10 = 0;
            bVar2 = bVar;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i13 = aVar.f37618z;
            int i14 = aVar.f37617y;
            listL = (List) aVar.f37616x;
            jVar2 = (j) aVar.f37615w;
            o oVar3 = (o) aVar.f37614v;
            f fVar3 = (f) aVar.f37613u;
            bVar2 = (i3.a.b) aVar.f37612t;
            r.b(obj);
            bitmapA = (Bitmap) obj;
            AbstractC3179z0.i(aVar.a());
            size = i13;
            fVar2 = fVar3;
            i10 = i14 + 1;
            oVar2 = oVar3;
        }
        if (i10 >= size) {
            jVar2.o(fVar2, bitmapA);
            return i3.a.b.b(bVar2, u.c(new BitmapDrawable(fVar2.c().getResources(), bitmapA)), false, null, null, 14, null);
        }
        android.support.v4.media.session.b.a(listL.get(i10));
        oVar2.k();
        aVar.f37612t = bVar2;
        aVar.f37613u = fVar2;
        aVar.f37614v = oVar2;
        aVar.f37615w = jVar2;
        aVar.f37616x = listL;
        aVar.f37617y = i10;
        aVar.f37618z = size;
        aVar.f37611B = 1;
        throw null;
    }
}

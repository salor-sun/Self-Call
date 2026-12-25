package p103h3;

import Qa.e;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p061e3.r;
import p061e3.u;
import p075f3.EnumC2403j;
import p229q3.i;
import p229q3.o;
import p243r3.c;
import p313w3.F;
import p313w3.g;

/* JADX INFO: loaded from: classes.dex */
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f37072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f37073b;

    public static final class a implements j.a {
        @Override // h3.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(Drawable drawable, o oVar, r rVar) {
            return new h(drawable, oVar);
        }
    }

    public h(Drawable drawable, o oVar) {
        this.f37072a = drawable;
        this.f37073b = oVar;
    }

    @Override // p103h3.j
    public Object a(e eVar) {
        Drawable bitmapDrawable;
        boolean zH = F.h(this.f37072a);
        if (zH) {
            bitmapDrawable = new BitmapDrawable(this.f37073b.c().getResources(), g.f44903a.a(this.f37072a, i.g(this.f37073b), this.f37073b.k(), this.f37073b.j(), this.f37073b.i() == c.INEXACT));
        } else {
            bitmapDrawable = this.f37072a;
        }
        return new l(u.c(bitmapDrawable), zH, EnumC2403j.MEMORY);
    }
}

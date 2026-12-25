package p103h3;

import Qa.e;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import p061e3.r;
import p061e3.u;
import p075f3.EnumC2403j;
import p229q3.o;

/* JADX INFO: loaded from: classes.dex */
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f37062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f37063b;

    public static final class a implements j.a {
        @Override // h3.j.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(Bitmap bitmap, o oVar, r rVar) {
            return new b(bitmap, oVar);
        }
    }

    public b(Bitmap bitmap, o oVar) {
        this.f37062a = bitmap;
        this.f37063b = oVar;
    }

    @Override // p103h3.j
    public Object a(e eVar) {
        return new l(u.c(new BitmapDrawable(this.f37063b.c().getResources(), this.f37062a)), false, EnumC2403j.MEMORY);
    }
}

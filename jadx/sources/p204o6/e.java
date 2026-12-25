package p204o6;

import Na.AbstractC1199u;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.J;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p260s6.c;
import p260s6.k;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends LayerDrawable {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final a f40491B = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private p260s6.e f40492A;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f40493q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Drawable f40494r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f40495s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final d f40496t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p204o6.a f40497u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final b f40498v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Drawable f40499w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final List f40500x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final h f40501y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private c f40502z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Drawable[] b(Drawable drawable, List list, d dVar, p204o6.a aVar, b bVar, Drawable drawable2, List list2, h hVar) {
            ArrayList arrayList = new ArrayList();
            if (drawable != null) {
                arrayList.add(drawable);
            }
            arrayList.addAll(AbstractC1199u.R(list));
            if (dVar != null) {
                arrayList.add(dVar);
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
            if (bVar != null) {
                arrayList.add(bVar);
            }
            if (drawable2 != null) {
                arrayList.add(drawable2);
            }
            arrayList.addAll(AbstractC1199u.R(list2));
            if (hVar != null) {
                arrayList.add(hVar);
            }
            return (Drawable[]) arrayList.toArray(new Drawable[0]);
        }

        private a() {
        }
    }

    public /* synthetic */ e(Context context, Drawable drawable, List list, d dVar, p204o6.a aVar, b bVar, Drawable drawable2, List list2, h hVar, c cVar, p260s6.e eVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : drawable, (i10 & 4) != 0 ? AbstractC1199u.l() : list, (i10 & 8) != 0 ? null : dVar, (i10 & 16) != 0 ? null : aVar, (i10 & 32) != 0 ? null : bVar, (i10 & 64) != 0 ? null : drawable2, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? AbstractC1199u.l() : list2, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? null : hVar, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? null : cVar, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : eVar);
    }

    public final p204o6.a a() {
        return this.f40497u;
    }

    public final b b() {
        return this.f40498v;
    }

    public final c c() {
        return this.f40502z;
    }

    public final p260s6.e d() {
        return this.f40492A;
    }

    public final d e() {
        return this.f40496t;
    }

    public final List f() {
        return this.f40500x;
    }

    public final Drawable g() {
        return this.f40494r;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        n.g(outline, "outline");
        p260s6.e eVar = this.f40492A;
        if (eVar == null || !eVar.c()) {
            outline.setRect(getBounds());
            return;
        }
        Path path = new Path();
        p260s6.e eVar2 = this.f40492A;
        k kVarD = eVar2 != null ? eVar2.d(getLayoutDirection(), this.f40493q, getBounds().width(), getBounds().height()) : null;
        c cVar = this.f40502z;
        RectF rectFA = cVar != null ? cVar.a(getLayoutDirection(), this.f40493q) : null;
        if (kVarD != null) {
            RectF rectF = new RectF(getBounds());
            J j10 = J.f29976a;
            path.addRoundRect(rectF, new float[]{j10.b(kVarD.c().a() + (rectFA != null ? rectFA.left : 0.0f)), j10.b(kVarD.c().b() + (rectFA != null ? rectFA.top : 0.0f)), j10.b(kVarD.d().a() + (rectFA != null ? rectFA.right : 0.0f)), j10.b(kVarD.d().b() + (rectFA != null ? rectFA.top : 0.0f)), j10.b(kVarD.b().a() + (rectFA != null ? rectFA.right : 0.0f)), j10.b(kVarD.b().b() + (rectFA != null ? rectFA.bottom : 0.0f)), j10.b(kVarD.a().a() + (rectFA != null ? rectFA.left : 0.0f)), j10.b(kVarD.a().b() + (rectFA != null ? rectFA.bottom : 0.0f))}, Path.Direction.CW);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(path);
        } else {
            outline.setConvexPath(path);
        }
    }

    public final List h() {
        return this.f40495s;
    }

    public final h i() {
        return this.f40501y;
    }

    public final void j(c cVar) {
        this.f40502z = cVar;
    }

    public final void k(p260s6.e eVar) {
        this.f40492A = eVar;
    }

    public final e l(p204o6.a aVar) {
        return new e(this.f40493q, this.f40494r, this.f40495s, this.f40496t, aVar, this.f40498v, this.f40499w, this.f40500x, this.f40501y, this.f40502z, this.f40492A);
    }

    public final e m(b bVar) {
        n.g(bVar, "border");
        return new e(this.f40493q, this.f40494r, this.f40495s, this.f40496t, this.f40497u, bVar, this.f40499w, this.f40500x, this.f40501y, this.f40502z, this.f40492A);
    }

    public final e n(d dVar) {
        return new e(this.f40493q, this.f40494r, this.f40495s, dVar, this.f40497u, this.f40498v, this.f40499w, this.f40500x, this.f40501y, this.f40502z, this.f40492A);
    }

    public final e o(Drawable drawable) {
        return new e(this.f40493q, this.f40494r, this.f40495s, this.f40496t, this.f40497u, this.f40498v, drawable, this.f40500x, this.f40501y, this.f40502z, this.f40492A);
    }

    public final e p(h hVar) {
        n.g(hVar, "outline");
        return new e(this.f40493q, this.f40494r, this.f40495s, this.f40496t, this.f40497u, this.f40498v, this.f40499w, this.f40500x, hVar, this.f40502z, this.f40492A);
    }

    public final e q(List list, List list2) {
        n.g(list, "outerShadows");
        n.g(list2, "innerShadows");
        return new e(this.f40493q, this.f40494r, list, this.f40496t, this.f40497u, this.f40498v, this.f40499w, list2, this.f40501y, this.f40502z, this.f40492A);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, Drawable drawable, List list, d dVar, p204o6.a aVar, b bVar, Drawable drawable2, List list2, h hVar, c cVar, p260s6.e eVar) {
        super(f40491B.b(drawable, list, dVar, aVar, bVar, drawable2, list2, hVar));
        n.g(context, "context");
        n.g(list, "outerShadows");
        n.g(list2, "innerShadows");
        this.f40493q = context;
        this.f40494r = drawable;
        this.f40495s = list;
        this.f40496t = dVar;
        this.f40497u = aVar;
        this.f40498v = bVar;
        this.f40499w = drawable2;
        this.f40500x = list2;
        this.f40501y = hVar;
        this.f40502z = cVar;
        this.f40492A = eVar;
        setPaddingMode(1);
    }
}

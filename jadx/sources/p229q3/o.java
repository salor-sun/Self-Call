package p229q3;

import Wc.AbstractC1580o;
import android.content.Context;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p026bb.n;
import p061e3.l;
import p243r3.c;
import p243r3.e;
import p243r3.f;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f42008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f42009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f42010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f42011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f42012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC1580o f42013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f42014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f42015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f42016i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final l f42017j;

    public o(Context context, f fVar, e eVar, c cVar, String str, AbstractC1580o abstractC1580o, c cVar2, c cVar3, c cVar4, l lVar) {
        this.f42008a = context;
        this.f42009b = fVar;
        this.f42010c = eVar;
        this.f42011d = cVar;
        this.f42012e = str;
        this.f42013f = abstractC1580o;
        this.f42014g = cVar2;
        this.f42015h = cVar3;
        this.f42016i = cVar4;
        this.f42017j = lVar;
    }

    public static /* synthetic */ o b(o oVar, Context context, f fVar, e eVar, c cVar, String str, AbstractC1580o abstractC1580o, c cVar2, c cVar3, c cVar4, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = oVar.f42008a;
        }
        if ((i10 & 2) != 0) {
            fVar = oVar.f42009b;
        }
        if ((i10 & 4) != 0) {
            eVar = oVar.f42010c;
        }
        if ((i10 & 8) != 0) {
            cVar = oVar.f42011d;
        }
        if ((i10 & 16) != 0) {
            str = oVar.f42012e;
        }
        if ((i10 & 32) != 0) {
            abstractC1580o = oVar.f42013f;
        }
        if ((i10 & 64) != 0) {
            cVar2 = oVar.f42014g;
        }
        if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
            cVar3 = oVar.f42015h;
        }
        if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0) {
            cVar4 = oVar.f42016i;
        }
        if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0) {
            lVar = oVar.f42017j;
        }
        c cVar5 = cVar4;
        l lVar2 = lVar;
        c cVar6 = cVar2;
        c cVar7 = cVar3;
        String str2 = str;
        AbstractC1580o abstractC1580o2 = abstractC1580o;
        return oVar.a(context, fVar, eVar, cVar, str2, abstractC1580o2, cVar6, cVar7, cVar5, lVar2);
    }

    public final o a(Context context, f fVar, e eVar, c cVar, String str, AbstractC1580o abstractC1580o, c cVar2, c cVar3, c cVar4, l lVar) {
        return new o(context, fVar, eVar, cVar, str, abstractC1580o, cVar2, cVar3, cVar4, lVar);
    }

    public final Context c() {
        return this.f42008a;
    }

    public final String d() {
        return this.f42012e;
    }

    public final c e() {
        return this.f42015h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return n.c(this.f42008a, oVar.f42008a) && n.c(this.f42009b, oVar.f42009b) && this.f42010c == oVar.f42010c && this.f42011d == oVar.f42011d && n.c(this.f42012e, oVar.f42012e) && n.c(this.f42013f, oVar.f42013f) && this.f42014g == oVar.f42014g && this.f42015h == oVar.f42015h && this.f42016i == oVar.f42016i && n.c(this.f42017j, oVar.f42017j);
    }

    public final l f() {
        return this.f42017j;
    }

    public final AbstractC1580o g() {
        return this.f42013f;
    }

    public final c h() {
        return this.f42016i;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f42008a.hashCode() * 31) + this.f42009b.hashCode()) * 31) + this.f42010c.hashCode()) * 31) + this.f42011d.hashCode()) * 31;
        String str = this.f42012e;
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f42013f.hashCode()) * 31) + this.f42014g.hashCode()) * 31) + this.f42015h.hashCode()) * 31) + this.f42016i.hashCode()) * 31) + this.f42017j.hashCode();
    }

    public final c i() {
        return this.f42011d;
    }

    public final e j() {
        return this.f42010c;
    }

    public final f k() {
        return this.f42009b;
    }

    public String toString() {
        return "Options(context=" + this.f42008a + ", size=" + this.f42009b + ", scale=" + this.f42010c + ", precision=" + this.f42011d + ", diskCacheKey=" + this.f42012e + ", fileSystem=" + this.f42013f + ", memoryCachePolicy=" + this.f42014g + ", diskCachePolicy=" + this.f42015h + ", networkCachePolicy=" + this.f42016i + ", extras=" + this.f42017j + ')';
    }
}

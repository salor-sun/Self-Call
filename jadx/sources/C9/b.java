package C9;

import D3.h;
import F3.v;
import R3.e;
import android.content.Context;
import android.graphics.Picture;
import android.graphics.RectF;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p019b4.g;
import p019b4.l;
import p026bb.n;
import p305v9.C3056d;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2574a;

    public b(Context context) {
        n.g(context, "context");
        this.f2574a = context;
    }

    @Override // R3.e
    public v a(v vVar, h hVar) {
        n.g(vVar, "toTranscode");
        n.g(hVar, "options");
        Object obj = vVar.get();
        n.f(obj, "get(...)");
        g gVar = (g) obj;
        RectF rectFG = gVar.g();
        int iHeight = IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
        int iWidth = rectFG != null ? (int) rectFG.width() : 512;
        RectF rectFG2 = gVar.g();
        if (rectFG2 != null) {
            iHeight = (int) rectFG2.height();
        }
        Integer num = (Integer) hVar.c(C3056d.f44639a.a());
        if (num != null) {
            l.b(gVar, num.intValue());
        }
        Picture pictureP = gVar.p();
        n.f(pictureP, "renderToPicture(...)");
        return new L3.g(new c(pictureP, iWidth, iHeight));
    }
}

package U4;

import android.graphics.PointF;
import android.graphics.Rect;
import android.net.Uri;
import java.util.Map;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17368a = new b();

    private b() {
    }

    public static final V4.b.a a(Map map, Map map2, Map map3, Map map4, Rect rect, String str, PointF pointF, Map map5, Object obj, boolean z10, Uri uri) {
        n.g(map, "componentAttribution");
        n.g(map2, "shortcutAttribution");
        V4.b.a aVar = new V4.b.a();
        if (rect != null) {
            aVar.f17707h = rect.width();
            aVar.f17708i = rect.height();
        }
        aVar.f17709j = str;
        if (pointF != null) {
            aVar.f17710k = Float.valueOf(pointF.x);
            aVar.f17711l = Float.valueOf(pointF.y);
        }
        aVar.f17705f = obj;
        aVar.f17712m = z10;
        aVar.f17706g = uri;
        aVar.f17702c = map3;
        aVar.f17703d = map5;
        aVar.f17701b = map2;
        aVar.f17700a = map;
        aVar.f17704e = map4;
        return aVar;
    }
}

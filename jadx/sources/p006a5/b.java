package p006a5;

import Na.AbstractC1199u;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f19922a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f19923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f19924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f19925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f19926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f19927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f19928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f19929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f19930i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f19931j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f19932k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f19933l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f19934m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f19935n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f19936o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final List f19937p;

    static {
        c cVar = new c("JPEG", "jpeg");
        f19923b = cVar;
        c cVar2 = new c("PNG", "png");
        f19924c = cVar2;
        c cVar3 = new c("GIF", "gif");
        f19925d = cVar3;
        c cVar4 = new c("BMP", "bmp");
        f19926e = cVar4;
        c cVar5 = new c("ICO", "ico");
        f19927f = cVar5;
        c cVar6 = new c("WEBP_SIMPLE", "webp");
        f19928g = cVar6;
        c cVar7 = new c("WEBP_LOSSLESS", "webp");
        f19929h = cVar7;
        c cVar8 = new c("WEBP_EXTENDED", "webp");
        f19930i = cVar8;
        c cVar9 = new c("WEBP_EXTENDED_WITH_ALPHA", "webp");
        f19931j = cVar9;
        c cVar10 = new c("WEBP_ANIMATED", "webp");
        f19932k = cVar10;
        c cVar11 = new c("HEIF", "heif");
        f19933l = cVar11;
        f19934m = new c("DNG", "dng");
        c cVar12 = new c("BINARY_XML", "xml");
        f19935n = cVar12;
        c cVar13 = new c("AVIF", "avif");
        f19936o = cVar13;
        f19937p = AbstractC1199u.o(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, cVar13);
    }

    private b() {
    }

    public static final boolean a(c cVar) {
        n.g(cVar, "imageFormat");
        return cVar == f19928g || cVar == f19929h || cVar == f19930i || cVar == f19931j;
    }

    public static final boolean b(c cVar) {
        n.g(cVar, "imageFormat");
        return a(cVar) || cVar == f19932k;
    }
}

package p308vc;

import java.nio.charset.Charset;
import p026bb.n;

/* JADX INFO: renamed from: vc.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3086d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3086d f44782a = new C3086d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f44783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f44784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f44785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f44786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f44787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Charset f44788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile Charset f44789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile Charset f44790i;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        n.f(charsetForName, "forName(...)");
        f44783b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        n.f(charsetForName2, "forName(...)");
        f44784c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        n.f(charsetForName3, "forName(...)");
        f44785d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        n.f(charsetForName4, "forName(...)");
        f44786e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        n.f(charsetForName5, "forName(...)");
        f44787f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        n.f(charsetForName6, "forName(...)");
        f44788g = charsetForName6;
    }

    private C3086d() {
    }

    public final Charset a() {
        Charset charset = f44790i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        n.f(charsetForName, "forName(...)");
        f44790i = charsetForName;
        return charsetForName;
    }

    public final Charset b() {
        Charset charset = f44789h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        n.f(charsetForName, "forName(...)");
        f44789h = charsetForName;
        return charsetForName;
    }
}

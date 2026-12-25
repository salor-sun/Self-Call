package com.facebook.react.views.text.frescosupport;

import A6.p;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.C2113m0;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends p358z6.a {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final C0417a f30692I = new C0417a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final C4.b f30693A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Object f30694B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Uri f30695C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private ReadableMap f30696D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f30697E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private String f30698F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private float f30699G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f30700H;

    /* JADX INFO: renamed from: com.facebook.react.views.text.frescosupport.a$a, reason: collision with other inner class name */
    public static final class C0417a {
        public /* synthetic */ C0417a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Uri a(Context context, String str) {
            n.g(context, "context");
            if (str == null || str.length() == 0) {
                return null;
            }
            Locale locale = Locale.getDefault();
            n.f(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            n.f(lowerCase, "toLowerCase(...)");
            return new Uri.Builder().scheme("res").path(String.valueOf(context.getResources().getIdentifier(q.H(lowerCase, "-", "_", false, 4, null), "drawable", context.getPackageName()))).build();
        }

        private C0417a() {
        }
    }

    static {
        G5.b.a("FrescoBasedReactTextInlineImageShadowNode", G5.a.ERROR);
    }

    public a(C4.b bVar, Object obj) {
        n.g(bVar, "draweeControllerBuilder");
        this.f30693A = bVar;
        this.f30694B = obj;
        this.f30697E = Float.NaN;
        this.f30699G = Float.NaN;
    }

    public final Uri A1() {
        return this.f30695C;
    }

    @Override // com.facebook.react.uimanager.Y, com.facebook.react.uimanager.X
    public boolean Q() {
        return true;
    }

    @p162l6.a(name = "headers")
    public final void setHeaders(ReadableMap readableMap) {
        this.f30696D = readableMap;
    }

    @Override // com.facebook.react.uimanager.C2129y
    public void setHeight(Dynamic dynamic) {
        n.g(dynamic, "newHeight");
        if (dynamic.getType() == ReadableType.Number) {
            this.f30699G = (float) dynamic.asDouble();
        } else {
            p146k4.a.I("ReactNative", "Inline images must not have percentage based height");
            this.f30699G = Float.NaN;
        }
    }

    @p162l6.a(name = "resizeMode")
    public final void setResizeMode(String str) {
        this.f30698F = str;
    }

    @p162l6.a(name = "src")
    public final void setSource(ReadableArray readableArray) {
        String string;
        Uri uriA = null;
        if (readableArray == null || readableArray.size() == 0 || readableArray.getType(0) != ReadableType.Map) {
            string = null;
        } else {
            ReadableMap map = readableArray.getMap(0);
            if (map == null) {
                throw new IllegalStateException("Required value was null.");
            }
            string = map.getString("uri");
        }
        if (string != null) {
            try {
                Uri uri = Uri.parse(string);
                try {
                    if (uri.getScheme() != null) {
                        uriA = uri;
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
            if (uriA == null) {
                C0417a c0417a = f30692I;
                C2113m0 c2113m0T = T();
                n.f(c2113m0T, "getThemedContext(...)");
                uriA = c0417a.a(c2113m0T, string);
            }
        }
        if (!n.c(uriA, this.f30695C)) {
            y0();
        }
        this.f30695C = uriA;
    }

    @p162l6.a(customType = "Color", name = "tintColor")
    public final void setTintColor(int i10) {
        this.f30700H = i10;
    }

    @Override // com.facebook.react.uimanager.C2129y
    public void setWidth(Dynamic dynamic) {
        n.g(dynamic, "newWidth");
        if (dynamic.getType() == ReadableType.Number) {
            this.f30697E = (float) dynamic.asDouble();
        } else {
            p146k4.a.I("ReactNative", "Inline images must not have percentage based width");
            this.f30697E = Float.NaN;
        }
    }

    @Override // p358z6.a
    public p w1() {
        Resources resources = T().getResources();
        int iCeil = (int) Math.ceil(this.f30697E);
        int iCeil2 = (int) Math.ceil(this.f30699G);
        n.d(resources);
        return new b(resources, iCeil2, iCeil, this.f30700H, A1(), z1(), y1(), x1(), this.f30698F);
    }

    public final Object x1() {
        return this.f30694B;
    }

    public final C4.b y1() {
        return this.f30693A;
    }

    public final ReadableMap z1() {
        return this.f30696D;
    }
}

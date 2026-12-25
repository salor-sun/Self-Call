package com.facebook.react.views.text;

import android.graphics.Color;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C2125u;
import com.facebook.react.uimanager.C2129y;
import com.facebook.react.uimanager.G;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.L;
import com.facebook.react.uimanager.X;
import com.facebook.react.uimanager.Y;
import com.facebook.yoga.YogaValue;
import com.facebook.yoga.w;
import com.swmansion.reanimated.BuildConfig;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends C2129y {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    protected o f30662A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected s f30663B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    protected boolean f30664C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    protected int f30665D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    protected boolean f30666E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    protected int f30667F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    protected L.d f30668G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    protected L.e f30669H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    protected int f30670I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    protected int f30671J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    protected int f30672K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    protected int f30673L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    protected int f30674M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    protected float f30675N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    protected float f30676O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    protected float f30677P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    protected int f30678Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    protected boolean f30679R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    protected boolean f30680S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    protected boolean f30681T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    protected boolean f30682U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    protected float f30683V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    protected int f30684W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    protected int f30685X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    protected String f30686Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    protected String f30687Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    protected boolean f30688a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    protected Map f30689b0;

    public d() {
        this(null);
    }

    private static void w1(d dVar, SpannableStringBuilder spannableStringBuilder, List list, s sVar, boolean z10, Map map, int i10) {
        float fE0;
        float fH;
        s sVarA = sVar != null ? sVar.a(dVar.f30663B) : dVar.f30663B;
        int iC = dVar.c();
        for (int i11 = 0; i11 < iC; i11++) {
            Y yB = dVar.b(i11);
            if (yB instanceof e) {
                String strV1 = ((e) yB).v1();
                if (strV1 != null) {
                    spannableStringBuilder.append((CharSequence) u.f(strV1, sVarA.f30791f));
                }
            } else if (yB instanceof d) {
                w1((d) yB, spannableStringBuilder, list, sVarA, z10, map, spannableStringBuilder.length());
            } else if (yB instanceof p358z6.a) {
                spannableStringBuilder.append("0");
                list.add(new A6.n(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), ((p358z6.a) yB).w1()));
            } else {
                if (!z10) {
                    throw new C2125u("Unexpected view type nested under a <Text> or <TextInput> node: " + yB.getClass());
                }
                int iN = yB.N();
                YogaValue yogaValueS = yB.s();
                YogaValue yogaValueL = yB.L();
                w wVar = yogaValueS.f31110b;
                w wVar2 = w.POINT;
                if (wVar == wVar2 && yogaValueL.f31110b == wVar2) {
                    fE0 = yogaValueS.f31109a;
                    fH = yogaValueL.f31109a;
                } else {
                    yB.P();
                    fE0 = yB.e0();
                    fH = yB.h();
                }
                spannableStringBuilder.append("0");
                list.add(new A6.n(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), new A6.q(iN, (int) fE0, (int) fH)));
                ((Map) A5.a.c(map)).put(Integer.valueOf(iN), yB);
            }
            yB.d();
        }
        int length = spannableStringBuilder.length();
        if (length >= i10) {
            if (dVar.f30664C) {
                list.add(new A6.n(i10, length, new A6.g(dVar.f30665D)));
            }
            if (dVar.f30666E) {
                list.add(new A6.n(i10, length, new A6.e(dVar.f30667F)));
            }
            L.e eVar = dVar.f30669H;
            if (eVar == null ? dVar.f30668G == L.d.LINK : eVar == L.e.LINK) {
                list.add(new A6.n(i10, length, new A6.f(dVar.N())));
            }
            float fD = sVarA.d();
            if (!Float.isNaN(fD) && (sVar == null || sVar.d() != fD)) {
                list.add(new A6.n(i10, length, new A6.a(fD)));
            }
            int iC2 = sVarA.c();
            if (sVar == null || sVar.c() != iC2) {
                list.add(new A6.n(i10, length, new A6.d(iC2)));
            }
            if (dVar.f30684W != -1 || dVar.f30685X != -1 || dVar.f30686Y != null) {
                list.add(new A6.n(i10, length, new A6.c(dVar.f30684W, dVar.f30685X, dVar.f30687Z, dVar.f30686Y, dVar.T().getAssets())));
            }
            if (dVar.f30679R) {
                list.add(new A6.n(i10, length, new A6.m()));
            }
            if (dVar.f30680S) {
                list.add(new A6.n(i10, length, new A6.j()));
            }
            if ((dVar.f30675N != 0.0f || dVar.f30676O != 0.0f || dVar.f30677P != 0.0f) && Color.alpha(dVar.f30678Q) != 0) {
                list.add(new A6.n(i10, length, new A6.o(dVar.f30675N, dVar.f30676O, dVar.f30677P, dVar.f30678Q)));
            }
            float fE = sVarA.e();
            if (!Float.isNaN(fE) && (sVar == null || sVar.e() != fE)) {
                list.add(new A6.n(i10, length, new A6.b(fE)));
            }
            list.add(new A6.n(i10, length, new A6.k(dVar.N())));
        }
    }

    @p162l6.a(name = "accessibilityRole")
    public void setAccessibilityRole(String str) {
        if (Q()) {
            this.f30668G = L.d.g(str);
            y0();
        }
    }

    @p162l6.a(name = "adjustsFontSizeToFit")
    public void setAdjustFontSizeToFit(boolean z10) {
        if (z10 != this.f30682U) {
            this.f30682U = z10;
            y0();
        }
    }

    @p162l6.a(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "allowFontScaling")
    public void setAllowFontScaling(boolean z10) {
        if (z10 != this.f30663B.b()) {
            this.f30663B.h(z10);
            y0();
        }
    }

    @p162l6.a(customType = "Color", name = "backgroundColor")
    public void setBackgroundColor(Integer num) {
        if (Q()) {
            if (num != null) {
                this.f30666E = true;
                this.f30667F = num.intValue();
            }
            y0();
        }
    }

    @p162l6.a(customType = "Color", name = "color")
    public void setColor(Integer num) {
        if (num != null) {
            this.f30664C = true;
            this.f30665D = num.intValue();
        }
        y0();
    }

    @p162l6.a(name = "fontFamily")
    public void setFontFamily(String str) {
        this.f30686Y = str;
        y0();
    }

    @p162l6.a(defaultFloat = Float.NaN, name = "fontSize")
    public void setFontSize(float f10) {
        this.f30663B.i(f10);
        y0();
    }

    @p162l6.a(name = "fontStyle")
    public void setFontStyle(String str) {
        int iB = p.b(str);
        if (iB != this.f30684W) {
            this.f30684W = iB;
            y0();
        }
    }

    @p162l6.a(name = "fontVariant")
    public void setFontVariant(ReadableArray readableArray) {
        String strC = p.c(readableArray);
        if (TextUtils.equals(strC, this.f30687Z)) {
            return;
        }
        this.f30687Z = strC;
        y0();
    }

    @p162l6.a(name = "fontWeight")
    public void setFontWeight(String str) {
        int iD = p.d(str);
        if (iD != this.f30685X) {
            this.f30685X = iD;
            y0();
        }
    }

    @p162l6.a(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "includeFontPadding")
    public void setIncludeFontPadding(boolean z10) {
        this.f30681T = z10;
    }

    @p162l6.a(defaultFloat = 0.0f, name = "letterSpacing")
    public void setLetterSpacing(float f10) {
        this.f30663B.k(f10);
        y0();
    }

    @p162l6.a(defaultFloat = Float.NaN, name = "lineHeight")
    public void setLineHeight(float f10) {
        this.f30663B.l(f10);
        y0();
    }

    @p162l6.a(defaultFloat = Float.NaN, name = "maxFontSizeMultiplier")
    public void setMaxFontSizeMultiplier(float f10) {
        if (f10 != this.f30663B.g()) {
            this.f30663B.m(f10);
            y0();
        }
    }

    @p162l6.a(name = "minimumFontScale")
    public void setMinimumFontScale(float f10) {
        if (f10 != this.f30683V) {
            this.f30683V = f10;
            y0();
        }
    }

    @p162l6.a(defaultInt = -1, name = "numberOfLines")
    public void setNumberOfLines(int i10) {
        if (i10 == 0) {
            i10 = -1;
        }
        this.f30670I = i10;
        y0();
    }

    @p162l6.a(name = "role")
    public void setRole(String str) {
        if (Q()) {
            this.f30669H = L.e.f(str);
            y0();
        }
    }

    @p162l6.a(name = "textAlign")
    public void setTextAlign(String str) {
        if ("justify".equals(str)) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f30674M = 1;
            }
            this.f30671J = 3;
        } else {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f30674M = 0;
            }
            if (str == null || "auto".equals(str)) {
                this.f30671J = 0;
            } else if ("left".equals(str)) {
                this.f30671J = 3;
            } else if ("right".equals(str)) {
                this.f30671J = 5;
            } else if ("center".equals(str)) {
                this.f30671J = 1;
            } else {
                p146k4.a.I("ReactNative", "Invalid textAlign: " + str);
                this.f30671J = 0;
            }
        }
        y0();
    }

    @p162l6.a(name = "textBreakStrategy")
    public void setTextBreakStrategy(String str) {
        if (str == null || "highQuality".equals(str)) {
            this.f30672K = 1;
        } else if ("simple".equals(str)) {
            this.f30672K = 0;
        } else if ("balanced".equals(str)) {
            this.f30672K = 2;
        } else {
            p146k4.a.I("ReactNative", "Invalid textBreakStrategy: " + str);
            this.f30672K = 1;
        }
        y0();
    }

    @p162l6.a(name = "textDecorationLine")
    public void setTextDecorationLine(String str) {
        this.f30679R = false;
        this.f30680S = false;
        if (str != null) {
            for (String str2 : str.split(" ")) {
                if ("underline".equals(str2)) {
                    this.f30679R = true;
                } else if ("line-through".equals(str2)) {
                    this.f30680S = true;
                }
            }
        }
        y0();
    }

    @p162l6.a(customType = "Color", defaultInt = 1426063360, name = "textShadowColor")
    public void setTextShadowColor(int i10) {
        if (i10 != this.f30678Q) {
            this.f30678Q = i10;
            y0();
        }
    }

    @p162l6.a(name = "textShadowOffset")
    public void setTextShadowOffset(ReadableMap readableMap) {
        this.f30675N = 0.0f;
        this.f30676O = 0.0f;
        if (readableMap != null) {
            if (readableMap.hasKey(Snapshot.WIDTH) && !readableMap.isNull(Snapshot.WIDTH)) {
                this.f30675N = J.h(readableMap.getDouble(Snapshot.WIDTH));
            }
            if (readableMap.hasKey(Snapshot.HEIGHT) && !readableMap.isNull(Snapshot.HEIGHT)) {
                this.f30676O = J.h(readableMap.getDouble(Snapshot.HEIGHT));
            }
        }
        y0();
    }

    @p162l6.a(defaultInt = 1, name = "textShadowRadius")
    public void setTextShadowRadius(float f10) {
        if (f10 != this.f30677P) {
            this.f30677P = f10;
            y0();
        }
    }

    @p162l6.a(name = "textTransform")
    public void setTextTransform(String str) {
        u uVar = u.UNSET;
        if (str != null) {
            if ("none".equals(str)) {
                uVar = u.NONE;
            } else if ("uppercase".equals(str)) {
                uVar = u.UPPERCASE;
            } else if ("lowercase".equals(str)) {
                uVar = u.LOWERCASE;
            } else if ("capitalize".equals(str)) {
                uVar = u.CAPITALIZE;
            } else {
                p146k4.a.I("ReactNative", "Invalid textTransform: " + str);
            }
        }
        this.f30663B.f30791f = uVar;
        y0();
    }

    protected Spannable x1(d dVar, String str, boolean z10, G g10) {
        int iB;
        A5.a.b((z10 && g10 == null) ? false : true, "nativeViewHierarchyOptimizer is required when inline views are supported");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        HashMap map = z10 ? new HashMap() : null;
        if (str != null) {
            spannableStringBuilder.append((CharSequence) u.f(str, dVar.f30663B.f30791f));
        }
        w1(dVar, spannableStringBuilder, arrayList, null, z10, map, 0);
        dVar.f30688a0 = false;
        dVar.f30689b0 = map;
        float f10 = Float.NaN;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            A6.n nVar = (A6.n) arrayList.get((arrayList.size() - i10) - 1);
            A6.i iVar = nVar.f175c;
            boolean z11 = iVar instanceof A6.p;
            if (z11 || (iVar instanceof A6.q)) {
                if (z11) {
                    iB = ((A6.p) iVar).b();
                    dVar.f30688a0 = true;
                } else {
                    A6.q qVar = (A6.q) iVar;
                    int iA = qVar.a();
                    X x10 = (X) ((Map) A5.a.c(map)).get(Integer.valueOf(qVar.b()));
                    A5.a.c(x10);
                    A5.a.c(g10);
                    g10.h(x10);
                    x10.x(dVar);
                    iB = iA;
                }
                if (Float.isNaN(f10) || iB > f10) {
                    f10 = iB;
                }
            }
            nVar.a(spannableStringBuilder, i10);
        }
        dVar.f30663B.j(f10);
        o oVar = this.f30662A;
        if (oVar != null) {
            oVar.onPostProcessSpannable(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    public d(o oVar) {
        this.f30664C = false;
        this.f30666E = false;
        this.f30668G = null;
        this.f30669H = null;
        this.f30670I = -1;
        this.f30671J = 0;
        this.f30672K = 1;
        this.f30673L = 0;
        this.f30674M = 0;
        this.f30675N = 0.0f;
        this.f30676O = 0.0f;
        this.f30677P = 0.0f;
        this.f30678Q = 1426063360;
        this.f30679R = false;
        this.f30680S = false;
        this.f30681T = true;
        this.f30682U = false;
        this.f30683V = 0.0f;
        this.f30684W = -1;
        this.f30685X = -1;
        this.f30686Y = null;
        this.f30687Z = null;
        this.f30688a0 = false;
        this.f30663B = new s();
        this.f30662A = oVar;
    }
}

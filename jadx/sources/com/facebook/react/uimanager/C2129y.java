package com.facebook.react.uimanager;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import com.swmansion.reanimated.layoutReanimation.Snapshot;

/* JADX INFO: renamed from: com.facebook.react.uimanager.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2129y extends Y {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final b f30343y = new b();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f30344z;

    /* JADX INFO: renamed from: com.facebook.react.uimanager.y$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30345a;

        static {
            int[] iArr = new int[com.facebook.yoga.w.values().length];
            f30345a = iArr;
            try {
                iArr[com.facebook.yoga.w.POINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30345a[com.facebook.yoga.w.UNDEFINED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30345a[com.facebook.yoga.w.AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30345a[com.facebook.yoga.w.PERCENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.y$b */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f30346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        com.facebook.yoga.w f30347b;

        void a(Dynamic dynamic) {
            if (dynamic.isNull()) {
                this.f30347b = com.facebook.yoga.w.UNDEFINED;
                this.f30346a = Float.NaN;
                return;
            }
            if (dynamic.getType() != ReadableType.String) {
                if (dynamic.getType() == ReadableType.Number) {
                    this.f30347b = com.facebook.yoga.w.POINT;
                    this.f30346a = J.h(dynamic.asDouble());
                    return;
                } else {
                    this.f30347b = com.facebook.yoga.w.UNDEFINED;
                    this.f30346a = Float.NaN;
                    return;
                }
            }
            String strAsString = dynamic.asString();
            if (strAsString.equals("auto")) {
                this.f30347b = com.facebook.yoga.w.AUTO;
                this.f30346a = Float.NaN;
            } else {
                if (strAsString.endsWith("%")) {
                    this.f30347b = com.facebook.yoga.w.PERCENT;
                    this.f30346a = Float.parseFloat(strAsString.substring(0, strAsString.length() - 1));
                    return;
                }
                p146k4.a.I("ReactNative", "Unknown value: " + strAsString);
                this.f30347b = com.facebook.yoga.w.UNDEFINED;
                this.f30346a = Float.NaN;
            }
        }

        private b() {
        }
    }

    static {
        G5.b.a("LayoutShadowNode", G5.a.ERROR);
    }

    private int v1(int i10) {
        if (com.facebook.react.modules.i18nmanager.a.f().d(T())) {
            if (i10 == 0) {
                return 4;
            }
            if (i10 == 2) {
                return 5;
            }
        }
        return i10;
    }

    @p162l6.a(name = "alignContent")
    public void setAlignContent(String str) {
        if (Q()) {
        }
        if (str == null) {
            D0(com.facebook.yoga.a.FLEX_START);
            return;
        }
        switch (str) {
            case "stretch":
                D0(com.facebook.yoga.a.STRETCH);
                break;
            case "baseline":
                D0(com.facebook.yoga.a.BASELINE);
                break;
            case "center":
                D0(com.facebook.yoga.a.CENTER);
                break;
            case "flex-start":
                D0(com.facebook.yoga.a.FLEX_START);
                break;
            case "auto":
                D0(com.facebook.yoga.a.AUTO);
                break;
            case "space-between":
                D0(com.facebook.yoga.a.SPACE_BETWEEN);
                break;
            case "flex-end":
                D0(com.facebook.yoga.a.FLEX_END);
                break;
            case "space-around":
                D0(com.facebook.yoga.a.SPACE_AROUND);
                break;
            case "space-evenly":
                D0(com.facebook.yoga.a.SPACE_EVENLY);
                break;
            default:
                p146k4.a.I("ReactNative", "invalid value for alignContent: " + str);
                D0(com.facebook.yoga.a.FLEX_START);
                break;
        }
    }

    @p162l6.a(name = "alignItems")
    public void setAlignItems(String str) {
        if (Q()) {
        }
        if (str == null) {
            E0(com.facebook.yoga.a.STRETCH);
            return;
        }
        switch (str) {
            case "stretch":
                E0(com.facebook.yoga.a.STRETCH);
                break;
            case "baseline":
                E0(com.facebook.yoga.a.BASELINE);
                break;
            case "center":
                E0(com.facebook.yoga.a.CENTER);
                break;
            case "flex-start":
                E0(com.facebook.yoga.a.FLEX_START);
                break;
            case "auto":
                E0(com.facebook.yoga.a.AUTO);
                break;
            case "space-between":
                E0(com.facebook.yoga.a.SPACE_BETWEEN);
                break;
            case "flex-end":
                E0(com.facebook.yoga.a.FLEX_END);
                break;
            case "space-around":
                E0(com.facebook.yoga.a.SPACE_AROUND);
                break;
            default:
                p146k4.a.I("ReactNative", "invalid value for alignItems: " + str);
                E0(com.facebook.yoga.a.STRETCH);
                break;
        }
    }

    @p162l6.a(name = "alignSelf")
    public void setAlignSelf(String str) {
        if (Q()) {
        }
        if (str == null) {
            F0(com.facebook.yoga.a.AUTO);
            return;
        }
        switch (str) {
            case "stretch":
                F0(com.facebook.yoga.a.STRETCH);
                break;
            case "baseline":
                F0(com.facebook.yoga.a.BASELINE);
                break;
            case "center":
                F0(com.facebook.yoga.a.CENTER);
                break;
            case "flex-start":
                F0(com.facebook.yoga.a.FLEX_START);
                break;
            case "auto":
                F0(com.facebook.yoga.a.AUTO);
                break;
            case "space-between":
                F0(com.facebook.yoga.a.SPACE_BETWEEN);
                break;
            case "flex-end":
                F0(com.facebook.yoga.a.FLEX_END);
                break;
            case "space-around":
                F0(com.facebook.yoga.a.SPACE_AROUND);
                break;
            default:
                p146k4.a.I("ReactNative", "invalid value for alignSelf: " + str);
                F0(com.facebook.yoga.a.AUTO);
                break;
        }
    }

    @p162l6.a(defaultFloat = Float.NaN, name = "aspectRatio")
    public void setAspectRatio(float f10) {
        g1(f10);
    }

    @p162l6.b(defaultFloat = Float.NaN, names = {"borderWidth", "borderStartWidth", "borderEndWidth", "borderTopWidth", "borderBottomWidth", "borderLeftWidth", "borderRightWidth"})
    public void setBorderWidths(int i10, float f10) {
        if (Q()) {
            return;
        }
        H0(v1(P0.f30125b[i10]), J.i(f10));
    }

    @p162l6.a(name = "collapsable")
    public void setCollapsable(boolean z10) {
        this.f30344z = z10;
    }

    @p162l6.a(name = "collapsableChildren")
    public void setCollapsableChildren(boolean z10) {
    }

    @p162l6.a(name = "columnGap")
    public void setColumnGap(Dynamic dynamic) {
        if (Q()) {
            return;
        }
        this.f30343y.a(dynamic);
        int i10 = a.f30345a[this.f30343y.f30347b.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            I0(this.f30343y.f30346a);
        } else if (i10 == 4) {
            J0(this.f30343y.f30346a);
        }
        dynamic.recycle();
    }

    @p162l6.a(name = "display")
    public void setDisplay(String str) {
        if (Q()) {
            return;
        }
        if (str == null) {
            L0(com.facebook.yoga.i.FLEX);
            return;
        }
        if (str.equals("flex")) {
            L0(com.facebook.yoga.i.FLEX);
            return;
        }
        if (str.equals("none")) {
            L0(com.facebook.yoga.i.NONE);
            return;
        }
        p146k4.a.I("ReactNative", "invalid value for display: " + str);
        L0(com.facebook.yoga.i.FLEX);
    }

    @Override // com.facebook.react.uimanager.Y
    @p162l6.a(defaultFloat = 0.0f, name = "flex")
    public void setFlex(float f10) {
        if (Q()) {
            return;
        }
        super.setFlex(f10);
    }

    @p162l6.a(name = "flexBasis")
    public void setFlexBasis(Dynamic dynamic) {
        if (Q()) {
            return;
        }
        this.f30343y.a(dynamic);
        int i10 = a.f30345a[this.f30343y.f30347b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            M0(this.f30343y.f30346a);
        } else if (i10 == 3) {
            N0();
        } else if (i10 == 4) {
            O0(this.f30343y.f30346a);
        }
        dynamic.recycle();
    }

    @p162l6.a(name = "flexDirection")
    public void setFlexDirection(String str) {
        if (Q()) {
        }
        if (str == null) {
            P0(com.facebook.yoga.l.COLUMN);
            return;
        }
        switch (str) {
            case "row-reverse":
                P0(com.facebook.yoga.l.ROW_REVERSE);
                break;
            case "column":
                P0(com.facebook.yoga.l.COLUMN);
                break;
            case "row":
                P0(com.facebook.yoga.l.ROW);
                break;
            case "column-reverse":
                P0(com.facebook.yoga.l.COLUMN_REVERSE);
                break;
            default:
                p146k4.a.I("ReactNative", "invalid value for flexDirection: " + str);
                P0(com.facebook.yoga.l.COLUMN);
                break;
        }
    }

    @Override // com.facebook.react.uimanager.Y
    @p162l6.a(defaultFloat = 0.0f, name = "flexGrow")
    public void setFlexGrow(float f10) {
        if (Q()) {
            return;
        }
        super.setFlexGrow(f10);
    }

    @Override // com.facebook.react.uimanager.Y
    @p162l6.a(defaultFloat = 0.0f, name = "flexShrink")
    public void setFlexShrink(float f10) {
        if (Q()) {
            return;
        }
        super.setFlexShrink(f10);
    }

    @p162l6.a(name = "flexWrap")
    public void setFlexWrap(String str) {
        if (Q()) {
        }
        if (str == null) {
            Q0(com.facebook.yoga.x.NO_WRAP);
            return;
        }
        switch (str) {
            case "nowrap":
                Q0(com.facebook.yoga.x.NO_WRAP);
                break;
            case "wrap-reverse":
                Q0(com.facebook.yoga.x.WRAP_REVERSE);
                break;
            case "wrap":
                Q0(com.facebook.yoga.x.WRAP);
                break;
            default:
                p146k4.a.I("ReactNative", "invalid value for flexWrap: " + str);
                Q0(com.facebook.yoga.x.NO_WRAP);
                break;
        }
    }

    @p162l6.a(name = "gap")
    public void setGap(Dynamic dynamic) {
        if (Q()) {
            return;
        }
        this.f30343y.a(dynamic);
        int i10 = a.f30345a[this.f30343y.f30347b.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            R0(this.f30343y.f30346a);
        } else if (i10 == 4) {
            S0(this.f30343y.f30346a);
        }
        dynamic.recycle();
    }

    @p162l6.a(name = Snapshot.HEIGHT)
    public void setHeight(Dynamic dynamic) {
        if (Q()) {
            return;
        }
        this.f30343y.a(dynamic);
        int i10 = a.f30345a[this.f30343y.f30347b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            e(this.f30343y.f30346a);
        } else if (i10 == 3) {
            h1();
        } else if (i10 == 4) {
            i1(this.f30343y.f30346a);
        }
        dynamic.recycle();
    }

    @p162l6.a(name = "inset")
    public void setInset(Dynamic dynamic) {
    }

    @p162l6.b(names = {"insetBlock", "insetBlockEnd", "insetBlockStart"})
    public void setInsetBlock(int i10, Dynamic dynamic) {
    }

    @p162l6.b(names = {"insetInline", "insetInlineEnd", "insetInlineStart"})
    public void setInsetInline(int i10, Dynamic dynamic) {
    }

    @p162l6.a(name = "justifyContent")
    public void setJustifyContent(String str) {
        if (Q()) {
        }
        if (str == null) {
            T0(com.facebook.yoga.n.FLEX_START);
            return;
        }
        switch (str) {
            case "center":
                T0(com.facebook.yoga.n.CENTER);
                break;
            case "flex-start":
                T0(com.facebook.yoga.n.FLEX_START);
                break;
            case "space-between":
                T0(com.facebook.yoga.n.SPACE_BETWEEN);
                break;
            case "flex-end":
                T0(com.facebook.yoga.n.FLEX_END);
                break;
            case "space-around":
                T0(com.facebook.yoga.n.SPACE_AROUND);
                break;
            case "space-evenly":
                T0(com.facebook.yoga.n.SPACE_EVENLY);
                break;
            default:
                p146k4.a.I("ReactNative", "invalid value for justifyContent: " + str);
                T0(com.facebook.yoga.n.FLEX_START);
                break;
        }
    }

    @p162l6.b(names = {"marginBlock", "marginBlockEnd", "marginBlockStart"})
    public void setMarginBlock(int i10, Dynamic dynamic) {
    }

    @p162l6.b(names = {"marginInline", "marginInlineEnd", "marginInlineStart"})
    public void setMarginInline(int i10, Dynamic dynamic) {
    }

    @p162l6.b(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i10, Dynamic dynamic) {
        if (Q()) {
            return;
        }
        int iV1 = v1(P0.f30126c[i10]);
        this.f30343y.a(dynamic);
        int i11 = a.f30345a[this.f30343y.f30347b.ordinal()];
        if (i11 == 1 || i11 == 2) {
            V0(iV1, this.f30343y.f30346a);
        } else if (i11 == 3) {
            W0(iV1);
        } else if (i11 == 4) {
            X0(iV1, this.f30343y.f30346a);
        }
        dynamic.recycle();
    }

    @p162l6.a(name = "maxHeight")
    public void setMaxHeight(Dynamic dynamic) {
        if (Q()) {
            return;
        }
        this.f30343y.a(dynamic);
        int i10 = a.f30345a[this.f30343y.f30347b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            j1(this.f30343y.f30346a);
        } else if (i10 == 4) {
            k1(this.f30343y.f30346a);
        }
        dynamic.recycle();
    }

    @p162l6.a(name = "maxWidth")
    public void setMaxWidth(Dynamic dynamic) {
        if (Q()) {
            return;
        }
        this.f30343y.a(dynamic);
        int i10 = a.f30345a[this.f30343y.f30347b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            l1(this.f30343y.f30346a);
        } else if (i10 == 4) {
            m1(this.f30343y.f30346a);
        }
        dynamic.recycle();
    }

    @p162l6.a(name = "minHeight")
    public void setMinHeight(Dynamic dynamic) {
        if (Q()) {
            return;
        }
        this.f30343y.a(dynamic);
        int i10 = a.f30345a[this.f30343y.f30347b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            n1(this.f30343y.f30346a);
        } else if (i10 == 4) {
            o1(this.f30343y.f30346a);
        }
        dynamic.recycle();
    }

    @p162l6.a(name = "minWidth")
    public void setMinWidth(Dynamic dynamic) {
        if (Q()) {
            return;
        }
        this.f30343y.a(dynamic);
        int i10 = a.f30345a[this.f30343y.f30347b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            p1(this.f30343y.f30346a);
        } else if (i10 == 4) {
            q1(this.f30343y.f30346a);
        }
        dynamic.recycle();
    }

    @p162l6.a(name = "overflow")
    public void setOverflow(String str) {
        if (Q()) {
        }
        if (str == null) {
            Z0(com.facebook.yoga.u.VISIBLE);
            return;
        }
        switch (str) {
            case "hidden":
                Z0(com.facebook.yoga.u.HIDDEN);
                break;
            case "scroll":
                Z0(com.facebook.yoga.u.SCROLL);
                break;
            case "visible":
                Z0(com.facebook.yoga.u.VISIBLE);
                break;
            default:
                p146k4.a.I("ReactNative", "invalid value for overflow: " + str);
                Z0(com.facebook.yoga.u.VISIBLE);
                break;
        }
    }

    @p162l6.b(names = {"paddingBlock", "paddingBlockEnd", "paddingBlockStart"})
    public void setPaddingBlock(int i10, Dynamic dynamic) {
    }

    @p162l6.b(names = {"paddingInline", "paddingInlineEnd", "paddingInlineStart"})
    public void setPaddingInline(int i10, Dynamic dynamic) {
    }

    @p162l6.b(names = {"padding", "paddingVertical", "paddingHorizontal", "paddingStart", "paddingEnd", "paddingTop", "paddingBottom", "paddingLeft", "paddingRight"})
    public void setPaddings(int i10, Dynamic dynamic) {
        if (Q()) {
            return;
        }
        int iV1 = v1(P0.f30126c[i10]);
        this.f30343y.a(dynamic);
        int i11 = a.f30345a[this.f30343y.f30347b.ordinal()];
        if (i11 == 1 || i11 == 2) {
            l(iV1, this.f30343y.f30346a);
        } else if (i11 == 4) {
            a1(iV1, this.f30343y.f30346a);
        }
        dynamic.recycle();
    }

    @p162l6.a(name = "position")
    public void setPosition(String str) {
        if (Q()) {
            return;
        }
        if (str == null) {
            d1(com.facebook.yoga.v.RELATIVE);
            return;
        }
        if (str.equals("relative")) {
            d1(com.facebook.yoga.v.RELATIVE);
            return;
        }
        if (str.equals("absolute")) {
            d1(com.facebook.yoga.v.ABSOLUTE);
            return;
        }
        p146k4.a.I("ReactNative", "invalid value for position: " + str);
        d1(com.facebook.yoga.v.RELATIVE);
    }

    @p162l6.b(names = {"start", "end", "left", "right", "top", "bottom"})
    public void setPositionValues(int i10, Dynamic dynamic) {
        if (Q()) {
            return;
        }
        int iV1 = v1(new int[]{4, 5, 0, 2, 1, 3}[i10]);
        this.f30343y.a(dynamic);
        int i11 = a.f30345a[this.f30343y.f30347b.ordinal()];
        if (i11 == 1 || i11 == 2) {
            b1(iV1, this.f30343y.f30346a);
        } else if (i11 == 4) {
            c1(iV1, this.f30343y.f30346a);
        }
        dynamic.recycle();
    }

    @p162l6.a(name = "rowGap")
    public void setRowGap(Dynamic dynamic) {
        if (Q()) {
            return;
        }
        this.f30343y.a(dynamic);
        int i10 = a.f30345a[this.f30343y.f30347b.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            e1(this.f30343y.f30346a);
        } else if (i10 == 4) {
            f1(this.f30343y.f30346a);
        }
        dynamic.recycle();
    }

    @Override // com.facebook.react.uimanager.Y
    @p162l6.a(name = "onLayout")
    public void setShouldNotifyOnLayout(boolean z10) {
        super.setShouldNotifyOnLayout(z10);
    }

    @p162l6.a(name = "onPointerEnter")
    public void setShouldNotifyPointerEnter(boolean z10) {
    }

    @p162l6.a(name = "onPointerLeave")
    public void setShouldNotifyPointerLeave(boolean z10) {
    }

    @p162l6.a(name = "onPointerMove")
    public void setShouldNotifyPointerMove(boolean z10) {
    }

    @p162l6.a(name = Snapshot.WIDTH)
    public void setWidth(Dynamic dynamic) {
        if (Q()) {
            return;
        }
        this.f30343y.a(dynamic);
        int i10 = a.f30345a[this.f30343y.f30347b.ordinal()];
        if (i10 == 1 || i10 == 2) {
            R(this.f30343y.f30346a);
        } else if (i10 == 3) {
            r1();
        } else if (i10 == 4) {
            s1(this.f30343y.f30346a);
        }
        dynamic.recycle();
    }
}

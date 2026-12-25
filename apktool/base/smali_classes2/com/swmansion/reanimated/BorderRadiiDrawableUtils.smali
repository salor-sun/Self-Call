.class public Lcom/swmansion/reanimated/BorderRadiiDrawableUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getBorderRadii(Landroid/view/View;)Lcom/swmansion/reanimated/ReactNativeUtils$BorderRadii;
    .locals 7

    .line 1
    new-instance v0, Lcom/swmansion/reanimated/ReactNativeUtils$BorderRadii;

    .line 2
    .line 3
    sget-object v1, Ls6/d;->q:Ls6/d;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {p0, v1, v2}, Lcom/swmansion/reanimated/BorderRadiiDrawableUtils;->getRadiusForCorner(Landroid/view/View;Ls6/d;F)F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    sget-object v2, Ls6/d;->r:Ls6/d;

    .line 11
    .line 12
    const/high16 v3, 0x7fc00000    # Float.NaN

    .line 13
    .line 14
    invoke-static {p0, v2, v3}, Lcom/swmansion/reanimated/BorderRadiiDrawableUtils;->getRadiusForCorner(Landroid/view/View;Ls6/d;F)F

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    sget-object v4, Ls6/d;->s:Ls6/d;

    .line 19
    .line 20
    invoke-static {p0, v4, v3}, Lcom/swmansion/reanimated/BorderRadiiDrawableUtils;->getRadiusForCorner(Landroid/view/View;Ls6/d;F)F

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    sget-object v5, Ls6/d;->u:Ls6/d;

    .line 25
    .line 26
    invoke-static {p0, v5, v3}, Lcom/swmansion/reanimated/BorderRadiiDrawableUtils;->getRadiusForCorner(Landroid/view/View;Ls6/d;F)F

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    sget-object v6, Ls6/d;->t:Ls6/d;

    .line 31
    .line 32
    invoke-static {p0, v6, v3}, Lcom/swmansion/reanimated/BorderRadiiDrawableUtils;->getRadiusForCorner(Landroid/view/View;Ls6/d;F)F

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    move v3, v4

    .line 37
    move v4, v5

    .line 38
    move v5, p0

    .line 39
    invoke-direct/range {v0 .. v5}, Lcom/swmansion/reanimated/ReactNativeUtils$BorderRadii;-><init>(FFFFF)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method

.method private static getRadiusForCorner(Landroid/view/View;Ls6/d;F)F
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/facebook/react/uimanager/a;->j(Landroid/view/View;Ls6/d;)Lcom/facebook/react/uimanager/A;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return p2

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    int-to-float p0, p0

    .line 21
    invoke-virtual {p1, p0}, Lcom/facebook/react/uimanager/A;->b(F)F

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

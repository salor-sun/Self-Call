.class final Lcom/facebook/react/views/modal/ReactModalHostView$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/views/modal/ReactModalHostView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/views/modal/ReactModalHostView$a;-><init>()V

    return-void
.end method

.method public static final synthetic a(Lcom/facebook/react/views/modal/ReactModalHostView$a;)J
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/views/modal/ReactModalHostView$a;->getScreenDisplayMetricsWithoutInsets()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static final synthetic b(Lcom/facebook/react/views/modal/ReactModalHostView$a;Lcom/facebook/react/bridge/ReactContext;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/views/modal/ReactModalHostView$a;->d(Lcom/facebook/react/bridge/ReactContext;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final c(FF)J
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    int-to-long v0, p1

    .line 6
    const/16 p1, 0x20

    .line 7
    .line 8
    shl-long/2addr v0, p1

    .line 9
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    int-to-long p1, p1

    .line 14
    or-long/2addr p1, v0

    .line 15
    return-wide p1
.end method

.method private final d(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/react/uimanager/e;->a:Lcom/facebook/react/uimanager/e;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lcom/facebook/react/uimanager/e;->d(Landroid/app/Activity;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Lcom/facebook/react/views/modal/ReactModalHostView;->c(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private final getScreenDisplayMetricsWithoutInsets()J
    .locals 4

    .line 1
    invoke-static {}, Lcom/facebook/react/uimanager/e;->c()Landroid/util/DisplayMetrics;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/facebook/react/uimanager/J;->a:Lcom/facebook/react/uimanager/J;

    .line 6
    .line 7
    iget v2, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 8
    .line 9
    int-to-float v2, v2

    .line 10
    invoke-virtual {v1, v2}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 15
    .line 16
    invoke-static {}, Lcom/facebook/react/views/modal/ReactModalHostView;->b()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    sub-int/2addr v0, v3

    .line 21
    int-to-float v0, v0

    .line 22
    invoke-virtual {v1, v0}, Lcom/facebook/react/uimanager/J;->e(F)F

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-direct {p0, v2, v0}, Lcom/facebook/react/views/modal/ReactModalHostView$a;->c(FF)J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    return-wide v0
.end method

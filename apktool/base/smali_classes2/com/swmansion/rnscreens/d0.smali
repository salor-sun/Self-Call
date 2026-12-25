.class public final Lcom/swmansion/rnscreens/d0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/swmansion/rnscreens/d0$a;
    }
.end annotation


# static fields
.field public static final a:Lcom/swmansion/rnscreens/d0;

.field private static b:Z

.field private static c:Z

.field private static d:Z

.field private static e:Ljava/lang/Integer;

.field private static f:Lcom/swmansion/rnscreens/d0$d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/swmansion/rnscreens/d0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/swmansion/rnscreens/d0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/swmansion/rnscreens/d0;->a:Lcom/swmansion/rnscreens/d0;

    .line 7
    .line 8
    new-instance v0, Lcom/swmansion/rnscreens/d0$d;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/swmansion/rnscreens/d0$d;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/swmansion/rnscreens/d0;->f:Lcom/swmansion/rnscreens/d0$d;

    .line 14
    .line 15
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/swmansion/rnscreens/d0;->u(Landroid/app/Activity;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic b(ZLandroidx/core/view/d1;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/swmansion/rnscreens/d0;->n(ZLandroidx/core/view/d1;)V

    return-void
.end method

.method public static synthetic c(Landroid/view/Window;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/swmansion/rnscreens/d0;->p(Landroid/view/Window;I)V

    return-void
.end method

.method public static final synthetic d()Lcom/swmansion/rnscreens/d0$d;
    .locals 1

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/d0;->f:Lcom/swmansion/rnscreens/d0$d;

    .line 2
    .line 3
    return-object v0
.end method

.method private final h(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Z
    .locals 2

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/d0$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    aget p2, v0, p2

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x1

    .line 11
    packed-switch p2, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    new-instance p1, LMa/n;

    .line 15
    .line 16
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :pswitch_0
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->l()Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    return v1

    .line 27
    :cond_0
    return v0

    .line 28
    :pswitch_1
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->m()Ljava/lang/Boolean;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    return v1

    .line 35
    :cond_1
    return v0

    .line 36
    :pswitch_2
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getNavigationBarColor()Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    return v1

    .line 43
    :cond_2
    return v0

    .line 44
    :pswitch_3
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->n()Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_3

    .line 49
    .line 50
    return v1

    .line 51
    :cond_3
    return v0

    .line 52
    :pswitch_4
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->o()Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_4

    .line 57
    .line 58
    return v1

    .line 59
    :cond_4
    return v0

    .line 60
    :pswitch_5
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->p()Ljava/lang/Boolean;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_5

    .line 65
    .line 66
    return v1

    .line 67
    :cond_5
    return v0

    .line 68
    :pswitch_6
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getStatusBarStyle()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz p1, :cond_6

    .line 73
    .line 74
    return v1

    .line 75
    :cond_6
    return v0

    .line 76
    :pswitch_7
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getStatusBarColor()Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-eqz p1, :cond_7

    .line 81
    .line 82
    return v1

    .line 83
    :cond_7
    return v0

    .line 84
    :pswitch_8
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getScreenOrientation()Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-eqz p1, :cond_8

    .line 89
    .line 90
    return v1

    .line 91
    :cond_8
    return v0

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final i(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getFragmentWrapper()Lcom/swmansion/rnscreens/A;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    invoke-interface {p1}, Lcom/swmansion/rnscreens/A;->i()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/swmansion/rnscreens/u;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/u;->getTopScreen()Lcom/swmansion/rnscreens/s;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v1, Lcom/swmansion/rnscreens/d0;->a:Lcom/swmansion/rnscreens/d0;

    .line 34
    .line 35
    invoke-direct {v1, v0, p2}, Lcom/swmansion/rnscreens/d0;->i(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    return-object v2

    .line 42
    :cond_1
    if-eqz v0, :cond_0

    .line 43
    .line 44
    invoke-direct {v1, v0, p2}, Lcom/swmansion/rnscreens/d0;->h(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_0

    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_2
    const/4 p1, 0x0

    .line 52
    return-object p1
.end method

.method private final j(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getContainer()Lcom/swmansion/rnscreens/u;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    if-eqz p1, :cond_1

    .line 6
    .line 7
    instance-of v0, p1, Lcom/swmansion/rnscreens/s;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    check-cast v0, Lcom/swmansion/rnscreens/s;

    .line 13
    .line 14
    invoke-direct {p0, v0, p2}, Lcom/swmansion/rnscreens/d0;->h(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    invoke-interface {p1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    return-object p1
.end method

.method private final k(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/swmansion/rnscreens/d0;->i(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/swmansion/rnscreens/d0;->h(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/swmansion/rnscreens/d0;->j(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method private final l(I)Z
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    int-to-double v1, v0

    .line 3
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 4
    .line 5
    .line 6
    move-result v3

    .line 7
    int-to-double v3, v3

    .line 8
    const-wide v5, 0x3fd322d0e5604189L    # 0.299

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    mul-double/2addr v3, v5

    .line 14
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    int-to-double v5, v5

    .line 19
    const-wide v7, 0x3fe2c8b439581062L    # 0.587

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    mul-double/2addr v5, v7

    .line 25
    add-double/2addr v3, v5

    .line 26
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    int-to-double v5, p1

    .line 31
    const-wide v7, 0x3fbd2f1a9fbe76c9L    # 0.114

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    mul-double/2addr v5, v7

    .line 37
    add-double/2addr v3, v5

    .line 38
    const/16 p1, 0xff

    .line 39
    .line 40
    int-to-double v5, p1

    .line 41
    div-double/2addr v3, v5

    .line 42
    sub-double/2addr v1, v3

    .line 43
    const-wide/high16 v3, 0x3fe0000000000000L    # 0.5

    .line 44
    .line 45
    cmpg-double p1, v1, v3

    .line 46
    .line 47
    if-gez p1, :cond_0

    .line 48
    .line 49
    return v0

    .line 50
    :cond_0
    const/4 p1, 0x0

    .line 51
    return p1
.end method

.method private static final n(ZLandroidx/core/view/d1;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-static {}, Landroidx/core/view/D0$n;->g()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-virtual {p1, p0}, Landroidx/core/view/d1;->a(I)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-static {}, Landroidx/core/view/D0$n;->g()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-virtual {p1, p0}, Landroidx/core/view/d1;->f(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private static final p(Landroid/view/Window;I)V
    .locals 2

    .line 1
    new-instance v0, Landroidx/core/view/d1;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, p0, v1}, Landroidx/core/view/d1;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lcom/swmansion/rnscreens/d0;->a:Lcom/swmansion/rnscreens/d0;

    .line 11
    .line 12
    invoke-direct {p0, p1}, Lcom/swmansion/rnscreens/d0;->l(I)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    invoke-virtual {v0, p0}, Landroidx/core/view/d1;->c(Z)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private static final u(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "getDecorView(...)"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    new-instance v1, Landroidx/core/view/d1;

    .line 19
    .line 20
    invoke-direct {v1, p0, v0}, Landroidx/core/view/d1;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    const-string p0, "dark"

    .line 24
    .line 25
    invoke-static {p1, p0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    invoke-virtual {v1, p0}, Landroidx/core/view/d1;->d(Z)V

    .line 30
    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final e()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/swmansion/rnscreens/d0;->d:Z

    .line 3
    .line 4
    return-void
.end method

.method public final f()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/swmansion/rnscreens/d0;->b:Z

    .line 3
    .line 4
    return-void
.end method

.method public final g()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    sput-boolean v0, Lcom/swmansion/rnscreens/d0;->c:Z

    .line 3
    .line 4
    return-void
.end method

.method public final m(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V
    .locals 2

    .line 1
    const-string v0, "screen"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_5

    .line 7
    .line 8
    if-nez p3, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    sget-object v0, Lcom/swmansion/rnscreens/d0;->e:Ljava/lang/Integer;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/view/Window;->getStatusBarColor()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lcom/swmansion/rnscreens/d0;->e:Ljava/lang/Integer;

    .line 28
    .line 29
    :cond_1
    sget-object v0, Lcom/swmansion/rnscreens/s$g;->r:Lcom/swmansion/rnscreens/s$g;

    .line 30
    .line 31
    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/d0;->k(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v1, Lcom/swmansion/rnscreens/s$g;->v:Lcom/swmansion/rnscreens/s$g;

    .line 36
    .line 37
    invoke-direct {p0, p1, v1}, Lcom/swmansion/rnscreens/d0;->k(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/s;->getStatusBarColor()Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-nez v0, :cond_3

    .line 48
    .line 49
    :cond_2
    sget-object v0, Lcom/swmansion/rnscreens/d0;->e:Ljava/lang/Integer;

    .line 50
    .line 51
    :cond_3
    if-eqz p1, :cond_4

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->n()Ljava/lang/Boolean;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-eqz p1, :cond_4

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    goto :goto_0

    .line 64
    :cond_4
    const/4 p1, 0x0

    .line 65
    :goto_0
    invoke-virtual {p3}, Lcom/facebook/react/bridge/ReactContext;->getExceptionHandler()Lcom/facebook/react/bridge/JSExceptionHandler;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    new-instance v1, Lcom/swmansion/rnscreens/d0$b;

    .line 70
    .line 71
    invoke-direct {v1, p2, v0, p1, p3}, Lcom/swmansion/rnscreens/d0$b;-><init>(Landroid/app/Activity;Ljava/lang/Integer;ZLcom/facebook/react/bridge/JSExceptionHandler;)V

    .line 72
    .line 73
    .line 74
    invoke-static {v1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 75
    .line 76
    .line 77
    :cond_5
    :goto_1
    return-void
.end method

.method public final o(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;)V
    .locals 2

    .line 1
    const-string v0, "screen"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    sget-object v0, Lcom/swmansion/rnscreens/s$g;->u:Lcom/swmansion/rnscreens/s$g;

    .line 10
    .line 11
    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/d0;->k(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->o()Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    :goto_0
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    new-instance v0, Landroidx/core/view/d1;

    .line 34
    .line 35
    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-direct {v0, p2, v1}, Landroidx/core/view/d1;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 40
    .line 41
    .line 42
    new-instance p2, Lcom/swmansion/rnscreens/a0;

    .line 43
    .line 44
    invoke-direct {p2, p1, v0}, Lcom/swmansion/rnscreens/a0;-><init>(ZLandroidx/core/view/d1;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p2}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final q(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;)V
    .locals 1

    .line 1
    const-string v0, "screen"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    sget-object v0, Lcom/swmansion/rnscreens/s$g;->w:Lcom/swmansion/rnscreens/s$g;

    .line 14
    .line 15
    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/d0;->k(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getNavigationBarColor()Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {p2}, Landroid/view/Window;->getNavigationBarColor()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    :goto_0
    new-instance v0, Lcom/swmansion/rnscreens/c0;

    .line 37
    .line 38
    invoke-direct {v0, p2, p1}, Lcom/swmansion/rnscreens/c0;-><init>(Landroid/view/Window;I)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, p1}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final r(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;)V
    .locals 1

    .line 1
    const-string v0, "screen"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    sget-object v0, Lcom/swmansion/rnscreens/s$g;->y:Lcom/swmansion/rnscreens/s$g;

    .line 14
    .line 15
    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/d0;->k(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->l()Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p1, 0x0

    .line 33
    :goto_0
    if-eqz p1, :cond_2

    .line 34
    .line 35
    new-instance p1, Landroidx/core/view/d1;

    .line 36
    .line 37
    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-direct {p1, p2, v0}, Landroidx/core/view/d1;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Landroidx/core/view/D0$n;->f()I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    invoke-virtual {p1, p2}, Landroidx/core/view/d1;->a(I)V

    .line 49
    .line 50
    .line 51
    const/4 p2, 0x2

    .line 52
    invoke-virtual {p1, p2}, Landroidx/core/view/d1;->e(I)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    new-instance p1, Landroidx/core/view/d1;

    .line 57
    .line 58
    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-direct {p1, p2, v0}, Landroidx/core/view/d1;-><init>(Landroid/view/Window;Landroid/view/View;)V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Landroidx/core/view/D0$n;->f()I

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    invoke-virtual {p1, p2}, Landroidx/core/view/d1;->f(I)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final s(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;)V
    .locals 1

    .line 1
    const-string v0, "screen"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    sget-object v0, LL8/b;->a:LL8/b;

    .line 9
    .line 10
    invoke-virtual {v0}, LL8/b;->a()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    sget-object v0, Lcom/swmansion/rnscreens/s$g;->x:Lcom/swmansion/rnscreens/s$g;

    .line 22
    .line 23
    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/d0;->k(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->m()Ljava/lang/Boolean;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    xor-int/lit8 p1, p1, 0x1

    .line 40
    .line 41
    invoke-static {p2, p1}, Landroidx/core/view/o0;->b(Landroid/view/Window;Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    :goto_0
    return-void
.end method

.method public final t(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;)V
    .locals 1

    .line 1
    const-string v0, "screen"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    sget-object v0, Lcom/swmansion/rnscreens/s$g;->q:Lcom/swmansion/rnscreens/s$g;

    .line 10
    .line 11
    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/d0;->k(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getScreenOrientation()Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, -0x1

    .line 29
    :goto_0
    invoke-virtual {p2, p1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final v(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    .line 1
    const-string v0, "screen"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_2

    .line 7
    .line 8
    if-eqz p3, :cond_2

    .line 9
    .line 10
    sget-object p3, Lcom/swmansion/rnscreens/s$g;->s:Lcom/swmansion/rnscreens/s$g;

    .line 11
    .line 12
    invoke-direct {p0, p1, p3}, Lcom/swmansion/rnscreens/d0;->k(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getStatusBarStyle()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-nez p1, :cond_1

    .line 23
    .line 24
    :cond_0
    const-string p1, "light"

    .line 25
    .line 26
    :cond_1
    new-instance p3, Lcom/swmansion/rnscreens/b0;

    .line 27
    .line 28
    invoke-direct {p3, p2, p1}, Lcom/swmansion/rnscreens/b0;-><init>(Landroid/app/Activity;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p3}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 32
    .line 33
    .line 34
    :cond_2
    return-void
.end method

.method public final w(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    .line 1
    const-string v0, "screen"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_2

    .line 7
    .line 8
    if-eqz p3, :cond_2

    .line 9
    .line 10
    sget-object v0, LL8/b;->a:LL8/b;

    .line 11
    .line 12
    invoke-virtual {v0}, LL8/b;->a()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    sget-object v0, Lcom/swmansion/rnscreens/s$g;->t:Lcom/swmansion/rnscreens/s$g;

    .line 20
    .line 21
    invoke-direct {p0, p1, v0}, Lcom/swmansion/rnscreens/d0;->k(Lcom/swmansion/rnscreens/s;Lcom/swmansion/rnscreens/s$g;)Lcom/swmansion/rnscreens/s;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->p()Ljava/lang/Boolean;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 p1, 0x0

    .line 39
    :goto_0
    invoke-virtual {p3}, Lcom/facebook/react/bridge/ReactContext;->getExceptionHandler()Lcom/facebook/react/bridge/JSExceptionHandler;

    .line 40
    .line 41
    .line 42
    move-result-object p3

    .line 43
    new-instance v0, Lcom/swmansion/rnscreens/d0$c;

    .line 44
    .line 45
    invoke-direct {v0, p2, p1, p3}, Lcom/swmansion/rnscreens/d0$c;-><init>(Landroid/app/Activity;ZLcom/facebook/react/bridge/JSExceptionHandler;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_1
    return-void
.end method

.method public final x(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    .line 1
    const-string v0, "screen"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-boolean v0, Lcom/swmansion/rnscreens/d0;->b:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/d0;->t(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    sget-boolean v0, Lcom/swmansion/rnscreens/d0;->c:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lcom/swmansion/rnscreens/d0;->m(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1, p2, p3}, Lcom/swmansion/rnscreens/d0;->v(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1, p2, p3}, Lcom/swmansion/rnscreens/d0;->w(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/d0;->o(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    sget-boolean p3, Lcom/swmansion/rnscreens/d0;->d:Z

    .line 30
    .line 31
    if-eqz p3, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/d0;->q(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/d0;->s(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, p1, p2}, Lcom/swmansion/rnscreens/d0;->r(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    return-void
.end method

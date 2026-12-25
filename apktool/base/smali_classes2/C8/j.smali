.class public final LC8/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/o;
.implements Landroidx/core/view/H;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC8/j$a;,
        LC8/j$b;,
        LC8/j$c;,
        LC8/j$d;
    }
.end annotation


# static fields
.field public static final x:LC8/j$a;


# instance fields
.field private final q:Lcom/swmansion/rnscreens/s;

.field private r:Z

.field private s:Lcom/swmansion/rnscreens/m;

.field private t:I

.field private u:I

.field private final v:LC8/j$c;

.field private final w:LC8/j$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC8/j$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LC8/j$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LC8/j;->x:LC8/j$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/swmansion/rnscreens/s;)V
    .locals 3

    .line 1
    const-string v0, "screen"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 10
    .line 11
    sget-object v0, Lcom/swmansion/rnscreens/l;->a:Lcom/swmansion/rnscreens/l;

    .line 12
    .line 13
    iput-object v0, p0, LC8/j;->s:Lcom/swmansion/rnscreens/m;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getSheetInitialDetentIndex()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, LC8/j;->t:I

    .line 20
    .line 21
    sget-object v0, LC8/k;->a:LC8/k;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getSheetInitialDetentIndex()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-virtual {v0, v1, v2}, LC8/k;->c(II)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iput v0, p0, LC8/j;->u:I

    .line 40
    .line 41
    new-instance v0, LC8/j$c;

    .line 42
    .line 43
    invoke-direct {v0, p0}, LC8/j$c;-><init>(LC8/j;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, LC8/j;->v:LC8/j$c;

    .line 47
    .line 48
    new-instance v1, LC8/j$b;

    .line 49
    .line 50
    invoke-direct {v1, p0}, LC8/j$b;-><init>(LC8/j;)V

    .line 51
    .line 52
    .line 53
    iput-object v1, p0, LC8/j;->w:LC8/j$b;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getFragment()Landroidx/fragment/app/i;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/s;->getFragment()Landroidx/fragment/app/i;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Landroidx/fragment/app/i;->y()Landroidx/lifecycle/k;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1, p0}, Landroidx/lifecycle/k;->a(Landroidx/lifecycle/q;)V

    .line 70
    .line 71
    .line 72
    invoke-direct {p0}, LC8/j;->g()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-eqz p1, :cond_0

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Y(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 83
    .line 84
    const-string v0, "[RNScreens] Sheet delegate accepts screen with initialized sheet behaviour only."

    .line 85
    .line 86
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p1
.end method

.method public static final synthetic b(LC8/j;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LC8/j;->m(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LC8/j;Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Lcom/swmansion/rnscreens/m;IILjava/lang/Object;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p2, Lcom/swmansion/rnscreens/l;->a:Lcom/swmansion/rnscreens/l;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    iget p3, p0, LC8/j;->t:I

    .line 12
    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, LC8/j;->c(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Lcom/swmansion/rnscreens/m;I)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private final g()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/s;->getSheetBehavior()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final h()Lcom/swmansion/rnscreens/T;
    .locals 2

    .line 1
    iget-object v0, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/s;->getFragment()Landroidx/fragment/app/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragment"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Lcom/swmansion/rnscreens/T;

    .line 13
    .line 14
    return-object v0
.end method

.method private final i()V
    .locals 1

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/j;->q:Lcom/swmansion/rnscreens/j;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/swmansion/rnscreens/j;->g(Landroidx/core/view/H;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final k()V
    .locals 1

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/j;->q:Lcom/swmansion/rnscreens/j;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/swmansion/rnscreens/j;->b(Landroidx/core/view/H;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final l()V
    .locals 2

    .line 1
    sget-object v0, Lcom/swmansion/rnscreens/j;->q:Lcom/swmansion/rnscreens/j;

    .line 2
    .line 3
    invoke-direct {p0}, LC8/j;->n()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/swmansion/rnscreens/j;->e(Landroid/view/View;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final m(I)V
    .locals 3

    .line 1
    sget-object v0, LC8/k;->a:LC8/k;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LC8/k;->b(I)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iput p1, p0, LC8/j;->u:I

    .line 10
    .line 11
    iget-object v2, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0, p1, v2}, LC8/k;->a(II)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iput v0, p0, LC8/j;->t:I

    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 28
    .line 29
    iget v2, p0, LC8/j;->t:I

    .line 30
    .line 31
    invoke-virtual {v0, v2, v1}, Lcom/swmansion/rnscreens/s;->v(IZ)V

    .line 32
    .line 33
    .line 34
    invoke-direct {p0, p1}, LC8/j;->o(I)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    invoke-direct {p0}, LC8/j;->h()Lcom/swmansion/rnscreens/T;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/T;->v2()V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method

.method private final n()Landroid/view/View;
    .locals 2

    .line 1
    iget-object v0, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/s;->getReactContext()Lcom/facebook/react/uimanager/m0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/facebook/react/uimanager/m0;->getCurrentActivity()Landroid/app/Activity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "getDecorView(...)"

    .line 22
    .line 23
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string v1, "[RNScreens] Attempt to access activity on detached context"

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0
.end method

.method private final o(I)Z
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    return p1

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    return p1
.end method

.method private final p()Ljava/lang/Integer;
    .locals 4

    .line 1
    iget-object v0, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/s;->getContainer()Lcom/swmansion/rnscreens/u;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    iget-object v0, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/s;->getReactContext()Lcom/facebook/react/uimanager/m0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    iget v0, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 37
    .line 38
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    return-object v0

    .line 43
    :cond_1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 44
    .line 45
    const/16 v2, 0x1e

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    if-lt v1, v2, :cond_3

    .line 49
    .line 50
    const-string v1, "window"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    instance-of v1, v0, Landroid/view/WindowManager;

    .line 57
    .line 58
    if-eqz v1, :cond_2

    .line 59
    .line 60
    check-cast v0, Landroid/view/WindowManager;

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    move-object v0, v3

    .line 64
    :goto_0
    if-eqz v0, :cond_3

    .line 65
    .line 66
    invoke-static {v0}, LC8/h;->a(Landroid/view/WindowManager;)Landroid/view/WindowMetrics;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    invoke-static {v0}, LC8/i;->a(Landroid/view/WindowMetrics;)Landroid/graphics/Rect;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    return-object v0

    .line 87
    :cond_3
    return-object v3
.end method


# virtual methods
.method public a(Landroid/view/View;Landroidx/core/view/D0;)Landroidx/core/view/D0;
    .locals 9

    .line 1
    const-string v1, "v"

    .line 2
    .line 3
    invoke-static {p1, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "insets"

    .line 7
    .line 8
    invoke-static {p2, v1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Landroidx/core/view/D0$n;->c()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p2, v1}, Landroidx/core/view/D0;->q(I)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-static {}, Landroidx/core/view/D0$n;->c()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {p2, v2}, Landroidx/core/view/D0;->f(I)LX0/b;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const-string v6, "getInsets(...)"

    .line 28
    .line 29
    invoke-static {v2, v6}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v7, "build(...)"

    .line 33
    .line 34
    const/4 v8, 0x0

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    iput-boolean v1, p0, LC8/j;->r:Z

    .line 39
    .line 40
    new-instance v1, Lcom/swmansion/rnscreens/n;

    .line 41
    .line 42
    iget v2, v2, LX0/b;->d:I

    .line 43
    .line 44
    invoke-direct {v1, v2}, Lcom/swmansion/rnscreens/n;-><init>(I)V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, LC8/j;->s:Lcom/swmansion/rnscreens/m;

    .line 48
    .line 49
    invoke-direct {p0}, LC8/j;->g()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-eqz v1, :cond_0

    .line 54
    .line 55
    iget-object v2, p0, LC8/j;->s:Lcom/swmansion/rnscreens/m;

    .line 56
    .line 57
    const/4 v4, 0x4

    .line 58
    const/4 v5, 0x0

    .line 59
    const/4 v3, 0x0

    .line 60
    move-object v0, p0

    .line 61
    invoke-static/range {v0 .. v5}, LC8/j;->d(LC8/j;Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Lcom/swmansion/rnscreens/m;IILjava/lang/Object;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 62
    .line 63
    .line 64
    :cond_0
    invoke-static {}, Landroidx/core/view/D0$n;->f()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {p2, v1}, Landroidx/core/view/D0;->f(I)LX0/b;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-static {v1, v6}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    new-instance v2, Landroidx/core/view/D0$a;

    .line 76
    .line 77
    invoke-direct {v2, p2}, Landroidx/core/view/D0$a;-><init>(Landroidx/core/view/D0;)V

    .line 78
    .line 79
    .line 80
    invoke-static {}, Landroidx/core/view/D0$n;->f()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    iget v4, v1, LX0/b;->a:I

    .line 85
    .line 86
    iget v5, v1, LX0/b;->b:I

    .line 87
    .line 88
    iget v1, v1, LX0/b;->c:I

    .line 89
    .line 90
    invoke-static {v4, v5, v1, v8}, LX0/b;->c(IIII)LX0/b;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v2, v3, v1}, Landroidx/core/view/D0$a;->b(ILX0/b;)Landroidx/core/view/D0$a;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v1}, Landroidx/core/view/D0$a;->a()Landroidx/core/view/D0;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-static {v1, v7}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    return-object v1

    .line 106
    :cond_1
    invoke-direct {p0}, LC8/j;->g()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    if-eqz v1, :cond_3

    .line 111
    .line 112
    iget-boolean v2, p0, LC8/j;->r:Z

    .line 113
    .line 114
    if-eqz v2, :cond_2

    .line 115
    .line 116
    sget-object v2, Lcom/swmansion/rnscreens/k;->a:Lcom/swmansion/rnscreens/k;

    .line 117
    .line 118
    const/4 v4, 0x4

    .line 119
    const/4 v5, 0x0

    .line 120
    const/4 v3, 0x0

    .line 121
    move-object v0, p0

    .line 122
    invoke-static/range {v0 .. v5}, LC8/j;->d(LC8/j;Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Lcom/swmansion/rnscreens/m;IILjava/lang/Object;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_2
    iget-object v2, p0, LC8/j;->s:Lcom/swmansion/rnscreens/m;

    .line 127
    .line 128
    sget-object v3, Lcom/swmansion/rnscreens/l;->a:Lcom/swmansion/rnscreens/l;

    .line 129
    .line 130
    invoke-static {v2, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    if-nez v2, :cond_3

    .line 135
    .line 136
    const/4 v4, 0x4

    .line 137
    const/4 v5, 0x0

    .line 138
    move-object v2, v3

    .line 139
    const/4 v3, 0x0

    .line 140
    move-object v0, p0

    .line 141
    invoke-static/range {v0 .. v5}, LC8/j;->d(LC8/j;Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Lcom/swmansion/rnscreens/m;IILjava/lang/Object;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 142
    .line 143
    .line 144
    :cond_3
    :goto_0
    sget-object v1, Lcom/swmansion/rnscreens/l;->a:Lcom/swmansion/rnscreens/l;

    .line 145
    .line 146
    iput-object v1, p0, LC8/j;->s:Lcom/swmansion/rnscreens/m;

    .line 147
    .line 148
    iput-boolean v8, p0, LC8/j;->r:Z

    .line 149
    .line 150
    invoke-static {}, Landroidx/core/view/D0$n;->f()I

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    invoke-virtual {p2, v1}, Landroidx/core/view/D0;->f(I)LX0/b;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-static {v1, v6}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    new-instance v2, Landroidx/core/view/D0$a;

    .line 162
    .line 163
    invoke-direct {v2, p2}, Landroidx/core/view/D0$a;-><init>(Landroidx/core/view/D0;)V

    .line 164
    .line 165
    .line 166
    invoke-static {}, Landroidx/core/view/D0$n;->f()I

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    iget v4, v1, LX0/b;->a:I

    .line 171
    .line 172
    iget v5, v1, LX0/b;->b:I

    .line 173
    .line 174
    iget v1, v1, LX0/b;->c:I

    .line 175
    .line 176
    invoke-static {v4, v5, v1, v8}, LX0/b;->c(IIII)LX0/b;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {v2, v3, v1}, Landroidx/core/view/D0$a;->b(ILX0/b;)Landroidx/core/view/D0$a;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-virtual {v1}, Landroidx/core/view/D0$a;->a()Landroidx/core/view/D0;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-static {v1, v7}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    return-object v1
.end method

.method public final c(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Lcom/swmansion/rnscreens/m;I)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;
    .locals 12

    .line 1
    move v2, p3

    .line 2
    const/4 v3, 0x3

    .line 3
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v4

    .line 7
    const-string v5, "behavior"

    .line 8
    .line 9
    invoke-static {p1, v5}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v5, "keyboardState"

    .line 13
    .line 14
    invoke-static {p2, v5}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0}, LC8/j;->p()Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    if-eqz v5, :cond_f

    .line 22
    .line 23
    const/4 v6, 0x1

    .line 24
    invoke-virtual {p1, v6}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->K0(Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v6}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->F0(Z)V

    .line 28
    .line 29
    .line 30
    iget-object v7, p0, LC8/j;->v:LC8/j$c;

    .line 31
    .line 32
    invoke-virtual {p1, v7}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Y(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;)V

    .line 33
    .line 34
    .line 35
    iget-object v7, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 36
    .line 37
    invoke-virtual {v7}, Lcom/swmansion/rnscreens/s;->getFooter()Lcom/swmansion/rnscreens/x;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    if-eqz v7, :cond_0

    .line 42
    .line 43
    invoke-virtual {v7, p1}, Lcom/swmansion/rnscreens/x;->Z(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    instance-of v7, p2, Lcom/swmansion/rnscreens/l;

    .line 47
    .line 48
    const-string v8, ". Expected at most 3."

    .line 49
    .line 50
    const-string v9, "[RNScreens] Invalid detent count "

    .line 51
    .line 52
    const/4 v10, 0x0

    .line 53
    const/4 v11, 0x2

    .line 54
    if-eqz v7, :cond_6

    .line 55
    .line 56
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 57
    .line 58
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eq v1, v6, :cond_3

    .line 67
    .line 68
    if-eq v1, v11, :cond_2

    .line 69
    .line 70
    if-ne v1, v3, :cond_1

    .line 71
    .line 72
    sget-object v1, LC8/k;->a:LC8/k;

    .line 73
    .line 74
    iget-object v3, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 75
    .line 76
    invoke-virtual {v3}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    invoke-virtual {v1, p3, v3}, LC8/k;->c(II)I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iget-object v2, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 93
    .line 94
    invoke-virtual {v2}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    check-cast v2, Ljava/lang/Number;

    .line 103
    .line 104
    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    .line 105
    .line 106
    .line 107
    move-result-wide v2

    .line 108
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    int-to-double v7, v4

    .line 113
    mul-double/2addr v2, v7

    .line 114
    double-to-int v2, v2

    .line 115
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    iget-object v3, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 120
    .line 121
    invoke-virtual {v3}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    check-cast v3, Ljava/lang/Number;

    .line 130
    .line 131
    invoke-virtual {v3}, Ljava/lang/Number;->doubleValue()D

    .line 132
    .line 133
    .line 134
    move-result-wide v3

    .line 135
    iget-object v7, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 136
    .line 137
    invoke-virtual {v7}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    invoke-interface {v7, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v7

    .line 145
    check-cast v7, Ljava/lang/Number;

    .line 146
    .line 147
    invoke-virtual {v7}, Ljava/lang/Number;->doubleValue()D

    .line 148
    .line 149
    .line 150
    move-result-wide v7

    .line 151
    div-double/2addr v3, v7

    .line 152
    double-to-float v3, v3

    .line 153
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    int-to-double v6, v6

    .line 158
    iget-object v4, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 159
    .line 160
    invoke-virtual {v4}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    check-cast v4, Ljava/lang/Number;

    .line 169
    .line 170
    invoke-virtual {v4}, Ljava/lang/Number;->doubleValue()D

    .line 171
    .line 172
    .line 173
    move-result-wide v8

    .line 174
    sub-double/2addr v6, v8

    .line 175
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    int-to-double v4, v4

    .line 180
    mul-double/2addr v6, v4

    .line 181
    double-to-int v4, v6

    .line 182
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    invoke-static {p1, v1, v2, v3, v4}, LC8/a;->c(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    return-object v0

    .line 191
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 192
    .line 193
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 194
    .line 195
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    new-instance v2, Ljava/lang/StringBuilder;

    .line 204
    .line 205
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    throw v0

    .line 225
    :cond_2
    sget-object v1, LC8/k;->a:LC8/k;

    .line 226
    .line 227
    iget-object v3, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 228
    .line 229
    invoke-virtual {v3}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 234
    .line 235
    .line 236
    move-result v3

    .line 237
    invoke-virtual {v1, p3, v3}, LC8/k;->c(II)I

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    iget-object v2, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 246
    .line 247
    invoke-virtual {v2}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    check-cast v2, Ljava/lang/Number;

    .line 256
    .line 257
    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    .line 258
    .line 259
    .line 260
    move-result-wide v2

    .line 261
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    int-to-double v7, v4

    .line 266
    mul-double/2addr v2, v7

    .line 267
    double-to-int v2, v2

    .line 268
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    iget-object v3, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 273
    .line 274
    invoke-virtual {v3}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v3

    .line 282
    check-cast v3, Ljava/lang/Number;

    .line 283
    .line 284
    invoke-virtual {v3}, Ljava/lang/Number;->doubleValue()D

    .line 285
    .line 286
    .line 287
    move-result-wide v3

    .line 288
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 289
    .line 290
    .line 291
    move-result v5

    .line 292
    int-to-double v5, v5

    .line 293
    mul-double/2addr v3, v5

    .line 294
    double-to-int v3, v3

    .line 295
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 296
    .line 297
    .line 298
    move-result-object v3

    .line 299
    invoke-static {p1, v1, v2, v3}, LC8/a;->e(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    return-object v0

    .line 304
    :cond_3
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 305
    .line 306
    invoke-static {v1}, LC8/l;->b(Lcom/swmansion/rnscreens/s;)Z

    .line 307
    .line 308
    .line 309
    move-result v1

    .line 310
    const/4 v2, 0x0

    .line 311
    if-eqz v1, :cond_5

    .line 312
    .line 313
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 314
    .line 315
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/s;->getContentWrapper()Lcom/swmansion/rnscreens/v;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    if-eqz v1, :cond_4

    .line 320
    .line 321
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 322
    .line 323
    .line 324
    move-result v3

    .line 325
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    invoke-static {v1}, LC8/l;->a(Landroid/view/View;)Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    if-eqz v1, :cond_4

    .line 334
    .line 335
    goto :goto_0

    .line 336
    :cond_4
    move-object v3, v2

    .line 337
    goto :goto_0

    .line 338
    :cond_5
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 339
    .line 340
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 341
    .line 342
    .line 343
    move-result-object v1

    .line 344
    invoke-static {v1}, LNa/u;->j0(Ljava/util/List;)Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    check-cast v1, Ljava/lang/Number;

    .line 349
    .line 350
    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    .line 351
    .line 352
    .line 353
    move-result-wide v3

    .line 354
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 355
    .line 356
    .line 357
    move-result v1

    .line 358
    int-to-double v5, v1

    .line 359
    mul-double/2addr v3, v5

    .line 360
    double-to-int v1, v3

    .line 361
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 362
    .line 363
    .line 364
    move-result-object v3

    .line 365
    :goto_0
    invoke-static {p1, v3, v10, v11, v2}, LC8/a;->b(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;ZILjava/lang/Object;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 366
    .line 367
    .line 368
    return-object p1

    .line 369
    :cond_6
    instance-of v2, p2, Lcom/swmansion/rnscreens/n;

    .line 370
    .line 371
    if-eqz v2, :cond_a

    .line 372
    .line 373
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 374
    .line 375
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    if-eq v1, v6, :cond_9

    .line 384
    .line 385
    if-eq v1, v11, :cond_8

    .line 386
    .line 387
    if-ne v1, v3, :cond_7

    .line 388
    .line 389
    const/16 v5, 0xe

    .line 390
    .line 391
    const/4 v6, 0x0

    .line 392
    const/4 v2, 0x0

    .line 393
    const/4 v3, 0x0

    .line 394
    move-object v1, v4

    .line 395
    const/4 v4, 0x0

    .line 396
    move-object v0, p1

    .line 397
    invoke-static/range {v0 .. v6}, LC8/a;->d(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;ILjava/lang/Object;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 398
    .line 399
    .line 400
    iget-object v1, p0, LC8/j;->w:LC8/j$b;

    .line 401
    .line 402
    invoke-virtual {p1, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Y(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;)V

    .line 403
    .line 404
    .line 405
    return-object p1

    .line 406
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 407
    .line 408
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 409
    .line 410
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 415
    .line 416
    .line 417
    move-result v1

    .line 418
    new-instance v2, Ljava/lang/StringBuilder;

    .line 419
    .line 420
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 424
    .line 425
    .line 426
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 427
    .line 428
    .line 429
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 430
    .line 431
    .line 432
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    throw v0

    .line 440
    :cond_8
    move-object v1, v4

    .line 441
    const/4 v4, 0x6

    .line 442
    const/4 v5, 0x0

    .line 443
    const/4 v2, 0x0

    .line 444
    const/4 v3, 0x0

    .line 445
    move-object v0, p1

    .line 446
    invoke-static/range {v0 .. v5}, LC8/a;->f(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/Object;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 447
    .line 448
    .line 449
    iget-object v1, p0, LC8/j;->w:LC8/j$b;

    .line 450
    .line 451
    invoke-virtual {p1, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Y(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;)V

    .line 452
    .line 453
    .line 454
    return-object p1

    .line 455
    :cond_9
    iget-object v1, p0, LC8/j;->w:LC8/j$b;

    .line 456
    .line 457
    invoke-virtual {p1, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->Y(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;)V

    .line 458
    .line 459
    .line 460
    return-object p1

    .line 461
    :cond_a
    instance-of v1, p2, Lcom/swmansion/rnscreens/k;

    .line 462
    .line 463
    if-eqz v1, :cond_e

    .line 464
    .line 465
    iget-object v1, p0, LC8/j;->w:LC8/j$b;

    .line 466
    .line 467
    invoke-virtual {p1, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->A0(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;)V

    .line 468
    .line 469
    .line 470
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 471
    .line 472
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 473
    .line 474
    .line 475
    move-result-object v1

    .line 476
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 477
    .line 478
    .line 479
    move-result v1

    .line 480
    if-eq v1, v6, :cond_d

    .line 481
    .line 482
    if-eq v1, v11, :cond_c

    .line 483
    .line 484
    if-ne v1, v3, :cond_b

    .line 485
    .line 486
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 487
    .line 488
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    move-result-object v1

    .line 496
    check-cast v1, Ljava/lang/Number;

    .line 497
    .line 498
    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    .line 499
    .line 500
    .line 501
    move-result-wide v1

    .line 502
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 503
    .line 504
    .line 505
    move-result v3

    .line 506
    int-to-double v3, v3

    .line 507
    mul-double/2addr v1, v3

    .line 508
    double-to-int v1, v1

    .line 509
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 510
    .line 511
    .line 512
    move-result-object v2

    .line 513
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 514
    .line 515
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 516
    .line 517
    .line 518
    move-result-object v1

    .line 519
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    move-result-object v1

    .line 523
    check-cast v1, Ljava/lang/Number;

    .line 524
    .line 525
    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    .line 526
    .line 527
    .line 528
    move-result-wide v3

    .line 529
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 530
    .line 531
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 532
    .line 533
    .line 534
    move-result-object v1

    .line 535
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v1

    .line 539
    check-cast v1, Ljava/lang/Number;

    .line 540
    .line 541
    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    .line 542
    .line 543
    .line 544
    move-result-wide v7

    .line 545
    div-double/2addr v3, v7

    .line 546
    double-to-float v1, v3

    .line 547
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 548
    .line 549
    .line 550
    move-result-object v3

    .line 551
    int-to-double v6, v6

    .line 552
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 553
    .line 554
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 555
    .line 556
    .line 557
    move-result-object v1

    .line 558
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v1

    .line 562
    check-cast v1, Ljava/lang/Number;

    .line 563
    .line 564
    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    .line 565
    .line 566
    .line 567
    move-result-wide v8

    .line 568
    sub-double/2addr v6, v8

    .line 569
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 570
    .line 571
    .line 572
    move-result v1

    .line 573
    int-to-double v4, v1

    .line 574
    mul-double/2addr v6, v4

    .line 575
    double-to-int v1, v6

    .line 576
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 577
    .line 578
    .line 579
    move-result-object v4

    .line 580
    const/4 v5, 0x1

    .line 581
    const/4 v6, 0x0

    .line 582
    const/4 v1, 0x0

    .line 583
    move-object v0, p1

    .line 584
    invoke-static/range {v0 .. v6}, LC8/a;->d(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;ILjava/lang/Object;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    return-object v0

    .line 589
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 590
    .line 591
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 592
    .line 593
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 594
    .line 595
    .line 596
    move-result-object v1

    .line 597
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 598
    .line 599
    .line 600
    move-result v1

    .line 601
    new-instance v2, Ljava/lang/StringBuilder;

    .line 602
    .line 603
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 604
    .line 605
    .line 606
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 607
    .line 608
    .line 609
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 610
    .line 611
    .line 612
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 613
    .line 614
    .line 615
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 616
    .line 617
    .line 618
    move-result-object v1

    .line 619
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 620
    .line 621
    .line 622
    throw v0

    .line 623
    :cond_c
    iget-object v0, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 624
    .line 625
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 626
    .line 627
    .line 628
    move-result-object v0

    .line 629
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 630
    .line 631
    .line 632
    move-result-object v0

    .line 633
    check-cast v0, Ljava/lang/Number;

    .line 634
    .line 635
    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    .line 636
    .line 637
    .line 638
    move-result-wide v0

    .line 639
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 640
    .line 641
    .line 642
    move-result v2

    .line 643
    int-to-double v2, v2

    .line 644
    mul-double/2addr v0, v2

    .line 645
    double-to-int v0, v0

    .line 646
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 647
    .line 648
    .line 649
    move-result-object v2

    .line 650
    iget-object v0, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 651
    .line 652
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 653
    .line 654
    .line 655
    move-result-object v0

    .line 656
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 657
    .line 658
    .line 659
    move-result-object v0

    .line 660
    check-cast v0, Ljava/lang/Number;

    .line 661
    .line 662
    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    .line 663
    .line 664
    .line 665
    move-result-wide v0

    .line 666
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 667
    .line 668
    .line 669
    move-result v3

    .line 670
    int-to-double v3, v3

    .line 671
    mul-double/2addr v0, v3

    .line 672
    double-to-int v0, v0

    .line 673
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 674
    .line 675
    .line 676
    move-result-object v3

    .line 677
    const/4 v4, 0x1

    .line 678
    const/4 v5, 0x0

    .line 679
    const/4 v1, 0x0

    .line 680
    move-object v0, p1

    .line 681
    invoke-static/range {v0 .. v5}, LC8/a;->f(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/Object;)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 682
    .line 683
    .line 684
    move-result-object v0

    .line 685
    return-object v0

    .line 686
    :cond_d
    iget-object v1, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 687
    .line 688
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/s;->getSheetDetents()Ljava/util/List;

    .line 689
    .line 690
    .line 691
    move-result-object v1

    .line 692
    invoke-static {v1}, LNa/u;->j0(Ljava/util/List;)Ljava/lang/Object;

    .line 693
    .line 694
    .line 695
    move-result-object v1

    .line 696
    check-cast v1, Ljava/lang/Number;

    .line 697
    .line 698
    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    .line 699
    .line 700
    .line 701
    move-result-wide v1

    .line 702
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 703
    .line 704
    .line 705
    move-result v3

    .line 706
    int-to-double v3, v3

    .line 707
    mul-double/2addr v1, v3

    .line 708
    double-to-int v1, v1

    .line 709
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 710
    .line 711
    .line 712
    move-result-object v1

    .line 713
    invoke-static {p1, v1, v10}, LC8/a;->a(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Ljava/lang/Integer;Z)Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 714
    .line 715
    .line 716
    move-result-object v0

    .line 717
    return-object v0

    .line 718
    :cond_e
    new-instance v0, LMa/n;

    .line 719
    .line 720
    invoke-direct {v0}, LMa/n;-><init>()V

    .line 721
    .line 722
    .line 723
    throw v0

    .line 724
    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 725
    .line 726
    const-string v1, "[RNScreens] Failed to find window height during bottom sheet behaviour configuration"

    .line 727
    .line 728
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 729
    .line 730
    .line 731
    throw v0
.end method

.method public final f()Lcom/swmansion/rnscreens/s;
    .locals 1

    .line 1
    iget-object v0, p0, LC8/j;->q:Lcom/swmansion/rnscreens/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public j(Landroidx/lifecycle/r;Landroidx/lifecycle/k$a;)V
    .locals 1

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "event"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p1, LC8/j$d;->a:[I

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    aget p1, p1, p2

    .line 18
    .line 19
    const/4 p2, 0x1

    .line 20
    if-eq p1, p2, :cond_2

    .line 21
    .line 22
    const/4 p2, 0x2

    .line 23
    if-eq p1, p2, :cond_1

    .line 24
    .line 25
    const/4 p2, 0x3

    .line 26
    if-eq p1, p2, :cond_0

    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    invoke-direct {p0}, LC8/j;->i()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    invoke-direct {p0}, LC8/j;->k()V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_2
    invoke-direct {p0}, LC8/j;->l()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.class public Lr6/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr6/f$a;
    }
.end annotation


# static fields
.field private static final Companion:Lr6/f$a;


# instance fields
.field private completionRunnable:Ljava/lang/Runnable;

.field private final layoutCreateAnimation:Lr6/a;

.field private final layoutDeleteAnimation:Lr6/a;

.field private final layoutHandlers:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lr6/k;",
            ">;"
        }
    .end annotation
.end field

.field private final layoutUpdateAnimation:Lr6/a;

.field private maxAnimationDuration:J

.field private shouldAnimateLayout:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lr6/f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lr6/f$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lr6/f;->Companion:Lr6/f$a;

    .line 8
    .line 9
    const-string v0, "LayoutAnimationController"

    .line 10
    .line 11
    sget-object v1, LG5/a;->r:LG5/a;

    .line 12
    .line 13
    invoke-static {v0, v1}, LG5/b;->a(Ljava/lang/String;LG5/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lr6/i;

    .line 5
    .line 6
    invoke-direct {v0}, Lr6/i;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lr6/f;->layoutCreateAnimation:Lr6/a;

    .line 10
    .line 11
    new-instance v0, Lr6/l;

    .line 12
    .line 13
    invoke-direct {v0}, Lr6/l;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lr6/f;->layoutUpdateAnimation:Lr6/a;

    .line 17
    .line 18
    new-instance v0, Lr6/j;

    .line 19
    .line 20
    invoke-direct {v0}, Lr6/j;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lr6/f;->layoutDeleteAnimation:Lr6/a;

    .line 24
    .line 25
    new-instance v0, Landroid/util/SparseArray;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1}, Landroid/util/SparseArray;-><init>(I)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lr6/f;->layoutHandlers:Landroid/util/SparseArray;

    .line 32
    .line 33
    const-wide/16 v0, -0x1

    .line 34
    .line 35
    iput-wide v0, p0, Lr6/f;->maxAnimationDuration:J

    .line 36
    .line 37
    return-void
.end method

.method public static synthetic a(Lcom/facebook/react/bridge/Callback;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lr6/f;->c(Lcom/facebook/react/bridge/Callback;)V

    return-void
.end method

.method public static final synthetic access$getLayoutHandlers$p(Lr6/f;)Landroid/util/SparseArray;
    .locals 0

    .line 1
    iget-object p0, p0, Lr6/f;->layoutHandlers:Landroid/util/SparseArray;

    .line 2
    .line 3
    return-object p0
.end method

.method private final b(Landroid/view/View;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 3
    .line 4
    .line 5
    instance-of v1, p1, Landroid/view/ViewGroup;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast p1, Landroid/view/ViewGroup;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    :goto_0
    if-ge v0, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const-string v3, "getChildAt(...)"

    .line 22
    .line 23
    invoke-static {v2, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, v2}, Lr6/f;->b(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
.end method

.method private static final c(Lcom/facebook/react/bridge/Callback;)V
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p0, v0}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final d(J)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr6/f;->completionRunnable:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->getUiThreadHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lr6/f;->completionRunnable:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lr6/f;->completionRunnable:Ljava/lang/Runnable;

    .line 18
    .line 19
    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method


# virtual methods
.method public applyLayoutUpdate(Landroid/view/View;IIII)V
    .locals 8

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lr6/f;->layoutHandlers:Landroid/util/SparseArray;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lr6/k;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-interface {v1}, Lr6/k;->isValid()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    iget-object v1, p0, Lr6/f;->layoutHandlers:Landroid/util/SparseArray;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->remove(I)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-interface {v1, p2, p3, p4, p5}, Lr6/k;->c(IIII)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_3

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_2

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    iget-object v1, p0, Lr6/f;->layoutUpdateAnimation:Lr6/a;

    .line 53
    .line 54
    :goto_1
    move-object v3, p1

    .line 55
    move v4, p2

    .line 56
    move v5, p3

    .line 57
    move v6, p4

    .line 58
    move v7, p5

    .line 59
    move-object v2, v1

    .line 60
    goto :goto_3

    .line 61
    :cond_3
    :goto_2
    iget-object v1, p0, Lr6/f;->layoutCreateAnimation:Lr6/a;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :goto_3
    invoke-virtual/range {v2 .. v7}, Lr6/a;->b(Landroid/view/View;IIII)Landroid/view/animation/Animation;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    instance-of p2, p1, Lr6/k;

    .line 69
    .line 70
    if-eqz p2, :cond_4

    .line 71
    .line 72
    new-instance p2, Lr6/f$b;

    .line 73
    .line 74
    invoke-direct {p2, p0, v0}, Lr6/f$b;-><init>(Lr6/f;I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, p2}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 78
    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_4
    add-int p2, v4, v6

    .line 82
    .line 83
    add-int p3, v5, v7

    .line 84
    .line 85
    invoke-virtual {v3, v4, v5, p2, p3}, Landroid/view/View;->layout(IIII)V

    .line 86
    .line 87
    .line 88
    :goto_4
    if-eqz p1, :cond_6

    .line 89
    .line 90
    invoke-virtual {p1}, Landroid/view/animation/Animation;->getDuration()J

    .line 91
    .line 92
    .line 93
    move-result-wide p2

    .line 94
    iget-wide p4, p0, Lr6/f;->maxAnimationDuration:J

    .line 95
    .line 96
    cmp-long p4, p2, p4

    .line 97
    .line 98
    if-lez p4, :cond_5

    .line 99
    .line 100
    iput-wide p2, p0, Lr6/f;->maxAnimationDuration:J

    .line 101
    .line 102
    invoke-direct {p0, p2, p3}, Lr6/f;->d(J)V

    .line 103
    .line 104
    .line 105
    :cond_5
    invoke-virtual {v3, p1}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 106
    .line 107
    .line 108
    :cond_6
    return-void
.end method

.method public deleteView(Landroid/view/View;Lr6/g;)V
    .locals 7

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "listener"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lr6/f;->layoutDeleteAnimation:Lr6/a;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    move-object v2, p1

    .line 33
    invoke-virtual/range {v1 .. v6}, Lr6/a;->b(Landroid/view/View;IIII)Landroid/view/animation/Animation;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-direct {p0, v2}, Lr6/f;->b(Landroid/view/View;)V

    .line 40
    .line 41
    .line 42
    new-instance v0, Lr6/f$c;

    .line 43
    .line 44
    invoke-direct {v0, p2}, Lr6/f$c;-><init>(Lr6/g;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/view/animation/Animation;->getDuration()J

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    iget-wide v3, p0, Lr6/f;->maxAnimationDuration:J

    .line 55
    .line 56
    cmp-long p2, v0, v3

    .line 57
    .line 58
    if-lez p2, :cond_0

    .line 59
    .line 60
    invoke-direct {p0, v0, v1}, Lr6/f;->d(J)V

    .line 61
    .line 62
    .line 63
    iput-wide v0, p0, Lr6/f;->maxAnimationDuration:J

    .line 64
    .line 65
    :cond_0
    invoke-virtual {v2, p1}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    invoke-interface {p2}, Lr6/g;->a()V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final initializeFromConfig(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;)V
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lr6/f;->reset()V

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lr6/f;->shouldAnimateLayout:Z

    .line 9
    .line 10
    const-string v1, "duration"

    .line 11
    .line 12
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    :cond_1
    sget-object v1, Lr6/h;->q:Lr6/h$a;

    .line 23
    .line 24
    sget-object v2, Lr6/h;->r:Lr6/h;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Lr6/h$a;->a(Lr6/h;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    iget-object v3, p0, Lr6/f;->layoutCreateAnimation:Lr6/a;

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Lr6/h$a;->a(Lr6/h;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v2, v0}, Lr6/a;->f(Lcom/facebook/react/bridge/ReadableMap;I)V

    .line 51
    .line 52
    .line 53
    iput-boolean v4, p0, Lr6/f;->shouldAnimateLayout:Z

    .line 54
    .line 55
    :cond_2
    sget-object v2, Lr6/h;->s:Lr6/h;

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Lr6/h$a;->a(Lr6/h;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_3

    .line 66
    .line 67
    iget-object v3, p0, Lr6/f;->layoutUpdateAnimation:Lr6/a;

    .line 68
    .line 69
    invoke-virtual {v1, v2}, Lr6/h$a;->a(Lr6/h;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-static {v2}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v2, v0}, Lr6/a;->f(Lcom/facebook/react/bridge/ReadableMap;I)V

    .line 81
    .line 82
    .line 83
    iput-boolean v4, p0, Lr6/f;->shouldAnimateLayout:Z

    .line 84
    .line 85
    :cond_3
    sget-object v2, Lr6/h;->t:Lr6/h;

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Lr6/h$a;->a(Lr6/h;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-eqz v3, :cond_4

    .line 96
    .line 97
    iget-object v3, p0, Lr6/f;->layoutDeleteAnimation:Lr6/a;

    .line 98
    .line 99
    invoke-virtual {v1, v2}, Lr6/h$a;->a(Lr6/h;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v3, p1, v0}, Lr6/a;->f(Lcom/facebook/react/bridge/ReadableMap;I)V

    .line 111
    .line 112
    .line 113
    iput-boolean v4, p0, Lr6/f;->shouldAnimateLayout:Z

    .line 114
    .line 115
    :cond_4
    iget-boolean p1, p0, Lr6/f;->shouldAnimateLayout:Z

    .line 116
    .line 117
    if-eqz p1, :cond_5

    .line 118
    .line 119
    if-eqz p2, :cond_5

    .line 120
    .line 121
    new-instance p1, Lr6/e;

    .line 122
    .line 123
    invoke-direct {p1, p2}, Lr6/e;-><init>(Lcom/facebook/react/bridge/Callback;)V

    .line 124
    .line 125
    .line 126
    iput-object p1, p0, Lr6/f;->completionRunnable:Ljava/lang/Runnable;

    .line 127
    .line 128
    :cond_5
    return-void
.end method

.method public reset()V
    .locals 2

    .line 1
    iget-object v0, p0, Lr6/f;->layoutCreateAnimation:Lr6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr6/a;->h()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lr6/f;->layoutUpdateAnimation:Lr6/a;

    .line 7
    .line 8
    invoke-virtual {v0}, Lr6/a;->h()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lr6/f;->layoutDeleteAnimation:Lr6/a;

    .line 12
    .line 13
    invoke-virtual {v0}, Lr6/a;->h()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lr6/f;->completionRunnable:Ljava/lang/Runnable;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iput-boolean v0, p0, Lr6/f;->shouldAnimateLayout:Z

    .line 21
    .line 22
    const-wide/16 v0, -0x1

    .line 23
    .line 24
    iput-wide v0, p0, Lr6/f;->maxAnimationDuration:J

    .line 25
    .line 26
    iget-object v0, p0, Lr6/f;->layoutHandlers:Landroid/util/SparseArray;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    add-int/lit8 v0, v0, -0x1

    .line 33
    .line 34
    :goto_0
    const/4 v1, -0x1

    .line 35
    if-ge v1, v0, :cond_1

    .line 36
    .line 37
    iget-object v1, p0, Lr6/f;->layoutHandlers:Landroid/util/SparseArray;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Lr6/k;

    .line 44
    .line 45
    invoke-static {v1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v1}, Lr6/k;->isValid()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_0

    .line 53
    .line 54
    iget-object v1, p0, Lr6/f;->layoutHandlers:Landroid/util/SparseArray;

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->removeAt(I)V

    .line 57
    .line 58
    .line 59
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    return-void
.end method

.method public shouldAnimateLayout(Landroid/view/View;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget-boolean v1, p0, Lr6/f;->shouldAnimateLayout:Z

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-nez v1, :cond_2

    .line 14
    .line 15
    :cond_1
    iget-object v1, p0, Lr6/f;->layoutHandlers:Landroid/util/SparseArray;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_3

    .line 26
    .line 27
    :cond_2
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_3
    return v0
.end method

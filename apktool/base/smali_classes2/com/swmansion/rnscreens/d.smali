.class public Lcom/swmansion/rnscreens/d;
.super Landroidx/appcompat/widget/Toolbar;
.source "SourceFile"


# instance fields
.field private final n0:Lcom/swmansion/rnscreens/W;

.field private o0:LX0/b;

.field private p0:Z

.field private q0:Z

.field private final r0:Landroid/view/Choreographer$FrameCallback;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/swmansion/rnscreens/W;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "config"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Landroidx/appcompat/widget/Toolbar;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/swmansion/rnscreens/d;->n0:Lcom/swmansion/rnscreens/W;

    .line 15
    .line 16
    sget-object p1, LX0/b;->e:LX0/b;

    .line 17
    .line 18
    const-string p2, "NONE"

    .line 19
    .line 20
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/swmansion/rnscreens/d;->o0:LX0/b;

    .line 24
    .line 25
    new-instance p1, Lcom/swmansion/rnscreens/d$a;

    .line 26
    .line 27
    invoke-direct {p1, p0}, Lcom/swmansion/rnscreens/d$a;-><init>(Lcom/swmansion/rnscreens/d;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/swmansion/rnscreens/d;->r0:Landroid/view/Choreographer$FrameCallback;

    .line 31
    .line 32
    return-void
.end method

.method public static final synthetic U(Lcom/swmansion/rnscreens/d;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/d;->q0:Z

    .line 2
    .line 3
    return-void
.end method

.method private final V(IIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/d;->W()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2, p3, p4}, Landroid/view/View;->setPadding(IIII)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private final W()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/swmansion/rnscreens/d;->getShouldAvoidDisplayCutout()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/d;->p0:Z

    .line 6
    .line 7
    return-void
.end method

.method private final getShouldApplyTopInset()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/d;->n0:Lcom/swmansion/rnscreens/W;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/W;->i()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final getShouldAvoidDisplayCutout()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/d;->n0:Lcom/swmansion/rnscreens/W;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/W;->i()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method


# virtual methods
.method public final X()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/d;->n0:Lcom/swmansion/rnscreens/W;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/W;->getPreferredContentInsetStartWithNavigation()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/Toolbar;->setContentInsetStartWithNavigation(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/swmansion/rnscreens/d;->n0:Lcom/swmansion/rnscreens/W;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/W;->getPreferredContentInsetStart()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Lcom/swmansion/rnscreens/d;->n0:Lcom/swmansion/rnscreens/W;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/swmansion/rnscreens/W;->getPreferredContentInsetEnd()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p0, v0, v1}, Landroidx/appcompat/widget/Toolbar;->L(II)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final getConfig()Lcom/swmansion/rnscreens/W;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/d;->n0:Lcom/swmansion/rnscreens/W;

    .line 2
    .line 3
    return-object v0
.end method

.method public onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 8

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {}, Landroidx/core/view/D0$n;->b()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v4, 0x4

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    move-object v0, p0

    .line 17
    invoke-static/range {v0 .. v5}, LL8/d;->b(Landroid/view/View;ILandroid/view/WindowInsets;ZILjava/lang/Object;)LX0/b;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    invoke-static {}, Landroidx/core/view/D0$n;->h()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-static/range {v0 .. v5}, LL8/d;->b(Landroid/view/View;ILandroid/view/WindowInsets;ZILjava/lang/Object;)LX0/b;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {}, Landroidx/core/view/D0$n;->h()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/4 v4, 0x1

    .line 34
    invoke-static {p0, v3, v2, v4}, LL8/d;->a(Landroid/view/View;ILandroid/view/WindowInsets;Z)LX0/b;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iget v3, v6, LX0/b;->a:I

    .line 39
    .line 40
    iget v4, v1, LX0/b;->a:I

    .line 41
    .line 42
    add-int/2addr v3, v4

    .line 43
    iget v4, v6, LX0/b;->c:I

    .line 44
    .line 45
    iget v1, v1, LX0/b;->c:I

    .line 46
    .line 47
    add-int/2addr v4, v1

    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-static {v3, v1, v4, v1}, LX0/b;->c(IIII)LX0/b;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    const-string v4, "of(...)"

    .line 54
    .line 55
    invoke-static {v3, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget v5, v6, LX0/b;->b:I

    .line 59
    .line 60
    invoke-direct {p0}, Lcom/swmansion/rnscreens/d;->getShouldApplyTopInset()Z

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    if-eqz v7, :cond_0

    .line 65
    .line 66
    iget v2, v2, LX0/b;->b:I

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    move v2, v1

    .line 70
    :goto_0
    invoke-static {v5, v2}, Ljava/lang/Math;->max(II)I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    iget v5, v6, LX0/b;->d:I

    .line 75
    .line 76
    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    invoke-static {v1, v2, v1, v5}, LX0/b;->c(IIII)LX0/b;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-static {v1, v4}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-static {v3, v1}, LX0/b;->a(LX0/b;LX0/b;)LX0/b;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    const-string v2, "add(...)"

    .line 92
    .line 93
    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iget-object v2, v0, Lcom/swmansion/rnscreens/d;->o0:LX0/b;

    .line 97
    .line 98
    invoke-static {v2, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-nez v2, :cond_1

    .line 103
    .line 104
    iput-object v1, v0, Lcom/swmansion/rnscreens/d;->o0:LX0/b;

    .line 105
    .line 106
    iget v2, v1, LX0/b;->a:I

    .line 107
    .line 108
    iget v3, v1, LX0/b;->b:I

    .line 109
    .line 110
    iget v4, v1, LX0/b;->c:I

    .line 111
    .line 112
    iget v1, v1, LX0/b;->d:I

    .line 113
    .line 114
    invoke-direct {p0, v2, v3, v4, v1}, Lcom/swmansion/rnscreens/d;->V(IIII)V

    .line 115
    .line 116
    .line 117
    :cond_1
    return-object p1
.end method

.method protected onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroidx/appcompat/widget/Toolbar;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move p2, p1

    .line 5
    move-object p1, p0

    .line 6
    iget-object p3, p1, Lcom/swmansion/rnscreens/d;->n0:Lcom/swmansion/rnscreens/W;

    .line 7
    .line 8
    const/4 p4, 0x0

    .line 9
    if-nez p2, :cond_1

    .line 10
    .line 11
    iget-boolean p2, p1, Lcom/swmansion/rnscreens/d;->p0:Z

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move p2, p4

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    :goto_0
    const/4 p2, 0x1

    .line 19
    :goto_1
    invoke-virtual {p3, p0, p2}, Lcom/swmansion/rnscreens/W;->k(Landroidx/appcompat/widget/Toolbar;Z)V

    .line 20
    .line 21
    .line 22
    iput-boolean p4, p1, Lcom/swmansion/rnscreens/d;->p0:Z

    .line 23
    .line 24
    return-void
.end method

.method public requestLayout()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/View;->requestLayout()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext"

    .line 9
    .line 10
    invoke-static {v0, v1}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    check-cast v0, Lcom/facebook/react/uimanager/m0;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/facebook/react/uimanager/m0;->getCurrentActivity()Landroid/app/Activity;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->softInputMode:I

    .line 34
    .line 35
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v0, 0x0

    .line 41
    :goto_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 42
    .line 43
    const/16 v2, 0x1d

    .line 44
    .line 45
    if-gt v1, v2, :cond_2

    .line 46
    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    const/16 v1, 0x20

    .line 55
    .line 56
    if-ne v0, v1, :cond_2

    .line 57
    .line 58
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/d;->q0:Z

    .line 59
    .line 60
    if-nez v0, :cond_2

    .line 61
    .line 62
    iget-object v0, p0, Lcom/swmansion/rnscreens/d;->r0:Landroid/view/Choreographer$FrameCallback;

    .line 63
    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/d;->q0:Z

    .line 68
    .line 69
    sget-object v0, Lcom/facebook/react/modules/core/b;->f:Lcom/facebook/react/modules/core/b$b;

    .line 70
    .line 71
    invoke-virtual {v0}, Lcom/facebook/react/modules/core/b$b;->a()Lcom/facebook/react/modules/core/b;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sget-object v1, Lcom/facebook/react/modules/core/b$a;->t:Lcom/facebook/react/modules/core/b$a;

    .line 76
    .line 77
    iget-object v2, p0, Lcom/swmansion/rnscreens/d;->r0:Landroid/view/Choreographer$FrameCallback;

    .line 78
    .line 79
    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/modules/core/b;->k(Lcom/facebook/react/modules/core/b$a;Landroid/view/Choreographer$FrameCallback;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    :goto_1
    return-void
.end method

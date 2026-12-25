.class public final Lcom/swmansion/rnscreens/d0$c;
.super Lcom/facebook/react/bridge/GuardedRunnable;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/rnscreens/d0;->w(Lcom/swmansion/rnscreens/s;Landroid/app/Activity;Lcom/facebook/react/bridge/ReactContext;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Landroid/app/Activity;

.field final synthetic r:Z


# direct methods
.method constructor <init>(Landroid/app/Activity;ZLcom/facebook/react/bridge/JSExceptionHandler;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/d0$c;->q:Landroid/app/Activity;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/swmansion/rnscreens/d0$c;->r:Z

    .line 4
    .line 5
    invoke-static {p3}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0, p3}, Lcom/facebook/react/bridge/GuardedRunnable;-><init>(Lcom/facebook/react/bridge/JSExceptionHandler;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public runGuarded()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/d0$c;->q:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "getDecorView(...)"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-boolean v1, p0, Lcom/swmansion/rnscreens/d0$c;->r:Z

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    sget-object v1, Lcom/swmansion/rnscreens/j;->q:Lcom/swmansion/rnscreens/j;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Lcom/swmansion/rnscreens/j;->e(Landroid/view/View;)Z

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/swmansion/rnscreens/d0;->d()Lcom/swmansion/rnscreens/d0$d;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Lcom/swmansion/rnscreens/j;->b(Landroidx/core/view/H;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-object v1, Lcom/swmansion/rnscreens/j;->q:Lcom/swmansion/rnscreens/j;

    .line 34
    .line 35
    invoke-static {}, Lcom/swmansion/rnscreens/d0;->d()Lcom/swmansion/rnscreens/d0$d;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v1, v2}, Lcom/swmansion/rnscreens/j;->g(Landroidx/core/view/H;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    invoke-static {v0}, Landroidx/core/view/a0;->j0(Landroid/view/View;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

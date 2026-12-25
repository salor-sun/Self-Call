.class public final Lh6/Y;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh6/Y$a;
    }
.end annotation


# instance fields
.field private final a:Lh6/c;

.field private b:Lcom/facebook/react/common/LifecycleState;


# direct methods
.method public constructor <init>(Lh6/c;)V
    .locals 1

    .line 1
    const-string v0, "bridgelessReactStateTracker"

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
    iput-object p1, p0, Lh6/Y;->a:Lh6/c;

    .line 10
    .line 11
    sget-object p1, Lcom/facebook/react/common/LifecycleState;->q:Lcom/facebook/react/common/LifecycleState;

    .line 12
    .line 13
    iput-object p1, p0, Lh6/Y;->b:Lcom/facebook/react/common/LifecycleState;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()Lcom/facebook/react/common/LifecycleState;
    .locals 1

    .line 1
    iget-object v0, p0, Lh6/Y;->b:Lcom/facebook/react/common/LifecycleState;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lh6/Y;->b:Lcom/facebook/react/common/LifecycleState;

    .line 4
    .line 5
    sget-object v1, Lh6/Y$a;->a:[I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    const-string v2, "ReactContext.onHostDestroy()"

    .line 15
    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lh6/Y;->a:Lh6/c;

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Lh6/c;->a(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->onHostDestroy()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v0, p0, Lh6/Y;->a:Lh6/c;

    .line 32
    .line 33
    const-string v1, "ReactContext.onHostPause()"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lh6/c;->a(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lh6/Y;->a:Lh6/c;

    .line 42
    .line 43
    invoke-virtual {v0, v2}, Lh6/c;->a(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->onHostDestroy()V

    .line 47
    .line 48
    .line 49
    :cond_2
    :goto_0
    sget-object p1, Lcom/facebook/react/common/LifecycleState;->q:Lcom/facebook/react/common/LifecycleState;

    .line 50
    .line 51
    iput-object p1, p0, Lh6/Y;->b:Lcom/facebook/react/common/LifecycleState;

    .line 52
    .line 53
    return-void
.end method

.method public final c(Lcom/facebook/react/bridge/ReactContext;Landroid/app/Activity;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lh6/Y;->b:Lcom/facebook/react/common/LifecycleState;

    .line 4
    .line 5
    sget-object v1, Lh6/Y$a;->a:[I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    const-string v2, "ReactContext.onHostPause()"

    .line 15
    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    const/4 p2, 0x2

    .line 19
    if-eq v0, p2, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p2, p0, Lh6/Y;->a:Lh6/c;

    .line 23
    .line 24
    invoke-virtual {p2, v2}, Lh6/c;->a(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v0, p0, Lh6/Y;->a:Lh6/c;

    .line 32
    .line 33
    const-string v1, "ReactContext.onHostResume()"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lh6/c;->a(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2}, Lcom/facebook/react/bridge/ReactContext;->onHostResume(Landroid/app/Activity;)V

    .line 39
    .line 40
    .line 41
    iget-object p2, p0, Lh6/Y;->a:Lh6/c;

    .line 42
    .line 43
    invoke-virtual {p2, v2}, Lh6/c;->a(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    .line 47
    .line 48
    .line 49
    :cond_2
    :goto_0
    sget-object p1, Lcom/facebook/react/common/LifecycleState;->r:Lcom/facebook/react/common/LifecycleState;

    .line 50
    .line 51
    iput-object p1, p0, Lh6/Y;->b:Lcom/facebook/react/common/LifecycleState;

    .line 52
    .line 53
    return-void
.end method

.method public final d(Lcom/facebook/react/bridge/ReactContext;Landroid/app/Activity;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lh6/Y;->b:Lcom/facebook/react/common/LifecycleState;

    .line 2
    .line 3
    sget-object v1, Lcom/facebook/react/common/LifecycleState;->s:Lcom/facebook/react/common/LifecycleState;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-eqz p1, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lh6/Y;->a:Lh6/c;

    .line 11
    .line 12
    const-string v2, "ReactContext.onHostResume()"

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Lh6/c;->a(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, p2}, Lcom/facebook/react/bridge/ReactContext;->onHostResume(Landroid/app/Activity;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    iput-object v1, p0, Lh6/Y;->b:Lcom/facebook/react/common/LifecycleState;

    .line 21
    .line 22
    return-void
.end method

.method public final e(Lcom/facebook/react/bridge/ReactContext;Landroid/app/Activity;)V
    .locals 2

    .line 1
    const-string v0, "currentContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh6/Y;->b:Lcom/facebook/react/common/LifecycleState;

    .line 7
    .line 8
    sget-object v1, Lcom/facebook/react/common/LifecycleState;->s:Lcom/facebook/react/common/LifecycleState;

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lh6/Y;->a:Lh6/c;

    .line 13
    .line 14
    const-string v1, "ReactContext.onHostResume()"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lh6/c;->a(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, p2}, Lcom/facebook/react/bridge/ReactContext;->onHostResume(Landroid/app/Activity;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

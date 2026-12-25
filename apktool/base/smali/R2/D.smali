.class LR2/D;
.super Lcom/google/common/util/concurrent/a;
.source "SourceFile"

# interfaces
.implements LR2/A$b;


# instance fields
.field private final x:Landroid/os/Handler;

.field private y:LR2/A;

.field private z:Z


# direct methods
.method public constructor <init>(Landroid/os/Looper;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/common/util/concurrent/a;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LR2/D;->x:Landroid/os/Handler;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic I(LR2/D;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LR2/D;->x:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {p0, p1}, LG1/Y;->f1(Landroid/os/Handler;Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic J(LR2/D;LR2/A;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/common/util/concurrent/a;->isCancelled()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, LR2/A;->a()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private K()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/SecurityException;

    .line 2
    .line 3
    const-string v1, "Session rejected the connection request."

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/SecurityException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/google/common/util/concurrent/a;->F(Ljava/lang/Throwable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private L()V
    .locals 2

    .line 1
    iget-object v0, p0, LR2/D;->y:LR2/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, LR2/D;->z:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/google/common/util/concurrent/a;->E(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method


# virtual methods
.method public M(LR2/A;)V
    .locals 1

    .line 1
    iput-object p1, p0, LR2/D;->y:LR2/A;

    .line 2
    .line 3
    invoke-direct {p0}, LR2/D;->L()V

    .line 4
    .line 5
    .line 6
    new-instance v0, LR2/B;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LR2/B;-><init>(LR2/D;LR2/A;)V

    .line 9
    .line 10
    .line 11
    new-instance p1, LR2/C;

    .line 12
    .line 13
    invoke-direct {p1, p0}, LR2/C;-><init>(LR2/D;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0, p1}, Lcom/google/common/util/concurrent/a;->l(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public a()V
    .locals 0

    .line 1
    invoke-direct {p0}, LR2/D;->K()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LR2/D;->z:Z

    .line 3
    .line 4
    invoke-direct {p0}, LR2/D;->L()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

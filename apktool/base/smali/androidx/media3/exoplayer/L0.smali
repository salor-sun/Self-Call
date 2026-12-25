.class public final Landroidx/media3/exoplayer/L0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/L0$a;,
        Landroidx/media3/exoplayer/L0$b;
    }
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/L0$b;

.field private final b:Landroidx/media3/exoplayer/L0$a;

.field private final c:LG1/i;

.field private final d:LD1/V;

.field private e:I

.field private f:Ljava/lang/Object;

.field private g:Landroid/os/Looper;

.field private h:I

.field private i:J

.field private j:Z

.field private k:Z

.field private l:Z

.field private m:Z

.field private n:Z


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/L0$a;Landroidx/media3/exoplayer/L0$b;LD1/V;ILG1/i;Landroid/os/Looper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/L0;->b:Landroidx/media3/exoplayer/L0$a;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/media3/exoplayer/L0;->a:Landroidx/media3/exoplayer/L0$b;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/media3/exoplayer/L0;->d:LD1/V;

    .line 9
    .line 10
    iput-object p6, p0, Landroidx/media3/exoplayer/L0;->g:Landroid/os/Looper;

    .line 11
    .line 12
    iput-object p5, p0, Landroidx/media3/exoplayer/L0;->c:LG1/i;

    .line 13
    .line 14
    iput p4, p0, Landroidx/media3/exoplayer/L0;->h:I

    .line 15
    .line 16
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    iput-wide p1, p0, Landroidx/media3/exoplayer/L0;->i:J

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Landroidx/media3/exoplayer/L0;->j:Z

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/L0;->j:Z

    .line 2
    .line 3
    return v0
.end method

.method public b()Landroid/os/Looper;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/L0;->g:Landroid/os/Looper;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/L0;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public d()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/L0;->f:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()J
    .locals 2

    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/L0;->i:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public f()Landroidx/media3/exoplayer/L0$b;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/L0;->a:Landroidx/media3/exoplayer/L0$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()LD1/V;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/L0;->d:LD1/V;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/L0;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public declared-synchronized i()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/L0;->n:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method public declared-synchronized j(Z)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/L0;->l:Z

    .line 3
    .line 4
    or-int/2addr p1, v0

    .line 5
    iput-boolean p1, p0, Landroidx/media3/exoplayer/L0;->l:Z

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Landroidx/media3/exoplayer/L0;->m:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    monitor-exit p0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    throw p1
.end method

.method public k()Landroidx/media3/exoplayer/L0;
    .locals 6

    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/L0;->k:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 6
    .line 7
    .line 8
    iget-wide v2, p0, Landroidx/media3/exoplayer/L0;->i:J

    .line 9
    .line 10
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    cmp-long v0, v2, v4

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-boolean v0, p0, Landroidx/media3/exoplayer/L0;->j:Z

    .line 20
    .line 21
    invoke-static {v0}, LG1/a;->a(Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iput-boolean v1, p0, Landroidx/media3/exoplayer/L0;->k:Z

    .line 25
    .line 26
    iget-object v0, p0, Landroidx/media3/exoplayer/L0;->b:Landroidx/media3/exoplayer/L0$a;

    .line 27
    .line 28
    invoke-interface {v0, p0}, Landroidx/media3/exoplayer/L0$a;->i(Landroidx/media3/exoplayer/L0;)V

    .line 29
    .line 30
    .line 31
    return-object p0
.end method

.method public l(Ljava/lang/Object;)Landroidx/media3/exoplayer/L0;
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/L0;->k:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Landroidx/media3/exoplayer/L0;->f:Ljava/lang/Object;

    .line 9
    .line 10
    return-object p0
.end method

.method public m(I)Landroidx/media3/exoplayer/L0;
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/L0;->k:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 6
    .line 7
    .line 8
    iput p1, p0, Landroidx/media3/exoplayer/L0;->e:I

    .line 9
    .line 10
    return-object p0
.end method

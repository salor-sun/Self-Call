.class public final LZ1/v;
.super LZ1/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ1/v$b;
    }
.end annotation


# instance fields
.field private final x:J

.field private y:LD1/A;


# direct methods
.method private constructor <init>(LD1/A;JLZ1/t;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LZ1/a;-><init>()V

    .line 3
    iput-object p1, p0, LZ1/v;->y:LD1/A;

    .line 4
    iput-wide p2, p0, LZ1/v;->x:J

    return-void
.end method

.method synthetic constructor <init>(LD1/A;JLZ1/t;LZ1/v$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LZ1/v;-><init>(LD1/A;JLZ1/t;)V

    return-void
.end method


# virtual methods
.method protected E(LI1/B;)V
    .locals 8

    .line 1
    new-instance v0, LZ1/f0;

    .line 2
    .line 3
    iget-wide v1, p0, LZ1/v;->x:J

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    invoke-virtual {p0}, LZ1/v;->f()LD1/A;

    .line 7
    .line 8
    .line 9
    move-result-object v7

    .line 10
    const/4 v3, 0x1

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    invoke-direct/range {v0 .. v7}, LZ1/f0;-><init>(JZZZLjava/lang/Object;LD1/A;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LZ1/a;->F(LD1/V;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method protected G()V
    .locals 0

    .line 1
    return-void
.end method

.method public declared-synchronized b(LD1/A;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, LZ1/v;->y:LD1/A;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw p1
.end method

.method public c(LD1/A;)Z
    .locals 4

    .line 1
    iget-object p1, p1, LD1/A;->b:LD1/A$h;

    .line 2
    .line 3
    invoke-virtual {p0}, LZ1/v;->f()LD1/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, LD1/A;->b:LD1/A$h;

    .line 8
    .line 9
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LD1/A$h;

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    iget-object v1, p1, LD1/A$h;->a:Landroid/net/Uri;

    .line 18
    .line 19
    iget-object v2, v0, LD1/A$h;->a:Landroid/net/Uri;

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    iget-object v1, p1, LD1/A$h;->b:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v0, v0, LD1/A$h;->b:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iget-wide v0, p1, LD1/A$h;->j:J

    .line 38
    .line 39
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    cmp-long p1, v0, v2

    .line 45
    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    invoke-static {v0, v1}, LG1/Y;->U0(J)J

    .line 49
    .line 50
    .line 51
    move-result-wide v0

    .line 52
    iget-wide v2, p0, LZ1/v;->x:J

    .line 53
    .line 54
    cmp-long p1, v0, v2

    .line 55
    .line 56
    if-nez p1, :cond_1

    .line 57
    .line 58
    :cond_0
    const/4 p1, 0x1

    .line 59
    return p1

    .line 60
    :cond_1
    const/4 p1, 0x0

    .line 61
    return p1
.end method

.method public declared-synchronized f()LD1/A;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LZ1/v;->y:LD1/A;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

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

.method public g(LZ1/C;)V
    .locals 0

    .line 1
    check-cast p1, LZ1/u;

    .line 2
    .line 3
    invoke-virtual {p1}, LZ1/u;->o()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public k()V
    .locals 0

    .line 1
    return-void
.end method

.method public u(LZ1/D$b;Ld2/b;J)LZ1/C;
    .locals 0

    .line 1
    invoke-virtual {p0}, LZ1/v;->f()LD1/A;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p1, LD1/A;->b:LD1/A$h;

    .line 6
    .line 7
    invoke-static {p2}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    iget-object p2, p1, LD1/A;->b:LD1/A$h;

    .line 11
    .line 12
    iget-object p2, p2, LD1/A$h;->b:Ljava/lang/String;

    .line 13
    .line 14
    const-string p3, "Externally loaded mediaItems require a MIME type."

    .line 15
    .line 16
    invoke-static {p2, p3}, LG1/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    new-instance p2, LZ1/u;

    .line 20
    .line 21
    iget-object p1, p1, LD1/A;->b:LD1/A$h;

    .line 22
    .line 23
    iget-object p3, p1, LD1/A$h;->a:Landroid/net/Uri;

    .line 24
    .line 25
    iget-object p1, p1, LD1/A$h;->b:Ljava/lang/String;

    .line 26
    .line 27
    const/4 p4, 0x0

    .line 28
    invoke-direct {p2, p3, p1, p4}, LZ1/u;-><init>(Landroid/net/Uri;Ljava/lang/String;LZ1/t;)V

    .line 29
    .line 30
    .line 31
    return-object p2
.end method

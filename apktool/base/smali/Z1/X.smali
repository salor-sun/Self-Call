.class public final LZ1/X;
.super LZ1/a;
.source "SourceFile"

# interfaces
.implements LZ1/W$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ1/X$b;
    }
.end annotation


# instance fields
.field private final A:Ld2/k;

.field private final B:I

.field private final C:I

.field private final D:LD1/v;

.field private final E:La8/q;

.field private F:Z

.field private G:J

.field private H:Z

.field private I:Z

.field private J:LI1/B;

.field private K:LD1/A;

.field private final x:LI1/f$a;

.field private final y:LZ1/Q$a;

.field private final z:LQ1/u;


# direct methods
.method private constructor <init>(LD1/A;LI1/f$a;LZ1/Q$a;LQ1/u;Ld2/k;IILD1/v;La8/q;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LZ1/a;-><init>()V

    .line 3
    iput-object p1, p0, LZ1/X;->K:LD1/A;

    .line 4
    iput-object p2, p0, LZ1/X;->x:LI1/f$a;

    .line 5
    iput-object p3, p0, LZ1/X;->y:LZ1/Q$a;

    .line 6
    iput-object p4, p0, LZ1/X;->z:LQ1/u;

    .line 7
    iput-object p5, p0, LZ1/X;->A:Ld2/k;

    .line 8
    iput p6, p0, LZ1/X;->B:I

    .line 9
    iput-object p8, p0, LZ1/X;->D:LD1/v;

    .line 10
    iput p7, p0, LZ1/X;->C:I

    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, LZ1/X;->F:Z

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    iput-wide p1, p0, LZ1/X;->G:J

    .line 13
    iput-object p9, p0, LZ1/X;->E:La8/q;

    return-void
.end method

.method synthetic constructor <init>(LD1/A;LI1/f$a;LZ1/Q$a;LQ1/u;Ld2/k;IILD1/v;La8/q;LZ1/X$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p9}, LZ1/X;-><init>(LD1/A;LI1/f$a;LZ1/Q$a;LQ1/u;Ld2/k;IILD1/v;La8/q;)V

    return-void
.end method

.method private H()LD1/A$h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ1/X;->f()LD1/A;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, LD1/A;->b:LD1/A$h;

    .line 6
    .line 7
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LD1/A$h;

    .line 12
    .line 13
    return-object v0
.end method

.method private I()V
    .locals 8

    .line 1
    new-instance v0, LZ1/f0;

    .line 2
    .line 3
    iget-wide v1, p0, LZ1/X;->G:J

    .line 4
    .line 5
    iget-boolean v3, p0, LZ1/X;->H:Z

    .line 6
    .line 7
    iget-boolean v5, p0, LZ1/X;->I:Z

    .line 8
    .line 9
    const/4 v6, 0x0

    .line 10
    invoke-virtual {p0}, LZ1/X;->f()LD1/A;

    .line 11
    .line 12
    .line 13
    move-result-object v7

    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-direct/range {v0 .. v7}, LZ1/f0;-><init>(JZZZLjava/lang/Object;LD1/A;)V

    .line 16
    .line 17
    .line 18
    iget-boolean v1, p0, LZ1/X;->F:Z

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    new-instance v1, LZ1/X$a;

    .line 23
    .line 24
    invoke-direct {v1, p0, v0}, LZ1/X$a;-><init>(LZ1/X;LD1/V;)V

    .line 25
    .line 26
    .line 27
    move-object v0, v1

    .line 28
    :cond_0
    invoke-virtual {p0, v0}, LZ1/a;->F(LD1/V;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method protected E(LI1/B;)V
    .locals 2

    .line 1
    iput-object p1, p0, LZ1/X;->J:LI1/B;

    .line 2
    .line 3
    iget-object p1, p0, LZ1/X;->z:LQ1/u;

    .line 4
    .line 5
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/os/Looper;

    .line 14
    .line 15
    invoke-virtual {p0}, LZ1/a;->C()LM1/K1;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {p1, v0, v1}, LQ1/u;->d(Landroid/os/Looper;LM1/K1;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, LZ1/X;->z:LQ1/u;

    .line 23
    .line 24
    invoke-interface {p1}, LQ1/u;->g()V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0}, LZ1/X;->I()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method protected G()V
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/X;->z:LQ1/u;

    .line 2
    .line 3
    invoke-interface {v0}, LQ1/u;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public declared-synchronized b(LD1/A;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p1, p0, LZ1/X;->K:LD1/A;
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
    .locals 5

    .line 1
    invoke-direct {p0}, LZ1/X;->H()LD1/A$h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p1, p1, LD1/A;->b:LD1/A$h;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object v1, p1, LD1/A$h;->a:Landroid/net/Uri;

    .line 10
    .line 11
    iget-object v2, v0, LD1/A$h;->a:Landroid/net/Uri;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-wide v1, p1, LD1/A$h;->j:J

    .line 20
    .line 21
    iget-wide v3, v0, LD1/A$h;->j:J

    .line 22
    .line 23
    cmp-long v1, v1, v3

    .line 24
    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    iget-object p1, p1, LD1/A$h;->f:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v0, v0, LD1/A$h;->f:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {p1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :cond_0
    const/4 p1, 0x0

    .line 40
    return p1
.end method

.method public declared-synchronized f()LD1/A;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LZ1/X;->K:LD1/A;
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
    check-cast p1, LZ1/W;

    .line 2
    .line 3
    invoke-virtual {p1}, LZ1/W;->f0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public i(JLh2/J;Z)V
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    cmp-long v0, p1, v0

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-wide p1, p0, LZ1/X;->G:J

    .line 11
    .line 12
    :cond_0
    invoke-interface {p3}, Lh2/J;->j()Z

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    iget-boolean v0, p0, LZ1/X;->F:Z

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    iget-wide v0, p0, LZ1/X;->G:J

    .line 21
    .line 22
    cmp-long v0, v0, p1

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    iget-boolean v0, p0, LZ1/X;->H:Z

    .line 27
    .line 28
    if-ne v0, p3, :cond_1

    .line 29
    .line 30
    iget-boolean v0, p0, LZ1/X;->I:Z

    .line 31
    .line 32
    if-ne v0, p4, :cond_1

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    iput-wide p1, p0, LZ1/X;->G:J

    .line 36
    .line 37
    iput-boolean p3, p0, LZ1/X;->H:Z

    .line 38
    .line 39
    iput-boolean p4, p0, LZ1/X;->I:Z

    .line 40
    .line 41
    const/4 p1, 0x0

    .line 42
    iput-boolean p1, p0, LZ1/X;->F:Z

    .line 43
    .line 44
    invoke-direct {p0}, LZ1/X;->I()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public k()V
    .locals 0

    .line 1
    return-void
.end method

.method public u(LZ1/D$b;Ld2/b;J)LZ1/C;
    .locals 17

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    iget-object v0, v8, LZ1/X;->x:LI1/f$a;

    .line 4
    .line 5
    invoke-interface {v0}, LI1/f$a;->a()LI1/f;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v0, v8, LZ1/X;->J:LI1/B;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {v2, v0}, LI1/f;->i(LI1/B;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-direct {v8}, LZ1/X;->H()LD1/A$h;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, LZ1/W;

    .line 21
    .line 22
    move-object v3, v1

    .line 23
    iget-object v1, v0, LD1/A$h;->a:Landroid/net/Uri;

    .line 24
    .line 25
    iget-object v4, v8, LZ1/X;->y:LZ1/Q$a;

    .line 26
    .line 27
    invoke-virtual {v8}, LZ1/a;->C()LM1/K1;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    invoke-interface {v4, v5}, LZ1/Q$a;->a(LM1/K1;)LZ1/Q;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    move-object v5, v3

    .line 36
    move-object v3, v4

    .line 37
    iget-object v4, v8, LZ1/X;->z:LQ1/u;

    .line 38
    .line 39
    move-object v6, v5

    .line 40
    invoke-virtual/range {p0 .. p1}, LZ1/a;->x(LZ1/D$b;)LQ1/t$a;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    move-object v7, v6

    .line 45
    iget-object v6, v8, LZ1/X;->A:Ld2/k;

    .line 46
    .line 47
    invoke-virtual/range {p0 .. p1}, LZ1/a;->z(LZ1/D$b;)LZ1/L$a;

    .line 48
    .line 49
    .line 50
    move-result-object v9

    .line 51
    iget-object v10, v0, LD1/A$h;->f:Ljava/lang/String;

    .line 52
    .line 53
    iget v11, v8, LZ1/X;->B:I

    .line 54
    .line 55
    iget v12, v8, LZ1/X;->C:I

    .line 56
    .line 57
    iget-object v13, v8, LZ1/X;->D:LD1/v;

    .line 58
    .line 59
    iget-wide v14, v0, LD1/A$h;->j:J

    .line 60
    .line 61
    invoke-static {v14, v15}, LG1/Y;->U0(J)J

    .line 62
    .line 63
    .line 64
    move-result-wide v14

    .line 65
    iget-object v0, v8, LZ1/X;->E:La8/q;

    .line 66
    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    invoke-interface {v0}, La8/q;->get()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Le2/a;

    .line 74
    .line 75
    :goto_0
    move-object/from16 v16, v0

    .line 76
    .line 77
    move-object v0, v7

    .line 78
    move-object v7, v9

    .line 79
    move-object/from16 v9, p2

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_1
    const/4 v0, 0x0

    .line 83
    goto :goto_0

    .line 84
    :goto_1
    invoke-direct/range {v0 .. v16}, LZ1/W;-><init>(Landroid/net/Uri;LI1/f;LZ1/Q;LQ1/u;LQ1/t$a;Ld2/k;LZ1/L$a;LZ1/W$c;Ld2/b;Ljava/lang/String;IILD1/v;JLe2/a;)V

    .line 85
    .line 86
    .line 87
    return-object v0
.end method

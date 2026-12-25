.class final Li0/S$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li0/b;
.implements LK0/d;
.implements LQa/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li0/S;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field private final synthetic q:Li0/S;

.field private final r:LQa/e;

.field private s:Lxc/m;

.field private t:Li0/s;

.field private final u:LQa/i;

.field final synthetic v:Li0/S;


# direct methods
.method public constructor <init>(Li0/S;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li0/S$a;->v:Li0/S;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Li0/S$a;->q:Li0/S;

    .line 7
    .line 8
    iput-object p2, p0, Li0/S$a;->r:LQa/e;

    .line 9
    .line 10
    sget-object p1, Li0/s;->r:Li0/s;

    .line 11
    .line 12
    iput-object p1, p0, Li0/S$a;->t:Li0/s;

    .line 13
    .line 14
    sget-object p1, LQa/j;->q:LQa/j;

    .line 15
    .line 16
    iput-object p1, p0, Li0/S$a;->u:LQa/i;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic P(Li0/S$a;Li0/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li0/S$a;->t:Li0/s;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic S(Li0/S$a;Lxc/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li0/S$a;->s:Lxc/m;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic z(Li0/S$a;)Lxc/m;
    .locals 0

    .line 1
    iget-object p0, p0, Li0/S$a;->s:Lxc/m;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public D0(JLkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p4, Li0/S$a$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Li0/S$a$c;

    .line 7
    .line 8
    iget v1, v0, Li0/S$a$c;->v:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Li0/S$a$c;->v:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Li0/S$a$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Li0/S$a$c;-><init>(Li0/S$a;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Li0/S$a$c;->t:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Li0/S$a$c;->v:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    :try_start_0
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Li0/t; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    return-object p4

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :try_start_1
    iput v3, v0, Li0/S$a$c;->v:I

    .line 54
    .line 55
    invoke-virtual {p0, p1, p2, p3, v0}, Li0/S$a;->n0(JLkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1
    :try_end_1
    .catch Li0/t; {:try_start_1 .. :try_end_1} :catch_0

    .line 59
    if-ne p1, v1, :cond_3

    .line 60
    .line 61
    return-object v1

    .line 62
    :cond_3
    return-object p1

    .line 63
    :catch_0
    const/4 p1, 0x0

    .line 64
    return-object p1
.end method

.method public H(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Li0/S$a;->v:Li0/S;

    .line 2
    .line 3
    invoke-static {v0}, Li0/S;->P1(Li0/S;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Li0/S$a;->v:Li0/S;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    invoke-static {v1}, Li0/S;->O1(Li0/S;)LI/c;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, p0}, LI/c;->r(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    sget-object v1, LMa/D;->a:LMa/D;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    monitor-exit v0

    .line 20
    iget-object v0, p0, Li0/S$a;->r:LQa/e;

    .line 21
    .line 22
    invoke-interface {v0, p1}, LQa/e;->H(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    monitor-exit v0

    .line 28
    throw p1
.end method

.method public L0(I)F
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->q:Li0/S;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK0/d;->L0(I)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public M(F)J
    .locals 2

    .line 1
    iget-object v0, p0, Li0/S$a;->q:Li0/S;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK0/l;->M(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public M0(F)F
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->q:Li0/S;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK0/d;->M0(F)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public O(J)F
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->q:Li0/S;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LK0/l;->O(J)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public P0()F
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->q:Li0/S;

    .line 2
    .line 3
    invoke-virtual {v0}, Li0/S;->P0()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public S0(F)F
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->q:Li0/S;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK0/d;->S0(F)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public T(F)J
    .locals 2

    .line 1
    iget-object v0, p0, Li0/S$a;->q:Li0/S;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK0/d;->T(F)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final X(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->s:Lxc/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lxc/m;->Q(Ljava/lang/Throwable;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Li0/S$a;->s:Lxc/m;

    .line 10
    .line 11
    return-void
.end method

.method public final Y(Li0/q;Li0/s;)V
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->t:Li0/s;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    iget-object p2, p0, Li0/S$a;->s:Lxc/m;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Li0/S$a;->s:Lxc/m;

    .line 11
    .line 12
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p2, p1}, LQa/e;->H(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public Z0(J)J
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->q:Li0/S;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LK0/d;->Z0(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public a()LQa/i;
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->u:LQa/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public f0()J
    .locals 2

    .line 1
    iget-object v0, p0, Li0/S$a;->v:Li0/S;

    .line 2
    .line 3
    invoke-virtual {v0}, Li0/S;->f0()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public g()J
    .locals 2

    .line 1
    iget-object v0, p0, Li0/S$a;->v:Li0/S;

    .line 2
    .line 3
    invoke-static {v0}, Li0/S;->M1(Li0/S;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getDensity()F
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->q:Li0/S;

    .line 2
    .line 3
    invoke-virtual {v0}, Li0/S;->getDensity()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getViewConfiguration()Landroidx/compose/ui/platform/d1;
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->v:Li0/S;

    .line 2
    .line 3
    invoke-virtual {v0}, Li0/S;->getViewConfiguration()Landroidx/compose/ui/platform/d1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i0(F)I
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->q:Li0/S;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LK0/d;->i0(F)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public m0(J)F
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->q:Li0/S;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LK0/d;->m0(J)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public n0(JLkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p4, Li0/S$a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Li0/S$a$a;

    .line 7
    .line 8
    iget v1, v0, Li0/S$a$a;->w:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Li0/S$a$a;->w:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Li0/S$a$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Li0/S$a$a;-><init>(Li0/S$a;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Li0/S$a$a;->u:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Li0/S$a$a;->w:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p1, v0, Li0/S$a$a;->t:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, Lxc/w0;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    move-object p2, v0

    .line 48
    goto :goto_2

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1

    .line 57
    :cond_2
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const-wide/16 v4, 0x0

    .line 61
    .line 62
    cmp-long p4, p1, v4

    .line 63
    .line 64
    if-gtz p4, :cond_3

    .line 65
    .line 66
    iget-object p4, p0, Li0/S$a;->s:Lxc/m;

    .line 67
    .line 68
    if-eqz p4, :cond_3

    .line 69
    .line 70
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 71
    .line 72
    new-instance v2, Li0/t;

    .line 73
    .line 74
    invoke-direct {v2, p1, p2}, Li0/t;-><init>(J)V

    .line 75
    .line 76
    .line 77
    invoke-static {v2}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-static {v2}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-interface {p4, v2}, LQa/e;->H(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    iget-object p4, p0, Li0/S$a;->v:Li0/S;

    .line 89
    .line 90
    invoke-virtual {p4}, Landroidx/compose/ui/e$c;->m1()Lxc/N;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    new-instance v7, Li0/S$a$b;

    .line 95
    .line 96
    const/4 p4, 0x0

    .line 97
    invoke-direct {v7, p1, p2, p0, p4}, Li0/S$a$b;-><init>(JLi0/S$a;LQa/e;)V

    .line 98
    .line 99
    .line 100
    const/4 v8, 0x3

    .line 101
    const/4 v9, 0x0

    .line 102
    const/4 v5, 0x0

    .line 103
    const/4 v6, 0x0

    .line 104
    invoke-static/range {v4 .. v9}, Lxc/i;->d(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/w0;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    :try_start_1
    iput-object p1, v0, Li0/S$a$a;->t:Ljava/lang/Object;

    .line 109
    .line 110
    iput v3, v0, Li0/S$a$a;->w:I

    .line 111
    .line 112
    invoke-interface {p3, p0, v0}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 116
    if-ne p4, v1, :cond_4

    .line 117
    .line 118
    return-object v1

    .line 119
    :cond_4
    :goto_1
    sget-object p2, Li0/c;->q:Li0/c;

    .line 120
    .line 121
    invoke-interface {p1, p2}, Lxc/w0;->j(Ljava/util/concurrent/CancellationException;)V

    .line 122
    .line 123
    .line 124
    return-object p4

    .line 125
    :goto_2
    sget-object p3, Li0/c;->q:Li0/c;

    .line 126
    .line 127
    invoke-interface {p1, p3}, Lxc/w0;->j(Ljava/util/concurrent/CancellationException;)V

    .line 128
    .line 129
    .line 130
    throw p2
.end method

.method public q0(Li0/s;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Lxc/o;

    .line 2
    .line 3
    invoke-static {p2}, LRa/b;->c(LQa/e;)LQa/e;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {v0, v1, v2}, Lxc/o;-><init>(LQa/e;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lxc/o;->D()V

    .line 12
    .line 13
    .line 14
    invoke-static {p0, p1}, Li0/S$a;->P(Li0/S$a;Li0/s;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0, v0}, Li0/S$a;->S(Li0/S$a;Lxc/m;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Lxc/o;->w()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-ne p1, v0, :cond_0

    .line 29
    .line 30
    invoke-static {p2}, LSa/h;->c(LQa/e;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-object p1
.end method

.method public u0()Li0/q;
    .locals 1

    .line 1
    iget-object v0, p0, Li0/S$a;->v:Li0/S;

    .line 2
    .line 3
    invoke-static {v0}, Li0/S;->N1(Li0/S;)Li0/q;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

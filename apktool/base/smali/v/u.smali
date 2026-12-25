.class public final Lv/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv/t;
.implements LK0/d;


# instance fields
.field private final synthetic q:LK0/d;

.field private r:Z

.field private s:Z

.field private final t:LGc/a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(LK0/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv/u;->q:LK0/d;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-static {p1}, LGc/g;->a(Z)LGc/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lv/u;->t:LGc/a;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public L0(I)F
    .locals 1

    .line 1
    iget-object v0, p0, Lv/u;->q:LK0/d;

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
    iget-object v0, p0, Lv/u;->q:LK0/d;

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
    iget-object v0, p0, Lv/u;->q:LK0/d;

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
    iget-object v0, p0, Lv/u;->q:LK0/d;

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
    iget-object v0, p0, Lv/u;->q:LK0/d;

    .line 2
    .line 3
    invoke-interface {v0}, LK0/l;->P0()F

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
    iget-object v0, p0, Lv/u;->q:LK0/d;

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
    iget-object v0, p0, Lv/u;->q:LK0/d;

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

.method public Z0(J)J
    .locals 1

    .line 1
    iget-object v0, p0, Lv/u;->q:LK0/d;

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

.method public final a()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lv/u;->s:Z

    .line 3
    .line 4
    iget-object v1, p0, Lv/u;->t:LGc/a;

    .line 5
    .line 6
    invoke-interface {v1}, LGc/a;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lv/u;->t:LGc/a;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-static {v1, v2, v0, v2}, LGc/a$a;->b(LGc/a;Ljava/lang/Object;ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lv/u;->r:Z

    .line 3
    .line 4
    iget-object v1, p0, Lv/u;->t:LGc/a;

    .line 5
    .line 6
    invoke-interface {v1}, LGc/a;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lv/u;->t:LGc/a;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-static {v1, v2, v0, v2}, LGc/a$a;->b(LGc/a;Ljava/lang/Object;ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public getDensity()F
    .locals 1

    .line 1
    iget-object v0, p0, Lv/u;->q:LK0/d;

    .line 2
    .line 3
    invoke-interface {v0}, LK0/d;->getDensity()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public i0(F)I
    .locals 1

    .line 1
    iget-object v0, p0, Lv/u;->q:LK0/d;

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
    iget-object v0, p0, Lv/u;->q:LK0/d;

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

.method public final o(LQa/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, Lv/u$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lv/u$a;

    .line 7
    .line 8
    iget v1, v0, Lv/u$a;->v:I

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
    iput v1, v0, Lv/u$a;->v:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lv/u$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lv/u$a;-><init>(Lv/u;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lv/u$a;->t:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lv/u$a;->v:I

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
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lv/u;->t:LGc/a;

    .line 54
    .line 55
    iput v3, v0, Lv/u$a;->v:I

    .line 56
    .line 57
    const/4 v2, 0x0

    .line 58
    invoke-static {p1, v2, v0, v3, v2}, LGc/a$a;->a(LGc/a;Ljava/lang/Object;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-ne p1, v1, :cond_3

    .line 63
    .line 64
    return-object v1

    .line 65
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 66
    iput-boolean p1, p0, Lv/u;->r:Z

    .line 67
    .line 68
    iput-boolean p1, p0, Lv/u;->s:Z

    .line 69
    .line 70
    sget-object p1, LMa/D;->a:LMa/D;

    .line 71
    .line 72
    return-object p1
.end method

.method public p0(LQa/e;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, Lv/u$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lv/u$b;

    .line 7
    .line 8
    iget v1, v0, Lv/u$b;->v:I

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
    iput v1, v0, Lv/u$b;->v:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lv/u$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lv/u$b;-><init>(Lv/u;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lv/u$b;->t:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lv/u$b;->v:I

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1

    .line 51
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-boolean p1, p0, Lv/u;->r:Z

    .line 55
    .line 56
    if-nez p1, :cond_4

    .line 57
    .line 58
    iget-boolean p1, p0, Lv/u;->s:Z

    .line 59
    .line 60
    if-nez p1, :cond_4

    .line 61
    .line 62
    iget-object p1, p0, Lv/u;->t:LGc/a;

    .line 63
    .line 64
    iput v4, v0, Lv/u$b;->v:I

    .line 65
    .line 66
    invoke-static {p1, v3, v0, v4, v3}, LGc/a$a;->a(LGc/a;Ljava/lang/Object;LQa/e;ILjava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v1, :cond_3

    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_3
    :goto_1
    iget-object p1, p0, Lv/u;->t:LGc/a;

    .line 74
    .line 75
    invoke-static {p1, v3, v4, v3}, LGc/a$a;->b(LGc/a;Ljava/lang/Object;ILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_4
    iget-boolean p1, p0, Lv/u;->r:Z

    .line 79
    .line 80
    invoke-static {p1}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    return-object p1
.end method

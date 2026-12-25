.class public abstract Lxc/W0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(JLxc/X;Lxc/w0;)Lxc/U0;
    .locals 1

    .line 1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v0, "Timed out waiting for "

    .line 7
    .line 8
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p0, " ms"

    .line 15
    .line 16
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    new-instance p1, Lxc/U0;

    .line 24
    .line 25
    invoke-direct {p1, p0, p3}, Lxc/U0;-><init>(Ljava/lang/String;Lxc/w0;)V

    .line 26
    .line 27
    .line 28
    return-object p1
.end method

.method private static final b(Lxc/V0;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LCc/z;->t:LQa/e;

    .line 2
    .line 3
    invoke-interface {v0}, LQa/e;->a()LQa/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lxc/Y;->b(LQa/i;)Lxc/X;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-wide v1, p0, Lxc/V0;->u:J

    .line 12
    .line 13
    invoke-virtual {p0}, Lxc/a;->a()LQa/i;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-interface {v0, v1, v2, p0, v3}, Lxc/X;->B0(JLjava/lang/Runnable;LQa/i;)Lxc/d0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {p0, v0}, Lxc/z0;->h(Lxc/w0;Lxc/d0;)Lxc/d0;

    .line 22
    .line 23
    .line 24
    invoke-static {p0, p0, p1}, LDc/b;->c(LCc/z;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static final c(JLkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p3, Lxc/W0$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lxc/W0$a;

    .line 7
    .line 8
    iget v1, v0, Lxc/W0$a;->x:I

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
    iput v1, v0, Lxc/W0$a;->x:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lxc/W0$a;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lxc/W0$a;-><init>(LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lxc/W0$a;->w:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lxc/W0$a;->x:I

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
    iget-object p0, v0, Lxc/W0$a;->v:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Lbb/D;

    .line 42
    .line 43
    iget-object p1, v0, Lxc/W0$a;->u:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, Lkotlin/jvm/functions/Function2;

    .line 46
    .line 47
    :try_start_0
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lxc/U0; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    return-object p3

    .line 51
    :catch_0
    move-exception p1

    .line 52
    goto :goto_2

    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const-wide/16 v5, 0x0

    .line 65
    .line 66
    cmp-long p3, p0, v5

    .line 67
    .line 68
    if-gtz p3, :cond_3

    .line 69
    .line 70
    return-object v3

    .line 71
    :cond_3
    new-instance p3, Lbb/D;

    .line 72
    .line 73
    invoke-direct {p3}, Lbb/D;-><init>()V

    .line 74
    .line 75
    .line 76
    :try_start_1
    iput-object p2, v0, Lxc/W0$a;->u:Ljava/lang/Object;

    .line 77
    .line 78
    iput-object p3, v0, Lxc/W0$a;->v:Ljava/lang/Object;

    .line 79
    .line 80
    iput-wide p0, v0, Lxc/W0$a;->t:J

    .line 81
    .line 82
    iput v4, v0, Lxc/W0$a;->x:I

    .line 83
    .line 84
    new-instance v2, Lxc/V0;

    .line 85
    .line 86
    invoke-direct {v2, p0, p1, v0}, Lxc/V0;-><init>(JLQa/e;)V

    .line 87
    .line 88
    .line 89
    iput-object v2, p3, Lbb/D;->q:Ljava/lang/Object;

    .line 90
    .line 91
    invoke-static {v2, p2}, Lxc/W0;->b(Lxc/V0;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    if-ne p0, p1, :cond_4

    .line 100
    .line 101
    invoke-static {v0}, LSa/h;->c(LQa/e;)V
    :try_end_1
    .catch Lxc/U0; {:try_start_1 .. :try_end_1} :catch_1

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :catch_1
    move-exception p1

    .line 106
    move-object p0, p3

    .line 107
    goto :goto_2

    .line 108
    :cond_4
    :goto_1
    if-ne p0, v1, :cond_5

    .line 109
    .line 110
    return-object v1

    .line 111
    :cond_5
    return-object p0

    .line 112
    :goto_2
    iget-object p2, p1, Lxc/U0;->q:Lxc/w0;

    .line 113
    .line 114
    iget-object p0, p0, Lbb/D;->q:Ljava/lang/Object;

    .line 115
    .line 116
    if-ne p2, p0, :cond_6

    .line 117
    .line 118
    return-object v3

    .line 119
    :cond_6
    throw p1
.end method

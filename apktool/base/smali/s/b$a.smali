.class final Ls/b$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls/b;->p(Ls/d;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:J

.field final synthetic B:Lkotlin/jvm/functions/Function1;

.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:I

.field final synthetic x:Ls/b;

.field final synthetic y:Ljava/lang/Object;

.field final synthetic z:Ls/d;


# direct methods
.method constructor <init>(Ls/b;Ljava/lang/Object;Ls/d;JLkotlin/jvm/functions/Function1;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls/b$a;->x:Ls/b;

    .line 2
    .line 3
    iput-object p2, p0, Ls/b$a;->y:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Ls/b$a;->z:Ls/d;

    .line 6
    .line 7
    iput-wide p4, p0, Ls/b$a;->A:J

    .line 8
    .line 9
    iput-object p6, p0, Ls/b$a;->B:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1, p7}, LSa/m;-><init>(ILQa/e;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private static final D(Ls/b;Ls/k;Lkotlin/jvm/functions/Function1;Lbb/z;Ls/h;)LMa/D;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ls/b;->j()Ls/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p4, v0}, Ls/S;->p(Ls/h;Ls/k;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p4}, Ls/h;->e()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p0, v0}, Ls/b;->a(Ls/b;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p4}, Ls/h;->e()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Ls/b;->j()Ls/k;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1, v0}, Ls/k;->v(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ls/k;->v(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    if-eqz p2, :cond_0

    .line 37
    .line 38
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-virtual {p4}, Ls/h;->a()V

    .line 42
    .line 43
    .line 44
    const/4 p0, 0x1

    .line 45
    iput-boolean p0, p3, Lbb/z;->q:Z

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    if-eqz p2, :cond_2

    .line 49
    .line 50
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    :cond_2
    :goto_0
    sget-object p0, LMa/D;->a:LMa/D;

    .line 54
    .line 55
    return-object p0
.end method

.method public static synthetic z(Ls/b;Ls/k;Lkotlin/jvm/functions/Function1;Lbb/z;Ls/h;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Ls/b$a;->D(Ls/b;Ls/k;Lkotlin/jvm/functions/Function1;Lbb/z;Ls/h;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final A(LQa/e;)LQa/e;
    .locals 8

    .line 1
    new-instance v0, Ls/b$a;

    .line 2
    .line 3
    iget-object v1, p0, Ls/b$a;->x:Ls/b;

    .line 4
    .line 5
    iget-object v2, p0, Ls/b$a;->y:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, p0, Ls/b$a;->z:Ls/d;

    .line 8
    .line 9
    iget-wide v4, p0, Ls/b$a;->A:J

    .line 10
    .line 11
    iget-object v6, p0, Ls/b$a;->B:Lkotlin/jvm/functions/Function1;

    .line 12
    .line 13
    move-object v7, p1

    .line 14
    invoke-direct/range {v0 .. v7}, Ls/b$a;-><init>(Ls/b;Ljava/lang/Object;Ls/d;JLkotlin/jvm/functions/Function1;LQa/e;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final C(LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Ls/b$a;->A(LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ls/b$a;

    .line 6
    .line 7
    sget-object v0, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ls/b$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQa/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ls/b$a;->C(LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v5, p0

    .line 2
    .line 3
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v6

    .line 7
    iget v0, v5, Ls/b$a;->w:I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    iget-object v0, v5, Ls/b$a;->v:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lbb/z;

    .line 17
    .line 18
    iget-object v1, v5, Ls/b$a;->u:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Ls/k;

    .line 21
    .line 22
    :try_start_0
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    goto/16 :goto_0

    .line 26
    .line 27
    :catch_0
    move-exception v0

    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 33
    .line 34
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_1
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :try_start_1
    iget-object v0, v5, Ls/b$a;->x:Ls/b;

    .line 42
    .line 43
    invoke-virtual {v0}, Ls/b;->j()Ls/k;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v2, v5, Ls/b$a;->x:Ls/b;

    .line 48
    .line 49
    invoke-virtual {v2}, Ls/b;->l()Ls/V;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v2}, Ls/V;->a()Lkotlin/jvm/functions/Function1;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    iget-object v3, v5, Ls/b$a;->y:Ljava/lang/Object;

    .line 58
    .line 59
    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Ls/q;

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Ls/k;->w(Ls/q;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, v5, Ls/b$a;->x:Ls/b;

    .line 69
    .line 70
    iget-object v2, v5, Ls/b$a;->z:Ls/d;

    .line 71
    .line 72
    invoke-interface {v2}, Ls/d;->g()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-static {v0, v2}, Ls/b;->d(Ls/b;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, v5, Ls/b$a;->x:Ls/b;

    .line 80
    .line 81
    invoke-static {v0, v1}, Ls/b;->c(Ls/b;Z)V

    .line 82
    .line 83
    .line 84
    iget-object v0, v5, Ls/b$a;->x:Ls/b;

    .line 85
    .line 86
    invoke-virtual {v0}, Ls/b;->j()Ls/k;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    const/16 v15, 0x17

    .line 91
    .line 92
    const/16 v16, 0x0

    .line 93
    .line 94
    const/4 v8, 0x0

    .line 95
    const/4 v9, 0x0

    .line 96
    const-wide/16 v10, 0x0

    .line 97
    .line 98
    const-wide/high16 v12, -0x8000000000000000L

    .line 99
    .line 100
    const/4 v14, 0x0

    .line 101
    invoke-static/range {v7 .. v16}, Ls/l;->b(Ls/k;Ljava/lang/Object;Ls/q;JJZILjava/lang/Object;)Ls/k;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    new-instance v7, Lbb/z;

    .line 106
    .line 107
    invoke-direct {v7}, Lbb/z;-><init>()V

    .line 108
    .line 109
    .line 110
    iget-object v2, v5, Ls/b$a;->z:Ls/d;

    .line 111
    .line 112
    move-object v4, v2

    .line 113
    iget-wide v2, v5, Ls/b$a;->A:J

    .line 114
    .line 115
    iget-object v8, v5, Ls/b$a;->x:Ls/b;

    .line 116
    .line 117
    iget-object v9, v5, Ls/b$a;->B:Lkotlin/jvm/functions/Function1;

    .line 118
    .line 119
    move-object v10, v4

    .line 120
    new-instance v4, Ls/a;

    .line 121
    .line 122
    invoke-direct {v4, v8, v0, v9, v7}, Ls/a;-><init>(Ls/b;Ls/k;Lkotlin/jvm/functions/Function1;Lbb/z;)V

    .line 123
    .line 124
    .line 125
    iput-object v0, v5, Ls/b$a;->u:Ljava/lang/Object;

    .line 126
    .line 127
    iput-object v7, v5, Ls/b$a;->v:Ljava/lang/Object;

    .line 128
    .line 129
    iput v1, v5, Ls/b$a;->w:I

    .line 130
    .line 131
    move-object v1, v10

    .line 132
    invoke-static/range {v0 .. v5}, Ls/S;->f(Ls/k;Ls/d;JLkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    if-ne v1, v6, :cond_2

    .line 137
    .line 138
    return-object v6

    .line 139
    :cond_2
    move-object v1, v0

    .line 140
    move-object v0, v7

    .line 141
    :goto_0
    iget-boolean v0, v0, Lbb/z;->q:Z

    .line 142
    .line 143
    if-eqz v0, :cond_3

    .line 144
    .line 145
    sget-object v0, Ls/e;->q:Ls/e;

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_3
    sget-object v0, Ls/e;->r:Ls/e;

    .line 149
    .line 150
    :goto_1
    iget-object v2, v5, Ls/b$a;->x:Ls/b;

    .line 151
    .line 152
    invoke-static {v2}, Ls/b;->b(Ls/b;)V

    .line 153
    .line 154
    .line 155
    new-instance v2, Ls/g;

    .line 156
    .line 157
    invoke-direct {v2, v1, v0}, Ls/g;-><init>(Ls/k;Ls/e;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 158
    .line 159
    .line 160
    return-object v2

    .line 161
    :goto_2
    iget-object v1, v5, Ls/b$a;->x:Ls/b;

    .line 162
    .line 163
    invoke-static {v1}, Ls/b;->b(Ls/b;)V

    .line 164
    .line 165
    .line 166
    throw v0
.end method

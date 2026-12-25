.class final LO8/g$g;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO8/g;-><init>(LM8/P0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:Ljava/lang/Object;

.field v:I

.field synthetic w:Ljava/lang/Object;

.field final synthetic x:LO8/g;


# direct methods
.method constructor <init>(LO8/g;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO8/g$g;->x:LO8/g;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance v0, LO8/g$g;

    .line 2
    .line 3
    iget-object v1, p0, LO8/g$g;->x:LO8/g;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, LO8/g$g;-><init>(LO8/g;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LO8/g$g;->w:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LO8/g$g;->w:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LM8/u1;

    .line 4
    .line 5
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v2, p0, LO8/g$g;->v:I

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    if-ne v2, v3, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LO8/g$g;->u:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Ljava/lang/String;

    .line 20
    .line 21
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    goto/16 :goto_1

    .line 25
    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto/16 :goto_2

    .line 28
    .line 29
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 32
    .line 33
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p1

    .line 37
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, LM8/u1;->a()LM8/u1$b;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    instance-of v2, p1, LM8/u1$b$a;

    .line 45
    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    check-cast p1, LM8/u1$b$a;

    .line 49
    .line 50
    invoke-virtual {p1}, LM8/u1$b$a;->a()LM8/v1;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, LM8/v1;->a()LM8/s1;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    invoke-virtual {p1}, LM8/s1;->e()Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    invoke-static {p1}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    check-cast p1, Ljava/lang/String;

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    move-object p1, v4

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    instance-of v2, p1, LM8/u1$b$b;

    .line 76
    .line 77
    if-eqz v2, :cond_a

    .line 78
    .line 79
    check-cast p1, LM8/u1$b$b;

    .line 80
    .line 81
    invoke-virtual {p1}, LM8/u1$b$b;->a()LM8/A1;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, LM8/A1;->a()LM8/y1;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-eqz p1, :cond_2

    .line 90
    .line 91
    invoke-virtual {p1}, LM8/y1;->g()Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-eqz p1, :cond_2

    .line 96
    .line 97
    invoke-static {p1}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    check-cast p1, Ljava/lang/String;

    .line 102
    .line 103
    :goto_0
    if-eqz p1, :cond_4

    .line 104
    .line 105
    iget-object v2, p0, LO8/g$g;->x:LO8/g;

    .line 106
    .line 107
    invoke-static {v2, p1}, LO8/g;->c(LO8/g;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    iget-object v2, p0, LO8/g$g;->x:LO8/g;

    .line 111
    .line 112
    invoke-static {v2, p1}, LO8/g;->o(LO8/g;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    :cond_4
    :try_start_1
    iget-object v2, p0, LO8/g$g;->x:LO8/g;

    .line 116
    .line 117
    invoke-static {v2}, LO8/g;->d(LO8/g;)LM8/P0;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-interface {v2}, LM8/P0;->m()LM8/Q;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {v2}, LM8/Q;->b()Lkotlin/jvm/functions/Function2;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    if-eqz v2, :cond_7

    .line 130
    .line 131
    invoke-static {v0}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    iput-object v5, p0, LO8/g$g;->w:Ljava/lang/Object;

    .line 136
    .line 137
    iput-object p1, p0, LO8/g$g;->u:Ljava/lang/Object;

    .line 138
    .line 139
    iput v3, p0, LO8/g$g;->v:I

    .line 140
    .line 141
    invoke-interface {v2, v0, p0}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 145
    if-ne v0, v1, :cond_5

    .line 146
    .line 147
    return-object v1

    .line 148
    :cond_5
    move-object v6, v0

    .line 149
    move-object v0, p1

    .line 150
    move-object p1, v6

    .line 151
    :goto_1
    :try_start_2
    check-cast p1, LM8/w1;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 152
    .line 153
    if-eqz p1, :cond_8

    .line 154
    .line 155
    if-eqz v0, :cond_6

    .line 156
    .line 157
    iget-object v1, p0, LO8/g$g;->x:LO8/g;

    .line 158
    .line 159
    invoke-static {v1, v0}, LO8/g;->l(LO8/g;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    :cond_6
    return-object p1

    .line 163
    :catchall_1
    move-exception v0

    .line 164
    move-object v6, v0

    .line 165
    move-object v0, p1

    .line 166
    move-object p1, v6

    .line 167
    goto :goto_2

    .line 168
    :cond_7
    move-object v0, p1

    .line 169
    :cond_8
    :try_start_3
    new-instance p1, LM8/T$f;

    .line 170
    .line 171
    invoke-direct {p1, v4, v3, v4}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 172
    .line 173
    .line 174
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 175
    :goto_2
    if-eqz v0, :cond_9

    .line 176
    .line 177
    iget-object v1, p0, LO8/g$g;->x:LO8/g;

    .line 178
    .line 179
    invoke-static {v1, v0}, LO8/g;->l(LO8/g;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    :cond_9
    throw p1

    .line 183
    :cond_a
    new-instance p1, LMa/n;

    .line 184
    .line 185
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 186
    .line 187
    .line 188
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM8/u1;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LO8/g$g;->z(LM8/u1;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(LM8/u1;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LO8/g$g;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LO8/g$g;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LO8/g$g;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

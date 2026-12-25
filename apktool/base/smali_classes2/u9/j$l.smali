.class final Lu9/j$l;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu9/j;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field final synthetic v:Lu9/j;

.field final synthetic w:Ljava/util/Map;

.field final synthetic x:LL9/s;


# direct methods
.method constructor <init>(Lu9/j;Ljava/util/Map;LL9/s;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$l;->v:Lu9/j;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/j$l;->w:Ljava/util/Map;

    .line 4
    .line 5
    iput-object p3, p0, Lu9/j$l;->x:LL9/s;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, LSa/m;-><init>(ILQa/e;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance p1, Lu9/j$l;

    .line 2
    .line 3
    iget-object v0, p0, Lu9/j$l;->v:Lu9/j;

    .line 4
    .line 5
    iget-object v1, p0, Lu9/j$l;->w:Ljava/util/Map;

    .line 6
    .line 7
    iget-object v2, p0, Lu9/j$l;->x:LL9/s;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, v2, p2}, Lu9/j$l;-><init>(Lu9/j;Ljava/util/Map;LL9/s;LQa/e;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lu9/j$l;->u:I

    .line 6
    .line 7
    const-string v2, "getBillingChoiceInfoAndroid"

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v3, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_2

    .line 18
    :catch_0
    move-exception p1

    .line 19
    goto/16 :goto_3

    .line 20
    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :try_start_1
    new-instance p1, LM8/E;

    .line 33
    .line 34
    iget-object v1, p0, Lu9/j$l;->v:Lu9/j;

    .line 35
    .line 36
    iget-object v4, p0, Lu9/j$l;->w:Ljava/util/Map;

    .line 37
    .line 38
    const-string v5, "billingProgram"

    .line 39
    .line 40
    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    instance-of v5, v4, Ljava/lang/String;

    .line 45
    .line 46
    const/4 v6, 0x0

    .line 47
    if-eqz v5, :cond_2

    .line 48
    .line 49
    check-cast v4, Ljava/lang/String;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    move-object v4, v6

    .line 53
    :goto_0
    if-nez v4, :cond_3

    .line 54
    .line 55
    const-string v4, "billing-choice"

    .line 56
    .line 57
    :cond_3
    invoke-static {v1, v4}, Lu9/j;->z(Lu9/j;Ljava/lang/String;)LM8/i;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    iget-object v4, p0, Lu9/j$l;->v:Lu9/j;

    .line 62
    .line 63
    iget-object v5, p0, Lu9/j$l;->w:Ljava/util/Map;

    .line 64
    .line 65
    const-string v7, "playBillingChoiceImageLayout"

    .line 66
    .line 67
    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    instance-of v7, v5, Ljava/lang/String;

    .line 72
    .line 73
    if-eqz v7, :cond_4

    .line 74
    .line 75
    check-cast v5, Ljava/lang/String;

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    move-object v5, v6

    .line 79
    :goto_1
    if-nez v5, :cond_5

    .line 80
    .line 81
    const-string v5, "rectangular-four-by-one"

    .line 82
    .line 83
    :cond_5
    invoke-static {v4, v5}, Lu9/j;->y(Lu9/j;Ljava/lang/String;)LM8/f;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    iget-object v5, p0, Lu9/j$l;->w:Ljava/util/Map;

    .line 88
    .line 89
    const-string v7, "userLocale"

    .line 90
    .line 91
    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    instance-of v7, v5, Ljava/lang/String;

    .line 96
    .line 97
    if-eqz v7, :cond_6

    .line 98
    .line 99
    move-object v6, v5

    .line 100
    check-cast v6, Ljava/lang/String;

    .line 101
    .line 102
    :cond_6
    invoke-direct {p1, v1, v4, v6}, LM8/E;-><init>(LM8/i;LM8/f;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iget-object v1, p0, Lu9/j$l;->v:Lu9/j;

    .line 106
    .line 107
    invoke-static {v1}, Lu9/j;->v(Lu9/j;)LO8/g;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    iput v3, p0, Lu9/j$l;->u:I

    .line 112
    .line 113
    invoke-virtual {v1, p1, p0}, LO8/g;->s(LM8/E;LQa/e;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    if-ne p1, v0, :cond_7

    .line 118
    .line 119
    return-object v0

    .line 120
    :cond_7
    :goto_2
    check-cast p1, LM8/g;

    .line 121
    .line 122
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 123
    .line 124
    const-string v1, "hasImageUrl"

    .line 125
    .line 126
    invoke-virtual {p1}, LM8/g;->a()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    invoke-static {v4}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    xor-int/2addr v3, v4

    .line 135
    invoke-static {v3}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-static {v1, v3}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-static {v1}, LNa/O;->f(Lkotlin/Pair;)Ljava/util/Map;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v0, v2, v1}, Lu9/g;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    iget-object v0, p0, Lu9/j$l;->x:LL9/s;

    .line 151
    .line 152
    invoke-virtual {p1}, LM8/g;->b()Ljava/util/Map;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-interface {v0, p1}, LL9/s;->f(Ljava/util/Map;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 157
    .line 158
    .line 159
    goto :goto_4

    .line 160
    :goto_3
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 161
    .line 162
    invoke-virtual {v0, v2, p1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 163
    .line 164
    .line 165
    iget-object v0, p0, Lu9/j$l;->x:LL9/s;

    .line 166
    .line 167
    sget-object v1, LM8/T$z;->z:LM8/T$z$a;

    .line 168
    .line 169
    invoke-virtual {v1}, LM8/T$z$a;->a()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-interface {v0, v1, v2, p1}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 178
    .line 179
    .line 180
    :goto_4
    sget-object p1, LMa/D;->a:LMa/D;

    .line 181
    .line 182
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lu9/j$l;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lu9/j$l;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/j$l;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/j$l;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

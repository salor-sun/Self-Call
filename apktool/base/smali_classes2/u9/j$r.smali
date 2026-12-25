.class final Lu9/j$r;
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
.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:Ljava/lang/Object;

.field x:I

.field final synthetic y:Lu9/j;

.field final synthetic z:LL9/s;


# direct methods
.method constructor <init>(Lu9/j;LL9/s;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$r;->y:Lu9/j;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/j$r;->z:LL9/s;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance p1, Lu9/j$r;

    .line 2
    .line 3
    iget-object v0, p0, Lu9/j$r;->y:Lu9/j;

    .line 4
    .line 5
    iget-object v1, p0, Lu9/j$r;->z:LL9/s;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, Lu9/j$r;-><init>(Lu9/j;LL9/s;LQa/e;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lu9/j$r;->x:I

    .line 6
    .line 7
    const-string v2, "endConnection"

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    const/4 v4, 0x1

    .line 11
    const/4 v5, 0x0

    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    if-eq v1, v4, :cond_1

    .line 15
    .line 16
    if-ne v1, v3, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lu9/j$r;->v:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, LL9/s;

    .line 21
    .line 22
    iget-object v1, p0, Lu9/j$r;->u:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, LGc/a;

    .line 25
    .line 26
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    goto :goto_2

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto/16 :goto_5

    .line 32
    .line 33
    :catch_0
    move-exception p1

    .line 34
    goto/16 :goto_3

    .line 35
    .line 36
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 39
    .line 40
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p1

    .line 44
    :cond_1
    iget-object v1, p0, Lu9/j$r;->w:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Lu9/j;

    .line 47
    .line 48
    iget-object v4, p0, Lu9/j$r;->v:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v4, LL9/s;

    .line 51
    .line 52
    iget-object v6, p0, Lu9/j$r;->u:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v6, LGc/a;

    .line 55
    .line 56
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    move-object p1, v6

    .line 60
    move-object v6, v1

    .line 61
    move-object v1, v4

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lu9/j$r;->y:Lu9/j;

    .line 67
    .line 68
    invoke-static {p1}, Lu9/j;->p(Lu9/j;)LGc/a;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-object v1, p0, Lu9/j$r;->z:LL9/s;

    .line 73
    .line 74
    iget-object v6, p0, Lu9/j$r;->y:Lu9/j;

    .line 75
    .line 76
    iput-object p1, p0, Lu9/j$r;->u:Ljava/lang/Object;

    .line 77
    .line 78
    iput-object v1, p0, Lu9/j$r;->v:Ljava/lang/Object;

    .line 79
    .line 80
    iput-object v6, p0, Lu9/j$r;->w:Ljava/lang/Object;

    .line 81
    .line 82
    iput v4, p0, Lu9/j$r;->x:I

    .line 83
    .line 84
    invoke-interface {p1, v5, p0}, LGc/a;->c(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    if-ne v4, v0, :cond_3

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    :goto_0
    :try_start_1
    new-instance v4, Lu9/j$r$a;

    .line 92
    .line 93
    invoke-direct {v4, v6, v5}, Lu9/j$r$a;-><init>(Lu9/j;LQa/e;)V

    .line 94
    .line 95
    .line 96
    new-instance v7, Lu9/j$r$b;

    .line 97
    .line 98
    invoke-direct {v7, v6}, Lu9/j$r$b;-><init>(Lu9/j;)V

    .line 99
    .line 100
    .line 101
    iput-object p1, p0, Lu9/j$r;->u:Ljava/lang/Object;

    .line 102
    .line 103
    iput-object v1, p0, Lu9/j$r;->v:Ljava/lang/Object;

    .line 104
    .line 105
    iput-object v5, p0, Lu9/j$r;->w:Ljava/lang/Object;

    .line 106
    .line 107
    iput v3, p0, Lu9/j$r;->x:I

    .line 108
    .line 109
    invoke-static {v4, v7, p0}, Lu9/k;->b(Lkotlin/jvm/functions/Function1;Lab/a;LQa/e;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 113
    if-ne v3, v0, :cond_4

    .line 114
    .line 115
    :goto_1
    return-object v0

    .line 116
    :cond_4
    move-object v0, v1

    .line 117
    move-object v1, p1

    .line 118
    move-object p1, v3

    .line 119
    :goto_2
    :try_start_2
    check-cast p1, Ljava/lang/Boolean;

    .line 120
    .line 121
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    sget-object v3, Lu9/g;->a:Lu9/g;

    .line 126
    .line 127
    invoke-static {p1}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    invoke-virtual {v3, v2, v4}, Lu9/g;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    invoke-interface {v0, p1}, LL9/s;->a(Z)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 135
    .line 136
    .line 137
    goto :goto_4

    .line 138
    :catchall_1
    move-exception v0

    .line 139
    move-object v1, p1

    .line 140
    move-object p1, v0

    .line 141
    goto :goto_5

    .line 142
    :catch_1
    move-exception v0

    .line 143
    move-object v8, v1

    .line 144
    move-object v1, p1

    .line 145
    move-object p1, v0

    .line 146
    move-object v0, v8

    .line 147
    :goto_3
    :try_start_3
    sget-object v3, Lu9/g;->a:Lu9/g;

    .line 148
    .line 149
    invoke-virtual {v3, v2, p1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 150
    .line 151
    .line 152
    invoke-static {p1}, Lu9/k;->a(Ljava/lang/Exception;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    invoke-interface {v0, v2, v3, p1}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 161
    .line 162
    .line 163
    :goto_4
    sget-object p1, LMa/D;->a:LMa/D;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 164
    .line 165
    invoke-interface {v1, v5}, LGc/a;->e(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    sget-object p1, LMa/D;->a:LMa/D;

    .line 169
    .line 170
    return-object p1

    .line 171
    :goto_5
    invoke-interface {v1, v5}, LGc/a;->e(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    throw p1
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
    invoke-virtual {p0, p1, p2}, Lu9/j$r;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lu9/j$r;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/j$r;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/j$r;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

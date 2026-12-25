.class final LU9/p$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU9/p;->a(LL9/c;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic A:LU9/p;

.field final synthetic B:Ljava/lang/String;

.field final synthetic C:[Ljava/lang/Object;

.field final synthetic D:LL9/c;

.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:Ljava/lang/Object;

.field x:I

.field private synthetic y:Ljava/lang/Object;

.field final synthetic z:Lexpo/modules/kotlin/jni/PromiseImpl;


# direct methods
.method constructor <init>(Lexpo/modules/kotlin/jni/PromiseImpl;LU9/p;Ljava/lang/String;[Ljava/lang/Object;LL9/c;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU9/p$a;->z:Lexpo/modules/kotlin/jni/PromiseImpl;

    .line 2
    .line 3
    iput-object p2, p0, LU9/p$a;->A:LU9/p;

    .line 4
    .line 5
    iput-object p3, p0, LU9/p$a;->B:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LU9/p$a;->C:[Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p5, p0, LU9/p$a;->D:LL9/c;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, LSa/m;-><init>(ILQa/e;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 7

    .line 1
    new-instance v0, LU9/p$a;

    .line 2
    .line 3
    iget-object v1, p0, LU9/p$a;->z:Lexpo/modules/kotlin/jni/PromiseImpl;

    .line 4
    .line 5
    iget-object v2, p0, LU9/p$a;->A:LU9/p;

    .line 6
    .line 7
    iget-object v3, p0, LU9/p$a;->B:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, LU9/p$a;->C:[Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v5, p0, LU9/p$a;->D:LL9/c;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, LU9/p$a;-><init>(Lexpo/modules/kotlin/jni/PromiseImpl;LU9/p;Ljava/lang/String;[Ljava/lang/Object;LL9/c;LQa/e;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, v0, LU9/p$a;->y:Ljava/lang/Object;

    .line 18
    .line 19
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LU9/p$a;->x:I

    .line 6
    .line 7
    const-string v2, "getCode(...)"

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
    iget-object v0, p0, LU9/p$a;->w:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lexpo/modules/kotlin/jni/PromiseImpl;

    .line 17
    .line 18
    iget-object v1, p0, LU9/p$a;->v:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v1, Ljava/lang/String;

    .line 21
    .line 22
    iget-object v3, p0, LU9/p$a;->u:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v3, LU9/p;

    .line 25
    .line 26
    iget-object v4, p0, LU9/p$a;->y:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v4, Lxc/N;

    .line 29
    .line 30
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    move-object p1, v0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 40
    .line 41
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1

    .line 45
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, LU9/p$a;->y:Ljava/lang/Object;

    .line 49
    .line 50
    move-object v4, p1

    .line 51
    check-cast v4, Lxc/N;

    .line 52
    .line 53
    :try_start_1
    iget-object v5, p0, LU9/p$a;->A:LU9/p;

    .line 54
    .line 55
    iget-object v1, p0, LU9/p$a;->B:Ljava/lang/String;

    .line 56
    .line 57
    iget-object v6, p0, LU9/p$a;->C:[Ljava/lang/Object;

    .line 58
    .line 59
    iget-object v7, p0, LU9/p$a;->D:LL9/c;

    .line 60
    .line 61
    iget-object p1, p0, LU9/p$a;->z:Lexpo/modules/kotlin/jni/PromiseImpl;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 62
    .line 63
    :try_start_2
    invoke-static {v5}, LU9/p;->p(LU9/p;)Lab/o;

    .line 64
    .line 65
    .line 66
    move-result-object v11

    .line 67
    const/4 v9, 0x4

    .line 68
    const/4 v10, 0x0

    .line 69
    const/4 v8, 0x0

    .line 70
    invoke-static/range {v5 .. v10}, LU9/a;->c(LU9/a;[Ljava/lang/Object;LL9/c;ZILjava/lang/Object;)[Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    iput-object v4, p0, LU9/p$a;->y:Ljava/lang/Object;

    .line 75
    .line 76
    iput-object v5, p0, LU9/p$a;->u:Ljava/lang/Object;

    .line 77
    .line 78
    iput-object v1, p0, LU9/p$a;->v:Ljava/lang/Object;

    .line 79
    .line 80
    iput-object p1, p0, LU9/p$a;->w:Ljava/lang/Object;

    .line 81
    .line 82
    iput v3, p0, LU9/p$a;->x:I

    .line 83
    .line 84
    invoke-interface {v11, v4, v6, p0}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 88
    if-ne v3, v0, :cond_2

    .line 89
    .line 90
    return-object v0

    .line 91
    :cond_2
    move-object v0, p1

    .line 92
    move-object p1, v3

    .line 93
    move-object v3, v5

    .line 94
    :goto_0
    :try_start_3
    invoke-static {v4}, Lxc/O;->g(Lxc/N;)Z

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    if-eqz v4, :cond_3

    .line 99
    .line 100
    invoke-virtual {v0, p1}, Lexpo/modules/kotlin/jni/PromiseImpl;->resolve(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_3
    sget-object p1, LMa/D;->a:LMa/D;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 104
    .line 105
    goto/16 :goto_6

    .line 106
    .line 107
    :catchall_1
    move-exception v0

    .line 108
    move-object p1, v0

    .line 109
    move-object v3, v5

    .line 110
    :goto_1
    :try_start_4
    instance-of v0, p1, Lexpo/modules/kotlin/exception/CodedException;

    .line 111
    .line 112
    if-nez v0, :cond_5

    .line 113
    .line 114
    instance-of v0, p1, Ld9/a;

    .line 115
    .line 116
    if-eqz v0, :cond_4

    .line 117
    .line 118
    new-instance v0, Lexpo/modules/kotlin/exception/CodedException;

    .line 119
    .line 120
    move-object v4, p1

    .line 121
    check-cast v4, Ld9/a;

    .line 122
    .line 123
    invoke-virtual {v4}, Ld9/a;->a()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-static {v4, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    move-object v5, p1

    .line 131
    check-cast v5, Ld9/a;

    .line 132
    .line 133
    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    check-cast p1, Ld9/a;

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-direct {v0, v4, v5, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :catchall_2
    move-exception v0

    .line 148
    move-object p1, v0

    .line 149
    goto :goto_3

    .line 150
    :cond_4
    new-instance v0, Lexpo/modules/kotlin/exception/UnexpectedException;

    .line 151
    .line 152
    invoke-direct {v0, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    .line 153
    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_5
    move-object v0, p1

    .line 157
    check-cast v0, Lexpo/modules/kotlin/exception/CodedException;

    .line 158
    .line 159
    :goto_2
    new-instance p1, LT9/o;

    .line 160
    .line 161
    invoke-virtual {v3}, LU9/a;->g()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-direct {p1, v3, v1, v0}, LT9/o;-><init>(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/kotlin/exception/CodedException;)V

    .line 166
    .line 167
    .line 168
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 169
    :goto_3
    iget-object v0, p0, LU9/p$a;->z:Lexpo/modules/kotlin/jni/PromiseImpl;

    .line 170
    .line 171
    invoke-virtual {v0}, Lexpo/modules/kotlin/jni/PromiseImpl;->j()Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-nez v0, :cond_8

    .line 176
    .line 177
    iget-object v0, p0, LU9/p$a;->z:Lexpo/modules/kotlin/jni/PromiseImpl;

    .line 178
    .line 179
    instance-of v1, p1, Lexpo/modules/kotlin/exception/CodedException;

    .line 180
    .line 181
    if-eqz v1, :cond_6

    .line 182
    .line 183
    check-cast p1, Lexpo/modules/kotlin/exception/CodedException;

    .line 184
    .line 185
    goto :goto_5

    .line 186
    :cond_6
    instance-of v1, p1, Ld9/a;

    .line 187
    .line 188
    if-eqz v1, :cond_7

    .line 189
    .line 190
    new-instance v1, Lexpo/modules/kotlin/exception/CodedException;

    .line 191
    .line 192
    check-cast p1, Ld9/a;

    .line 193
    .line 194
    invoke-virtual {p1}, Ld9/a;->a()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    invoke-static {v3, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    invoke-direct {v1, v3, v2, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 210
    .line 211
    .line 212
    :goto_4
    move-object p1, v1

    .line 213
    goto :goto_5

    .line 214
    :cond_7
    new-instance v1, Lexpo/modules/kotlin/exception/UnexpectedException;

    .line 215
    .line 216
    invoke-direct {v1, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    .line 217
    .line 218
    .line 219
    goto :goto_4

    .line 220
    :goto_5
    invoke-virtual {v0, p1}, Lexpo/modules/kotlin/jni/PromiseImpl;->h(Lexpo/modules/kotlin/exception/CodedException;)V

    .line 221
    .line 222
    .line 223
    :goto_6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 224
    .line 225
    return-object p1

    .line 226
    :cond_8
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
    invoke-virtual {p0, p1, p2}, LU9/p$a;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LU9/p$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LU9/p$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LU9/p$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

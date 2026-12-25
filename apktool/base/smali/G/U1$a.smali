.class final LG/U1$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/U1;->c(Lab/a;)LAc/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field A:I

.field private synthetic B:Ljava/lang/Object;

.field final synthetic C:Lab/a;

.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:Ljava/lang/Object;

.field x:Ljava/lang/Object;

.field y:Ljava/lang/Object;

.field z:I


# direct methods
.method constructor <init>(Lab/a;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG/U1$a;->C:Lab/a;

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

.method public static synthetic A(Lq/P;Ljava/lang/Object;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LG/U1$a;->D(Lq/P;Ljava/lang/Object;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final D(Lq/P;Ljava/lang/Object;)LMa/D;
    .locals 2

    .line 1
    instance-of v0, p1, LQ/W;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LQ/W;

    .line 7
    .line 8
    const/4 v1, 0x4

    .line 9
    invoke-static {v1}, LQ/h;->a(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, LQ/W;->t(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0, p1}, Lq/P;->h(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    sget-object p0, LMa/D;->a:LMa/D;

    .line 20
    .line 21
    return-object p0
.end method

.method private static final E(Lzc/g;Ljava/util/Set;LQ/l;)LMa/D;
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    instance-of v1, v0, LI/e;

    .line 4
    .line 5
    const/4 v2, 0x4

    .line 6
    if-eqz v1, :cond_3

    .line 7
    .line 8
    move-object v1, v0

    .line 9
    check-cast v1, LI/e;

    .line 10
    .line 11
    invoke-virtual {v1}, LI/e;->a()Lq/b0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v3, v1, Lq/b0;->b:[Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v1, v1, Lq/b0;->a:[J

    .line 18
    .line 19
    array-length v4, v1

    .line 20
    add-int/lit8 v4, v4, -0x2

    .line 21
    .line 22
    if-ltz v4, :cond_7

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    move v6, v5

    .line 26
    :goto_0
    aget-wide v7, v1, v6

    .line 27
    .line 28
    not-long v9, v7

    .line 29
    const/4 v11, 0x7

    .line 30
    shl-long/2addr v9, v11

    .line 31
    and-long/2addr v9, v7

    .line 32
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    and-long/2addr v9, v11

    .line 38
    cmp-long v9, v9, v11

    .line 39
    .line 40
    if-eqz v9, :cond_2

    .line 41
    .line 42
    sub-int v9, v6, v4

    .line 43
    .line 44
    not-int v9, v9

    .line 45
    ushr-int/lit8 v9, v9, 0x1f

    .line 46
    .line 47
    const/16 v10, 0x8

    .line 48
    .line 49
    rsub-int/lit8 v9, v9, 0x8

    .line 50
    .line 51
    move v11, v5

    .line 52
    :goto_1
    if-ge v11, v9, :cond_1

    .line 53
    .line 54
    const-wide/16 v12, 0xff

    .line 55
    .line 56
    and-long/2addr v12, v7

    .line 57
    const-wide/16 v14, 0x80

    .line 58
    .line 59
    cmp-long v12, v12, v14

    .line 60
    .line 61
    if-gez v12, :cond_0

    .line 62
    .line 63
    shl-int/lit8 v12, v6, 0x3

    .line 64
    .line 65
    add-int/2addr v12, v11

    .line 66
    aget-object v12, v3, v12

    .line 67
    .line 68
    instance-of v13, v12, LQ/W;

    .line 69
    .line 70
    if-eqz v13, :cond_6

    .line 71
    .line 72
    check-cast v12, LQ/W;

    .line 73
    .line 74
    invoke-static {v2}, LQ/h;->a(I)I

    .line 75
    .line 76
    .line 77
    move-result v13

    .line 78
    invoke-virtual {v12, v13}, LQ/W;->m(I)Z

    .line 79
    .line 80
    .line 81
    move-result v12

    .line 82
    if-eqz v12, :cond_0

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_0
    shr-long/2addr v7, v10

    .line 86
    add-int/lit8 v11, v11, 0x1

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_1
    if-ne v9, v10, :cond_7

    .line 90
    .line 91
    :cond_2
    if-eq v6, v4, :cond_7

    .line 92
    .line 93
    add-int/lit8 v6, v6, 0x1

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_3
    move-object v1, v0

    .line 97
    check-cast v1, Ljava/lang/Iterable;

    .line 98
    .line 99
    instance-of v3, v1, Ljava/util/Collection;

    .line 100
    .line 101
    if-eqz v3, :cond_4

    .line 102
    .line 103
    move-object v3, v1

    .line 104
    check-cast v3, Ljava/util/Collection;

    .line 105
    .line 106
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-eqz v3, :cond_4

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_4
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    :cond_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-eqz v3, :cond_7

    .line 122
    .line 123
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    instance-of v4, v3, LQ/W;

    .line 128
    .line 129
    if-eqz v4, :cond_6

    .line 130
    .line 131
    check-cast v3, LQ/W;

    .line 132
    .line 133
    invoke-static {v2}, LQ/h;->a(I)I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    invoke-virtual {v3, v4}, LQ/W;->m(I)Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    if-eqz v3, :cond_5

    .line 142
    .line 143
    :cond_6
    :goto_2
    invoke-interface/range {p0 .. p1}, Lzc/w;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    :cond_7
    :goto_3
    sget-object v0, LMa/D;->a:LMa/D;

    .line 147
    .line 148
    return-object v0
.end method

.method public static synthetic z(Lzc/g;Ljava/util/Set;LQ/l;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LG/U1$a;->E(Lzc/g;Ljava/util/Set;LQ/l;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final C(LAc/d;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LG/U1$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LG/U1$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LG/U1$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance v0, LG/U1$a;

    .line 2
    .line 3
    iget-object v1, p0, LG/U1$a;->C:Lab/a;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, LG/U1$a;-><init>(Lab/a;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LG/U1$a;->B:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LG/U1$a;->A:I

    .line 6
    .line 7
    const/4 v2, 0x3

    .line 8
    const/4 v3, 0x2

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v5, :cond_2

    .line 14
    .line 15
    if-eq v1, v3, :cond_1

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, LG/U1$a;->y:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v6, p0, LG/U1$a;->x:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v6, LQ/g;

    .line 24
    .line 25
    iget-object v7, p0, LG/U1$a;->w:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v7, Lzc/g;

    .line 28
    .line 29
    iget-object v8, p0, LG/U1$a;->v:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v8, Lkotlin/jvm/functions/Function1;

    .line 32
    .line 33
    iget-object v9, p0, LG/U1$a;->u:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v9, Lq/P;

    .line 36
    .line 37
    iget-object v10, p0, LG/U1$a;->B:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v10, LAc/d;

    .line 40
    .line 41
    :goto_0
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    .line 43
    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto/16 :goto_8

    .line 48
    .line 49
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1

    .line 57
    :cond_1
    iget v1, p0, LG/U1$a;->z:I

    .line 58
    .line 59
    iget-object v6, p0, LG/U1$a;->y:Ljava/lang/Object;

    .line 60
    .line 61
    iget-object v7, p0, LG/U1$a;->x:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v7, LQ/g;

    .line 64
    .line 65
    iget-object v8, p0, LG/U1$a;->w:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v8, Lzc/g;

    .line 68
    .line 69
    iget-object v9, p0, LG/U1$a;->v:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v9, Lkotlin/jvm/functions/Function1;

    .line 72
    .line 73
    iget-object v10, p0, LG/U1$a;->u:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v10, Lq/P;

    .line 76
    .line 77
    iget-object v11, p0, LG/U1$a;->B:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v11, LAc/d;

    .line 80
    .line 81
    :try_start_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 82
    .line 83
    .line 84
    goto/16 :goto_2

    .line 85
    .line 86
    :catchall_1
    move-exception p1

    .line 87
    move-object v6, v7

    .line 88
    goto/16 :goto_8

    .line 89
    .line 90
    :cond_2
    iget-object v1, p0, LG/U1$a;->y:Ljava/lang/Object;

    .line 91
    .line 92
    iget-object v6, p0, LG/U1$a;->x:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v6, LQ/g;

    .line 95
    .line 96
    iget-object v7, p0, LG/U1$a;->w:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v7, Lzc/g;

    .line 99
    .line 100
    iget-object v8, p0, LG/U1$a;->v:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v8, Lkotlin/jvm/functions/Function1;

    .line 103
    .line 104
    iget-object v9, p0, LG/U1$a;->u:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v9, Lq/P;

    .line 107
    .line 108
    iget-object v10, p0, LG/U1$a;->B:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v10, LAc/d;

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_3
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iget-object p1, p0, LG/U1$a;->B:Ljava/lang/Object;

    .line 117
    .line 118
    move-object v10, p1

    .line 119
    check-cast v10, LAc/d;

    .line 120
    .line 121
    new-instance v9, Lq/P;

    .line 122
    .line 123
    const/4 p1, 0x0

    .line 124
    invoke-direct {v9, v4, v5, p1}, Lq/P;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 125
    .line 126
    .line 127
    new-instance v8, LG/S1;

    .line 128
    .line 129
    invoke-direct {v8, v9}, LG/S1;-><init>(Lq/P;)V

    .line 130
    .line 131
    .line 132
    const v1, 0x7fffffff

    .line 133
    .line 134
    .line 135
    const/4 v6, 0x6

    .line 136
    invoke-static {v1, p1, p1, v6, p1}, Lzc/j;->b(ILzc/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lzc/g;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    sget-object p1, LQ/l;->e:LQ/l$a;

    .line 141
    .line 142
    new-instance v1, LG/T1;

    .line 143
    .line 144
    invoke-direct {v1, v7}, LG/T1;-><init>(Lzc/g;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p1, v1}, LQ/l$a;->h(Lkotlin/jvm/functions/Function2;)LQ/g;

    .line 148
    .line 149
    .line 150
    move-result-object v6

    .line 151
    :try_start_2
    invoke-virtual {p1, v8}, LQ/l$a;->p(Lkotlin/jvm/functions/Function1;)LQ/l;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    iget-object v1, p0, LG/U1$a;->C:Lab/a;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 156
    .line 157
    :try_start_3
    invoke-virtual {p1}, LQ/l;->l()LQ/l;

    .line 158
    .line 159
    .line 160
    move-result-object v11
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 161
    :try_start_4
    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    .line 165
    :try_start_5
    invoke-virtual {p1, v11}, LQ/l;->s(LQ/l;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 166
    .line 167
    .line 168
    :try_start_6
    invoke-virtual {p1}, LQ/l;->d()V

    .line 169
    .line 170
    .line 171
    iput-object v10, p0, LG/U1$a;->B:Ljava/lang/Object;

    .line 172
    .line 173
    iput-object v9, p0, LG/U1$a;->u:Ljava/lang/Object;

    .line 174
    .line 175
    iput-object v8, p0, LG/U1$a;->v:Ljava/lang/Object;

    .line 176
    .line 177
    iput-object v7, p0, LG/U1$a;->w:Ljava/lang/Object;

    .line 178
    .line 179
    iput-object v6, p0, LG/U1$a;->x:Ljava/lang/Object;

    .line 180
    .line 181
    iput-object v1, p0, LG/U1$a;->y:Ljava/lang/Object;

    .line 182
    .line 183
    iput v5, p0, LG/U1$a;->A:I

    .line 184
    .line 185
    invoke-interface {v10, v1, p0}, LAc/d;->d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    if-ne p1, v0, :cond_4

    .line 190
    .line 191
    goto/16 :goto_5

    .line 192
    .line 193
    :cond_4
    :goto_1
    iput-object v10, p0, LG/U1$a;->B:Ljava/lang/Object;

    .line 194
    .line 195
    iput-object v9, p0, LG/U1$a;->u:Ljava/lang/Object;

    .line 196
    .line 197
    iput-object v8, p0, LG/U1$a;->v:Ljava/lang/Object;

    .line 198
    .line 199
    iput-object v7, p0, LG/U1$a;->w:Ljava/lang/Object;

    .line 200
    .line 201
    iput-object v6, p0, LG/U1$a;->x:Ljava/lang/Object;

    .line 202
    .line 203
    iput-object v1, p0, LG/U1$a;->y:Ljava/lang/Object;

    .line 204
    .line 205
    iput v4, p0, LG/U1$a;->z:I

    .line 206
    .line 207
    iput v3, p0, LG/U1$a;->A:I

    .line 208
    .line 209
    invoke-interface {v7, p0}, Lzc/v;->g(LQa/e;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 213
    if-ne p1, v0, :cond_5

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_5
    move-object v11, v10

    .line 217
    move-object v10, v9

    .line 218
    move-object v9, v8

    .line 219
    move-object v8, v7

    .line 220
    move-object v7, v6

    .line 221
    move-object v6, v1

    .line 222
    move v1, v4

    .line 223
    :goto_2
    :try_start_7
    check-cast p1, Ljava/util/Set;

    .line 224
    .line 225
    :cond_6
    if-nez v1, :cond_8

    .line 226
    .line 227
    invoke-static {v10, p1}, LG/U1;->a(Lq/P;Ljava/util/Set;)Z

    .line 228
    .line 229
    .line 230
    move-result p1

    .line 231
    if-eqz p1, :cond_7

    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_7
    move v1, v4

    .line 235
    goto :goto_4

    .line 236
    :cond_8
    :goto_3
    move v1, v5

    .line 237
    :goto_4
    invoke-interface {v8}, Lzc/v;->h()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    invoke-static {p1}, Lzc/k;->f(Ljava/lang/Object;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    check-cast p1, Ljava/util/Set;

    .line 246
    .line 247
    if-nez p1, :cond_6

    .line 248
    .line 249
    if-eqz v1, :cond_9

    .line 250
    .line 251
    invoke-virtual {v10}, Lq/P;->m()V

    .line 252
    .line 253
    .line 254
    sget-object p1, LQ/l;->e:LQ/l$a;

    .line 255
    .line 256
    invoke-virtual {p1, v9}, LQ/l$a;->p(Lkotlin/jvm/functions/Function1;)LQ/l;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    iget-object v1, p0, LG/U1$a;->C:Lab/a;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 261
    .line 262
    :try_start_8
    invoke-virtual {p1}, LQ/l;->l()LQ/l;

    .line 263
    .line 264
    .line 265
    move-result-object v12
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 266
    :try_start_9
    invoke-interface {v1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 270
    :try_start_a
    invoke-virtual {p1, v12}, LQ/l;->s(LQ/l;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 271
    .line 272
    .line 273
    :try_start_b
    invoke-virtual {p1}, LQ/l;->d()V

    .line 274
    .line 275
    .line 276
    invoke-static {v1, v6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result p1

    .line 280
    if-nez p1, :cond_9

    .line 281
    .line 282
    iput-object v11, p0, LG/U1$a;->B:Ljava/lang/Object;

    .line 283
    .line 284
    iput-object v10, p0, LG/U1$a;->u:Ljava/lang/Object;

    .line 285
    .line 286
    iput-object v9, p0, LG/U1$a;->v:Ljava/lang/Object;

    .line 287
    .line 288
    iput-object v8, p0, LG/U1$a;->w:Ljava/lang/Object;

    .line 289
    .line 290
    iput-object v7, p0, LG/U1$a;->x:Ljava/lang/Object;

    .line 291
    .line 292
    iput-object v1, p0, LG/U1$a;->y:Ljava/lang/Object;

    .line 293
    .line 294
    iput v2, p0, LG/U1$a;->A:I

    .line 295
    .line 296
    invoke-interface {v11, v1, p0}, LAc/d;->d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 300
    if-ne p1, v0, :cond_a

    .line 301
    .line 302
    :goto_5
    return-object v0

    .line 303
    :catchall_2
    move-exception v0

    .line 304
    goto :goto_6

    .line 305
    :catchall_3
    move-exception v0

    .line 306
    :try_start_c
    invoke-virtual {p1, v12}, LQ/l;->s(LQ/l;)V

    .line 307
    .line 308
    .line 309
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    .line 310
    :goto_6
    :try_start_d
    invoke-virtual {p1}, LQ/l;->d()V

    .line 311
    .line 312
    .line 313
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    .line 314
    :cond_9
    move-object v1, v6

    .line 315
    :cond_a
    move-object v6, v7

    .line 316
    move-object v7, v8

    .line 317
    move-object v8, v9

    .line 318
    move-object v9, v10

    .line 319
    move-object v10, v11

    .line 320
    goto :goto_1

    .line 321
    :catchall_4
    move-exception v0

    .line 322
    goto :goto_7

    .line 323
    :catchall_5
    move-exception v0

    .line 324
    :try_start_e
    invoke-virtual {p1, v11}, LQ/l;->s(LQ/l;)V

    .line 325
    .line 326
    .line 327
    throw v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    .line 328
    :goto_7
    :try_start_f
    invoke-virtual {p1}, LQ/l;->d()V

    .line 329
    .line 330
    .line 331
    throw v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 332
    :goto_8
    invoke-interface {v6}, LQ/g;->a()V

    .line 333
    .line 334
    .line 335
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LAc/d;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LG/U1$a;->C(LAc/d;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

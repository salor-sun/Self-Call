.class public final Li3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li3/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li3/a$a;,
        Li3/a$b;
    }
.end annotation


# static fields
.field public static final e:Li3/a$a;


# instance fields
.field private final a:Le3/r;

.field private final b:Lw3/A;

.field private final c:Lq3/q;

.field private final d:Ll3/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Li3/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Li3/a$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Li3/a;->e:Li3/a$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Le3/r;Lw3/A;Lq3/q;Lw3/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li3/a;->a:Le3/r;

    .line 5
    .line 6
    iput-object p2, p0, Li3/a;->b:Lw3/A;

    .line 7
    .line 8
    iput-object p3, p0, Li3/a;->c:Lq3/q;

    .line 9
    .line 10
    new-instance p2, Ll3/e;

    .line 11
    .line 12
    const/4 p4, 0x0

    .line 13
    invoke-direct {p2, p1, p3, p4}, Ll3/e;-><init>(Le3/r;Lq3/q;Lw3/s;)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Li3/a;->d:Ll3/e;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic b(Li3/a;Lh3/o;Le3/h;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, Li3/a;->g(Lh3/o;Le3/h;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Li3/a;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Li3/a;->h(Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Li3/a;Le3/h;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Li3/a;->i(Le3/h;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Li3/a;)Ll3/e;
    .locals 0

    .line 1
    iget-object p0, p0, Li3/a;->d:Ll3/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Li3/a;)Lw3/A;
    .locals 0

    .line 1
    iget-object p0, p0, Li3/a;->b:Lw3/A;

    .line 2
    .line 3
    return-object p0
.end method

.method private final g(Lh3/o;Le3/h;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p7, Li3/a$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p7

    .line 6
    check-cast v0, Li3/a$c;

    .line 7
    .line 8
    iget v1, v0, Li3/a$c;->E:I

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
    iput v1, v0, Li3/a$c;->E:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Li3/a$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p7}, Li3/a$c;-><init>(Li3/a;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p7, v0, Li3/a$c;->C:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Li3/a$c;->E:I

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
    iget p1, v0, Li3/a$c;->B:I

    .line 39
    .line 40
    iget-object p2, v0, Li3/a$c;->A:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p2, Lf3/m;

    .line 43
    .line 44
    iget-object p3, v0, Li3/a$c;->z:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p3, Le3/j;

    .line 47
    .line 48
    iget-object p4, v0, Li3/a$c;->y:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p4, Lq3/o;

    .line 51
    .line 52
    iget-object p5, v0, Li3/a$c;->x:Ljava/lang/Object;

    .line 53
    .line 54
    iget-object p6, v0, Li3/a$c;->w:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p6, Lq3/f;

    .line 57
    .line 58
    iget-object v2, v0, Li3/a$c;->v:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v2, Le3/h;

    .line 61
    .line 62
    iget-object v4, v0, Li3/a$c;->u:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v4, Lh3/o;

    .line 65
    .line 66
    iget-object v5, v0, Li3/a$c;->t:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v5, Li3/a;

    .line 69
    .line 70
    invoke-static {p7}, LMa/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    move-object v6, v0

    .line 74
    move v0, p1

    .line 75
    move-object p1, v4

    .line 76
    move-object v4, v6

    .line 77
    move-object v6, p6

    .line 78
    move-object p6, p3

    .line 79
    move-object p3, v6

    .line 80
    move-object v6, p5

    .line 81
    move-object p5, p4

    .line 82
    move-object p4, v6

    .line 83
    goto :goto_2

    .line 84
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 85
    .line 86
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 87
    .line 88
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p1

    .line 92
    :cond_2
    invoke-static {p7}, LMa/r;->b(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    const/4 p7, 0x0

    .line 96
    move-object v5, p0

    .line 97
    :goto_1
    iget-object v2, v5, Li3/a;->a:Le3/r;

    .line 98
    .line 99
    invoke-virtual {p2, p1, p5, v2, p7}, Le3/h;->m(Lh3/o;Lq3/o;Le3/r;I)Lkotlin/Pair;

    .line 100
    .line 101
    .line 102
    move-result-object p7

    .line 103
    if-eqz p7, :cond_7

    .line 104
    .line 105
    invoke-virtual {p7}, Lkotlin/Pair;->c()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    check-cast v2, Lf3/m;

    .line 110
    .line 111
    invoke-virtual {p7}, Lkotlin/Pair;->d()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p7

    .line 115
    check-cast p7, Ljava/lang/Number;

    .line 116
    .line 117
    invoke-virtual {p7}, Ljava/lang/Number;->intValue()I

    .line 118
    .line 119
    .line 120
    move-result p7

    .line 121
    add-int/2addr p7, v3

    .line 122
    invoke-virtual {p6, p3, v2, p5}, Le3/j;->f(Lq3/f;Lf3/m;Lq3/o;)V

    .line 123
    .line 124
    .line 125
    iput-object v5, v0, Li3/a$c;->t:Ljava/lang/Object;

    .line 126
    .line 127
    iput-object p1, v0, Li3/a$c;->u:Ljava/lang/Object;

    .line 128
    .line 129
    iput-object p2, v0, Li3/a$c;->v:Ljava/lang/Object;

    .line 130
    .line 131
    iput-object p3, v0, Li3/a$c;->w:Ljava/lang/Object;

    .line 132
    .line 133
    iput-object p4, v0, Li3/a$c;->x:Ljava/lang/Object;

    .line 134
    .line 135
    iput-object p5, v0, Li3/a$c;->y:Ljava/lang/Object;

    .line 136
    .line 137
    iput-object p6, v0, Li3/a$c;->z:Ljava/lang/Object;

    .line 138
    .line 139
    iput-object v2, v0, Li3/a$c;->A:Ljava/lang/Object;

    .line 140
    .line 141
    iput p7, v0, Li3/a$c;->B:I

    .line 142
    .line 143
    iput v3, v0, Li3/a$c;->E:I

    .line 144
    .line 145
    invoke-interface {v2, v0}, Lf3/m;->a(LQa/e;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    if-ne v4, v1, :cond_3

    .line 150
    .line 151
    return-object v1

    .line 152
    :cond_3
    move-object v6, v2

    .line 153
    move-object v2, p2

    .line 154
    move-object p2, v6

    .line 155
    move-object v6, v0

    .line 156
    move v0, p7

    .line 157
    move-object p7, v4

    .line 158
    move-object v4, v6

    .line 159
    :goto_2
    check-cast p7, Lf3/k;

    .line 160
    .line 161
    invoke-virtual {p6, p3, p2, p5, p7}, Le3/j;->e(Lq3/f;Lf3/m;Lq3/o;Lf3/k;)V

    .line 162
    .line 163
    .line 164
    if-eqz p7, :cond_6

    .line 165
    .line 166
    new-instance p2, Li3/a$b;

    .line 167
    .line 168
    invoke-virtual {p7}, Lf3/k;->a()Le3/n;

    .line 169
    .line 170
    .line 171
    move-result-object p3

    .line 172
    invoke-virtual {p7}, Lf3/k;->b()Z

    .line 173
    .line 174
    .line 175
    move-result p4

    .line 176
    invoke-virtual {p1}, Lh3/o;->a()Lf3/j;

    .line 177
    .line 178
    .line 179
    move-result-object p5

    .line 180
    invoke-virtual {p1}, Lh3/o;->c()Lf3/w;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    instance-of p6, p1, Lf3/v;

    .line 185
    .line 186
    const/4 p7, 0x0

    .line 187
    if-eqz p6, :cond_4

    .line 188
    .line 189
    check-cast p1, Lf3/v;

    .line 190
    .line 191
    goto :goto_3

    .line 192
    :cond_4
    move-object p1, p7

    .line 193
    :goto_3
    if-eqz p1, :cond_5

    .line 194
    .line 195
    invoke-virtual {p1}, Lf3/v;->e()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p7

    .line 199
    :cond_5
    invoke-direct {p2, p3, p4, p5, p7}, Li3/a$b;-><init>(Le3/n;ZLf3/j;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    return-object p2

    .line 203
    :cond_6
    move p7, v0

    .line 204
    move-object p2, v2

    .line 205
    move-object v0, v4

    .line 206
    goto :goto_1

    .line 207
    :cond_7
    new-instance p1, Ljava/lang/StringBuilder;

    .line 208
    .line 209
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 210
    .line 211
    .line 212
    const-string p2, "Unable to create a decoder that supports: "

    .line 213
    .line 214
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 225
    .line 226
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    throw p2
.end method

.method private final h(Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p5

    .line 4
    .line 5
    instance-of v2, v0, Li3/a$d;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Li3/a$d;

    .line 11
    .line 12
    iget v3, v2, Li3/a$d;->D:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Li3/a$d;->D:I

    .line 22
    .line 23
    :goto_0
    move-object v7, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, Li3/a$d;

    .line 26
    .line 27
    invoke-direct {v2, v1, v0}, Li3/a$d;-><init>(Li3/a;LQa/e;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v0, v7, Li3/a$d;->B:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v9

    .line 37
    iget v2, v7, Li3/a$d;->D:I

    .line 38
    .line 39
    const/4 v8, 0x3

    .line 40
    const/4 v10, 0x2

    .line 41
    const/4 v3, 0x1

    .line 42
    const/4 v11, 0x0

    .line 43
    if-eqz v2, :cond_4

    .line 44
    .line 45
    if-eq v2, v3, :cond_3

    .line 46
    .line 47
    if-eq v2, v10, :cond_2

    .line 48
    .line 49
    if-ne v2, v8, :cond_1

    .line 50
    .line 51
    invoke-static {v0}, LMa/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_9

    .line 55
    .line 56
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    .line 60
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v0

    .line 64
    :cond_2
    iget-object v2, v7, Li3/a$d;->x:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v2, Lbb/D;

    .line 67
    .line 68
    iget-object v3, v7, Li3/a$d;->w:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v3, Lbb/D;

    .line 71
    .line 72
    iget-object v4, v7, Li3/a$d;->v:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v4, Le3/j;

    .line 75
    .line 76
    iget-object v5, v7, Li3/a$d;->u:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v5, Lq3/f;

    .line 79
    .line 80
    iget-object v6, v7, Li3/a$d;->t:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v6, Li3/a;

    .line 83
    .line 84
    :try_start_0
    invoke-static {v0}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    .line 86
    .line 87
    goto/16 :goto_4

    .line 88
    .line 89
    :catchall_0
    move-exception v0

    .line 90
    goto/16 :goto_a

    .line 91
    .line 92
    :cond_3
    iget-object v2, v7, Li3/a$d;->A:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v2, Lbb/D;

    .line 95
    .line 96
    iget-object v3, v7, Li3/a$d;->z:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v3, Lbb/D;

    .line 99
    .line 100
    iget-object v4, v7, Li3/a$d;->y:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v4, Lbb/D;

    .line 103
    .line 104
    iget-object v5, v7, Li3/a$d;->x:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v5, Lbb/D;

    .line 107
    .line 108
    iget-object v6, v7, Li3/a$d;->w:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v6, Le3/j;

    .line 111
    .line 112
    iget-object v12, v7, Li3/a$d;->v:Ljava/lang/Object;

    .line 113
    .line 114
    iget-object v13, v7, Li3/a$d;->u:Ljava/lang/Object;

    .line 115
    .line 116
    check-cast v13, Lq3/f;

    .line 117
    .line 118
    iget-object v14, v7, Li3/a$d;->t:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v14, Li3/a;

    .line 121
    .line 122
    :try_start_1
    invoke-static {v0}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 123
    .line 124
    .line 125
    move-object/from16 v17, v4

    .line 126
    .line 127
    move-object/from16 v20, v5

    .line 128
    .line 129
    move-object/from16 v21, v6

    .line 130
    .line 131
    move-object/from16 v19, v12

    .line 132
    .line 133
    move-object/from16 v18, v13

    .line 134
    .line 135
    move-object v15, v14

    .line 136
    goto/16 :goto_3

    .line 137
    .line 138
    :catchall_1
    move-exception v0

    .line 139
    move-object v2, v3

    .line 140
    goto/16 :goto_a

    .line 141
    .line 142
    :cond_4
    invoke-static {v0}, LMa/r;->b(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    new-instance v0, Lbb/D;

    .line 146
    .line 147
    invoke-direct {v0}, Lbb/D;-><init>()V

    .line 148
    .line 149
    .line 150
    move-object/from16 v2, p3

    .line 151
    .line 152
    iput-object v2, v0, Lbb/D;->q:Ljava/lang/Object;

    .line 153
    .line 154
    new-instance v12, Lbb/D;

    .line 155
    .line 156
    invoke-direct {v12}, Lbb/D;-><init>()V

    .line 157
    .line 158
    .line 159
    iget-object v2, v1, Li3/a;->a:Le3/r;

    .line 160
    .line 161
    invoke-interface {v2}, Le3/r;->c()Le3/h;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    iput-object v2, v12, Lbb/D;->q:Ljava/lang/Object;

    .line 166
    .line 167
    new-instance v13, Lbb/D;

    .line 168
    .line 169
    invoke-direct {v13}, Lbb/D;-><init>()V

    .line 170
    .line 171
    .line 172
    :try_start_2
    iget-object v2, v1, Li3/a;->c:Lq3/q;

    .line 173
    .line 174
    iget-object v4, v0, Lbb/D;->q:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v4, Lq3/o;

    .line 177
    .line 178
    invoke-interface {v2, v4}, Lq3/q;->c(Lq3/o;)Lq3/o;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    iput-object v2, v0, Lbb/D;->q:Ljava/lang/Object;

    .line 183
    .line 184
    invoke-virtual/range {p1 .. p1}, Lq3/f;->m()Lkotlin/Pair;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    if-nez v2, :cond_5

    .line 189
    .line 190
    invoke-virtual/range {p1 .. p1}, Lq3/f;->f()Lf3/m$a;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    if-eqz v2, :cond_6

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :catchall_2
    move-exception v0

    .line 198
    move-object v2, v13

    .line 199
    goto/16 :goto_a

    .line 200
    .line 201
    :cond_5
    :goto_2
    iget-object v2, v12, Lbb/D;->q:Ljava/lang/Object;

    .line 202
    .line 203
    check-cast v2, Le3/h;

    .line 204
    .line 205
    invoke-virtual {v2}, Le3/h;->l()Le3/h$a;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-virtual/range {p1 .. p1}, Lq3/f;->m()Lkotlin/Pair;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    invoke-static {v2, v4}, Lw3/E;->e(Le3/h$a;Lkotlin/Pair;)Le3/h$a;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    invoke-virtual/range {p1 .. p1}, Lq3/f;->f()Lf3/m$a;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    invoke-static {v2, v4}, Lw3/E;->d(Le3/h$a;Lf3/m$a;)Le3/h$a;

    .line 222
    .line 223
    .line 224
    move-result-object v2

    .line 225
    invoke-virtual {v2}, Le3/h$a;->p()Le3/h;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    iput-object v2, v12, Lbb/D;->q:Ljava/lang/Object;

    .line 230
    .line 231
    :cond_6
    iget-object v2, v12, Lbb/D;->q:Ljava/lang/Object;

    .line 232
    .line 233
    check-cast v2, Le3/h;

    .line 234
    .line 235
    iget-object v4, v0, Lbb/D;->q:Ljava/lang/Object;

    .line 236
    .line 237
    move-object v5, v4

    .line 238
    check-cast v5, Lq3/o;

    .line 239
    .line 240
    iput-object v1, v7, Li3/a$d;->t:Ljava/lang/Object;

    .line 241
    .line 242
    move-object/from16 v4, p1

    .line 243
    .line 244
    iput-object v4, v7, Li3/a$d;->u:Ljava/lang/Object;

    .line 245
    .line 246
    move-object/from16 v6, p2

    .line 247
    .line 248
    iput-object v6, v7, Li3/a$d;->v:Ljava/lang/Object;

    .line 249
    .line 250
    move-object/from16 v14, p4

    .line 251
    .line 252
    iput-object v14, v7, Li3/a$d;->w:Ljava/lang/Object;

    .line 253
    .line 254
    iput-object v0, v7, Li3/a$d;->x:Ljava/lang/Object;

    .line 255
    .line 256
    iput-object v12, v7, Li3/a$d;->y:Ljava/lang/Object;

    .line 257
    .line 258
    iput-object v13, v7, Li3/a$d;->z:Ljava/lang/Object;

    .line 259
    .line 260
    iput-object v13, v7, Li3/a$d;->A:Ljava/lang/Object;

    .line 261
    .line 262
    iput v3, v7, Li3/a$d;->D:I

    .line 263
    .line 264
    move-object v3, v4

    .line 265
    move-object v4, v6

    .line 266
    move-object v6, v14

    .line 267
    invoke-direct/range {v1 .. v7}, Li3/a;->i(Le3/h;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 271
    if-ne v2, v9, :cond_7

    .line 272
    .line 273
    goto/16 :goto_8

    .line 274
    .line 275
    :cond_7
    move-object/from16 v15, p0

    .line 276
    .line 277
    move-object/from16 v18, p1

    .line 278
    .line 279
    move-object/from16 v19, p2

    .line 280
    .line 281
    move-object/from16 v21, p4

    .line 282
    .line 283
    move-object/from16 v20, v0

    .line 284
    .line 285
    move-object v0, v2

    .line 286
    move-object/from16 v17, v12

    .line 287
    .line 288
    move-object v2, v13

    .line 289
    move-object v3, v2

    .line 290
    :goto_3
    :try_start_3
    iput-object v0, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 291
    .line 292
    iget-object v0, v3, Lbb/D;->q:Ljava/lang/Object;

    .line 293
    .line 294
    move-object v1, v0

    .line 295
    check-cast v1, Lh3/i;

    .line 296
    .line 297
    instance-of v2, v1, Lh3/o;

    .line 298
    .line 299
    if-eqz v2, :cond_9

    .line 300
    .line 301
    invoke-virtual/range {v18 .. v18}, Lq3/f;->e()LQa/i;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    new-instance v14, Li3/a$e;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 306
    .line 307
    const/16 v22, 0x0

    .line 308
    .line 309
    move-object/from16 v16, v3

    .line 310
    .line 311
    :try_start_4
    invoke-direct/range {v14 .. v22}, Li3/a$e;-><init>(Li3/a;Lbb/D;Lbb/D;Lq3/f;Ljava/lang/Object;Lbb/D;Le3/j;LQa/e;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 312
    .line 313
    .line 314
    move-object/from16 v2, v16

    .line 315
    .line 316
    move-object/from16 v5, v18

    .line 317
    .line 318
    move-object/from16 v3, v20

    .line 319
    .line 320
    move-object/from16 v4, v21

    .line 321
    .line 322
    :try_start_5
    iput-object v15, v7, Li3/a$d;->t:Ljava/lang/Object;

    .line 323
    .line 324
    iput-object v5, v7, Li3/a$d;->u:Ljava/lang/Object;

    .line 325
    .line 326
    iput-object v4, v7, Li3/a$d;->v:Ljava/lang/Object;

    .line 327
    .line 328
    iput-object v3, v7, Li3/a$d;->w:Ljava/lang/Object;

    .line 329
    .line 330
    iput-object v2, v7, Li3/a$d;->x:Ljava/lang/Object;

    .line 331
    .line 332
    iput-object v11, v7, Li3/a$d;->y:Ljava/lang/Object;

    .line 333
    .line 334
    iput-object v11, v7, Li3/a$d;->z:Ljava/lang/Object;

    .line 335
    .line 336
    iput-object v11, v7, Li3/a$d;->A:Ljava/lang/Object;

    .line 337
    .line 338
    iput v10, v7, Li3/a$d;->D:I

    .line 339
    .line 340
    invoke-static {v0, v14, v7}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    if-ne v0, v9, :cond_8

    .line 345
    .line 346
    goto/16 :goto_8

    .line 347
    .line 348
    :cond_8
    move-object v6, v15

    .line 349
    :goto_4
    check-cast v0, Li3/a$b;

    .line 350
    .line 351
    move-object v15, v3

    .line 352
    move-object v3, v0

    .line 353
    move-object v0, v15

    .line 354
    move-object v15, v6

    .line 355
    :goto_5
    move-object v6, v4

    .line 356
    move-object v4, v5

    .line 357
    goto :goto_6

    .line 358
    :catchall_3
    move-exception v0

    .line 359
    move-object/from16 v2, v16

    .line 360
    .line 361
    goto/16 :goto_a

    .line 362
    .line 363
    :cond_9
    move-object v2, v3

    .line 364
    move-object/from16 v5, v18

    .line 365
    .line 366
    move-object/from16 v3, v20

    .line 367
    .line 368
    move-object/from16 v4, v21

    .line 369
    .line 370
    instance-of v1, v1, Lh3/l;

    .line 371
    .line 372
    if-eqz v1, :cond_d

    .line 373
    .line 374
    new-instance v1, Li3/a$b;

    .line 375
    .line 376
    check-cast v0, Lh3/l;

    .line 377
    .line 378
    invoke-virtual {v0}, Lh3/l;->b()Le3/n;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    iget-object v6, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 383
    .line 384
    check-cast v6, Lh3/l;

    .line 385
    .line 386
    invoke-virtual {v6}, Lh3/l;->c()Z

    .line 387
    .line 388
    .line 389
    move-result v6

    .line 390
    iget-object v10, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 391
    .line 392
    check-cast v10, Lh3/l;

    .line 393
    .line 394
    invoke-virtual {v10}, Lh3/l;->a()Lf3/j;

    .line 395
    .line 396
    .line 397
    move-result-object v10

    .line 398
    invoke-direct {v1, v0, v6, v10, v11}, Li3/a$b;-><init>(Le3/n;ZLf3/j;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 399
    .line 400
    .line 401
    move-object v0, v3

    .line 402
    move-object v3, v1

    .line 403
    goto :goto_5

    .line 404
    :goto_6
    iget-object v1, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 405
    .line 406
    instance-of v2, v1, Lh3/o;

    .line 407
    .line 408
    if-eqz v2, :cond_a

    .line 409
    .line 410
    check-cast v1, Lh3/o;

    .line 411
    .line 412
    goto :goto_7

    .line 413
    :cond_a
    move-object v1, v11

    .line 414
    :goto_7
    if-eqz v1, :cond_b

    .line 415
    .line 416
    invoke-virtual {v1}, Lh3/o;->c()Lf3/w;

    .line 417
    .line 418
    .line 419
    move-result-object v1

    .line 420
    if-eqz v1, :cond_b

    .line 421
    .line 422
    invoke-static {v1}, Lw3/E;->i(Ljava/lang/AutoCloseable;)V

    .line 423
    .line 424
    .line 425
    :cond_b
    iget-object v0, v0, Lbb/D;->q:Ljava/lang/Object;

    .line 426
    .line 427
    move-object v5, v0

    .line 428
    check-cast v5, Lq3/o;

    .line 429
    .line 430
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 431
    .line 432
    .line 433
    iput-object v11, v7, Li3/a$d;->t:Ljava/lang/Object;

    .line 434
    .line 435
    iput-object v11, v7, Li3/a$d;->u:Ljava/lang/Object;

    .line 436
    .line 437
    iput-object v11, v7, Li3/a$d;->v:Ljava/lang/Object;

    .line 438
    .line 439
    iput-object v11, v7, Li3/a$d;->w:Ljava/lang/Object;

    .line 440
    .line 441
    iput-object v11, v7, Li3/a$d;->x:Ljava/lang/Object;

    .line 442
    .line 443
    iput-object v11, v7, Li3/a$d;->y:Ljava/lang/Object;

    .line 444
    .line 445
    iput-object v11, v7, Li3/a$d;->z:Ljava/lang/Object;

    .line 446
    .line 447
    iput-object v11, v7, Li3/a$d;->A:Ljava/lang/Object;

    .line 448
    .line 449
    iput v8, v7, Li3/a$d;->D:I

    .line 450
    .line 451
    move-object v8, v7

    .line 452
    const/4 v7, 0x0

    .line 453
    invoke-static/range {v3 .. v8}, Li3/b;->b(Li3/a$b;Lq3/f;Lq3/o;Le3/j;Lw3/s;LQa/e;)Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v0

    .line 457
    if-ne v0, v9, :cond_c

    .line 458
    .line 459
    :goto_8
    return-object v9

    .line 460
    :cond_c
    :goto_9
    check-cast v0, Li3/a$b;

    .line 461
    .line 462
    invoke-virtual {v0}, Li3/a$b;->e()Le3/n;

    .line 463
    .line 464
    .line 465
    move-result-object v1

    .line 466
    invoke-static {v1}, Lw3/F;->i(Le3/n;)V

    .line 467
    .line 468
    .line 469
    return-object v0

    .line 470
    :cond_d
    :try_start_6
    new-instance v0, LMa/n;

    .line 471
    .line 472
    invoke-direct {v0}, LMa/n;-><init>()V

    .line 473
    .line 474
    .line 475
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 476
    :goto_a
    iget-object v1, v2, Lbb/D;->q:Ljava/lang/Object;

    .line 477
    .line 478
    instance-of v2, v1, Lh3/o;

    .line 479
    .line 480
    if-eqz v2, :cond_e

    .line 481
    .line 482
    move-object v11, v1

    .line 483
    check-cast v11, Lh3/o;

    .line 484
    .line 485
    :cond_e
    if-eqz v11, :cond_f

    .line 486
    .line 487
    invoke-virtual {v11}, Lh3/o;->c()Lf3/w;

    .line 488
    .line 489
    .line 490
    move-result-object v1

    .line 491
    if-eqz v1, :cond_f

    .line 492
    .line 493
    invoke-static {v1}, Lw3/E;->i(Ljava/lang/AutoCloseable;)V

    .line 494
    .line 495
    .line 496
    :cond_f
    throw v0
.end method

.method private final i(Le3/h;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p6, Li3/a$f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p6

    .line 6
    check-cast v0, Li3/a$f;

    .line 7
    .line 8
    iget v1, v0, Li3/a$f;->D:I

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
    iput v1, v0, Li3/a$f;->D:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Li3/a$f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p6}, Li3/a$f;-><init>(Li3/a;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p6, v0, Li3/a$f;->B:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Li3/a$f;->D:I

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
    iget p1, v0, Li3/a$f;->A:I

    .line 39
    .line 40
    iget-object p2, v0, Li3/a$f;->z:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p2, Lh3/j;

    .line 43
    .line 44
    iget-object p3, v0, Li3/a$f;->y:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p3, Le3/j;

    .line 47
    .line 48
    iget-object p4, v0, Li3/a$f;->x:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p4, Lq3/o;

    .line 51
    .line 52
    iget-object p5, v0, Li3/a$f;->w:Ljava/lang/Object;

    .line 53
    .line 54
    iget-object v2, v0, Li3/a$f;->v:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v2, Lq3/f;

    .line 57
    .line 58
    iget-object v4, v0, Li3/a$f;->u:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v4, Le3/h;

    .line 61
    .line 62
    iget-object v5, v0, Li3/a$f;->t:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v5, Li3/a;

    .line 65
    .line 66
    invoke-static {p6}, LMa/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    move-object v6, v0

    .line 70
    move v0, p1

    .line 71
    move-object p1, v4

    .line 72
    move-object v4, v6

    .line 73
    move-object v6, v2

    .line 74
    move-object v2, p2

    .line 75
    move-object p2, v6

    .line 76
    move-object v6, p5

    .line 77
    move-object p5, p3

    .line 78
    move-object p3, v6

    .line 79
    goto :goto_2

    .line 80
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 81
    .line 82
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 83
    .line 84
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p1

    .line 88
    :cond_2
    invoke-static {p6}, LMa/r;->b(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    const/4 p6, 0x0

    .line 92
    move-object v5, p0

    .line 93
    :goto_1
    iget-object v2, v5, Li3/a;->a:Le3/r;

    .line 94
    .line 95
    invoke-virtual {p1, p3, p4, v2, p6}, Le3/h;->n(Ljava/lang/Object;Lq3/o;Le3/r;I)Lkotlin/Pair;

    .line 96
    .line 97
    .line 98
    move-result-object p6

    .line 99
    if-eqz p6, :cond_7

    .line 100
    .line 101
    invoke-virtual {p6}, Lkotlin/Pair;->c()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    check-cast v2, Lh3/j;

    .line 106
    .line 107
    invoke-virtual {p6}, Lkotlin/Pair;->d()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p6

    .line 111
    check-cast p6, Ljava/lang/Number;

    .line 112
    .line 113
    invoke-virtual {p6}, Ljava/lang/Number;->intValue()I

    .line 114
    .line 115
    .line 116
    move-result p6

    .line 117
    add-int/2addr p6, v3

    .line 118
    invoke-virtual {p5, p2, v2, p4}, Le3/j;->h(Lq3/f;Lh3/j;Lq3/o;)V

    .line 119
    .line 120
    .line 121
    iput-object v5, v0, Li3/a$f;->t:Ljava/lang/Object;

    .line 122
    .line 123
    iput-object p1, v0, Li3/a$f;->u:Ljava/lang/Object;

    .line 124
    .line 125
    iput-object p2, v0, Li3/a$f;->v:Ljava/lang/Object;

    .line 126
    .line 127
    iput-object p3, v0, Li3/a$f;->w:Ljava/lang/Object;

    .line 128
    .line 129
    iput-object p4, v0, Li3/a$f;->x:Ljava/lang/Object;

    .line 130
    .line 131
    iput-object p5, v0, Li3/a$f;->y:Ljava/lang/Object;

    .line 132
    .line 133
    iput-object v2, v0, Li3/a$f;->z:Ljava/lang/Object;

    .line 134
    .line 135
    iput p6, v0, Li3/a$f;->A:I

    .line 136
    .line 137
    iput v3, v0, Li3/a$f;->D:I

    .line 138
    .line 139
    invoke-interface {v2, v0}, Lh3/j;->a(LQa/e;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    if-ne v4, v1, :cond_3

    .line 144
    .line 145
    return-object v1

    .line 146
    :cond_3
    move-object v6, v0

    .line 147
    move v0, p6

    .line 148
    move-object p6, v4

    .line 149
    move-object v4, v6

    .line 150
    :goto_2
    check-cast p6, Lh3/i;

    .line 151
    .line 152
    :try_start_0
    invoke-virtual {p5, p2, v2, p4, p6}, Le3/j;->g(Lq3/f;Lh3/j;Lq3/o;Lh3/i;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 153
    .line 154
    .line 155
    if-eqz p6, :cond_4

    .line 156
    .line 157
    return-object p6

    .line 158
    :cond_4
    move p6, v0

    .line 159
    move-object v0, v4

    .line 160
    goto :goto_1

    .line 161
    :catchall_0
    move-exception p1

    .line 162
    instance-of p2, p6, Lh3/o;

    .line 163
    .line 164
    if-eqz p2, :cond_5

    .line 165
    .line 166
    check-cast p6, Lh3/o;

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_5
    const/4 p6, 0x0

    .line 170
    :goto_3
    if-eqz p6, :cond_6

    .line 171
    .line 172
    invoke-virtual {p6}, Lh3/o;->c()Lf3/w;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    if-eqz p2, :cond_6

    .line 177
    .line 178
    invoke-static {p2}, Lw3/E;->i(Ljava/lang/AutoCloseable;)V

    .line 179
    .line 180
    .line 181
    :cond_6
    throw p1

    .line 182
    :cond_7
    new-instance p1, Ljava/lang/StringBuilder;

    .line 183
    .line 184
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 185
    .line 186
    .line 187
    const-string p2, "Unable to create a fetcher that supports: "

    .line 188
    .line 189
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 200
    .line 201
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    throw p2
.end method


# virtual methods
.method public a(Li3/c$a;LQa/e;)Ljava/lang/Object;
    .locals 13

    .line 1
    instance-of v0, p2, Li3/a$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Li3/a$g;

    .line 7
    .line 8
    iget v1, v0, Li3/a$g;->w:I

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
    iput v1, v0, Li3/a$g;->w:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Li3/a$g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Li3/a$g;-><init>(Li3/a;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Li3/a$g;->u:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Li3/a$g;->w:I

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
    iget-object p1, v0, Li3/a$g;->t:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, Li3/c$a;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    return-object p2

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    :goto_1
    move-object p2, v0

    .line 48
    goto/16 :goto_3

    .line 49
    .line 50
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :cond_2
    invoke-static {p2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :try_start_1
    invoke-interface {p1}, Li3/c$a;->b()Lq3/f;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-virtual {v6}, Lq3/f;->d()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    invoke-interface {p1}, Li3/c$a;->a()Lr3/f;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {p1}, Lw3/E;->k(Li3/c$a;)Le3/j;

    .line 74
    .line 75
    .line 76
    move-result-object v9

    .line 77
    iget-object v4, p0, Li3/a;->c:Lq3/q;

    .line 78
    .line 79
    invoke-interface {v4, v6, v2}, Lq3/q;->e(Lq3/f;Lr3/f;)Lq3/o;

    .line 80
    .line 81
    .line 82
    move-result-object v8

    .line 83
    invoke-virtual {v8}, Lq3/o;->j()Lr3/e;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-virtual {v9, v6, p2}, Le3/j;->l(Lq3/f;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-object v5, p0, Li3/a;->a:Le3/r;

    .line 91
    .line 92
    invoke-interface {v5}, Le3/r;->c()Le3/h;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    invoke-virtual {v5, p2, v8}, Le3/h;->k(Ljava/lang/Object;Lq3/o;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    invoke-virtual {v9, v6, v7}, Le3/j;->k(Lq3/f;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget-object p2, p0, Li3/a;->d:Ll3/e;

    .line 104
    .line 105
    invoke-virtual {p2, v6, v7, v8, v9}, Ll3/e;->f(Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;)Ll3/d$b;

    .line 106
    .line 107
    .line 108
    move-result-object v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 109
    if-eqz v10, :cond_3

    .line 110
    .line 111
    :try_start_2
    iget-object p2, p0, Li3/a;->d:Ll3/e;

    .line 112
    .line 113
    invoke-virtual {p2, v6, v10, v2, v4}, Ll3/e;->a(Lq3/f;Ll3/d$b;Lr3/f;Lr3/e;)Ll3/d$c;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    goto :goto_2

    .line 118
    :cond_3
    const/4 p2, 0x0

    .line 119
    :goto_2
    if-eqz p2, :cond_4

    .line 120
    .line 121
    iget-object v0, p0, Li3/a;->d:Ll3/e;

    .line 122
    .line 123
    invoke-virtual {v0, p1, v6, v10, p2}, Ll3/e;->g(Li3/c$a;Lq3/f;Ll3/d$b;Ll3/d$c;)Lq3/s;

    .line 124
    .line 125
    .line 126
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 127
    return-object p1

    .line 128
    :cond_4
    :try_start_3
    invoke-virtual {v6}, Lq3/f;->l()LQa/i;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    new-instance v4, Li3/a$h;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 133
    .line 134
    const/4 v12, 0x0

    .line 135
    move-object v5, p0

    .line 136
    move-object v11, p1

    .line 137
    :try_start_4
    invoke-direct/range {v4 .. v12}, Li3/a$h;-><init>(Li3/a;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;Ll3/d$b;Li3/c$a;LQa/e;)V

    .line 138
    .line 139
    .line 140
    iput-object v11, v0, Li3/a$g;->t:Ljava/lang/Object;

    .line 141
    .line 142
    iput v3, v0, Li3/a$g;->w:I

    .line 143
    .line 144
    invoke-static {p2, v4, v0}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 148
    if-ne p1, v1, :cond_5

    .line 149
    .line 150
    return-object v1

    .line 151
    :cond_5
    return-object p1

    .line 152
    :catchall_1
    move-exception v0

    .line 153
    move-object p2, v0

    .line 154
    move-object p1, v11

    .line 155
    goto :goto_3

    .line 156
    :catchall_2
    move-exception v0

    .line 157
    move-object v11, p1

    .line 158
    goto :goto_1

    .line 159
    :goto_3
    instance-of v0, p2, Ljava/util/concurrent/CancellationException;

    .line 160
    .line 161
    if-nez v0, :cond_6

    .line 162
    .line 163
    invoke-interface {p1}, Li3/c$a;->b()Lq3/f;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-static {p1, p2}, Lw3/E;->c(Lq3/f;Ljava/lang/Throwable;)Lq3/e;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    return-object p1

    .line 172
    :cond_6
    throw p2
.end method

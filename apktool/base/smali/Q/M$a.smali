.class final LQ/M$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LQ/M;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final a:Lkotlin/jvm/functions/Function1;

.field private b:Ljava/lang/Object;

.field private c:Lq/K;

.field private d:I

.field private final e:Lq/O;

.field private final f:Lq/O;

.field private final g:Lq/P;

.field private final h:LI/c;

.field private final i:LG/V;

.field private j:I

.field private final k:Lq/O;

.field private final l:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ/M$a;->a:Lkotlin/jvm/functions/Function1;

    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, LQ/M$a;->d:I

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-static {p1, v0, p1}, LI/g;->d(Lq/O;ILkotlin/jvm/internal/DefaultConstructorMarker;)Lq/O;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iput-object v1, p0, LQ/M$a;->e:Lq/O;

    .line 16
    .line 17
    new-instance v1, Lq/O;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {v1, v2, v0, p1}, Lq/O;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, LQ/M$a;->f:Lq/O;

    .line 24
    .line 25
    new-instance v1, Lq/P;

    .line 26
    .line 27
    invoke-direct {v1, v2, v0, p1}, Lq/P;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, LQ/M$a;->g:Lq/P;

    .line 31
    .line 32
    new-instance v1, LI/c;

    .line 33
    .line 34
    const/16 v3, 0x10

    .line 35
    .line 36
    new-array v3, v3, [LG/U;

    .line 37
    .line 38
    invoke-direct {v1, v3, v2}, LI/c;-><init>([Ljava/lang/Object;I)V

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, LQ/M$a;->h:LI/c;

    .line 42
    .line 43
    new-instance v1, LQ/M$a$a;

    .line 44
    .line 45
    invoke-direct {v1, p0}, LQ/M$a$a;-><init>(LQ/M$a;)V

    .line 46
    .line 47
    .line 48
    iput-object v1, p0, LQ/M$a;->i:LG/V;

    .line 49
    .line 50
    invoke-static {p1, v0, p1}, LI/g;->d(Lq/O;ILkotlin/jvm/internal/DefaultConstructorMarker;)Lq/O;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, LQ/M$a;->k:Lq/O;

    .line 55
    .line 56
    new-instance p1, Ljava/util/HashMap;

    .line 57
    .line 58
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, LQ/M$a;->l:Ljava/util/HashMap;

    .line 62
    .line 63
    return-void
.end method

.method public static final synthetic a(LQ/M$a;)I
    .locals 0

    .line 1
    iget p0, p0, LQ/M$a;->j:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic b(LQ/M$a;I)V
    .locals 0

    .line 1
    iput p1, p0, LQ/M$a;->j:I

    .line 2
    .line 3
    return-void
.end method

.method private final d(Ljava/lang/Object;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, LQ/M$a;->d:I

    .line 4
    .line 5
    iget-object v2, v0, LQ/M$a;->c:Lq/K;

    .line 6
    .line 7
    if-eqz v2, :cond_6

    .line 8
    .line 9
    iget-object v3, v2, Lq/S;->a:[J

    .line 10
    .line 11
    array-length v4, v3

    .line 12
    add-int/lit8 v4, v4, -0x2

    .line 13
    .line 14
    if-ltz v4, :cond_6

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    move v6, v5

    .line 18
    :goto_0
    aget-wide v7, v3, v6

    .line 19
    .line 20
    not-long v9, v7

    .line 21
    const/4 v11, 0x7

    .line 22
    shl-long/2addr v9, v11

    .line 23
    and-long/2addr v9, v7

    .line 24
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    and-long/2addr v9, v11

    .line 30
    cmp-long v9, v9, v11

    .line 31
    .line 32
    if-eqz v9, :cond_5

    .line 33
    .line 34
    sub-int v9, v6, v4

    .line 35
    .line 36
    not-int v9, v9

    .line 37
    ushr-int/lit8 v9, v9, 0x1f

    .line 38
    .line 39
    const/16 v10, 0x8

    .line 40
    .line 41
    rsub-int/lit8 v9, v9, 0x8

    .line 42
    .line 43
    move v11, v5

    .line 44
    :goto_1
    if-ge v11, v9, :cond_4

    .line 45
    .line 46
    const-wide/16 v12, 0xff

    .line 47
    .line 48
    and-long/2addr v12, v7

    .line 49
    const-wide/16 v14, 0x80

    .line 50
    .line 51
    cmp-long v12, v12, v14

    .line 52
    .line 53
    if-gez v12, :cond_2

    .line 54
    .line 55
    shl-int/lit8 v12, v6, 0x3

    .line 56
    .line 57
    add-int/2addr v12, v11

    .line 58
    iget-object v13, v2, Lq/S;->b:[Ljava/lang/Object;

    .line 59
    .line 60
    aget-object v13, v13, v12

    .line 61
    .line 62
    iget-object v14, v2, Lq/S;->c:[I

    .line 63
    .line 64
    aget v14, v14, v12

    .line 65
    .line 66
    if-eq v14, v1, :cond_0

    .line 67
    .line 68
    const/4 v14, 0x1

    .line 69
    goto :goto_2

    .line 70
    :cond_0
    move v14, v5

    .line 71
    :goto_2
    move-object/from16 v15, p1

    .line 72
    .line 73
    if-eqz v14, :cond_1

    .line 74
    .line 75
    invoke-direct {v0, v15, v13}, LQ/M$a;->l(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    if-eqz v14, :cond_3

    .line 79
    .line 80
    invoke-virtual {v2, v12}, Lq/K;->s(I)V

    .line 81
    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_2
    move-object/from16 v15, p1

    .line 85
    .line 86
    :cond_3
    :goto_3
    shr-long/2addr v7, v10

    .line 87
    add-int/lit8 v11, v11, 0x1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    move-object/from16 v15, p1

    .line 91
    .line 92
    if-ne v9, v10, :cond_6

    .line 93
    .line 94
    goto :goto_4

    .line 95
    :cond_5
    move-object/from16 v15, p1

    .line 96
    .line 97
    :goto_4
    if-eq v6, v4, :cond_6

    .line 98
    .line 99
    add-int/lit8 v6, v6, 0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_6
    return-void
.end method

.method private final k(Ljava/lang/Object;ILjava/lang/Object;Lq/K;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    iget v3, v0, LQ/M$a;->j:I

    .line 8
    .line 9
    if-lez v3, :cond_0

    .line 10
    .line 11
    goto/16 :goto_5

    .line 12
    .line 13
    :cond_0
    const/4 v3, -0x1

    .line 14
    move-object/from16 v4, p4

    .line 15
    .line 16
    invoke-virtual {v4, v1, v2, v3}, Lq/K;->q(Ljava/lang/Object;II)I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    instance-of v5, v1, LG/U;

    .line 21
    .line 22
    const/4 v6, 0x2

    .line 23
    if-eqz v5, :cond_7

    .line 24
    .line 25
    if-eq v4, v2, :cond_7

    .line 26
    .line 27
    move-object v2, v1

    .line 28
    check-cast v2, LG/U;

    .line 29
    .line 30
    invoke-interface {v2}, LG/U;->l()LG/U$a;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    iget-object v5, v0, LQ/M$a;->l:Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-interface {v2}, LG/U$a;->a()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    invoke-interface {v5, v1, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    invoke-interface {v2}, LG/U$a;->b()Lq/S;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iget-object v5, v0, LQ/M$a;->k:Lq/O;

    .line 48
    .line 49
    invoke-static {v5, v1}, LI/g;->h(Lq/O;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object v7, v2, Lq/S;->b:[Ljava/lang/Object;

    .line 53
    .line 54
    iget-object v2, v2, Lq/S;->a:[J

    .line 55
    .line 56
    array-length v8, v2

    .line 57
    sub-int/2addr v8, v6

    .line 58
    if-ltz v8, :cond_5

    .line 59
    .line 60
    const/4 v10, 0x0

    .line 61
    :goto_0
    aget-wide v11, v2, v10

    .line 62
    .line 63
    not-long v13, v11

    .line 64
    const/4 v15, 0x7

    .line 65
    shl-long/2addr v13, v15

    .line 66
    and-long/2addr v13, v11

    .line 67
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    and-long/2addr v13, v15

    .line 73
    cmp-long v13, v13, v15

    .line 74
    .line 75
    if-eqz v13, :cond_4

    .line 76
    .line 77
    sub-int v13, v10, v8

    .line 78
    .line 79
    not-int v13, v13

    .line 80
    ushr-int/lit8 v13, v13, 0x1f

    .line 81
    .line 82
    const/16 v14, 0x8

    .line 83
    .line 84
    rsub-int/lit8 v13, v13, 0x8

    .line 85
    .line 86
    const/4 v15, 0x0

    .line 87
    :goto_1
    if-ge v15, v13, :cond_3

    .line 88
    .line 89
    const-wide/16 v16, 0xff

    .line 90
    .line 91
    and-long v16, v11, v16

    .line 92
    .line 93
    const-wide/16 v18, 0x80

    .line 94
    .line 95
    cmp-long v16, v16, v18

    .line 96
    .line 97
    if-gez v16, :cond_2

    .line 98
    .line 99
    shl-int/lit8 v16, v10, 0x3

    .line 100
    .line 101
    add-int v16, v16, v15

    .line 102
    .line 103
    aget-object v16, v7, v16

    .line 104
    .line 105
    move/from16 p4, v6

    .line 106
    .line 107
    move-object/from16 v6, v16

    .line 108
    .line 109
    check-cast v6, LQ/V;

    .line 110
    .line 111
    instance-of v9, v6, LQ/W;

    .line 112
    .line 113
    if-eqz v9, :cond_1

    .line 114
    .line 115
    move-object v9, v6

    .line 116
    check-cast v9, LQ/W;

    .line 117
    .line 118
    invoke-static/range {p4 .. p4}, LQ/h;->a(I)I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    invoke-virtual {v9, v3}, LQ/W;->t(I)V

    .line 123
    .line 124
    .line 125
    :cond_1
    invoke-static {v5, v6, v1}, LI/g;->a(Lq/O;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_2
    move/from16 p4, v6

    .line 130
    .line 131
    :goto_2
    shr-long/2addr v11, v14

    .line 132
    add-int/lit8 v15, v15, 0x1

    .line 133
    .line 134
    move/from16 v6, p4

    .line 135
    .line 136
    const/4 v3, -0x1

    .line 137
    goto :goto_1

    .line 138
    :cond_3
    move/from16 p4, v6

    .line 139
    .line 140
    if-ne v13, v14, :cond_6

    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_4
    move/from16 p4, v6

    .line 144
    .line 145
    :goto_3
    if-eq v10, v8, :cond_6

    .line 146
    .line 147
    add-int/lit8 v10, v10, 0x1

    .line 148
    .line 149
    move/from16 v6, p4

    .line 150
    .line 151
    const/4 v3, -0x1

    .line 152
    goto :goto_0

    .line 153
    :cond_5
    move/from16 p4, v6

    .line 154
    .line 155
    :cond_6
    const/4 v2, -0x1

    .line 156
    goto :goto_4

    .line 157
    :cond_7
    move/from16 p4, v6

    .line 158
    .line 159
    move v2, v3

    .line 160
    :goto_4
    if-ne v4, v2, :cond_9

    .line 161
    .line 162
    instance-of v2, v1, LQ/W;

    .line 163
    .line 164
    if-eqz v2, :cond_8

    .line 165
    .line 166
    move-object v2, v1

    .line 167
    check-cast v2, LQ/W;

    .line 168
    .line 169
    invoke-static/range {p4 .. p4}, LQ/h;->a(I)I

    .line 170
    .line 171
    .line 172
    move-result v3

    .line 173
    invoke-virtual {v2, v3}, LQ/W;->t(I)V

    .line 174
    .line 175
    .line 176
    :cond_8
    iget-object v2, v0, LQ/M$a;->e:Lq/O;

    .line 177
    .line 178
    move-object/from16 v3, p3

    .line 179
    .line 180
    invoke-static {v2, v1, v3}, LI/g;->a(Lq/O;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    :cond_9
    :goto_5
    return-void
.end method

.method private final l(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LQ/M$a;->e:Lq/O;

    .line 2
    .line 3
    invoke-static {v0, p2, p1}, LI/g;->g(Lq/O;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    instance-of p1, p2, LG/U;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, LQ/M$a;->e:Lq/O;

    .line 11
    .line 12
    invoke-static {p1, p2}, LI/g;->e(Lq/O;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, LQ/M$a;->k:Lq/O;

    .line 19
    .line 20
    invoke-static {p1, p2}, LI/g;->h(Lq/O;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, LQ/M$a;->l:Ljava/util/HashMap;

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 1

    .line 1
    iget-object v0, p0, LQ/M$a;->e:Lq/O;

    .line 2
    .line 3
    invoke-static {v0}, LI/g;->b(Lq/O;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LQ/M$a;->f:Lq/O;

    .line 7
    .line 8
    invoke-virtual {v0}, Lq/O;->k()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LQ/M$a;->k:Lq/O;

    .line 12
    .line 13
    invoke-static {v0}, LI/g;->b(Lq/O;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LQ/M$a;->l:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final e()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    iget-object v0, p0, LQ/M$a;->a:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Z
    .locals 1

    .line 1
    iget-object v0, p0, LQ/M$a;->f:Lq/O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lq/Z;->i()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final g()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LQ/M$a;->g:Lq/P;

    .line 4
    .line 5
    iget-object v2, v0, LQ/M$a;->a:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    iget-object v3, v1, Lq/b0;->b:[Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v4, v1, Lq/b0;->a:[J

    .line 10
    .line 11
    array-length v5, v4

    .line 12
    add-int/lit8 v5, v5, -0x2

    .line 13
    .line 14
    if-ltz v5, :cond_3

    .line 15
    .line 16
    const/4 v6, 0x0

    .line 17
    move v7, v6

    .line 18
    :goto_0
    aget-wide v8, v4, v7

    .line 19
    .line 20
    not-long v10, v8

    .line 21
    const/4 v12, 0x7

    .line 22
    shl-long/2addr v10, v12

    .line 23
    and-long/2addr v10, v8

    .line 24
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    and-long/2addr v10, v12

    .line 30
    cmp-long v10, v10, v12

    .line 31
    .line 32
    if-eqz v10, :cond_2

    .line 33
    .line 34
    sub-int v10, v7, v5

    .line 35
    .line 36
    not-int v10, v10

    .line 37
    ushr-int/lit8 v10, v10, 0x1f

    .line 38
    .line 39
    const/16 v11, 0x8

    .line 40
    .line 41
    rsub-int/lit8 v10, v10, 0x8

    .line 42
    .line 43
    move v12, v6

    .line 44
    :goto_1
    if-ge v12, v10, :cond_1

    .line 45
    .line 46
    const-wide/16 v13, 0xff

    .line 47
    .line 48
    and-long/2addr v13, v8

    .line 49
    const-wide/16 v15, 0x80

    .line 50
    .line 51
    cmp-long v13, v13, v15

    .line 52
    .line 53
    if-gez v13, :cond_0

    .line 54
    .line 55
    shl-int/lit8 v13, v7, 0x3

    .line 56
    .line 57
    add-int/2addr v13, v12

    .line 58
    aget-object v13, v3, v13

    .line 59
    .line 60
    invoke-interface {v2, v13}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    :cond_0
    shr-long/2addr v8, v11

    .line 64
    add-int/lit8 v12, v12, 0x1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_1
    if-ne v10, v11, :cond_3

    .line 68
    .line 69
    :cond_2
    if-eq v7, v5, :cond_3

    .line 70
    .line 71
    add-int/lit8 v7, v7, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    invoke-virtual {v1}, Lq/P;->m()V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public final h(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lab/a;)V
    .locals 5

    .line 1
    iget-object v0, p0, LQ/M$a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LQ/M$a;->c:Lq/K;

    .line 4
    .line 5
    iget v2, p0, LQ/M$a;->d:I

    .line 6
    .line 7
    iput-object p1, p0, LQ/M$a;->b:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v3, p0, LQ/M$a;->f:Lq/O;

    .line 10
    .line 11
    invoke-virtual {v3, p1}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lq/K;

    .line 16
    .line 17
    iput-object p1, p0, LQ/M$a;->c:Lq/K;

    .line 18
    .line 19
    iget p1, p0, LQ/M$a;->d:I

    .line 20
    .line 21
    const/4 v3, -0x1

    .line 22
    if-ne p1, v3, :cond_0

    .line 23
    .line 24
    invoke-static {}, LQ/w;->M()LQ/l;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, LQ/l;->i()J

    .line 29
    .line 30
    .line 31
    move-result-wide v3

    .line 32
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    iput p1, p0, LQ/M$a;->d:I

    .line 37
    .line 38
    :cond_0
    iget-object p1, p0, LQ/M$a;->i:LG/V;

    .line 39
    .line 40
    invoke-static {}, LG/Q1;->a()LI/c;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    :try_start_0
    invoke-virtual {v3, p1}, LI/c;->b(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    sget-object p1, LQ/l;->e:LQ/l$a;

    .line 48
    .line 49
    const/4 v4, 0x0

    .line 50
    invoke-virtual {p1, p2, v4, p3}, LQ/l$a;->g(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lab/a;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3}, LI/c;->o()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    add-int/lit8 p1, p1, -0x1

    .line 58
    .line 59
    invoke-virtual {v3, p1}, LI/c;->t(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, LQ/M$a;->b:Ljava/lang/Object;

    .line 63
    .line 64
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-direct {p0, p1}, LQ/M$a;->d(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iput-object v0, p0, LQ/M$a;->b:Ljava/lang/Object;

    .line 71
    .line 72
    iput-object v1, p0, LQ/M$a;->c:Lq/K;

    .line 73
    .line 74
    iput v2, p0, LQ/M$a;->d:I

    .line 75
    .line 76
    return-void

    .line 77
    :catchall_0
    move-exception p1

    .line 78
    invoke-virtual {v3}, LI/c;->o()I

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    add-int/lit8 p2, p2, -0x1

    .line 83
    .line 84
    invoke-virtual {v3, p2}, LI/c;->t(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    throw p1
.end method

.method public final i(Ljava/util/Set;)Z
    .locals 43

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    iget-object v2, v0, LQ/M$a;->k:Lq/O;

    .line 2
    iget-object v3, v0, LQ/M$a;->l:Ljava/util/HashMap;

    .line 3
    iget-object v4, v0, LQ/M$a;->e:Lq/O;

    .line 4
    iget-object v5, v0, LQ/M$a;->g:Lq/P;

    .line 5
    instance-of v6, v1, LI/e;

    const-string v7, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>"

    const/4 v13, 0x2

    const-wide/16 v16, 0x80

    const/16 v8, 0x8

    const/16 v18, 0x0

    if-eqz v6, :cond_22

    .line 6
    check-cast v1, LI/e;

    invoke-virtual {v1}, LI/e;->a()Lq/b0;

    move-result-object v1

    .line 7
    iget-object v6, v1, Lq/b0;->b:[Ljava/lang/Object;

    .line 8
    iget-object v1, v1, Lq/b0;->a:[J

    .line 9
    array-length v9, v1

    sub-int/2addr v9, v13

    if-ltz v9, :cond_21

    move/from16 v22, v13

    move/from16 v10, v18

    move v11, v10

    const-wide/16 v19, 0xff

    const/16 v21, 0x7

    .line 10
    :goto_0
    aget-wide v12, v1, v10

    const-wide v23, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    not-long v14, v12

    shl-long v14, v14, v21

    and-long/2addr v14, v12

    and-long v14, v14, v23

    cmp-long v14, v14, v23

    if-eqz v14, :cond_20

    sub-int v14, v10, v9

    not-int v14, v14

    ushr-int/lit8 v14, v14, 0x1f

    rsub-int/lit8 v14, v14, 0x8

    move/from16 v15, v18

    :goto_1
    if-ge v15, v14, :cond_1f

    and-long v25, v12, v19

    cmp-long v25, v25, v16

    if-gez v25, :cond_1e

    shl-int/lit8 v25, v10, 0x3

    add-int v25, v25, v15

    move/from16 v26, v8

    .line 11
    aget-object v8, v6, v25

    move-object/from16 v25, v1

    .line 12
    instance-of v1, v8, LQ/W;

    if-eqz v1, :cond_0

    move-object v1, v8

    check-cast v1, LQ/W;

    move-object/from16 p1, v6

    .line 13
    invoke-static/range {v22 .. v22}, LQ/h;->a(I)I

    move-result v6

    .line 14
    invoke-virtual {v1, v6}, LQ/W;->m(I)Z

    move-result v1

    if-nez v1, :cond_1

    move-object/from16 v39, v7

    move/from16 v31, v9

    move/from16 v32, v10

    move-wide/from16 v29, v12

    move/from16 v38, v14

    goto/16 :goto_11

    :cond_0
    move-object/from16 p1, v6

    .line 15
    :cond_1
    invoke-static {v2, v8}, LI/g;->e(Lq/O;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_18

    .line 16
    invoke-virtual {v2, v8}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_17

    .line 17
    instance-of v6, v1, Lq/P;

    if-eqz v6, :cond_f

    .line 18
    check-cast v1, Lq/P;

    .line 19
    iget-object v6, v1, Lq/b0;->b:[Ljava/lang/Object;

    .line 20
    iget-object v1, v1, Lq/b0;->a:[J

    move-object/from16 v27, v6

    .line 21
    array-length v6, v1

    add-int/lit8 v6, v6, -0x2

    if-ltz v6, :cond_17

    move-object/from16 v28, v1

    move-wide/from16 v29, v12

    move/from16 v1, v18

    move v13, v11

    .line 22
    :goto_2
    aget-wide v11, v28, v1

    move/from16 v31, v9

    move/from16 v32, v10

    not-long v9, v11

    shl-long v9, v9, v21

    and-long/2addr v9, v11

    and-long v9, v9, v23

    cmp-long v9, v9, v23

    if-eqz v9, :cond_d

    sub-int v9, v1, v6

    not-int v9, v9

    ushr-int/lit8 v9, v9, 0x1f

    rsub-int/lit8 v9, v9, 0x8

    move/from16 v10, v18

    :goto_3
    if-ge v10, v9, :cond_b

    and-long v33, v11, v19

    cmp-long v33, v33, v16

    if-gez v33, :cond_a

    shl-int/lit8 v33, v1, 0x3

    add-int v33, v33, v10

    .line 23
    aget-object v33, v27, v33

    move/from16 v34, v10

    move-object/from16 v10, v33

    check-cast v10, LG/U;

    .line 24
    invoke-static {v10, v7}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    move-wide/from16 v35, v11

    .line 25
    invoke-virtual {v3, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    .line 26
    invoke-interface {v10}, LG/U;->c()LG/P1;

    move-result-object v12

    if-nez v12, :cond_2

    invoke-static {}, LG/Q1;->k()LG/P1;

    move-result-object v12

    .line 27
    :cond_2
    invoke-interface {v10}, LG/U;->l()LG/U$a;

    move-result-object v33

    move/from16 v37, v13

    invoke-interface/range {v33 .. v33}, LG/U$a;->a()Ljava/lang/Object;

    move-result-object v13

    .line 28
    invoke-interface {v12, v13, v11}, LG/P1;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_9

    .line 29
    invoke-virtual {v4, v10}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-eqz v10, :cond_7

    .line 30
    instance-of v11, v10, Lq/P;

    if-eqz v11, :cond_6

    .line 31
    check-cast v10, Lq/P;

    .line 32
    iget-object v11, v10, Lq/b0;->b:[Ljava/lang/Object;

    .line 33
    iget-object v10, v10, Lq/b0;->a:[J

    .line 34
    array-length v12, v10

    add-int/lit8 v12, v12, -0x2

    if-ltz v12, :cond_7

    move-object/from16 v33, v10

    move/from16 v38, v14

    move/from16 v10, v18

    .line 35
    :goto_4
    aget-wide v13, v33, v10

    move-object/from16 v39, v7

    move-object/from16 v40, v8

    not-long v7, v13

    shl-long v7, v7, v21

    and-long/2addr v7, v13

    and-long v7, v7, v23

    cmp-long v7, v7, v23

    if-eqz v7, :cond_5

    sub-int v7, v10, v12

    not-int v7, v7

    ushr-int/lit8 v7, v7, 0x1f

    rsub-int/lit8 v8, v7, 0x8

    move/from16 v7, v18

    :goto_5
    if-ge v7, v8, :cond_4

    and-long v41, v13, v19

    cmp-long v41, v41, v16

    if-gez v41, :cond_3

    shl-int/lit8 v37, v10, 0x3

    add-int v37, v37, v7

    move/from16 v41, v7

    .line 36
    aget-object v7, v11, v37

    .line 37
    invoke-virtual {v5, v7}, Lq/P;->h(Ljava/lang/Object;)Z

    const/16 v37, 0x1

    goto :goto_6

    :cond_3
    move/from16 v41, v7

    :goto_6
    shr-long v13, v13, v26

    add-int/lit8 v7, v41, 0x1

    goto :goto_5

    :cond_4
    move/from16 v7, v26

    if-ne v8, v7, :cond_8

    :cond_5
    if-eq v10, v12, :cond_8

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v7, v39

    move-object/from16 v8, v40

    const/16 v26, 0x8

    goto :goto_4

    :cond_6
    move-object/from16 v39, v7

    move-object/from16 v40, v8

    move/from16 v38, v14

    invoke-virtual {v5, v10}, Lq/P;->h(Ljava/lang/Object;)Z

    const/4 v13, 0x1

    goto :goto_7

    :cond_7
    move-object/from16 v39, v7

    move-object/from16 v40, v8

    move/from16 v38, v14

    :cond_8
    move/from16 v13, v37

    .line 38
    :goto_7
    sget-object v7, LMa/D;->a:LMa/D;

    goto :goto_8

    :cond_9
    move-object/from16 v39, v7

    move-object/from16 v40, v8

    move/from16 v38, v14

    .line 39
    iget-object v7, v0, LQ/M$a;->h:LI/c;

    invoke-virtual {v7, v10}, LI/c;->b(Ljava/lang/Object;)Z

    move/from16 v13, v37

    :goto_8
    const/16 v7, 0x8

    goto :goto_9

    :cond_a
    move-object/from16 v39, v7

    move-object/from16 v40, v8

    move/from16 v34, v10

    move-wide/from16 v35, v11

    move/from16 v37, v13

    move/from16 v38, v14

    goto :goto_8

    :goto_9
    shr-long v11, v35, v7

    add-int/lit8 v10, v34, 0x1

    move/from16 v26, v7

    move/from16 v14, v38

    move-object/from16 v7, v39

    move-object/from16 v8, v40

    goto/16 :goto_3

    :cond_b
    move-object/from16 v39, v7

    move-object/from16 v40, v8

    move/from16 v37, v13

    move/from16 v38, v14

    move/from16 v7, v26

    if-ne v9, v7, :cond_c

    move/from16 v13, v37

    goto :goto_a

    :cond_c
    move/from16 v11, v37

    goto/16 :goto_d

    :cond_d
    move-object/from16 v39, v7

    move-object/from16 v40, v8

    move/from16 v38, v14

    :goto_a
    if-eq v1, v6, :cond_e

    add-int/lit8 v1, v1, 0x1

    move/from16 v9, v31

    move/from16 v10, v32

    move/from16 v14, v38

    move-object/from16 v7, v39

    move-object/from16 v8, v40

    const/16 v26, 0x8

    goto/16 :goto_2

    :cond_e
    move v11, v13

    goto/16 :goto_d

    :cond_f
    move-object/from16 v39, v7

    move-object/from16 v40, v8

    move/from16 v31, v9

    move/from16 v32, v10

    move-wide/from16 v29, v12

    move/from16 v38, v14

    .line 40
    check-cast v1, LG/U;

    .line 41
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    .line 42
    invoke-interface {v1}, LG/U;->c()LG/P1;

    move-result-object v7

    if-nez v7, :cond_10

    invoke-static {}, LG/Q1;->k()LG/P1;

    move-result-object v7

    .line 43
    :cond_10
    invoke-interface {v1}, LG/U;->l()LG/U$a;

    move-result-object v8

    invoke-interface {v8}, LG/U$a;->a()Ljava/lang/Object;

    move-result-object v8

    .line 44
    invoke-interface {v7, v8, v6}, LG/P1;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_16

    .line 45
    invoke-virtual {v4, v1}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_15

    .line 46
    instance-of v6, v1, Lq/P;

    if-eqz v6, :cond_14

    .line 47
    check-cast v1, Lq/P;

    .line 48
    iget-object v6, v1, Lq/b0;->b:[Ljava/lang/Object;

    .line 49
    iget-object v1, v1, Lq/b0;->a:[J

    .line 50
    array-length v7, v1

    add-int/lit8 v7, v7, -0x2

    if-ltz v7, :cond_15

    move/from16 v8, v18

    .line 51
    :goto_b
    aget-wide v9, v1, v8

    not-long v12, v9

    shl-long v12, v12, v21

    and-long/2addr v12, v9

    and-long v12, v12, v23

    cmp-long v12, v12, v23

    if-eqz v12, :cond_13

    sub-int v12, v8, v7

    not-int v12, v12

    ushr-int/lit8 v12, v12, 0x1f

    const/16 v26, 0x8

    rsub-int/lit8 v12, v12, 0x8

    move/from16 v13, v18

    :goto_c
    if-ge v13, v12, :cond_12

    and-long v27, v9, v19

    cmp-long v14, v27, v16

    if-gez v14, :cond_11

    shl-int/lit8 v11, v8, 0x3

    add-int/2addr v11, v13

    .line 52
    aget-object v11, v6, v11

    .line 53
    invoke-virtual {v5, v11}, Lq/P;->h(Ljava/lang/Object;)Z

    const/4 v11, 0x1

    :cond_11
    const/16 v14, 0x8

    shr-long/2addr v9, v14

    add-int/lit8 v13, v13, 0x1

    goto :goto_c

    :cond_12
    const/16 v14, 0x8

    if-ne v12, v14, :cond_15

    :cond_13
    if-eq v8, v7, :cond_15

    add-int/lit8 v8, v8, 0x1

    goto :goto_b

    :cond_14
    invoke-virtual {v5, v1}, Lq/P;->h(Ljava/lang/Object;)Z

    const/4 v11, 0x1

    .line 54
    :cond_15
    sget-object v1, LMa/D;->a:LMa/D;

    goto :goto_d

    .line 55
    :cond_16
    iget-object v6, v0, LQ/M$a;->h:LI/c;

    invoke-virtual {v6, v1}, LI/c;->b(Ljava/lang/Object;)Z

    goto :goto_d

    :cond_17
    move-object/from16 v39, v7

    move-object/from16 v40, v8

    move/from16 v31, v9

    move/from16 v32, v10

    move-wide/from16 v29, v12

    move/from16 v38, v14

    :goto_d
    move-object/from16 v1, v40

    goto :goto_e

    :cond_18
    move-object/from16 v39, v7

    move/from16 v31, v9

    move/from16 v32, v10

    move-wide/from16 v29, v12

    move/from16 v38, v14

    move-object v1, v8

    .line 56
    :goto_e
    invoke-virtual {v4, v1}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_1d

    .line 57
    instance-of v6, v1, Lq/P;

    if-eqz v6, :cond_1c

    .line 58
    check-cast v1, Lq/P;

    .line 59
    iget-object v6, v1, Lq/b0;->b:[Ljava/lang/Object;

    .line 60
    iget-object v1, v1, Lq/b0;->a:[J

    .line 61
    array-length v7, v1

    add-int/lit8 v7, v7, -0x2

    if-ltz v7, :cond_1d

    move/from16 v8, v18

    .line 62
    :goto_f
    aget-wide v9, v1, v8

    not-long v12, v9

    shl-long v12, v12, v21

    and-long/2addr v12, v9

    and-long v12, v12, v23

    cmp-long v12, v12, v23

    if-eqz v12, :cond_1b

    sub-int v12, v8, v7

    not-int v12, v12

    ushr-int/lit8 v12, v12, 0x1f

    const/16 v26, 0x8

    rsub-int/lit8 v12, v12, 0x8

    move/from16 v13, v18

    :goto_10
    if-ge v13, v12, :cond_1a

    and-long v27, v9, v19

    cmp-long v14, v27, v16

    if-gez v14, :cond_19

    shl-int/lit8 v11, v8, 0x3

    add-int/2addr v11, v13

    .line 63
    aget-object v11, v6, v11

    .line 64
    invoke-virtual {v5, v11}, Lq/P;->h(Ljava/lang/Object;)Z

    const/4 v11, 0x1

    :cond_19
    const/16 v14, 0x8

    shr-long/2addr v9, v14

    add-int/lit8 v13, v13, 0x1

    goto :goto_10

    :cond_1a
    const/16 v14, 0x8

    if-ne v12, v14, :cond_1d

    :cond_1b
    if-eq v8, v7, :cond_1d

    add-int/lit8 v8, v8, 0x1

    goto :goto_f

    :cond_1c
    invoke-virtual {v5, v1}, Lq/P;->h(Ljava/lang/Object;)Z

    const/4 v11, 0x1

    :cond_1d
    :goto_11
    const/16 v14, 0x8

    goto :goto_12

    :cond_1e
    move-object/from16 v25, v1

    move-object/from16 p1, v6

    move-object/from16 v39, v7

    move/from16 v31, v9

    move/from16 v32, v10

    move-wide/from16 v29, v12

    move/from16 v38, v14

    move v14, v8

    :goto_12
    shr-long v12, v29, v14

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v6, p1

    move v8, v14

    move-object/from16 v1, v25

    move/from16 v9, v31

    move/from16 v10, v32

    move/from16 v14, v38

    move-object/from16 v7, v39

    goto/16 :goto_1

    :cond_1f
    move/from16 p1, v14

    move v14, v8

    move/from16 v8, p1

    move-object/from16 v25, v1

    move-object/from16 p1, v6

    move-object/from16 v39, v7

    move/from16 v31, v9

    move/from16 v32, v10

    if-ne v8, v14, :cond_3f

    move/from16 v9, v31

    move/from16 v1, v32

    goto :goto_13

    :cond_20
    move-object/from16 v25, v1

    move-object/from16 p1, v6

    move-object/from16 v39, v7

    move v1, v10

    :goto_13
    if-eq v1, v9, :cond_3f

    add-int/lit8 v10, v1, 0x1

    move-object/from16 v6, p1

    move-object/from16 v1, v25

    move-object/from16 v7, v39

    const/16 v8, 0x8

    goto/16 :goto_0

    :cond_21
    move/from16 v11, v18

    goto/16 :goto_24

    :cond_22
    move-object/from16 v39, v7

    move/from16 v22, v13

    const-wide/16 v19, 0xff

    const/16 v21, 0x7

    const-wide v23, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 65
    check-cast v1, Ljava/lang/Iterable;

    .line 66
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move/from16 v11, v18

    :goto_14
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3f

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 67
    instance-of v7, v6, LQ/W;

    if-eqz v7, :cond_24

    move-object v7, v6

    check-cast v7, LQ/W;

    .line 68
    invoke-static/range {v22 .. v22}, LQ/h;->a(I)I

    move-result v8

    .line 69
    invoke-virtual {v7, v8}, LQ/W;->m(I)Z

    move-result v7

    if-nez v7, :cond_24

    move-object/from16 p1, v1

    move-object/from16 v25, v2

    :cond_23
    const/16 v14, 0x8

    goto/16 :goto_23

    .line 70
    :cond_24
    invoke-static {v2, v6}, LI/g;->e(Lq/O;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_38

    .line 71
    invoke-virtual {v2, v6}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    if-eqz v7, :cond_38

    .line 72
    instance-of v8, v7, Lq/P;

    if-eqz v8, :cond_30

    .line 73
    check-cast v7, Lq/P;

    .line 74
    iget-object v8, v7, Lq/b0;->b:[Ljava/lang/Object;

    .line 75
    iget-object v7, v7, Lq/b0;->a:[J

    .line 76
    array-length v9, v7

    add-int/lit8 v9, v9, -0x2

    if-ltz v9, :cond_38

    move/from16 v10, v18

    .line 77
    :goto_15
    aget-wide v12, v7, v10

    not-long v14, v12

    shl-long v14, v14, v21

    and-long/2addr v14, v12

    and-long v14, v14, v23

    cmp-long v14, v14, v23

    if-eqz v14, :cond_2f

    sub-int v14, v10, v9

    not-int v14, v14

    ushr-int/lit8 v14, v14, 0x1f

    const/16 v26, 0x8

    rsub-int/lit8 v14, v14, 0x8

    move/from16 v15, v18

    :goto_16
    if-ge v15, v14, :cond_2e

    and-long v27, v12, v19

    cmp-long v25, v27, v16

    if-gez v25, :cond_2d

    shl-int/lit8 v25, v10, 0x3

    add-int v25, v25, v15

    .line 78
    aget-object v25, v8, v25

    move-object/from16 p1, v1

    move-object/from16 v1, v25

    check-cast v1, LG/U;

    move-object/from16 v25, v2

    move-object/from16 v2, v39

    .line 79
    invoke-static {v1, v2}, Lbb/n;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    .line 81
    invoke-interface {v1}, LG/U;->c()LG/P1;

    move-result-object v27

    if-nez v27, :cond_25

    invoke-static {}, LG/Q1;->k()LG/P1;

    move-result-object v27

    :cond_25
    move-object/from16 v28, v7

    move-object/from16 v7, v27

    .line 82
    invoke-interface {v1}, LG/U;->l()LG/U$a;

    move-result-object v27

    move-object/from16 v29, v8

    invoke-interface/range {v27 .. v27}, LG/U$a;->a()Ljava/lang/Object;

    move-result-object v8

    .line 83
    invoke-interface {v7, v8, v2}, LG/P1;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2c

    .line 84
    invoke-virtual {v4, v1}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_2b

    .line 85
    instance-of v2, v1, Lq/P;

    if-eqz v2, :cond_2a

    .line 86
    check-cast v1, Lq/P;

    .line 87
    iget-object v2, v1, Lq/b0;->b:[Ljava/lang/Object;

    .line 88
    iget-object v1, v1, Lq/b0;->a:[J

    .line 89
    array-length v7, v1

    add-int/lit8 v7, v7, -0x2

    if-ltz v7, :cond_2b

    move-wide/from16 v30, v12

    move/from16 v8, v18

    move v13, v11

    .line 90
    :goto_17
    aget-wide v11, v1, v8

    move-object/from16 v32, v1

    move-object/from16 v27, v2

    not-long v1, v11

    shl-long v1, v1, v21

    and-long/2addr v1, v11

    and-long v1, v1, v23

    cmp-long v1, v1, v23

    if-eqz v1, :cond_28

    sub-int v1, v8, v7

    not-int v1, v1

    ushr-int/lit8 v1, v1, 0x1f

    const/16 v26, 0x8

    rsub-int/lit8 v1, v1, 0x8

    move/from16 v2, v18

    :goto_18
    if-ge v2, v1, :cond_27

    and-long v33, v11, v19

    cmp-long v33, v33, v16

    if-gez v33, :cond_26

    shl-int/lit8 v13, v8, 0x3

    add-int/2addr v13, v2

    .line 91
    aget-object v13, v27, v13

    .line 92
    invoke-virtual {v5, v13}, Lq/P;->h(Ljava/lang/Object;)Z

    const/4 v13, 0x1

    :cond_26
    move/from16 v26, v2

    const/16 v2, 0x8

    shr-long/2addr v11, v2

    add-int/lit8 v26, v26, 0x1

    move/from16 v2, v26

    goto :goto_18

    :cond_27
    const/16 v2, 0x8

    if-ne v1, v2, :cond_29

    :cond_28
    if-eq v8, v7, :cond_29

    add-int/lit8 v8, v8, 0x1

    move-object/from16 v2, v27

    move-object/from16 v1, v32

    goto :goto_17

    :cond_29
    move v11, v13

    goto :goto_19

    :cond_2a
    move-wide/from16 v30, v12

    invoke-virtual {v5, v1}, Lq/P;->h(Ljava/lang/Object;)Z

    const/4 v11, 0x1

    goto :goto_19

    :cond_2b
    move-wide/from16 v30, v12

    .line 93
    :goto_19
    sget-object v1, LMa/D;->a:LMa/D;

    goto :goto_1a

    :cond_2c
    move-wide/from16 v30, v12

    .line 94
    iget-object v2, v0, LQ/M$a;->h:LI/c;

    invoke-virtual {v2, v1}, LI/c;->b(Ljava/lang/Object;)Z

    :goto_1a
    const/16 v7, 0x8

    goto :goto_1b

    :cond_2d
    move-object/from16 p1, v1

    move-object/from16 v25, v2

    move-object/from16 v28, v7

    move-object/from16 v29, v8

    move-wide/from16 v30, v12

    goto :goto_1a

    :goto_1b
    shr-long v12, v30, v7

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v1, p1

    move-object/from16 v2, v25

    move-object/from16 v7, v28

    move-object/from16 v8, v29

    goto/16 :goto_16

    :cond_2e
    move-object/from16 p1, v1

    move-object/from16 v25, v2

    move-object/from16 v28, v7

    move-object/from16 v29, v8

    const/16 v7, 0x8

    if-ne v14, v7, :cond_39

    goto :goto_1c

    :cond_2f
    move-object/from16 p1, v1

    move-object/from16 v25, v2

    move-object/from16 v28, v7

    move-object/from16 v29, v8

    :goto_1c
    if-eq v10, v9, :cond_39

    add-int/lit8 v10, v10, 0x1

    move-object/from16 v1, p1

    move-object/from16 v2, v25

    move-object/from16 v7, v28

    move-object/from16 v8, v29

    goto/16 :goto_15

    :cond_30
    move-object/from16 p1, v1

    move-object/from16 v25, v2

    .line 95
    check-cast v7, LG/U;

    .line 96
    invoke-virtual {v3, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 97
    invoke-interface {v7}, LG/U;->c()LG/P1;

    move-result-object v2

    if-nez v2, :cond_31

    invoke-static {}, LG/Q1;->k()LG/P1;

    move-result-object v2

    .line 98
    :cond_31
    invoke-interface {v7}, LG/U;->l()LG/U$a;

    move-result-object v8

    invoke-interface {v8}, LG/U$a;->a()Ljava/lang/Object;

    move-result-object v8

    .line 99
    invoke-interface {v2, v8, v1}, LG/P1;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_37

    .line 100
    invoke-virtual {v4, v7}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_36

    .line 101
    instance-of v2, v1, Lq/P;

    if-eqz v2, :cond_35

    .line 102
    check-cast v1, Lq/P;

    .line 103
    iget-object v2, v1, Lq/b0;->b:[Ljava/lang/Object;

    .line 104
    iget-object v1, v1, Lq/b0;->a:[J

    .line 105
    array-length v7, v1

    add-int/lit8 v7, v7, -0x2

    if-ltz v7, :cond_36

    move/from16 v8, v18

    .line 106
    :goto_1d
    aget-wide v9, v1, v8

    not-long v12, v9

    shl-long v12, v12, v21

    and-long/2addr v12, v9

    and-long v12, v12, v23

    cmp-long v12, v12, v23

    if-eqz v12, :cond_34

    sub-int v12, v8, v7

    not-int v12, v12

    ushr-int/lit8 v12, v12, 0x1f

    const/16 v26, 0x8

    rsub-int/lit8 v12, v12, 0x8

    move/from16 v13, v18

    :goto_1e
    if-ge v13, v12, :cond_33

    and-long v14, v9, v19

    cmp-long v14, v14, v16

    if-gez v14, :cond_32

    shl-int/lit8 v11, v8, 0x3

    add-int/2addr v11, v13

    .line 107
    aget-object v11, v2, v11

    .line 108
    invoke-virtual {v5, v11}, Lq/P;->h(Ljava/lang/Object;)Z

    const/4 v11, 0x1

    :cond_32
    const/16 v14, 0x8

    shr-long/2addr v9, v14

    add-int/lit8 v13, v13, 0x1

    goto :goto_1e

    :cond_33
    const/16 v14, 0x8

    if-ne v12, v14, :cond_36

    :cond_34
    if-eq v8, v7, :cond_36

    add-int/lit8 v8, v8, 0x1

    goto :goto_1d

    :cond_35
    invoke-virtual {v5, v1}, Lq/P;->h(Ljava/lang/Object;)Z

    const/4 v11, 0x1

    .line 109
    :cond_36
    sget-object v1, LMa/D;->a:LMa/D;

    goto :goto_1f

    .line 110
    :cond_37
    iget-object v1, v0, LQ/M$a;->h:LI/c;

    invoke-virtual {v1, v7}, LI/c;->b(Ljava/lang/Object;)Z

    goto :goto_1f

    :cond_38
    move-object/from16 p1, v1

    move-object/from16 v25, v2

    .line 111
    :cond_39
    :goto_1f
    invoke-virtual {v4, v6}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_23

    .line 112
    instance-of v2, v1, Lq/P;

    if-eqz v2, :cond_3d

    .line 113
    check-cast v1, Lq/P;

    .line 114
    iget-object v2, v1, Lq/b0;->b:[Ljava/lang/Object;

    .line 115
    iget-object v1, v1, Lq/b0;->a:[J

    .line 116
    array-length v6, v1

    add-int/lit8 v6, v6, -0x2

    if-ltz v6, :cond_23

    move/from16 v7, v18

    .line 117
    :goto_20
    aget-wide v8, v1, v7

    not-long v12, v8

    shl-long v12, v12, v21

    and-long/2addr v12, v8

    and-long v12, v12, v23

    cmp-long v10, v12, v23

    if-eqz v10, :cond_3c

    sub-int v10, v7, v6

    not-int v10, v10

    ushr-int/lit8 v10, v10, 0x1f

    const/16 v26, 0x8

    rsub-int/lit8 v10, v10, 0x8

    move/from16 v12, v18

    :goto_21
    if-ge v12, v10, :cond_3b

    and-long v13, v8, v19

    cmp-long v13, v13, v16

    if-gez v13, :cond_3a

    shl-int/lit8 v11, v7, 0x3

    add-int/2addr v11, v12

    .line 118
    aget-object v11, v2, v11

    .line 119
    invoke-virtual {v5, v11}, Lq/P;->h(Ljava/lang/Object;)Z

    const/4 v11, 0x1

    :cond_3a
    const/16 v14, 0x8

    shr-long/2addr v8, v14

    add-int/lit8 v12, v12, 0x1

    goto :goto_21

    :cond_3b
    const/16 v14, 0x8

    if-ne v10, v14, :cond_3e

    goto :goto_22

    :cond_3c
    const/16 v14, 0x8

    :goto_22
    if-eq v7, v6, :cond_3e

    add-int/lit8 v7, v7, 0x1

    goto :goto_20

    :cond_3d
    const/16 v14, 0x8

    invoke-virtual {v5, v1}, Lq/P;->h(Ljava/lang/Object;)Z

    const/4 v11, 0x1

    :cond_3e
    :goto_23
    move-object/from16 v1, p1

    move-object/from16 v2, v25

    goto/16 :goto_14

    .line 120
    :cond_3f
    :goto_24
    iget-object v1, v0, LQ/M$a;->h:LI/c;

    .line 121
    invoke-virtual {v1}, LI/c;->o()I

    move-result v1

    if-eqz v1, :cond_41

    .line 122
    iget-object v1, v0, LQ/M$a;->h:LI/c;

    .line 123
    iget-object v2, v1, LI/c;->q:[Ljava/lang/Object;

    .line 124
    invoke-virtual {v1}, LI/c;->o()I

    move-result v1

    move/from16 v3, v18

    :goto_25
    if-ge v3, v1, :cond_40

    .line 125
    aget-object v4, v2, v3

    check-cast v4, LG/U;

    .line 126
    invoke-virtual {v0, v4}, LQ/M$a;->n(LG/U;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_25

    .line 127
    :cond_40
    iget-object v1, v0, LQ/M$a;->h:LI/c;

    invoke-virtual {v1}, LI/c;->l()V

    :cond_41
    return v11
.end method

.method public final j(Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget-object v0, p0, LQ/M$a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget v1, p0, LQ/M$a;->d:I

    .line 7
    .line 8
    iget-object v2, p0, LQ/M$a;->c:Lq/K;

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    new-instance v2, Lq/K;

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    invoke-direct {v2, v5, v3, v4}, Lq/K;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    .line 19
    .line 20
    iput-object v2, p0, LQ/M$a;->c:Lq/K;

    .line 21
    .line 22
    iget-object v3, p0, LQ/M$a;->f:Lq/O;

    .line 23
    .line 24
    invoke-virtual {v3, v0, v2}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    sget-object v3, LMa/D;->a:LMa/D;

    .line 28
    .line 29
    :cond_0
    invoke-direct {p0, p1, v1, v0, v2}, LQ/M$a;->k(Ljava/lang/Object;ILjava/lang/Object;Lq/K;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final m(Lkotlin/jvm/functions/Function1;)V
    .locals 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LQ/M$a;->f:Lq/O;

    .line 4
    .line 5
    iget-object v2, v1, Lq/Z;->a:[J

    .line 6
    .line 7
    array-length v3, v2

    .line 8
    add-int/lit8 v3, v3, -0x2

    .line 9
    .line 10
    if-ltz v3, :cond_9

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    :goto_0
    aget-wide v6, v2, v5

    .line 14
    .line 15
    not-long v8, v6

    .line 16
    const/4 v10, 0x7

    .line 17
    shl-long/2addr v8, v10

    .line 18
    and-long/2addr v8, v6

    .line 19
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    and-long/2addr v8, v11

    .line 25
    cmp-long v8, v8, v11

    .line 26
    .line 27
    if-eqz v8, :cond_8

    .line 28
    .line 29
    sub-int v8, v5, v3

    .line 30
    .line 31
    not-int v8, v8

    .line 32
    ushr-int/lit8 v8, v8, 0x1f

    .line 33
    .line 34
    const/16 v9, 0x8

    .line 35
    .line 36
    rsub-int/lit8 v8, v8, 0x8

    .line 37
    .line 38
    const/4 v13, 0x0

    .line 39
    :goto_1
    if-ge v13, v8, :cond_7

    .line 40
    .line 41
    const-wide/16 v14, 0xff

    .line 42
    .line 43
    and-long v16, v6, v14

    .line 44
    .line 45
    const-wide/16 v18, 0x80

    .line 46
    .line 47
    cmp-long v16, v16, v18

    .line 48
    .line 49
    if-gez v16, :cond_6

    .line 50
    .line 51
    shl-int/lit8 v16, v5, 0x3

    .line 52
    .line 53
    add-int v4, v16, v13

    .line 54
    .line 55
    move/from16 v16, v10

    .line 56
    .line 57
    iget-object v10, v1, Lq/Z;->b:[Ljava/lang/Object;

    .line 58
    .line 59
    aget-object v10, v10, v4

    .line 60
    .line 61
    move-wide/from16 v20, v11

    .line 62
    .line 63
    iget-object v11, v1, Lq/Z;->c:[Ljava/lang/Object;

    .line 64
    .line 65
    aget-object v11, v11, v4

    .line 66
    .line 67
    check-cast v11, Lq/K;

    .line 68
    .line 69
    move-object/from16 v12, p1

    .line 70
    .line 71
    invoke-interface {v12, v10}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v22

    .line 75
    check-cast v22, Ljava/lang/Boolean;

    .line 76
    .line 77
    invoke-virtual/range {v22 .. v22}, Ljava/lang/Boolean;->booleanValue()Z

    .line 78
    .line 79
    .line 80
    move-result v23

    .line 81
    if-eqz v23, :cond_3

    .line 82
    .line 83
    move-wide/from16 v23, v14

    .line 84
    .line 85
    iget-object v14, v11, Lq/S;->b:[Ljava/lang/Object;

    .line 86
    .line 87
    iget-object v15, v11, Lq/S;->c:[I

    .line 88
    .line 89
    iget-object v11, v11, Lq/S;->a:[J

    .line 90
    .line 91
    move/from16 v25, v9

    .line 92
    .line 93
    array-length v9, v11

    .line 94
    add-int/lit8 v9, v9, -0x2

    .line 95
    .line 96
    if-ltz v9, :cond_3

    .line 97
    .line 98
    move-object/from16 v26, v2

    .line 99
    .line 100
    move-wide/from16 v27, v6

    .line 101
    .line 102
    const/4 v2, 0x0

    .line 103
    :goto_2
    aget-wide v6, v11, v2

    .line 104
    .line 105
    move-object/from16 v29, v11

    .line 106
    .line 107
    not-long v11, v6

    .line 108
    shl-long v11, v11, v16

    .line 109
    .line 110
    and-long/2addr v11, v6

    .line 111
    and-long v11, v11, v20

    .line 112
    .line 113
    cmp-long v11, v11, v20

    .line 114
    .line 115
    if-eqz v11, :cond_2

    .line 116
    .line 117
    sub-int v11, v2, v9

    .line 118
    .line 119
    not-int v11, v11

    .line 120
    ushr-int/lit8 v11, v11, 0x1f

    .line 121
    .line 122
    rsub-int/lit8 v11, v11, 0x8

    .line 123
    .line 124
    const/4 v12, 0x0

    .line 125
    :goto_3
    if-ge v12, v11, :cond_1

    .line 126
    .line 127
    and-long v30, v6, v23

    .line 128
    .line 129
    cmp-long v30, v30, v18

    .line 130
    .line 131
    if-gez v30, :cond_0

    .line 132
    .line 133
    shl-int/lit8 v30, v2, 0x3

    .line 134
    .line 135
    add-int v30, v30, v12

    .line 136
    .line 137
    move-wide/from16 v31, v6

    .line 138
    .line 139
    aget-object v6, v14, v30

    .line 140
    .line 141
    aget v7, v15, v30

    .line 142
    .line 143
    invoke-direct {v0, v10, v6}, LQ/M$a;->l(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    goto :goto_4

    .line 147
    :cond_0
    move-wide/from16 v31, v6

    .line 148
    .line 149
    :goto_4
    shr-long v6, v31, v25

    .line 150
    .line 151
    add-int/lit8 v12, v12, 0x1

    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_1
    move/from16 v6, v25

    .line 155
    .line 156
    if-ne v11, v6, :cond_4

    .line 157
    .line 158
    :cond_2
    if-eq v2, v9, :cond_4

    .line 159
    .line 160
    add-int/lit8 v2, v2, 0x1

    .line 161
    .line 162
    move-object/from16 v12, p1

    .line 163
    .line 164
    move-object/from16 v11, v29

    .line 165
    .line 166
    const/16 v25, 0x8

    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_3
    move-object/from16 v26, v2

    .line 170
    .line 171
    move-wide/from16 v27, v6

    .line 172
    .line 173
    :cond_4
    invoke-virtual/range {v22 .. v22}, Ljava/lang/Boolean;->booleanValue()Z

    .line 174
    .line 175
    .line 176
    move-result v2

    .line 177
    if-eqz v2, :cond_5

    .line 178
    .line 179
    invoke-virtual {v1, v4}, Lq/O;->v(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    :cond_5
    const/16 v6, 0x8

    .line 183
    .line 184
    goto :goto_5

    .line 185
    :cond_6
    move-object/from16 v26, v2

    .line 186
    .line 187
    move-wide/from16 v27, v6

    .line 188
    .line 189
    move/from16 v16, v10

    .line 190
    .line 191
    move-wide/from16 v20, v11

    .line 192
    .line 193
    move v6, v9

    .line 194
    :goto_5
    shr-long v9, v27, v6

    .line 195
    .line 196
    add-int/lit8 v13, v13, 0x1

    .line 197
    .line 198
    move-wide v11, v9

    .line 199
    move v9, v6

    .line 200
    move-wide v6, v11

    .line 201
    move/from16 v10, v16

    .line 202
    .line 203
    move-wide/from16 v11, v20

    .line 204
    .line 205
    move-object/from16 v2, v26

    .line 206
    .line 207
    goto/16 :goto_1

    .line 208
    .line 209
    :cond_7
    move-object/from16 v26, v2

    .line 210
    .line 211
    move v6, v9

    .line 212
    if-ne v8, v6, :cond_9

    .line 213
    .line 214
    goto :goto_6

    .line 215
    :cond_8
    move-object/from16 v26, v2

    .line 216
    .line 217
    :goto_6
    if-eq v5, v3, :cond_9

    .line 218
    .line 219
    add-int/lit8 v5, v5, 0x1

    .line 220
    .line 221
    move-object/from16 v2, v26

    .line 222
    .line 223
    goto/16 :goto_0

    .line 224
    .line 225
    :cond_9
    return-void
.end method

.method public final n(LG/U;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LQ/M$a;->f:Lq/O;

    .line 6
    .line 7
    invoke-static {}, LQ/w;->M()LQ/l;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v3}, LQ/l;->i()J

    .line 12
    .line 13
    .line 14
    move-result-wide v3

    .line 15
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    iget-object v4, v0, LQ/M$a;->e:Lq/O;

    .line 20
    .line 21
    invoke-virtual {v4, v1}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    if-eqz v4, :cond_6

    .line 26
    .line 27
    instance-of v5, v4, Lq/P;

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v7, 0x1

    .line 31
    const/4 v8, 0x0

    .line 32
    if-eqz v5, :cond_4

    .line 33
    .line 34
    check-cast v4, Lq/P;

    .line 35
    .line 36
    iget-object v5, v4, Lq/b0;->b:[Ljava/lang/Object;

    .line 37
    .line 38
    iget-object v4, v4, Lq/b0;->a:[J

    .line 39
    .line 40
    array-length v9, v4

    .line 41
    add-int/lit8 v9, v9, -0x2

    .line 42
    .line 43
    if-ltz v9, :cond_6

    .line 44
    .line 45
    move v10, v8

    .line 46
    :goto_0
    aget-wide v11, v4, v10

    .line 47
    .line 48
    not-long v13, v11

    .line 49
    const/4 v15, 0x7

    .line 50
    shl-long/2addr v13, v15

    .line 51
    and-long/2addr v13, v11

    .line 52
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    and-long/2addr v13, v15

    .line 58
    cmp-long v13, v13, v15

    .line 59
    .line 60
    if-eqz v13, :cond_3

    .line 61
    .line 62
    sub-int v13, v10, v9

    .line 63
    .line 64
    not-int v13, v13

    .line 65
    ushr-int/lit8 v13, v13, 0x1f

    .line 66
    .line 67
    const/16 v14, 0x8

    .line 68
    .line 69
    rsub-int/lit8 v13, v13, 0x8

    .line 70
    .line 71
    move v15, v8

    .line 72
    :goto_1
    if-ge v15, v13, :cond_2

    .line 73
    .line 74
    const-wide/16 v16, 0xff

    .line 75
    .line 76
    and-long v16, v11, v16

    .line 77
    .line 78
    const-wide/16 v18, 0x80

    .line 79
    .line 80
    cmp-long v16, v16, v18

    .line 81
    .line 82
    if-gez v16, :cond_1

    .line 83
    .line 84
    shl-int/lit8 v16, v10, 0x3

    .line 85
    .line 86
    add-int v16, v16, v15

    .line 87
    .line 88
    move/from16 v17, v14

    .line 89
    .line 90
    aget-object v14, v5, v16

    .line 91
    .line 92
    invoke-virtual {v2, v14}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v16

    .line 96
    check-cast v16, Lq/K;

    .line 97
    .line 98
    move-object/from16 v18, v4

    .line 99
    .line 100
    if-nez v16, :cond_0

    .line 101
    .line 102
    new-instance v4, Lq/K;

    .line 103
    .line 104
    invoke-direct {v4, v8, v7, v6}, Lq/K;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2, v14, v4}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    sget-object v16, LMa/D;->a:LMa/D;

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_0
    move-object/from16 v4, v16

    .line 114
    .line 115
    :goto_2
    invoke-direct {v0, v1, v3, v14, v4}, LQ/M$a;->k(Ljava/lang/Object;ILjava/lang/Object;Lq/K;)V

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_1
    move-object/from16 v18, v4

    .line 120
    .line 121
    move/from16 v17, v14

    .line 122
    .line 123
    :goto_3
    shr-long v11, v11, v17

    .line 124
    .line 125
    add-int/lit8 v15, v15, 0x1

    .line 126
    .line 127
    move/from16 v14, v17

    .line 128
    .line 129
    move-object/from16 v4, v18

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_2
    move-object/from16 v18, v4

    .line 133
    .line 134
    move v4, v14

    .line 135
    if-ne v13, v4, :cond_6

    .line 136
    .line 137
    goto :goto_4

    .line 138
    :cond_3
    move-object/from16 v18, v4

    .line 139
    .line 140
    :goto_4
    if-eq v10, v9, :cond_6

    .line 141
    .line 142
    add-int/lit8 v10, v10, 0x1

    .line 143
    .line 144
    move-object/from16 v4, v18

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_4
    invoke-virtual {v2, v4}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    check-cast v5, Lq/K;

    .line 152
    .line 153
    if-nez v5, :cond_5

    .line 154
    .line 155
    new-instance v5, Lq/K;

    .line 156
    .line 157
    invoke-direct {v5, v8, v7, v6}, Lq/K;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v2, v4, v5}, Lq/O;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    sget-object v2, LMa/D;->a:LMa/D;

    .line 164
    .line 165
    :cond_5
    invoke-direct {v0, v1, v3, v4, v5}, LQ/M$a;->k(Ljava/lang/Object;ILjava/lang/Object;Lq/K;)V

    .line 166
    .line 167
    .line 168
    :cond_6
    return-void
.end method

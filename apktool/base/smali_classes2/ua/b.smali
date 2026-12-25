.class public final Lua/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lua/a;


# instance fields
.field private final a:Lxa/a;

.field private final b:Ljava/lang/ref/WeakReference;


# direct methods
.method public constructor <init>(Lxa/a;Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "assetFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lua/b;->a:Lxa/a;

    .line 15
    .line 16
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lua/b;->b:Ljava/lang/ref/WeakReference;

    .line 22
    .line 23
    return-void
.end method

.method public static final synthetic c(Lua/b;Ljava/util/List;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lua/b;->f(Ljava/util/List;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final d(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-static {p1}, LAa/b;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/4 v1, 0x0

    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v0, v1

    .line 25
    :cond_1
    :goto_0
    if-eqz v0, :cond_2

    .line 26
    .line 27
    return-void

    .line 28
    :cond_2
    new-instance p1, Lra/a;

    .line 29
    .line 30
    const-string v0, "Could not create album directory"

    .line 31
    .line 32
    const/4 v2, 0x2

    .line 33
    invoke-direct {p1, v0, v1, v2, v1}, Lra/a;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 34
    .line 35
    .line 36
    throw p1
.end method

.method private final e()Landroid/content/ContentResolver;
    .locals 4

    .line 1
    iget-object v0, p0, Lua/b;->b:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-static {v0}, Lsa/c;->a(Ljava/lang/ref/WeakReference;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Lra/a;

    .line 15
    .line 16
    const-string v1, "Failed to create album: ContentResolver is unavailable."

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v0, v1, v3, v2, v3}, Lra/a;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 21
    .line 22
    .line 23
    throw v0
.end method

.method private final f(Ljava/util/List;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p4, Lua/b$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lua/b$c;

    .line 7
    .line 8
    iget v1, v0, Lua/b$c;->z:I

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
    iput v1, v0, Lua/b$c;->z:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lua/b$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lua/b$c;-><init>(Lua/b;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lua/b$c;->x:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lua/b$c;->z:I

    .line 32
    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    if-eq v2, v4, :cond_2

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    iget-object p1, v0, Lua/b$c;->w:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Ljava/util/Collection;

    .line 44
    .line 45
    iget-object p2, v0, Lua/b$c;->v:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p2, Ljava/util/Iterator;

    .line 48
    .line 49
    iget-object p3, v0, Lua/b$c;->u:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p3, Ljava/util/Collection;

    .line 52
    .line 53
    iget-object v2, v0, Lua/b$c;->t:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v2, Ljava/lang/String;

    .line 56
    .line 57
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_5

    .line 61
    .line 62
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 65
    .line 66
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p1

    .line 70
    :cond_2
    iget-object p1, v0, Lua/b$c;->w:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p1, Ljava/util/Collection;

    .line 73
    .line 74
    iget-object p2, v0, Lua/b$c;->v:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p2, Ljava/util/Iterator;

    .line 77
    .line 78
    iget-object p3, v0, Lua/b$c;->u:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p3, Ljava/util/Collection;

    .line 81
    .line 82
    iget-object v2, v0, Lua/b$c;->t:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v2, Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_3
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    const/16 p4, 0xa

    .line 94
    .line 95
    if-eqz p3, :cond_6

    .line 96
    .line 97
    new-instance p3, Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-static {p1, p4}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 100
    .line 101
    .line 102
    move-result p4

    .line 103
    invoke-direct {p3, p4}, Ljava/util/ArrayList;-><init>(I)V

    .line 104
    .line 105
    .line 106
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    move-object v5, p2

    .line 111
    move-object p2, p1

    .line 112
    move-object p1, p3

    .line 113
    move-object p3, v5

    .line 114
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 115
    .line 116
    .line 117
    move-result p4

    .line 118
    if-eqz p4, :cond_5

    .line 119
    .line 120
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p4

    .line 124
    check-cast p4, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 125
    .line 126
    iput-object p3, v0, Lua/b$c;->t:Ljava/lang/Object;

    .line 127
    .line 128
    iput-object p1, v0, Lua/b$c;->u:Ljava/lang/Object;

    .line 129
    .line 130
    iput-object p2, v0, Lua/b$c;->v:Ljava/lang/Object;

    .line 131
    .line 132
    iput-object p1, v0, Lua/b$c;->w:Ljava/lang/Object;

    .line 133
    .line 134
    iput v4, v0, Lua/b$c;->z:I

    .line 135
    .line 136
    invoke-virtual {p4, p3, v0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->Q0(Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p4

    .line 140
    if-ne p4, v1, :cond_4

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_4
    move-object v2, p3

    .line 144
    move-object p3, p1

    .line 145
    :goto_2
    sget-object p4, LMa/D;->a:LMa/D;

    .line 146
    .line 147
    invoke-interface {p1, p4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-object p1, p3

    .line 151
    move-object p3, v2

    .line 152
    goto :goto_1

    .line 153
    :cond_5
    check-cast p1, Ljava/util/List;

    .line 154
    .line 155
    goto :goto_6

    .line 156
    :cond_6
    new-instance p3, Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-static {p1, p4}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 159
    .line 160
    .line 161
    move-result p4

    .line 162
    invoke-direct {p3, p4}, Ljava/util/ArrayList;-><init>(I)V

    .line 163
    .line 164
    .line 165
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    move-object v5, p2

    .line 170
    move-object p2, p1

    .line 171
    move-object p1, p3

    .line 172
    move-object p3, v5

    .line 173
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 174
    .line 175
    .line 176
    move-result p4

    .line 177
    if-eqz p4, :cond_8

    .line 178
    .line 179
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p4

    .line 183
    check-cast p4, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 184
    .line 185
    iput-object p3, v0, Lua/b$c;->t:Ljava/lang/Object;

    .line 186
    .line 187
    iput-object p1, v0, Lua/b$c;->u:Ljava/lang/Object;

    .line 188
    .line 189
    iput-object p2, v0, Lua/b$c;->v:Ljava/lang/Object;

    .line 190
    .line 191
    iput-object p1, v0, Lua/b$c;->w:Ljava/lang/Object;

    .line 192
    .line 193
    iput v3, v0, Lua/b$c;->z:I

    .line 194
    .line 195
    invoke-virtual {p4, p3, v0}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->W(Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object p4

    .line 199
    if-ne p4, v1, :cond_7

    .line 200
    .line 201
    :goto_4
    return-object v1

    .line 202
    :cond_7
    move-object v2, p3

    .line 203
    move-object p3, p1

    .line 204
    :goto_5
    check-cast p4, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 205
    .line 206
    invoke-interface {p1, p4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-object p1, p3

    .line 210
    move-object p3, v2

    .line 211
    goto :goto_3

    .line 212
    :cond_8
    check-cast p1, Ljava/util/List;

    .line 213
    .line 214
    :goto_6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 215
    .line 216
    return-object p1
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/util/List;ZLQa/e;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of p3, p4, Lua/b$a;

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    move-object p3, p4

    .line 6
    check-cast p3, Lua/b$a;

    .line 7
    .line 8
    iget v0, p3, Lua/b$a;->x:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p3, Lua/b$a;->x:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p3, Lua/b$a;

    .line 21
    .line 22
    invoke-direct {p3, p0, p4}, Lua/b$a;-><init>(Lua/b;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, p3, Lua/b$a;->v:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget v1, p3, Lua/b$a;->x:I

    .line 32
    .line 33
    const/4 v2, 0x3

    .line 34
    const/4 v3, 0x1

    .line 35
    const/4 v4, 0x2

    .line 36
    const/4 v5, 0x0

    .line 37
    if-eqz v1, :cond_4

    .line 38
    .line 39
    if-eq v1, v3, :cond_3

    .line 40
    .line 41
    if-eq v1, v4, :cond_2

    .line 42
    .line 43
    if-ne v1, v2, :cond_1

    .line 44
    .line 45
    iget-object p1, p3, Lua/b$a;->t:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, Ljava/lang/String;

    .line 48
    .line 49
    :try_start_0
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    goto/16 :goto_4

    .line 53
    .line 54
    :catch_0
    move-exception p1

    .line 55
    goto/16 :goto_5

    .line 56
    .line 57
    :catch_1
    move-exception p1

    .line 58
    goto/16 :goto_6

    .line 59
    .line 60
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p1

    .line 68
    :cond_2
    iget-object p1, p3, Lua/b$a;->u:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p1, Ljava/lang/String;

    .line 71
    .line 72
    iget-object p2, p3, Lua/b$a;->t:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p2, Ljava/util/List;

    .line 75
    .line 76
    :try_start_1
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    iget-object p1, p3, Lua/b$a;->u:Ljava/lang/Object;

    .line 81
    .line 82
    move-object p2, p1

    .line 83
    check-cast p2, Ljava/util/List;

    .line 84
    .line 85
    iget-object p1, p3, Lua/b$a;->t:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p1, Ljava/lang/String;

    .line 88
    .line 89
    :try_start_2
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    check-cast p4, LAa/a;

    .line 93
    .line 94
    invoke-virtual {p4}, LAa/a;->m()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p4
    :try_end_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 98
    goto :goto_1

    .line 99
    :cond_4
    invoke-static {p4}, LMa/r;->b(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :try_start_3
    invoke-static {p2}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p4

    .line 106
    check-cast p4, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 107
    .line 108
    if-eqz p4, :cond_9

    .line 109
    .line 110
    iput-object p1, p3, Lua/b$a;->t:Ljava/lang/Object;

    .line 111
    .line 112
    iput-object p2, p3, Lua/b$a;->u:Ljava/lang/Object;

    .line 113
    .line 114
    iput v3, p3, Lua/b$a;->x:I

    .line 115
    .line 116
    invoke-virtual {p4, p3}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->B0(LQa/e;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p4

    .line 120
    if-ne p4, v0, :cond_5

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_5
    :goto_1
    check-cast p4, Ljava/lang/String;

    .line 124
    .line 125
    sget-object v1, LAa/b;->b:LAa/b$a;

    .line 126
    .line 127
    invoke-virtual {v1, p4, p1}, LAa/b$a;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-direct {p0, p1}, Lua/b;->d(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iput-object p2, p3, Lua/b$a;->t:Ljava/lang/Object;

    .line 135
    .line 136
    iput-object p1, p3, Lua/b$a;->u:Ljava/lang/Object;

    .line 137
    .line 138
    iput v4, p3, Lua/b$a;->x:I

    .line 139
    .line 140
    invoke-direct {p0, p2, p1, v3, p3}, Lua/b;->f(Ljava/util/List;Ljava/lang/String;ZLQa/e;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p4

    .line 144
    if-ne p4, v0, :cond_6

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_6
    :goto_2
    invoke-direct {p0}, Lua/b;->e()Landroid/content/ContentResolver;

    .line 148
    .line 149
    .line 150
    move-result-object p4

    .line 151
    const/4 v1, 0x0

    .line 152
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    check-cast p2, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 157
    .line 158
    invoke-virtual {p2}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->b0()Landroid/net/Uri;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    iput-object p1, p3, Lua/b$a;->t:Ljava/lang/Object;

    .line 163
    .line 164
    iput-object v5, p3, Lua/b$a;->u:Ljava/lang/Object;

    .line 165
    .line 166
    iput v2, p3, Lua/b$a;->x:I

    .line 167
    .line 168
    invoke-static {p4, p2, p3}, Lta/b;->d(Landroid/content/ContentResolver;Landroid/net/Uri;LQa/e;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p4

    .line 172
    if-ne p4, v0, :cond_7

    .line 173
    .line 174
    :goto_3
    return-object v0

    .line 175
    :cond_7
    :goto_4
    check-cast p4, Ljava/lang/Integer;

    .line 176
    .line 177
    if-eqz p4, :cond_8

    .line 178
    .line 179
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 180
    .line 181
    .line 182
    move-result p1

    .line 183
    new-instance p2, Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 184
    .line 185
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    iget-object p3, p0, Lua/b;->b:Ljava/lang/ref/WeakReference;

    .line 190
    .line 191
    invoke-static {p3}, Lsa/c;->a(Ljava/lang/ref/WeakReference;)Landroid/content/Context;

    .line 192
    .line 193
    .line 194
    move-result-object p3

    .line 195
    invoke-direct {p2, p1, p3}, Lexpo/modules/medialibrary/next/objects/album/Album;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    .line 196
    .line 197
    .line 198
    return-object p2

    .line 199
    :cond_8
    new-instance p2, Lra/b;

    .line 200
    .line 201
    invoke-static {p1}, LAa/b;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    new-instance p3, Ljava/lang/StringBuilder;

    .line 206
    .line 207
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 208
    .line 209
    .line 210
    const-string p4, "Could not find album with filePath: "

    .line 211
    .line 212
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    invoke-direct {p2, p1, v5, v4, v5}, Lra/b;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 223
    .line 224
    .line 225
    throw p2

    .line 226
    :cond_9
    new-instance p1, Lra/a;

    .line 227
    .line 228
    const-string p2, "No assets provided"

    .line 229
    .line 230
    invoke-direct {p1, p2, v5, v4, v5}, Lra/a;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 231
    .line 232
    .line 233
    throw p1
    :try_end_3
    .catch Ljava/lang/SecurityException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 234
    :goto_5
    new-instance p2, Lra/a;

    .line 235
    .line 236
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p3

    .line 240
    new-instance p4, Ljava/lang/StringBuilder;

    .line 241
    .line 242
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 243
    .line 244
    .line 245
    const-string v0, "IO error while creating album: "

    .line 246
    .line 247
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object p3

    .line 257
    invoke-direct {p2, p3, p1}, Lra/a;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 258
    .line 259
    .line 260
    throw p2

    .line 261
    :goto_6
    new-instance p2, Lra/a;

    .line 262
    .line 263
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p3

    .line 267
    new-instance p4, Ljava/lang/StringBuilder;

    .line 268
    .line 269
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 270
    .line 271
    .line 272
    const-string v0, "Missing WRITE_EXTERNAL_STORAGE permission: "

    .line 273
    .line 274
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object p3

    .line 284
    invoke-direct {p2, p3, p1}, Lra/a;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 285
    .line 286
    .line 287
    throw p2
.end method

.method public b(Ljava/lang/String;Ljava/util/List;LQa/e;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p3, Lua/b$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lua/b$b;

    .line 7
    .line 8
    iget v1, v0, Lua/b$b;->z:I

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
    iput v1, v0, Lua/b$b;->z:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lua/b$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lua/b$b;-><init>(Lua/b;LQa/e;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lua/b$b;->x:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lua/b$b;->z:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    const/4 v4, 0x2

    .line 35
    const/4 v5, 0x0

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eq v2, v3, :cond_2

    .line 39
    .line 40
    if-ne v2, v4, :cond_1

    .line 41
    .line 42
    iget-object p1, v0, Lua/b$b;->t:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p1, Ljava/lang/String;

    .line 45
    .line 46
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_4

    .line 50
    .line 51
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :cond_2
    iget-object p1, v0, Lua/b$b;->w:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p1, Ljava/util/Collection;

    .line 62
    .line 63
    iget-object p2, v0, Lua/b$b;->v:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p2, Ljava/util/Iterator;

    .line 66
    .line 67
    iget-object v2, v0, Lua/b$b;->u:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v2, Ljava/util/Collection;

    .line 70
    .line 71
    iget-object v6, v0, Lua/b$b;->t:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v6, Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    move-object v7, v0

    .line 79
    move-object v0, p2

    .line 80
    move-object p2, v6

    .line 81
    move-object v6, v7

    .line 82
    goto :goto_2

    .line 83
    :cond_3
    invoke-static {p3}, LMa/r;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-static {p2}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    check-cast p3, Landroid/net/Uri;

    .line 91
    .line 92
    if-eqz p3, :cond_8

    .line 93
    .line 94
    sget-object v2, LAa/a;->b:LAa/a$a;

    .line 95
    .line 96
    invoke-virtual {v2, p3}, LAa/a$a;->a(Landroid/net/Uri;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p3

    .line 100
    sget-object v2, LAa/b;->b:LAa/b$a;

    .line 101
    .line 102
    invoke-virtual {v2, p3, p1}, LAa/b$a;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    new-instance p3, Ljava/util/ArrayList;

    .line 107
    .line 108
    const/16 v2, 0xa

    .line 109
    .line 110
    invoke-static {p2, v2}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    invoke-direct {p3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 115
    .line 116
    .line 117
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    move-object v7, p2

    .line 122
    move-object p2, p1

    .line 123
    move-object p1, p3

    .line 124
    move-object p3, v7

    .line 125
    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_5

    .line 130
    .line 131
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    check-cast v2, Landroid/net/Uri;

    .line 136
    .line 137
    iget-object v6, p0, Lua/b;->a:Lxa/a;

    .line 138
    .line 139
    iput-object p2, v0, Lua/b$b;->t:Ljava/lang/Object;

    .line 140
    .line 141
    iput-object p1, v0, Lua/b$b;->u:Ljava/lang/Object;

    .line 142
    .line 143
    iput-object p3, v0, Lua/b$b;->v:Ljava/lang/Object;

    .line 144
    .line 145
    iput-object p1, v0, Lua/b$b;->w:Ljava/lang/Object;

    .line 146
    .line 147
    iput v3, v0, Lua/b$b;->z:I

    .line 148
    .line 149
    invoke-interface {v6, v2, p2, v0}, Lxa/a;->a(Landroid/net/Uri;Ljava/lang/String;LQa/e;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    if-ne v2, v1, :cond_4

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_4
    move-object v6, v0

    .line 157
    move-object v0, p3

    .line 158
    move-object p3, v2

    .line 159
    move-object v2, p1

    .line 160
    :goto_2
    check-cast p3, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 161
    .line 162
    invoke-interface {p1, p3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-object p3, v0

    .line 166
    move-object p1, v2

    .line 167
    move-object v0, v6

    .line 168
    goto :goto_1

    .line 169
    :cond_5
    check-cast p1, Ljava/util/List;

    .line 170
    .line 171
    invoke-direct {p0}, Lua/b;->e()Landroid/content/ContentResolver;

    .line 172
    .line 173
    .line 174
    move-result-object p3

    .line 175
    const/4 v2, 0x0

    .line 176
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    check-cast p1, Lexpo/modules/medialibrary/next/objects/asset/Asset;

    .line 181
    .line 182
    invoke-virtual {p1}, Lexpo/modules/medialibrary/next/objects/asset/Asset;->b0()Landroid/net/Uri;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    iput-object p2, v0, Lua/b$b;->t:Ljava/lang/Object;

    .line 187
    .line 188
    iput-object v5, v0, Lua/b$b;->u:Ljava/lang/Object;

    .line 189
    .line 190
    iput-object v5, v0, Lua/b$b;->v:Ljava/lang/Object;

    .line 191
    .line 192
    iput-object v5, v0, Lua/b$b;->w:Ljava/lang/Object;

    .line 193
    .line 194
    iput v4, v0, Lua/b$b;->z:I

    .line 195
    .line 196
    invoke-static {p3, p1, v0}, Lta/b;->d(Landroid/content/ContentResolver;Landroid/net/Uri;LQa/e;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object p3

    .line 200
    if-ne p3, v1, :cond_6

    .line 201
    .line 202
    :goto_3
    return-object v1

    .line 203
    :cond_6
    move-object p1, p2

    .line 204
    :goto_4
    check-cast p3, Ljava/lang/Integer;

    .line 205
    .line 206
    if-eqz p3, :cond_7

    .line 207
    .line 208
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 209
    .line 210
    .line 211
    move-result p1

    .line 212
    new-instance p2, Lexpo/modules/medialibrary/next/objects/album/Album;

    .line 213
    .line 214
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    iget-object p3, p0, Lua/b;->b:Ljava/lang/ref/WeakReference;

    .line 219
    .line 220
    invoke-static {p3}, Lsa/c;->a(Ljava/lang/ref/WeakReference;)Landroid/content/Context;

    .line 221
    .line 222
    .line 223
    move-result-object p3

    .line 224
    invoke-direct {p2, p1, p3}, Lexpo/modules/medialibrary/next/objects/album/Album;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    .line 225
    .line 226
    .line 227
    return-object p2

    .line 228
    :cond_7
    new-instance p2, Lra/a;

    .line 229
    .line 230
    invoke-static {p1}, LAa/b;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    new-instance p3, Ljava/lang/StringBuilder;

    .line 235
    .line 236
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 237
    .line 238
    .line 239
    const-string v0, "Could not find album with relativePath: "

    .line 240
    .line 241
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    invoke-direct {p2, p1, v5, v4, v5}, Lra/a;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 252
    .line 253
    .line 254
    throw p2

    .line 255
    :cond_8
    new-instance p1, Lra/a;

    .line 256
    .line 257
    const-string p2, "No file paths provided"

    .line 258
    .line 259
    invoke-direct {p1, p2, v5, v4, v5}, Lra/a;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 260
    .line 261
    .line 262
    throw p1
.end method

.class public abstract Lrb/t;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lrb/u;

.field public static final b:Lrb/u;

.field public static final c:Lrb/u;

.field public static final d:Lrb/u;

.field public static final e:Lrb/u;

.field public static final f:Lrb/u;

.field public static final g:Lrb/u;

.field public static final h:Lrb/u;

.field public static final i:Lrb/u;

.field public static final j:Ljava/util/Set;

.field private static final k:Ljava/util/Map;

.field public static final l:Lrb/u;

.field private static final m:Lcc/g;

.field public static final n:Lcc/g;

.field public static final o:Lcc/g;

.field private static final p:Lpc/l;

.field private static final q:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .line 1
    new-instance v0, Lrb/t$d;

    .line 2
    .line 3
    sget-object v1, Lrb/w0$e;->c:Lrb/w0$e;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lrb/t$d;-><init>(Lrb/x0;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lrb/t;->a:Lrb/u;

    .line 9
    .line 10
    new-instance v1, Lrb/t$e;

    .line 11
    .line 12
    sget-object v2, Lrb/w0$f;->c:Lrb/w0$f;

    .line 13
    .line 14
    invoke-direct {v1, v2}, Lrb/t$e;-><init>(Lrb/x0;)V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lrb/t;->b:Lrb/u;

    .line 18
    .line 19
    new-instance v2, Lrb/t$f;

    .line 20
    .line 21
    sget-object v3, Lrb/w0$g;->c:Lrb/w0$g;

    .line 22
    .line 23
    invoke-direct {v2, v3}, Lrb/t$f;-><init>(Lrb/x0;)V

    .line 24
    .line 25
    .line 26
    sput-object v2, Lrb/t;->c:Lrb/u;

    .line 27
    .line 28
    new-instance v3, Lrb/t$g;

    .line 29
    .line 30
    sget-object v4, Lrb/w0$b;->c:Lrb/w0$b;

    .line 31
    .line 32
    invoke-direct {v3, v4}, Lrb/t$g;-><init>(Lrb/x0;)V

    .line 33
    .line 34
    .line 35
    sput-object v3, Lrb/t;->d:Lrb/u;

    .line 36
    .line 37
    new-instance v4, Lrb/t$h;

    .line 38
    .line 39
    sget-object v5, Lrb/w0$h;->c:Lrb/w0$h;

    .line 40
    .line 41
    invoke-direct {v4, v5}, Lrb/t$h;-><init>(Lrb/x0;)V

    .line 42
    .line 43
    .line 44
    sput-object v4, Lrb/t;->e:Lrb/u;

    .line 45
    .line 46
    new-instance v5, Lrb/t$i;

    .line 47
    .line 48
    sget-object v6, Lrb/w0$d;->c:Lrb/w0$d;

    .line 49
    .line 50
    invoke-direct {v5, v6}, Lrb/t$i;-><init>(Lrb/x0;)V

    .line 51
    .line 52
    .line 53
    sput-object v5, Lrb/t;->f:Lrb/u;

    .line 54
    .line 55
    new-instance v6, Lrb/t$j;

    .line 56
    .line 57
    sget-object v7, Lrb/w0$a;->c:Lrb/w0$a;

    .line 58
    .line 59
    invoke-direct {v6, v7}, Lrb/t$j;-><init>(Lrb/x0;)V

    .line 60
    .line 61
    .line 62
    sput-object v6, Lrb/t;->g:Lrb/u;

    .line 63
    .line 64
    new-instance v7, Lrb/t$k;

    .line 65
    .line 66
    sget-object v8, Lrb/w0$c;->c:Lrb/w0$c;

    .line 67
    .line 68
    invoke-direct {v7, v8}, Lrb/t$k;-><init>(Lrb/x0;)V

    .line 69
    .line 70
    .line 71
    sput-object v7, Lrb/t;->h:Lrb/u;

    .line 72
    .line 73
    new-instance v8, Lrb/t$l;

    .line 74
    .line 75
    sget-object v9, Lrb/w0$i;->c:Lrb/w0$i;

    .line 76
    .line 77
    invoke-direct {v8, v9}, Lrb/t$l;-><init>(Lrb/x0;)V

    .line 78
    .line 79
    .line 80
    sput-object v8, Lrb/t;->i:Lrb/u;

    .line 81
    .line 82
    const/4 v9, 0x4

    .line 83
    new-array v10, v9, [Lrb/u;

    .line 84
    .line 85
    const/4 v11, 0x0

    .line 86
    aput-object v0, v10, v11

    .line 87
    .line 88
    const/4 v12, 0x1

    .line 89
    aput-object v1, v10, v12

    .line 90
    .line 91
    const/4 v13, 0x2

    .line 92
    aput-object v3, v10, v13

    .line 93
    .line 94
    const/4 v14, 0x3

    .line 95
    aput-object v5, v10, v14

    .line 96
    .line 97
    invoke-static {v10}, LNa/X;->g([Ljava/lang/Object;)Ljava/util/Set;

    .line 98
    .line 99
    .line 100
    move-result-object v10

    .line 101
    invoke-static {v10}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 102
    .line 103
    .line 104
    move-result-object v10

    .line 105
    sput-object v10, Lrb/t;->j:Ljava/util/Set;

    .line 106
    .line 107
    invoke-static {v9}, Lsc/a;->e(I)Ljava/util/HashMap;

    .line 108
    .line 109
    .line 110
    move-result-object v9

    .line 111
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v10

    .line 115
    invoke-interface {v9, v1, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    invoke-interface {v9, v0, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object v10

    .line 125
    invoke-interface {v9, v3, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    invoke-interface {v9, v2, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object v10

    .line 135
    invoke-interface {v9, v4, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    invoke-static {v9}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 139
    .line 140
    .line 141
    move-result-object v9

    .line 142
    sput-object v9, Lrb/t;->k:Ljava/util/Map;

    .line 143
    .line 144
    sput-object v4, Lrb/t;->l:Lrb/u;

    .line 145
    .line 146
    new-instance v9, Lrb/t$a;

    .line 147
    .line 148
    invoke-direct {v9}, Lrb/t$a;-><init>()V

    .line 149
    .line 150
    .line 151
    sput-object v9, Lrb/t;->m:Lcc/g;

    .line 152
    .line 153
    new-instance v9, Lrb/t$b;

    .line 154
    .line 155
    invoke-direct {v9}, Lrb/t$b;-><init>()V

    .line 156
    .line 157
    .line 158
    sput-object v9, Lrb/t;->n:Lcc/g;

    .line 159
    .line 160
    new-instance v9, Lrb/t$c;

    .line 161
    .line 162
    invoke-direct {v9}, Lrb/t$c;-><init>()V

    .line 163
    .line 164
    .line 165
    sput-object v9, Lrb/t;->o:Lcc/g;

    .line 166
    .line 167
    const-class v9, Lpc/l;

    .line 168
    .line 169
    invoke-virtual {v9}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 170
    .line 171
    .line 172
    move-result-object v10

    .line 173
    invoke-static {v9, v10}, Ljava/util/ServiceLoader;->load(Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/util/ServiceLoader;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    invoke-virtual {v9}, Ljava/util/ServiceLoader;->iterator()Ljava/util/Iterator;

    .line 178
    .line 179
    .line 180
    move-result-object v9

    .line 181
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 182
    .line 183
    .line 184
    move-result v10

    .line 185
    if-eqz v10, :cond_0

    .line 186
    .line 187
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v9

    .line 191
    check-cast v9, Lpc/l;

    .line 192
    .line 193
    goto :goto_0

    .line 194
    :cond_0
    sget-object v9, Lpc/l$a;->a:Lpc/l$a;

    .line 195
    .line 196
    :goto_0
    sput-object v9, Lrb/t;->p:Lpc/l;

    .line 197
    .line 198
    new-instance v9, Ljava/util/HashMap;

    .line 199
    .line 200
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 201
    .line 202
    .line 203
    sput-object v9, Lrb/t;->q:Ljava/util/Map;

    .line 204
    .line 205
    invoke-static {v0}, Lrb/t;->i(Lrb/u;)V

    .line 206
    .line 207
    .line 208
    invoke-static {v1}, Lrb/t;->i(Lrb/u;)V

    .line 209
    .line 210
    .line 211
    invoke-static {v2}, Lrb/t;->i(Lrb/u;)V

    .line 212
    .line 213
    .line 214
    invoke-static {v3}, Lrb/t;->i(Lrb/u;)V

    .line 215
    .line 216
    .line 217
    invoke-static {v4}, Lrb/t;->i(Lrb/u;)V

    .line 218
    .line 219
    .line 220
    invoke-static {v5}, Lrb/t;->i(Lrb/u;)V

    .line 221
    .line 222
    .line 223
    invoke-static {v6}, Lrb/t;->i(Lrb/u;)V

    .line 224
    .line 225
    .line 226
    invoke-static {v7}, Lrb/t;->i(Lrb/u;)V

    .line 227
    .line 228
    .line 229
    invoke-static {v8}, Lrb/t;->i(Lrb/u;)V

    .line 230
    .line 231
    .line 232
    return-void
.end method

.method private static synthetic a(I)V
    .locals 8

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    if-eq p0, v0, :cond_0

    .line 4
    .line 5
    const-string v1, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v1, "@NotNull method %s.%s must not return null"

    .line 9
    .line 10
    :goto_0
    const/4 v2, 0x3

    .line 11
    const/4 v3, 0x2

    .line 12
    if-eq p0, v0, :cond_1

    .line 13
    .line 14
    move v4, v2

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move v4, v3

    .line 17
    :goto_1
    new-array v4, v4, [Ljava/lang/Object;

    .line 18
    .line 19
    const-string v5, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities"

    .line 20
    .line 21
    const/4 v6, 0x1

    .line 22
    const/4 v7, 0x0

    .line 23
    if-eq p0, v6, :cond_2

    .line 24
    .line 25
    if-eq p0, v2, :cond_2

    .line 26
    .line 27
    const/4 v2, 0x5

    .line 28
    if-eq p0, v2, :cond_2

    .line 29
    .line 30
    const/4 v2, 0x7

    .line 31
    if-eq p0, v2, :cond_2

    .line 32
    .line 33
    packed-switch p0, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    const-string v2, "what"

    .line 37
    .line 38
    aput-object v2, v4, v7

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :pswitch_0
    aput-object v5, v4, v7

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :pswitch_1
    const-string v2, "visibility"

    .line 45
    .line 46
    aput-object v2, v4, v7

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :pswitch_2
    const-string v2, "second"

    .line 50
    .line 51
    aput-object v2, v4, v7

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :pswitch_3
    const-string v2, "first"

    .line 55
    .line 56
    aput-object v2, v4, v7

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    :pswitch_4
    const-string v2, "from"

    .line 60
    .line 61
    aput-object v2, v4, v7

    .line 62
    .line 63
    :goto_2
    const-string v2, "toDescriptorVisibility"

    .line 64
    .line 65
    if-eq p0, v0, :cond_3

    .line 66
    .line 67
    aput-object v5, v4, v6

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_3
    aput-object v2, v4, v6

    .line 71
    .line 72
    :goto_3
    packed-switch p0, :pswitch_data_1

    .line 73
    .line 74
    .line 75
    const-string v2, "isVisible"

    .line 76
    .line 77
    aput-object v2, v4, v3

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :pswitch_5
    aput-object v2, v4, v3

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :pswitch_6
    const-string v2, "isPrivate"

    .line 84
    .line 85
    aput-object v2, v4, v3

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :pswitch_7
    const-string v2, "compare"

    .line 89
    .line 90
    aput-object v2, v4, v3

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :pswitch_8
    const-string v2, "compareLocal"

    .line 94
    .line 95
    aput-object v2, v4, v3

    .line 96
    .line 97
    goto :goto_4

    .line 98
    :pswitch_9
    const-string v2, "findInvisibleMember"

    .line 99
    .line 100
    aput-object v2, v4, v3

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :pswitch_a
    const-string v2, "inSameFile"

    .line 104
    .line 105
    aput-object v2, v4, v3

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :pswitch_b
    const-string v2, "isVisibleWithAnyReceiver"

    .line 109
    .line 110
    aput-object v2, v4, v3

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :pswitch_c
    const-string v2, "isVisibleIgnoringReceiver"

    .line 114
    .line 115
    aput-object v2, v4, v3

    .line 116
    .line 117
    :goto_4
    :pswitch_d
    invoke-static {v1, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    if-eq p0, v0, :cond_4

    .line 122
    .line 123
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 124
    .line 125
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 130
    .line 131
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    :goto_5
    throw p0

    .line 135
    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    :pswitch_data_1
    .packed-switch 0x2
        :pswitch_c
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_9
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_d
    .end packed-switch
.end method

.method static synthetic b()Lcc/g;
    .locals 1

    .line 1
    sget-object v0, Lrb/t;->m:Lcc/g;

    .line 2
    .line 3
    return-object v0
.end method

.method static synthetic c()Lpc/l;
    .locals 1

    .line 1
    sget-object v0, Lrb/t;->p:Lpc/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public static d(Lrb/u;Lrb/u;)Ljava/lang/Integer;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/16 v0, 0xc

    .line 4
    .line 5
    invoke-static {v0}, Lrb/t;->a(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    if-nez p1, :cond_1

    .line 9
    .line 10
    const/16 v0, 0xd

    .line 11
    .line 12
    invoke-static {v0}, Lrb/t;->a(I)V

    .line 13
    .line 14
    .line 15
    :cond_1
    invoke-virtual {p0, p1}, Lrb/u;->a(Lrb/u;)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_2
    invoke-virtual {p1, p0}, Lrb/u;->a(Lrb/u;)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_3

    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    neg-int p0, p0

    .line 33
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_3
    const/4 p0, 0x0

    .line 39
    return-object p0
.end method

.method public static e(Lcc/g;Lrb/q;Lrb/m;Z)Lrb/q;
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/16 v0, 0x8

    .line 4
    .line 5
    invoke-static {v0}, Lrb/t;->a(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    if-nez p2, :cond_1

    .line 9
    .line 10
    const/16 v0, 0x9

    .line 11
    .line 12
    invoke-static {v0}, Lrb/t;->a(I)V

    .line 13
    .line 14
    .line 15
    :cond_1
    invoke-interface {p1}, Lrb/m;->a()Lrb/m;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lrb/q;

    .line 20
    .line 21
    :goto_0
    if-eqz v0, :cond_3

    .line 22
    .line 23
    invoke-interface {v0}, Lrb/q;->g()Lrb/u;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v2, Lrb/t;->f:Lrb/u;

    .line 28
    .line 29
    if-eq v1, v2, :cond_3

    .line 30
    .line 31
    invoke-interface {v0}, Lrb/q;->g()Lrb/u;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1, p0, v0, p2, p3}, Lrb/u;->e(Lcc/g;Lrb/q;Lrb/m;Z)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_2

    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    const-class v1, Lrb/q;

    .line 43
    .line 44
    invoke-static {v0, v1}, LUb/i;->q(Lrb/m;Ljava/lang/Class;)Lrb/m;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lrb/q;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    instance-of v0, p1, Lub/Q;

    .line 52
    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    check-cast p1, Lub/Q;

    .line 56
    .line 57
    invoke-interface {p1}, Lub/Q;->X()Lrb/d;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p0, p1, p2, p3}, Lrb/t;->e(Lcc/g;Lrb/q;Lrb/m;Z)Lrb/q;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-eqz p0, :cond_4

    .line 66
    .line 67
    return-object p0

    .line 68
    :cond_4
    const/4 p0, 0x0

    .line 69
    return-object p0
.end method

.method public static f(Lrb/m;Lrb/m;)Z
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x6

    .line 4
    invoke-static {v0}, Lrb/t;->a(I)V

    .line 5
    .line 6
    .line 7
    :cond_0
    if-nez p1, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x7

    .line 10
    invoke-static {v0}, Lrb/t;->a(I)V

    .line 11
    .line 12
    .line 13
    :cond_1
    invoke-static {p1}, LUb/i;->j(Lrb/m;)Lrb/i0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    sget-object v0, Lrb/i0;->a:Lrb/i0;

    .line 18
    .line 19
    if-eq p1, v0, :cond_2

    .line 20
    .line 21
    invoke-static {p0}, LUb/i;->j(Lrb/m;)Lrb/i0;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0

    .line 30
    :cond_2
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method public static g(Lrb/u;)Z
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/16 v0, 0xe

    .line 4
    .line 5
    invoke-static {v0}, Lrb/t;->a(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lrb/t;->a:Lrb/u;

    .line 9
    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    sget-object v0, Lrb/t;->b:Lrb/u;

    .line 13
    .line 14
    if-ne p0, v0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 20
    return p0
.end method

.method public static h(Lrb/q;Lrb/m;Z)Z
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-static {v0}, Lrb/t;->a(I)V

    .line 5
    .line 6
    .line 7
    :cond_0
    if-nez p1, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    invoke-static {v0}, Lrb/t;->a(I)V

    .line 11
    .line 12
    .line 13
    :cond_1
    sget-object v0, Lrb/t;->n:Lcc/g;

    .line 14
    .line 15
    invoke-static {v0, p0, p1, p2}, Lrb/t;->e(Lcc/g;Lrb/q;Lrb/m;Z)Lrb/q;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-nez p0, :cond_2

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_2
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method private static i(Lrb/u;)V
    .locals 2

    .line 1
    sget-object v0, Lrb/t;->q:Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p0}, Lrb/u;->b()Lrb/x0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static j(Lrb/x0;)Lrb/u;
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/16 v0, 0xf

    .line 4
    .line 5
    invoke-static {v0}, Lrb/t;->a(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v0, Lrb/t;->q:Ljava/util/Map;

    .line 9
    .line 10
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lrb/u;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v2, "Inapplicable visibility: "

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw v0
.end method

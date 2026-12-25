.class public final LHc/y;
.super LHc/C;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LHc/y$a;,
        LHc/y$b;,
        LHc/y$c;
    }
.end annotation


# static fields
.field public static final g:LHc/y$b;

.field public static final h:LHc/x;

.field public static final i:LHc/x;

.field public static final j:LHc/x;

.field public static final k:LHc/x;

.field public static final l:LHc/x;

.field private static final m:[B

.field private static final n:[B

.field private static final o:[B


# instance fields
.field private final b:LWc/k;

.field private final c:LHc/x;

.field private final d:Ljava/util/List;

.field private final e:LHc/x;

.field private f:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LHc/y$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LHc/y$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LHc/y;->g:LHc/y$b;

    .line 8
    .line 9
    sget-object v0, LHc/x;->e:LHc/x$a;

    .line 10
    .line 11
    const-string v1, "multipart/mixed"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LHc/x$a;->b(Ljava/lang/String;)LHc/x;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sput-object v1, LHc/y;->h:LHc/x;

    .line 18
    .line 19
    const-string v1, "multipart/alternative"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LHc/x$a;->b(Ljava/lang/String;)LHc/x;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    sput-object v1, LHc/y;->i:LHc/x;

    .line 26
    .line 27
    const-string v1, "multipart/digest"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, LHc/x$a;->b(Ljava/lang/String;)LHc/x;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sput-object v1, LHc/y;->j:LHc/x;

    .line 34
    .line 35
    const-string v1, "multipart/parallel"

    .line 36
    .line 37
    invoke-virtual {v0, v1}, LHc/x$a;->b(Ljava/lang/String;)LHc/x;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sput-object v1, LHc/y;->k:LHc/x;

    .line 42
    .line 43
    const-string v1, "multipart/form-data"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, LHc/x$a;->b(Ljava/lang/String;)LHc/x;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, LHc/y;->l:LHc/x;

    .line 50
    .line 51
    const/4 v0, 0x2

    .line 52
    new-array v1, v0, [B

    .line 53
    .line 54
    fill-array-data v1, :array_0

    .line 55
    .line 56
    .line 57
    sput-object v1, LHc/y;->m:[B

    .line 58
    .line 59
    new-array v1, v0, [B

    .line 60
    .line 61
    fill-array-data v1, :array_1

    .line 62
    .line 63
    .line 64
    sput-object v1, LHc/y;->n:[B

    .line 65
    .line 66
    new-array v0, v0, [B

    .line 67
    .line 68
    fill-array-data v0, :array_2

    .line 69
    .line 70
    .line 71
    sput-object v0, LHc/y;->o:[B

    .line 72
    .line 73
    return-void

    .line 74
    nop

    .line 75
    :array_0
    .array-data 1
        0x3at
        0x20t
    .end array-data

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    nop

    .line 81
    :array_1
    .array-data 1
        0xdt
        0xat
    .end array-data

    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    nop

    .line 87
    :array_2
    .array-data 1
        0x2dt
        0x2dt
    .end array-data
.end method

.method public constructor <init>(LWc/k;LHc/x;Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "boundaryByteString"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "type"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "parts"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, LHc/C;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LHc/y;->b:LWc/k;

    .line 20
    .line 21
    iput-object p2, p0, LHc/y;->c:LHc/x;

    .line 22
    .line 23
    iput-object p3, p0, LHc/y;->d:Ljava/util/List;

    .line 24
    .line 25
    sget-object p1, LHc/x;->e:LHc/x$a;

    .line 26
    .line 27
    new-instance p3, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p2, "; boundary="

    .line 36
    .line 37
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, LHc/y;->g()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p1, p2}, LHc/x$a;->b(Ljava/lang/String;)LHc/x;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, LHc/y;->e:LHc/x;

    .line 56
    .line 57
    const-wide/16 p1, -0x1

    .line 58
    .line 59
    iput-wide p1, p0, LHc/y;->f:J

    .line 60
    .line 61
    return-void
.end method

.method private final h(LWc/i;Z)J
    .locals 12

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    new-instance p1, LWc/h;

    .line 4
    .line 5
    invoke-direct {p1}, LWc/h;-><init>()V

    .line 6
    .line 7
    .line 8
    move-object v0, p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, LHc/y;->d:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    const-wide/16 v3, 0x0

    .line 19
    .line 20
    move v5, v2

    .line 21
    :goto_1
    if-ge v5, v1, :cond_6

    .line 22
    .line 23
    iget-object v6, p0, LHc/y;->d:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v6, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    check-cast v6, LHc/y$c;

    .line 30
    .line 31
    invoke-virtual {v6}, LHc/y$c;->b()LHc/t;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    invoke-virtual {v6}, LHc/y$c;->a()LHc/C;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    sget-object v8, LHc/y;->o:[B

    .line 43
    .line 44
    invoke-interface {p1, v8}, LWc/i;->write([B)LWc/i;

    .line 45
    .line 46
    .line 47
    iget-object v8, p0, LHc/y;->b:LWc/k;

    .line 48
    .line 49
    invoke-interface {p1, v8}, LWc/i;->S0(LWc/k;)LWc/i;

    .line 50
    .line 51
    .line 52
    sget-object v8, LHc/y;->n:[B

    .line 53
    .line 54
    invoke-interface {p1, v8}, LWc/i;->write([B)LWc/i;

    .line 55
    .line 56
    .line 57
    if-eqz v7, :cond_1

    .line 58
    .line 59
    invoke-virtual {v7}, LHc/t;->size()I

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    move v9, v2

    .line 64
    :goto_2
    if-ge v9, v8, :cond_1

    .line 65
    .line 66
    invoke-virtual {v7, v9}, LHc/t;->n(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v10

    .line 70
    invoke-interface {p1, v10}, LWc/i;->O(Ljava/lang/String;)LWc/i;

    .line 71
    .line 72
    .line 73
    move-result-object v10

    .line 74
    sget-object v11, LHc/y;->m:[B

    .line 75
    .line 76
    invoke-interface {v10, v11}, LWc/i;->write([B)LWc/i;

    .line 77
    .line 78
    .line 79
    move-result-object v10

    .line 80
    invoke-virtual {v7, v9}, LHc/t;->r(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v11

    .line 84
    invoke-interface {v10, v11}, LWc/i;->O(Ljava/lang/String;)LWc/i;

    .line 85
    .line 86
    .line 87
    move-result-object v10

    .line 88
    sget-object v11, LHc/y;->n:[B

    .line 89
    .line 90
    invoke-interface {v10, v11}, LWc/i;->write([B)LWc/i;

    .line 91
    .line 92
    .line 93
    add-int/lit8 v9, v9, 0x1

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_1
    invoke-virtual {v6}, LHc/C;->b()LHc/x;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    if-eqz v7, :cond_2

    .line 101
    .line 102
    const-string v8, "Content-Type: "

    .line 103
    .line 104
    invoke-interface {p1, v8}, LWc/i;->O(Ljava/lang/String;)LWc/i;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    invoke-virtual {v7}, LHc/x;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    invoke-interface {v8, v7}, LWc/i;->O(Ljava/lang/String;)LWc/i;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    sget-object v8, LHc/y;->n:[B

    .line 117
    .line 118
    invoke-interface {v7, v8}, LWc/i;->write([B)LWc/i;

    .line 119
    .line 120
    .line 121
    :cond_2
    invoke-virtual {v6}, LHc/C;->a()J

    .line 122
    .line 123
    .line 124
    move-result-wide v7

    .line 125
    const-wide/16 v9, -0x1

    .line 126
    .line 127
    cmp-long v11, v7, v9

    .line 128
    .line 129
    if-eqz v11, :cond_3

    .line 130
    .line 131
    const-string v9, "Content-Length: "

    .line 132
    .line 133
    invoke-interface {p1, v9}, LWc/i;->O(Ljava/lang/String;)LWc/i;

    .line 134
    .line 135
    .line 136
    move-result-object v9

    .line 137
    invoke-interface {v9, v7, v8}, LWc/i;->h0(J)LWc/i;

    .line 138
    .line 139
    .line 140
    move-result-object v9

    .line 141
    sget-object v10, LHc/y;->n:[B

    .line 142
    .line 143
    invoke-interface {v9, v10}, LWc/i;->write([B)LWc/i;

    .line 144
    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_3
    if-eqz p2, :cond_4

    .line 148
    .line 149
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, LWc/h;->j()V

    .line 153
    .line 154
    .line 155
    return-wide v9

    .line 156
    :cond_4
    :goto_3
    sget-object v9, LHc/y;->n:[B

    .line 157
    .line 158
    invoke-interface {p1, v9}, LWc/i;->write([B)LWc/i;

    .line 159
    .line 160
    .line 161
    if-eqz p2, :cond_5

    .line 162
    .line 163
    add-long/2addr v3, v7

    .line 164
    goto :goto_4

    .line 165
    :cond_5
    invoke-virtual {v6, p1}, LHc/C;->f(LWc/i;)V

    .line 166
    .line 167
    .line 168
    :goto_4
    invoke-interface {p1, v9}, LWc/i;->write([B)LWc/i;

    .line 169
    .line 170
    .line 171
    add-int/lit8 v5, v5, 0x1

    .line 172
    .line 173
    goto/16 :goto_1

    .line 174
    .line 175
    :cond_6
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    sget-object v1, LHc/y;->o:[B

    .line 179
    .line 180
    invoke-interface {p1, v1}, LWc/i;->write([B)LWc/i;

    .line 181
    .line 182
    .line 183
    iget-object v2, p0, LHc/y;->b:LWc/k;

    .line 184
    .line 185
    invoke-interface {p1, v2}, LWc/i;->S0(LWc/k;)LWc/i;

    .line 186
    .line 187
    .line 188
    invoke-interface {p1, v1}, LWc/i;->write([B)LWc/i;

    .line 189
    .line 190
    .line 191
    sget-object v1, LHc/y;->n:[B

    .line 192
    .line 193
    invoke-interface {p1, v1}, LWc/i;->write([B)LWc/i;

    .line 194
    .line 195
    .line 196
    if-eqz p2, :cond_7

    .line 197
    .line 198
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0}, LWc/h;->size()J

    .line 202
    .line 203
    .line 204
    move-result-wide p1

    .line 205
    add-long/2addr v3, p1

    .line 206
    invoke-virtual {v0}, LWc/h;->j()V

    .line 207
    .line 208
    .line 209
    :cond_7
    return-wide v3
.end method


# virtual methods
.method public a()J
    .locals 4

    .line 1
    iget-wide v0, p0, LHc/y;->f:J

    .line 2
    .line 3
    const-wide/16 v2, -0x1

    .line 4
    .line 5
    cmp-long v2, v0, v2

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-direct {p0, v0, v1}, LHc/y;->h(LWc/i;Z)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    iput-wide v0, p0, LHc/y;->f:J

    .line 16
    .line 17
    :cond_0
    return-wide v0
.end method

.method public b()LHc/x;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/y;->e:LHc/x;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(LWc/i;)V
    .locals 1

    .line 1
    const-string v0, "sink"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, v0}, LHc/y;->h(LWc/i;Z)J

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LHc/y;->b:LWc/k;

    .line 2
    .line 3
    invoke-virtual {v0}, LWc/k;->P()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

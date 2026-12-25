.class public final LO2/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh2/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO2/C$a;
    }
.end annotation


# static fields
.field public static final l:Lh2/u;


# instance fields
.field private final a:LG1/M;

.field private final b:Landroid/util/SparseArray;

.field private final c:LG1/H;

.field private final d:LO2/A;

.field private e:Z

.field private f:Z

.field private g:Z

.field private h:J

.field private i:LO2/z;

.field private j:Lh2/r;

.field private k:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LO2/B;

    .line 2
    .line 3
    invoke-direct {v0}, LO2/B;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO2/C;->l:Lh2/u;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    new-instance v0, LG1/M;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, LG1/M;-><init>(J)V

    invoke-direct {p0, v0}, LO2/C;-><init>(LG1/M;)V

    return-void
.end method

.method public constructor <init>(LG1/M;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LO2/C;->a:LG1/M;

    .line 4
    new-instance p1, LG1/H;

    const/16 v0, 0x1000

    invoke-direct {p1, v0}, LG1/H;-><init>(I)V

    iput-object p1, p0, LO2/C;->c:LG1/H;

    .line 5
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LO2/C;->b:Landroid/util/SparseArray;

    .line 6
    new-instance p1, LO2/A;

    invoke-direct {p1}, LO2/A;-><init>()V

    iput-object p1, p0, LO2/C;->d:LO2/A;

    return-void
.end method

.method public static synthetic c()[Lh2/p;
    .locals 3

    .line 1
    new-instance v0, LO2/C;

    .line 2
    .line 3
    invoke-direct {v0}, LO2/C;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    new-array v1, v1, [Lh2/p;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    aput-object v0, v1, v2

    .line 11
    .line 12
    return-object v1
.end method

.method private e(J)V
    .locals 7

    .line 1
    iget-boolean v0, p0, LO2/C;->k:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LO2/C;->k:Z

    .line 7
    .line 8
    iget-object v0, p0, LO2/C;->d:LO2/A;

    .line 9
    .line 10
    invoke-virtual {v0}, LO2/A;->c()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    cmp-long v0, v0, v2

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    new-instance v1, LO2/z;

    .line 24
    .line 25
    iget-object v0, p0, LO2/C;->d:LO2/A;

    .line 26
    .line 27
    invoke-virtual {v0}, LO2/A;->d()LG1/M;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    iget-object v0, p0, LO2/C;->d:LO2/A;

    .line 32
    .line 33
    invoke-virtual {v0}, LO2/A;->c()J

    .line 34
    .line 35
    .line 36
    move-result-wide v3

    .line 37
    move-wide v5, p1

    .line 38
    invoke-direct/range {v1 .. v6}, LO2/z;-><init>(LG1/M;JJ)V

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, LO2/C;->i:LO2/z;

    .line 42
    .line 43
    iget-object p1, p0, LO2/C;->j:Lh2/r;

    .line 44
    .line 45
    invoke-virtual {v1}, Lh2/e;->b()Lh2/J;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-interface {p1, p2}, Lh2/r;->g(Lh2/J;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_0
    iget-object p1, p0, LO2/C;->j:Lh2/r;

    .line 54
    .line 55
    new-instance p2, Lh2/J$b;

    .line 56
    .line 57
    iget-object v0, p0, LO2/C;->d:LO2/A;

    .line 58
    .line 59
    invoke-virtual {v0}, LO2/A;->c()J

    .line 60
    .line 61
    .line 62
    move-result-wide v0

    .line 63
    invoke-direct {p2, v0, v1}, Lh2/J$b;-><init>(J)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, p2}, Lh2/r;->g(Lh2/J;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public b(JJ)V
    .locals 5

    .line 1
    iget-object p1, p0, LO2/C;->a:LG1/M;

    .line 2
    .line 3
    invoke-virtual {p1}, LG1/M;->f()J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    cmp-long p1, p1, v0

    .line 13
    .line 14
    const/4 p2, 0x0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    move p1, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move p1, p2

    .line 21
    :goto_0
    if-nez p1, :cond_2

    .line 22
    .line 23
    iget-object p1, p0, LO2/C;->a:LG1/M;

    .line 24
    .line 25
    invoke-virtual {p1}, LG1/M;->d()J

    .line 26
    .line 27
    .line 28
    move-result-wide v3

    .line 29
    cmp-long p1, v3, v0

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    const-wide/16 v0, 0x0

    .line 34
    .line 35
    cmp-long p1, v3, v0

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    cmp-long p1, v3, p3

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    move v2, p2

    .line 45
    :goto_1
    move p1, v2

    .line 46
    :cond_2
    if-eqz p1, :cond_3

    .line 47
    .line 48
    iget-object p1, p0, LO2/C;->a:LG1/M;

    .line 49
    .line 50
    invoke-virtual {p1, p3, p4}, LG1/M;->i(J)V

    .line 51
    .line 52
    .line 53
    :cond_3
    iget-object p1, p0, LO2/C;->i:LO2/z;

    .line 54
    .line 55
    if-eqz p1, :cond_4

    .line 56
    .line 57
    invoke-virtual {p1, p3, p4}, Lh2/e;->h(J)V

    .line 58
    .line 59
    .line 60
    :cond_4
    :goto_2
    iget-object p1, p0, LO2/C;->b:Landroid/util/SparseArray;

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-ge p2, p1, :cond_5

    .line 67
    .line 68
    iget-object p1, p0, LO2/C;->b:Landroid/util/SparseArray;

    .line 69
    .line 70
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, LO2/C$a;

    .line 75
    .line 76
    invoke-virtual {p1}, LO2/C$a;->d()V

    .line 77
    .line 78
    .line 79
    add-int/lit8 p2, p2, 0x1

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    return-void
.end method

.method public d(Lh2/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO2/C;->j:Lh2/r;

    .line 2
    .line 3
    return-void
.end method

.method public g(Lh2/q;)Z
    .locals 9

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    new-array v1, v0, [B

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-interface {p1, v1, v2, v0}, Lh2/q;->o([BII)V

    .line 7
    .line 8
    .line 9
    aget-byte v0, v1, v2

    .line 10
    .line 11
    and-int/lit16 v0, v0, 0xff

    .line 12
    .line 13
    shl-int/lit8 v0, v0, 0x18

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    aget-byte v4, v1, v3

    .line 17
    .line 18
    and-int/lit16 v4, v4, 0xff

    .line 19
    .line 20
    shl-int/lit8 v4, v4, 0x10

    .line 21
    .line 22
    or-int/2addr v0, v4

    .line 23
    const/4 v4, 0x2

    .line 24
    aget-byte v5, v1, v4

    .line 25
    .line 26
    and-int/lit16 v5, v5, 0xff

    .line 27
    .line 28
    const/16 v6, 0x8

    .line 29
    .line 30
    shl-int/2addr v5, v6

    .line 31
    or-int/2addr v0, v5

    .line 32
    const/4 v5, 0x3

    .line 33
    aget-byte v7, v1, v5

    .line 34
    .line 35
    and-int/lit16 v7, v7, 0xff

    .line 36
    .line 37
    or-int/2addr v0, v7

    .line 38
    const/16 v7, 0x1ba

    .line 39
    .line 40
    if-eq v7, v0, :cond_0

    .line 41
    .line 42
    return v2

    .line 43
    :cond_0
    const/4 v0, 0x4

    .line 44
    aget-byte v7, v1, v0

    .line 45
    .line 46
    and-int/lit16 v7, v7, 0xc4

    .line 47
    .line 48
    const/16 v8, 0x44

    .line 49
    .line 50
    if-eq v7, v8, :cond_1

    .line 51
    .line 52
    return v2

    .line 53
    :cond_1
    const/4 v7, 0x6

    .line 54
    aget-byte v7, v1, v7

    .line 55
    .line 56
    and-int/2addr v7, v0

    .line 57
    if-eq v7, v0, :cond_2

    .line 58
    .line 59
    return v2

    .line 60
    :cond_2
    aget-byte v7, v1, v6

    .line 61
    .line 62
    and-int/2addr v7, v0

    .line 63
    if-eq v7, v0, :cond_3

    .line 64
    .line 65
    return v2

    .line 66
    :cond_3
    const/16 v0, 0x9

    .line 67
    .line 68
    aget-byte v0, v1, v0

    .line 69
    .line 70
    and-int/2addr v0, v3

    .line 71
    if-eq v0, v3, :cond_4

    .line 72
    .line 73
    return v2

    .line 74
    :cond_4
    const/16 v0, 0xc

    .line 75
    .line 76
    aget-byte v0, v1, v0

    .line 77
    .line 78
    and-int/2addr v0, v5

    .line 79
    if-eq v0, v5, :cond_5

    .line 80
    .line 81
    return v2

    .line 82
    :cond_5
    const/16 v0, 0xd

    .line 83
    .line 84
    aget-byte v0, v1, v0

    .line 85
    .line 86
    and-int/lit8 v0, v0, 0x7

    .line 87
    .line 88
    invoke-interface {p1, v0}, Lh2/q;->k(I)V

    .line 89
    .line 90
    .line 91
    invoke-interface {p1, v1, v2, v5}, Lh2/q;->o([BII)V

    .line 92
    .line 93
    .line 94
    aget-byte p1, v1, v2

    .line 95
    .line 96
    and-int/lit16 p1, p1, 0xff

    .line 97
    .line 98
    shl-int/lit8 p1, p1, 0x10

    .line 99
    .line 100
    aget-byte v0, v1, v3

    .line 101
    .line 102
    and-int/lit16 v0, v0, 0xff

    .line 103
    .line 104
    shl-int/2addr v0, v6

    .line 105
    or-int/2addr p1, v0

    .line 106
    aget-byte v0, v1, v4

    .line 107
    .line 108
    and-int/lit16 v0, v0, 0xff

    .line 109
    .line 110
    or-int/2addr p1, v0

    .line 111
    if-ne v3, p1, :cond_6

    .line 112
    .line 113
    return v3

    .line 114
    :cond_6
    return v2
.end method

.method public n(Lh2/q;Lh2/I;)I
    .locals 10

    .line 1
    iget-object v0, p0, LO2/C;->j:Lh2/r;

    .line 2
    .line 3
    invoke-static {v0}, LG1/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lh2/q;->getLength()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    const-wide/16 v2, -0x1

    .line 11
    .line 12
    cmp-long v4, v0, v2

    .line 13
    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    iget-object v5, p0, LO2/C;->d:LO2/A;

    .line 17
    .line 18
    invoke-virtual {v5}, LO2/A;->e()Z

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    if-nez v5, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, LO2/C;->d:LO2/A;

    .line 25
    .line 26
    invoke-virtual {v0, p1, p2}, LO2/A;->g(Lh2/q;Lh2/I;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1

    .line 31
    :cond_0
    invoke-direct {p0, v0, v1}, LO2/C;->e(J)V

    .line 32
    .line 33
    .line 34
    iget-object v5, p0, LO2/C;->i:LO2/z;

    .line 35
    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    invoke-virtual {v5}, Lh2/e;->d()Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_1

    .line 43
    .line 44
    iget-object v0, p0, LO2/C;->i:LO2/z;

    .line 45
    .line 46
    invoke-virtual {v0, p1, p2}, Lh2/e;->c(Lh2/q;Lh2/I;)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    return p1

    .line 51
    :cond_1
    invoke-interface {p1}, Lh2/q;->d()V

    .line 52
    .line 53
    .line 54
    if-eqz v4, :cond_2

    .line 55
    .line 56
    invoke-interface {p1}, Lh2/q;->j()J

    .line 57
    .line 58
    .line 59
    move-result-wide v4

    .line 60
    sub-long/2addr v0, v4

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    move-wide v0, v2

    .line 63
    :goto_0
    cmp-long p2, v0, v2

    .line 64
    .line 65
    const/4 v2, -0x1

    .line 66
    if-eqz p2, :cond_3

    .line 67
    .line 68
    const-wide/16 v3, 0x4

    .line 69
    .line 70
    cmp-long p2, v0, v3

    .line 71
    .line 72
    if-gez p2, :cond_3

    .line 73
    .line 74
    return v2

    .line 75
    :cond_3
    iget-object p2, p0, LO2/C;->c:LG1/H;

    .line 76
    .line 77
    invoke-virtual {p2}, LG1/H;->f()[B

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    const/4 v0, 0x4

    .line 82
    const/4 v1, 0x0

    .line 83
    const/4 v3, 0x1

    .line 84
    invoke-interface {p1, p2, v1, v0, v3}, Lh2/q;->c([BIIZ)Z

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    if-nez p2, :cond_4

    .line 89
    .line 90
    return v2

    .line 91
    :cond_4
    iget-object p2, p0, LO2/C;->c:LG1/H;

    .line 92
    .line 93
    invoke-virtual {p2, v1}, LG1/H;->b0(I)V

    .line 94
    .line 95
    .line 96
    iget-object p2, p0, LO2/C;->c:LG1/H;

    .line 97
    .line 98
    invoke-virtual {p2}, LG1/H;->v()I

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    const/16 v0, 0x1b9

    .line 103
    .line 104
    if-ne p2, v0, :cond_5

    .line 105
    .line 106
    return v2

    .line 107
    :cond_5
    const/16 v0, 0x1ba

    .line 108
    .line 109
    if-ne p2, v0, :cond_6

    .line 110
    .line 111
    iget-object p2, p0, LO2/C;->c:LG1/H;

    .line 112
    .line 113
    invoke-virtual {p2}, LG1/H;->f()[B

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    const/16 v0, 0xa

    .line 118
    .line 119
    invoke-interface {p1, p2, v1, v0}, Lh2/q;->o([BII)V

    .line 120
    .line 121
    .line 122
    iget-object p2, p0, LO2/C;->c:LG1/H;

    .line 123
    .line 124
    const/16 v0, 0x9

    .line 125
    .line 126
    invoke-virtual {p2, v0}, LG1/H;->b0(I)V

    .line 127
    .line 128
    .line 129
    iget-object p2, p0, LO2/C;->c:LG1/H;

    .line 130
    .line 131
    invoke-virtual {p2}, LG1/H;->M()I

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    and-int/lit8 p2, p2, 0x7

    .line 136
    .line 137
    add-int/lit8 p2, p2, 0xe

    .line 138
    .line 139
    invoke-interface {p1, p2}, Lh2/q;->m(I)V

    .line 140
    .line 141
    .line 142
    return v1

    .line 143
    :cond_6
    const/16 v0, 0x1bb

    .line 144
    .line 145
    const/4 v2, 0x2

    .line 146
    const/4 v4, 0x6

    .line 147
    if-ne p2, v0, :cond_7

    .line 148
    .line 149
    iget-object p2, p0, LO2/C;->c:LG1/H;

    .line 150
    .line 151
    invoke-virtual {p2}, LG1/H;->f()[B

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-interface {p1, p2, v1, v2}, Lh2/q;->o([BII)V

    .line 156
    .line 157
    .line 158
    iget-object p2, p0, LO2/C;->c:LG1/H;

    .line 159
    .line 160
    invoke-virtual {p2, v1}, LG1/H;->b0(I)V

    .line 161
    .line 162
    .line 163
    iget-object p2, p0, LO2/C;->c:LG1/H;

    .line 164
    .line 165
    invoke-virtual {p2}, LG1/H;->U()I

    .line 166
    .line 167
    .line 168
    move-result p2

    .line 169
    add-int/2addr p2, v4

    .line 170
    invoke-interface {p1, p2}, Lh2/q;->m(I)V

    .line 171
    .line 172
    .line 173
    return v1

    .line 174
    :cond_7
    and-int/lit16 v0, p2, -0x100

    .line 175
    .line 176
    shr-int/lit8 v0, v0, 0x8

    .line 177
    .line 178
    if-eq v0, v3, :cond_8

    .line 179
    .line 180
    invoke-interface {p1, v3}, Lh2/q;->m(I)V

    .line 181
    .line 182
    .line 183
    return v1

    .line 184
    :cond_8
    and-int/lit16 v0, p2, 0xff

    .line 185
    .line 186
    iget-object v5, p0, LO2/C;->b:Landroid/util/SparseArray;

    .line 187
    .line 188
    invoke-virtual {v5, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    check-cast v5, LO2/C$a;

    .line 193
    .line 194
    iget-boolean v6, p0, LO2/C;->e:Z

    .line 195
    .line 196
    if-nez v6, :cond_e

    .line 197
    .line 198
    if-nez v5, :cond_c

    .line 199
    .line 200
    const/16 v6, 0xbd

    .line 201
    .line 202
    const-string v7, "video/mp2p"

    .line 203
    .line 204
    if-ne v0, v6, :cond_9

    .line 205
    .line 206
    new-instance p2, LO2/c;

    .line 207
    .line 208
    invoke-direct {p2, v7}, LO2/c;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    iput-boolean v3, p0, LO2/C;->f:Z

    .line 212
    .line 213
    invoke-interface {p1}, Lh2/q;->getPosition()J

    .line 214
    .line 215
    .line 216
    move-result-wide v6

    .line 217
    iput-wide v6, p0, LO2/C;->h:J

    .line 218
    .line 219
    goto :goto_1

    .line 220
    :cond_9
    and-int/lit16 v6, p2, 0xe0

    .line 221
    .line 222
    const/16 v8, 0xc0

    .line 223
    .line 224
    if-ne v6, v8, :cond_a

    .line 225
    .line 226
    new-instance p2, LO2/t;

    .line 227
    .line 228
    invoke-direct {p2, v7}, LO2/t;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    iput-boolean v3, p0, LO2/C;->f:Z

    .line 232
    .line 233
    invoke-interface {p1}, Lh2/q;->getPosition()J

    .line 234
    .line 235
    .line 236
    move-result-wide v6

    .line 237
    iput-wide v6, p0, LO2/C;->h:J

    .line 238
    .line 239
    goto :goto_1

    .line 240
    :cond_a
    and-int/lit16 p2, p2, 0xf0

    .line 241
    .line 242
    const/16 v6, 0xe0

    .line 243
    .line 244
    if-ne p2, v6, :cond_b

    .line 245
    .line 246
    new-instance p2, LO2/n;

    .line 247
    .line 248
    invoke-direct {p2, v7}, LO2/n;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    iput-boolean v3, p0, LO2/C;->g:Z

    .line 252
    .line 253
    invoke-interface {p1}, Lh2/q;->getPosition()J

    .line 254
    .line 255
    .line 256
    move-result-wide v6

    .line 257
    iput-wide v6, p0, LO2/C;->h:J

    .line 258
    .line 259
    goto :goto_1

    .line 260
    :cond_b
    const/4 p2, 0x0

    .line 261
    :goto_1
    if-eqz p2, :cond_c

    .line 262
    .line 263
    new-instance v5, LO2/L$d;

    .line 264
    .line 265
    const/16 v6, 0x100

    .line 266
    .line 267
    invoke-direct {v5, v0, v6}, LO2/L$d;-><init>(II)V

    .line 268
    .line 269
    .line 270
    iget-object v6, p0, LO2/C;->j:Lh2/r;

    .line 271
    .line 272
    invoke-interface {p2, v6, v5}, LO2/m;->e(Lh2/r;LO2/L$d;)V

    .line 273
    .line 274
    .line 275
    new-instance v5, LO2/C$a;

    .line 276
    .line 277
    iget-object v6, p0, LO2/C;->a:LG1/M;

    .line 278
    .line 279
    invoke-direct {v5, p2, v6}, LO2/C$a;-><init>(LO2/m;LG1/M;)V

    .line 280
    .line 281
    .line 282
    iget-object p2, p0, LO2/C;->b:Landroid/util/SparseArray;

    .line 283
    .line 284
    invoke-virtual {p2, v0, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    :cond_c
    iget-boolean p2, p0, LO2/C;->f:Z

    .line 288
    .line 289
    if-eqz p2, :cond_d

    .line 290
    .line 291
    iget-boolean p2, p0, LO2/C;->g:Z

    .line 292
    .line 293
    if-eqz p2, :cond_d

    .line 294
    .line 295
    iget-wide v6, p0, LO2/C;->h:J

    .line 296
    .line 297
    const-wide/16 v8, 0x2000

    .line 298
    .line 299
    add-long/2addr v6, v8

    .line 300
    goto :goto_2

    .line 301
    :cond_d
    const-wide/32 v6, 0x100000

    .line 302
    .line 303
    .line 304
    :goto_2
    invoke-interface {p1}, Lh2/q;->getPosition()J

    .line 305
    .line 306
    .line 307
    move-result-wide v8

    .line 308
    cmp-long p2, v8, v6

    .line 309
    .line 310
    if-lez p2, :cond_e

    .line 311
    .line 312
    iput-boolean v3, p0, LO2/C;->e:Z

    .line 313
    .line 314
    iget-object p2, p0, LO2/C;->j:Lh2/r;

    .line 315
    .line 316
    invoke-interface {p2}, Lh2/r;->r()V

    .line 317
    .line 318
    .line 319
    :cond_e
    iget-object p2, p0, LO2/C;->c:LG1/H;

    .line 320
    .line 321
    invoke-virtual {p2}, LG1/H;->f()[B

    .line 322
    .line 323
    .line 324
    move-result-object p2

    .line 325
    invoke-interface {p1, p2, v1, v2}, Lh2/q;->o([BII)V

    .line 326
    .line 327
    .line 328
    iget-object p2, p0, LO2/C;->c:LG1/H;

    .line 329
    .line 330
    invoke-virtual {p2, v1}, LG1/H;->b0(I)V

    .line 331
    .line 332
    .line 333
    iget-object p2, p0, LO2/C;->c:LG1/H;

    .line 334
    .line 335
    invoke-virtual {p2}, LG1/H;->U()I

    .line 336
    .line 337
    .line 338
    move-result p2

    .line 339
    add-int/2addr p2, v4

    .line 340
    if-nez v5, :cond_f

    .line 341
    .line 342
    invoke-interface {p1, p2}, Lh2/q;->m(I)V

    .line 343
    .line 344
    .line 345
    goto :goto_3

    .line 346
    :cond_f
    iget-object v0, p0, LO2/C;->c:LG1/H;

    .line 347
    .line 348
    invoke-virtual {v0, p2}, LG1/H;->X(I)V

    .line 349
    .line 350
    .line 351
    iget-object v0, p0, LO2/C;->c:LG1/H;

    .line 352
    .line 353
    invoke-virtual {v0}, LG1/H;->f()[B

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    invoke-interface {p1, v0, v1, p2}, Lh2/q;->readFully([BII)V

    .line 358
    .line 359
    .line 360
    iget-object p1, p0, LO2/C;->c:LG1/H;

    .line 361
    .line 362
    invoke-virtual {p1, v4}, LG1/H;->b0(I)V

    .line 363
    .line 364
    .line 365
    iget-object p1, p0, LO2/C;->c:LG1/H;

    .line 366
    .line 367
    invoke-virtual {v5, p1}, LO2/C$a;->a(LG1/H;)V

    .line 368
    .line 369
    .line 370
    iget-object p1, p0, LO2/C;->c:LG1/H;

    .line 371
    .line 372
    invoke-virtual {p1}, LG1/H;->b()I

    .line 373
    .line 374
    .line 375
    move-result p2

    .line 376
    invoke-virtual {p1, p2}, LG1/H;->a0(I)V

    .line 377
    .line 378
    .line 379
    :goto_3
    return v1
.end method

.class public LP0/d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP0/d$a;,
        LP0/d$b;
    }
.end annotation


# static fields
.field private static q:I = 0x3e8

.field public static r:Z = true

.field public static s:J

.field public static t:J


# instance fields
.field a:I

.field private b:Ljava/util/HashMap;

.field private c:LP0/d$a;

.field private d:I

.field private e:I

.field f:[LP0/b;

.field public g:Z

.field public h:Z

.field private i:[Z

.field j:I

.field k:I

.field private l:I

.field final m:LP0/c;

.field private n:[LP0/i;

.field private o:I

.field private p:LP0/d$a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LP0/d;->a:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, LP0/d;->b:Ljava/util/HashMap;

    .line 9
    .line 10
    const/16 v2, 0x20

    .line 11
    .line 12
    iput v2, p0, LP0/d;->d:I

    .line 13
    .line 14
    iput v2, p0, LP0/d;->e:I

    .line 15
    .line 16
    iput-object v1, p0, LP0/d;->f:[LP0/b;

    .line 17
    .line 18
    iput-boolean v0, p0, LP0/d;->g:Z

    .line 19
    .line 20
    iput-boolean v0, p0, LP0/d;->h:Z

    .line 21
    .line 22
    new-array v1, v2, [Z

    .line 23
    .line 24
    iput-object v1, p0, LP0/d;->i:[Z

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    iput v1, p0, LP0/d;->j:I

    .line 28
    .line 29
    iput v0, p0, LP0/d;->k:I

    .line 30
    .line 31
    iput v2, p0, LP0/d;->l:I

    .line 32
    .line 33
    sget v1, LP0/d;->q:I

    .line 34
    .line 35
    new-array v1, v1, [LP0/i;

    .line 36
    .line 37
    iput-object v1, p0, LP0/d;->n:[LP0/i;

    .line 38
    .line 39
    iput v0, p0, LP0/d;->o:I

    .line 40
    .line 41
    new-array v0, v2, [LP0/b;

    .line 42
    .line 43
    iput-object v0, p0, LP0/d;->f:[LP0/b;

    .line 44
    .line 45
    invoke-direct {p0}, LP0/d;->C()V

    .line 46
    .line 47
    .line 48
    new-instance v0, LP0/c;

    .line 49
    .line 50
    invoke-direct {v0}, LP0/c;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, LP0/d;->m:LP0/c;

    .line 54
    .line 55
    new-instance v1, LP0/h;

    .line 56
    .line 57
    invoke-direct {v1, v0}, LP0/h;-><init>(LP0/c;)V

    .line 58
    .line 59
    .line 60
    iput-object v1, p0, LP0/d;->c:LP0/d$a;

    .line 61
    .line 62
    sget-boolean v1, LP0/d;->r:Z

    .line 63
    .line 64
    if-eqz v1, :cond_0

    .line 65
    .line 66
    new-instance v1, LP0/d$b;

    .line 67
    .line 68
    invoke-direct {v1, p0, v0}, LP0/d$b;-><init>(LP0/d;LP0/c;)V

    .line 69
    .line 70
    .line 71
    iput-object v1, p0, LP0/d;->p:LP0/d$a;

    .line 72
    .line 73
    return-void

    .line 74
    :cond_0
    new-instance v1, LP0/b;

    .line 75
    .line 76
    invoke-direct {v1, v0}, LP0/b;-><init>(LP0/c;)V

    .line 77
    .line 78
    .line 79
    iput-object v1, p0, LP0/d;->p:LP0/d$a;

    .line 80
    .line 81
    return-void
.end method

.method private final B(LP0/d$a;Z)I
    .locals 10

    .line 1
    const/4 p2, 0x0

    .line 2
    move v0, p2

    .line 3
    :goto_0
    iget v1, p0, LP0/d;->j:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, LP0/d;->i:[Z

    .line 8
    .line 9
    aput-boolean p2, v1, v0

    .line 10
    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v0, p2

    .line 15
    move v1, v0

    .line 16
    :cond_1
    :goto_1
    if-nez v0, :cond_b

    .line 17
    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 19
    .line 20
    iget v2, p0, LP0/d;->j:I

    .line 21
    .line 22
    mul-int/lit8 v2, v2, 0x2

    .line 23
    .line 24
    if-lt v1, v2, :cond_2

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_2
    invoke-interface {p1}, LP0/d$a;->getKey()LP0/i;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    iget-object v2, p0, LP0/d;->i:[Z

    .line 35
    .line 36
    invoke-interface {p1}, LP0/d$a;->getKey()LP0/i;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    iget v4, v4, LP0/i;->c:I

    .line 41
    .line 42
    aput-boolean v3, v2, v4

    .line 43
    .line 44
    :cond_3
    iget-object v2, p0, LP0/d;->i:[Z

    .line 45
    .line 46
    invoke-interface {p1, p0, v2}, LP0/d$a;->b(LP0/d;[Z)LP0/i;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-eqz v2, :cond_5

    .line 51
    .line 52
    iget-object v4, p0, LP0/d;->i:[Z

    .line 53
    .line 54
    iget v5, v2, LP0/i;->c:I

    .line 55
    .line 56
    aget-boolean v6, v4, v5

    .line 57
    .line 58
    if-eqz v6, :cond_4

    .line 59
    .line 60
    :goto_2
    return v1

    .line 61
    :cond_4
    aput-boolean v3, v4, v5

    .line 62
    .line 63
    :cond_5
    if-eqz v2, :cond_a

    .line 64
    .line 65
    const/4 v3, -0x1

    .line 66
    const v4, 0x7f7fffff    # Float.MAX_VALUE

    .line 67
    .line 68
    .line 69
    move v5, p2

    .line 70
    move v6, v3

    .line 71
    :goto_3
    iget v7, p0, LP0/d;->k:I

    .line 72
    .line 73
    if-ge v5, v7, :cond_9

    .line 74
    .line 75
    iget-object v7, p0, LP0/d;->f:[LP0/b;

    .line 76
    .line 77
    aget-object v7, v7, v5

    .line 78
    .line 79
    iget-object v8, v7, LP0/b;->a:LP0/i;

    .line 80
    .line 81
    iget-object v8, v8, LP0/i;->j:LP0/i$a;

    .line 82
    .line 83
    sget-object v9, LP0/i$a;->q:LP0/i$a;

    .line 84
    .line 85
    if-ne v8, v9, :cond_6

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    iget-boolean v8, v7, LP0/b;->f:Z

    .line 89
    .line 90
    if-eqz v8, :cond_7

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_7
    invoke-virtual {v7, v2}, LP0/b;->t(LP0/i;)Z

    .line 94
    .line 95
    .line 96
    move-result v8

    .line 97
    if-eqz v8, :cond_8

    .line 98
    .line 99
    iget-object v8, v7, LP0/b;->e:LP0/b$a;

    .line 100
    .line 101
    invoke-interface {v8, v2}, LP0/b$a;->g(LP0/i;)F

    .line 102
    .line 103
    .line 104
    move-result v8

    .line 105
    const/4 v9, 0x0

    .line 106
    cmpg-float v9, v8, v9

    .line 107
    .line 108
    if-gez v9, :cond_8

    .line 109
    .line 110
    iget v7, v7, LP0/b;->b:F

    .line 111
    .line 112
    neg-float v7, v7

    .line 113
    div-float/2addr v7, v8

    .line 114
    cmpg-float v8, v7, v4

    .line 115
    .line 116
    if-gez v8, :cond_8

    .line 117
    .line 118
    move v6, v5

    .line 119
    move v4, v7

    .line 120
    :cond_8
    :goto_4
    add-int/lit8 v5, v5, 0x1

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_9
    if-le v6, v3, :cond_1

    .line 124
    .line 125
    iget-object v4, p0, LP0/d;->f:[LP0/b;

    .line 126
    .line 127
    aget-object v4, v4, v6

    .line 128
    .line 129
    iget-object v5, v4, LP0/b;->a:LP0/i;

    .line 130
    .line 131
    iput v3, v5, LP0/i;->d:I

    .line 132
    .line 133
    invoke-virtual {v4, v2}, LP0/b;->y(LP0/i;)V

    .line 134
    .line 135
    .line 136
    iget-object v2, v4, LP0/b;->a:LP0/i;

    .line 137
    .line 138
    iput v6, v2, LP0/i;->d:I

    .line 139
    .line 140
    invoke-virtual {v2, v4}, LP0/i;->g(LP0/b;)V

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_a
    move v0, v3

    .line 145
    goto/16 :goto_1

    .line 146
    .line 147
    :cond_b
    return v1
.end method

.method private C()V
    .locals 4

    .line 1
    sget-boolean v0, LP0/d;->r:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    :goto_0
    iget-object v0, p0, LP0/d;->f:[LP0/b;

    .line 8
    .line 9
    array-length v3, v0

    .line 10
    if-ge v2, v3, :cond_3

    .line 11
    .line 12
    aget-object v0, v0, v2

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v3, p0, LP0/d;->m:LP0/c;

    .line 17
    .line 18
    iget-object v3, v3, LP0/c;->a:LP0/f;

    .line 19
    .line 20
    invoke-interface {v3, v0}, LP0/f;->a(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, LP0/d;->f:[LP0/b;

    .line 24
    .line 25
    aput-object v1, v0, v2

    .line 26
    .line 27
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    :goto_1
    iget-object v0, p0, LP0/d;->f:[LP0/b;

    .line 31
    .line 32
    array-length v3, v0

    .line 33
    if-ge v2, v3, :cond_3

    .line 34
    .line 35
    aget-object v0, v0, v2

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object v3, p0, LP0/d;->m:LP0/c;

    .line 40
    .line 41
    iget-object v3, v3, LP0/c;->b:LP0/f;

    .line 42
    .line 43
    invoke-interface {v3, v0}, LP0/f;->a(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-object v0, p0, LP0/d;->f:[LP0/b;

    .line 47
    .line 48
    aput-object v1, v0, v2

    .line 49
    .line 50
    add-int/lit8 v2, v2, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    return-void
.end method

.method private a(LP0/i$a;Ljava/lang/String;)LP0/i;
    .locals 2

    .line 1
    iget-object v0, p0, LP0/d;->m:LP0/c;

    .line 2
    .line 3
    iget-object v0, v0, LP0/c;->c:LP0/f;

    .line 4
    .line 5
    invoke-interface {v0}, LP0/f;->b()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, LP0/i;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, LP0/i;

    .line 14
    .line 15
    invoke-direct {v0, p1, p2}, LP0/i;-><init>(LP0/i$a;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1, p2}, LP0/i;->f(LP0/i$a;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v0}, LP0/i;->d()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p1, p2}, LP0/i;->f(LP0/i$a;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget p1, p0, LP0/d;->o:I

    .line 29
    .line 30
    sget p2, LP0/d;->q:I

    .line 31
    .line 32
    if-lt p1, p2, :cond_1

    .line 33
    .line 34
    mul-int/lit8 p2, p2, 0x2

    .line 35
    .line 36
    sput p2, LP0/d;->q:I

    .line 37
    .line 38
    iget-object p1, p0, LP0/d;->n:[LP0/i;

    .line 39
    .line 40
    invoke-static {p1, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, [LP0/i;

    .line 45
    .line 46
    iput-object p1, p0, LP0/d;->n:[LP0/i;

    .line 47
    .line 48
    :cond_1
    iget-object p1, p0, LP0/d;->n:[LP0/i;

    .line 49
    .line 50
    iget p2, p0, LP0/d;->o:I

    .line 51
    .line 52
    add-int/lit8 v1, p2, 0x1

    .line 53
    .line 54
    iput v1, p0, LP0/d;->o:I

    .line 55
    .line 56
    aput-object v0, p1, p2

    .line 57
    .line 58
    return-object v0
.end method

.method private final l(LP0/b;)V
    .locals 2

    .line 1
    sget-boolean v0, LP0/d;->r:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LP0/d;->f:[LP0/b;

    .line 6
    .line 7
    iget v1, p0, LP0/d;->k:I

    .line 8
    .line 9
    aget-object v0, v0, v1

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v1, p0, LP0/d;->m:LP0/c;

    .line 14
    .line 15
    iget-object v1, v1, LP0/c;->a:LP0/f;

    .line 16
    .line 17
    invoke-interface {v1, v0}, LP0/f;->a(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, LP0/d;->f:[LP0/b;

    .line 22
    .line 23
    iget v1, p0, LP0/d;->k:I

    .line 24
    .line 25
    aget-object v0, v0, v1

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v1, p0, LP0/d;->m:LP0/c;

    .line 30
    .line 31
    iget-object v1, v1, LP0/c;->b:LP0/f;

    .line 32
    .line 33
    invoke-interface {v1, v0}, LP0/f;->a(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    iget-object v0, p0, LP0/d;->f:[LP0/b;

    .line 37
    .line 38
    iget v1, p0, LP0/d;->k:I

    .line 39
    .line 40
    aput-object p1, v0, v1

    .line 41
    .line 42
    iget-object v0, p1, LP0/b;->a:LP0/i;

    .line 43
    .line 44
    iput v1, v0, LP0/i;->d:I

    .line 45
    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    iput v1, p0, LP0/d;->k:I

    .line 49
    .line 50
    invoke-virtual {v0, p1}, LP0/i;->g(LP0/b;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method private n()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, LP0/d;->k:I

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, LP0/d;->f:[LP0/b;

    .line 7
    .line 8
    aget-object v1, v1, v0

    .line 9
    .line 10
    iget-object v2, v1, LP0/b;->a:LP0/i;

    .line 11
    .line 12
    iget v1, v1, LP0/b;->b:F

    .line 13
    .line 14
    iput v1, v2, LP0/i;->f:F

    .line 15
    .line 16
    add-int/lit8 v0, v0, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-void
.end method

.method public static s(LP0/d;LP0/i;LP0/i;F)LP0/b;
    .locals 0

    .line 1
    invoke-virtual {p0}, LP0/d;->r()LP0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1, p2, p3}, LP0/b;->j(LP0/i;LP0/i;F)LP0/b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private u(LP0/d$a;)I
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    iget v3, v0, LP0/d;->k:I

    .line 5
    .line 6
    if-ge v2, v3, :cond_e

    .line 7
    .line 8
    iget-object v3, v0, LP0/d;->f:[LP0/b;

    .line 9
    .line 10
    aget-object v3, v3, v2

    .line 11
    .line 12
    iget-object v4, v3, LP0/b;->a:LP0/i;

    .line 13
    .line 14
    iget-object v4, v4, LP0/i;->j:LP0/i$a;

    .line 15
    .line 16
    sget-object v5, LP0/i$a;->q:LP0/i$a;

    .line 17
    .line 18
    if-ne v4, v5, :cond_1

    .line 19
    .line 20
    :cond_0
    const/16 p1, 0x0

    .line 21
    .line 22
    goto/16 :goto_8

    .line 23
    .line 24
    :cond_1
    iget v3, v3, LP0/b;->b:F

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    cmpg-float v3, v3, v4

    .line 28
    .line 29
    if-gez v3, :cond_0

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    :cond_2
    :goto_1
    if-nez v2, :cond_d

    .line 34
    .line 35
    add-int/lit8 v3, v3, 0x1

    .line 36
    .line 37
    const/4 v5, -0x1

    .line 38
    const v6, 0x7f7fffff    # Float.MAX_VALUE

    .line 39
    .line 40
    .line 41
    move v8, v5

    .line 42
    move v9, v8

    .line 43
    const/4 v7, 0x0

    .line 44
    const/4 v10, 0x0

    .line 45
    :goto_2
    iget v11, v0, LP0/d;->k:I

    .line 46
    .line 47
    const/4 v12, 0x1

    .line 48
    if-ge v7, v11, :cond_b

    .line 49
    .line 50
    iget-object v11, v0, LP0/d;->f:[LP0/b;

    .line 51
    .line 52
    aget-object v11, v11, v7

    .line 53
    .line 54
    iget-object v13, v11, LP0/b;->a:LP0/i;

    .line 55
    .line 56
    iget-object v13, v13, LP0/i;->j:LP0/i$a;

    .line 57
    .line 58
    sget-object v14, LP0/i$a;->q:LP0/i$a;

    .line 59
    .line 60
    if-ne v13, v14, :cond_3

    .line 61
    .line 62
    goto :goto_6

    .line 63
    :cond_3
    iget-boolean v13, v11, LP0/b;->f:Z

    .line 64
    .line 65
    if-eqz v13, :cond_4

    .line 66
    .line 67
    goto :goto_6

    .line 68
    :cond_4
    iget v13, v11, LP0/b;->b:F

    .line 69
    .line 70
    cmpg-float v13, v13, v4

    .line 71
    .line 72
    if-gez v13, :cond_a

    .line 73
    .line 74
    :goto_3
    iget v13, v0, LP0/d;->j:I

    .line 75
    .line 76
    if-ge v12, v13, :cond_a

    .line 77
    .line 78
    iget-object v13, v0, LP0/d;->m:LP0/c;

    .line 79
    .line 80
    iget-object v13, v13, LP0/c;->d:[LP0/i;

    .line 81
    .line 82
    aget-object v13, v13, v12

    .line 83
    .line 84
    iget-object v14, v11, LP0/b;->e:LP0/b$a;

    .line 85
    .line 86
    invoke-interface {v14, v13}, LP0/b$a;->g(LP0/i;)F

    .line 87
    .line 88
    .line 89
    move-result v14

    .line 90
    cmpg-float v15, v14, v4

    .line 91
    .line 92
    if-gtz v15, :cond_5

    .line 93
    .line 94
    const/16 p1, 0x0

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_5
    const/16 p1, 0x0

    .line 98
    .line 99
    const/4 v15, 0x0

    .line 100
    :goto_4
    const/16 v1, 0x9

    .line 101
    .line 102
    if-ge v15, v1, :cond_9

    .line 103
    .line 104
    iget-object v1, v13, LP0/i;->h:[F

    .line 105
    .line 106
    aget v1, v1, v15

    .line 107
    .line 108
    div-float/2addr v1, v14

    .line 109
    cmpg-float v16, v1, v6

    .line 110
    .line 111
    if-gez v16, :cond_6

    .line 112
    .line 113
    if-eq v15, v10, :cond_7

    .line 114
    .line 115
    :cond_6
    if-le v15, v10, :cond_8

    .line 116
    .line 117
    :cond_7
    move v6, v1

    .line 118
    move v8, v7

    .line 119
    move v9, v12

    .line 120
    move v10, v15

    .line 121
    :cond_8
    add-int/lit8 v15, v15, 0x1

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_9
    :goto_5
    add-int/lit8 v12, v12, 0x1

    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_a
    :goto_6
    const/16 p1, 0x0

    .line 128
    .line 129
    add-int/lit8 v7, v7, 0x1

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_b
    const/16 p1, 0x0

    .line 133
    .line 134
    if-eq v8, v5, :cond_c

    .line 135
    .line 136
    iget-object v1, v0, LP0/d;->f:[LP0/b;

    .line 137
    .line 138
    aget-object v1, v1, v8

    .line 139
    .line 140
    iget-object v6, v1, LP0/b;->a:LP0/i;

    .line 141
    .line 142
    iput v5, v6, LP0/i;->d:I

    .line 143
    .line 144
    iget-object v5, v0, LP0/d;->m:LP0/c;

    .line 145
    .line 146
    iget-object v5, v5, LP0/c;->d:[LP0/i;

    .line 147
    .line 148
    aget-object v5, v5, v9

    .line 149
    .line 150
    invoke-virtual {v1, v5}, LP0/b;->y(LP0/i;)V

    .line 151
    .line 152
    .line 153
    iget-object v5, v1, LP0/b;->a:LP0/i;

    .line 154
    .line 155
    iput v8, v5, LP0/i;->d:I

    .line 156
    .line 157
    invoke-virtual {v5, v1}, LP0/i;->g(LP0/b;)V

    .line 158
    .line 159
    .line 160
    goto :goto_7

    .line 161
    :cond_c
    move v2, v12

    .line 162
    :goto_7
    iget v1, v0, LP0/d;->j:I

    .line 163
    .line 164
    div-int/lit8 v1, v1, 0x2

    .line 165
    .line 166
    if-le v3, v1, :cond_2

    .line 167
    .line 168
    move v2, v12

    .line 169
    goto/16 :goto_1

    .line 170
    .line 171
    :cond_d
    return v3

    .line 172
    :goto_8
    add-int/lit8 v2, v2, 0x1

    .line 173
    .line 174
    goto/16 :goto_0

    .line 175
    .line 176
    :cond_e
    const/16 p1, 0x0

    .line 177
    .line 178
    return p1
.end method

.method public static w()LP0/e;
    .locals 1

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method private y()V
    .locals 3

    .line 1
    iget v0, p0, LP0/d;->d:I

    .line 2
    .line 3
    mul-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iput v0, p0, LP0/d;->d:I

    .line 6
    .line 7
    iget-object v1, p0, LP0/d;->f:[LP0/b;

    .line 8
    .line 9
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, [LP0/b;

    .line 14
    .line 15
    iput-object v0, p0, LP0/d;->f:[LP0/b;

    .line 16
    .line 17
    iget-object v0, p0, LP0/d;->m:LP0/c;

    .line 18
    .line 19
    iget-object v1, v0, LP0/c;->d:[LP0/i;

    .line 20
    .line 21
    iget v2, p0, LP0/d;->d:I

    .line 22
    .line 23
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, [LP0/i;

    .line 28
    .line 29
    iput-object v1, v0, LP0/c;->d:[LP0/i;

    .line 30
    .line 31
    iget v0, p0, LP0/d;->d:I

    .line 32
    .line 33
    new-array v1, v0, [Z

    .line 34
    .line 35
    iput-object v1, p0, LP0/d;->i:[Z

    .line 36
    .line 37
    iput v0, p0, LP0/d;->e:I

    .line 38
    .line 39
    iput v0, p0, LP0/d;->l:I

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method A(LP0/d$a;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LP0/d;->u(LP0/d$a;)I

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, p1, v0}, LP0/d;->B(LP0/d$a;Z)I

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, LP0/d;->n()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public D()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, LP0/d;->m:LP0/c;

    .line 4
    .line 5
    iget-object v3, v2, LP0/c;->d:[LP0/i;

    .line 6
    .line 7
    array-length v4, v3

    .line 8
    if-ge v1, v4, :cond_1

    .line 9
    .line 10
    aget-object v2, v3, v1

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v2}, LP0/i;->d()V

    .line 15
    .line 16
    .line 17
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iget-object v1, v2, LP0/c;->c:LP0/f;

    .line 21
    .line 22
    iget-object v2, p0, LP0/d;->n:[LP0/i;

    .line 23
    .line 24
    iget v3, p0, LP0/d;->o:I

    .line 25
    .line 26
    invoke-interface {v1, v2, v3}, LP0/f;->c([Ljava/lang/Object;I)V

    .line 27
    .line 28
    .line 29
    iput v0, p0, LP0/d;->o:I

    .line 30
    .line 31
    iget-object v1, p0, LP0/d;->m:LP0/c;

    .line 32
    .line 33
    iget-object v1, v1, LP0/c;->d:[LP0/i;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-static {v1, v2}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, LP0/d;->b:Ljava/util/HashMap;

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    .line 44
    .line 45
    .line 46
    :cond_2
    iput v0, p0, LP0/d;->a:I

    .line 47
    .line 48
    iget-object v1, p0, LP0/d;->c:LP0/d$a;

    .line 49
    .line 50
    invoke-interface {v1}, LP0/d$a;->clear()V

    .line 51
    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    iput v1, p0, LP0/d;->j:I

    .line 55
    .line 56
    move v1, v0

    .line 57
    :goto_1
    iget v2, p0, LP0/d;->k:I

    .line 58
    .line 59
    if-ge v1, v2, :cond_3

    .line 60
    .line 61
    iget-object v2, p0, LP0/d;->f:[LP0/b;

    .line 62
    .line 63
    aget-object v2, v2, v1

    .line 64
    .line 65
    iput-boolean v0, v2, LP0/b;->c:Z

    .line 66
    .line 67
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    invoke-direct {p0}, LP0/d;->C()V

    .line 71
    .line 72
    .line 73
    iput v0, p0, LP0/d;->k:I

    .line 74
    .line 75
    sget-boolean v0, LP0/d;->r:Z

    .line 76
    .line 77
    if-eqz v0, :cond_4

    .line 78
    .line 79
    new-instance v0, LP0/d$b;

    .line 80
    .line 81
    iget-object v1, p0, LP0/d;->m:LP0/c;

    .line 82
    .line 83
    invoke-direct {v0, p0, v1}, LP0/d$b;-><init>(LP0/d;LP0/c;)V

    .line 84
    .line 85
    .line 86
    iput-object v0, p0, LP0/d;->p:LP0/d$a;

    .line 87
    .line 88
    return-void

    .line 89
    :cond_4
    new-instance v0, LP0/b;

    .line 90
    .line 91
    iget-object v1, p0, LP0/d;->m:LP0/c;

    .line 92
    .line 93
    invoke-direct {v0, v1}, LP0/b;-><init>(LP0/c;)V

    .line 94
    .line 95
    .line 96
    iput-object v0, p0, LP0/d;->p:LP0/d$a;

    .line 97
    .line 98
    return-void
.end method

.method public b(LQ0/e;LQ0/e;FI)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    sget-object v3, LQ0/d$b;->r:LQ0/d$b;

    .line 8
    .line 9
    invoke-virtual {v1, v3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-virtual {v0, v4}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    sget-object v4, LQ0/d$b;->s:LQ0/d$b;

    .line 18
    .line 19
    invoke-virtual {v1, v4}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-virtual {v0, v5}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    sget-object v5, LQ0/d$b;->t:LQ0/d$b;

    .line 28
    .line 29
    invoke-virtual {v1, v5}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    invoke-virtual {v0, v7}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 34
    .line 35
    .line 36
    move-result-object v13

    .line 37
    sget-object v7, LQ0/d$b;->u:LQ0/d$b;

    .line 38
    .line 39
    invoke-virtual {v1, v7}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    invoke-virtual {v2, v3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v2, v4}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v0, v3}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 60
    .line 61
    .line 62
    move-result-object v10

    .line 63
    invoke-virtual {v2, v5}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v0, v3}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {v2, v7}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v0, v2}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 76
    .line 77
    .line 78
    move-result-object v11

    .line 79
    invoke-virtual {v0}, LP0/d;->r()LP0/b;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    move/from16 v2, p3

    .line 84
    .line 85
    float-to-double v4, v2

    .line 86
    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    .line 87
    .line 88
    .line 89
    move-result-wide v14

    .line 90
    move/from16 v2, p4

    .line 91
    .line 92
    move-object/from16 p1, v1

    .line 93
    .line 94
    int-to-double v1, v2

    .line 95
    mul-double/2addr v14, v1

    .line 96
    double-to-float v12, v14

    .line 97
    invoke-virtual/range {v7 .. v12}, LP0/b;->q(LP0/i;LP0/i;LP0/i;LP0/i;F)LP0/b;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v7}, LP0/d;->d(LP0/b;)V

    .line 101
    .line 102
    .line 103
    move-wide v7, v4

    .line 104
    invoke-virtual {v0}, LP0/d;->r()LP0/b;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    .line 109
    .line 110
    .line 111
    move-result-wide v7

    .line 112
    mul-double/2addr v7, v1

    .line 113
    double-to-float v10, v7

    .line 114
    move-object/from16 v8, p1

    .line 115
    .line 116
    move-object v9, v3

    .line 117
    move-object v7, v13

    .line 118
    invoke-virtual/range {v5 .. v10}, LP0/b;->q(LP0/i;LP0/i;LP0/i;LP0/i;F)LP0/b;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v5}, LP0/d;->d(LP0/b;)V

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method public c(LP0/i;LP0/i;IFLP0/i;LP0/i;II)V
    .locals 9

    .line 1
    move/from16 v0, p8

    .line 2
    .line 3
    invoke-virtual {p0}, LP0/d;->r()LP0/b;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move-object v2, p1

    .line 8
    move-object v3, p2

    .line 9
    move v4, p3

    .line 10
    move v5, p4

    .line 11
    move-object v6, p5

    .line 12
    move-object v7, p6

    .line 13
    move/from16 v8, p7

    .line 14
    .line 15
    invoke-virtual/range {v1 .. v8}, LP0/b;->h(LP0/i;LP0/i;IFLP0/i;LP0/i;I)LP0/b;

    .line 16
    .line 17
    .line 18
    const/16 p1, 0x8

    .line 19
    .line 20
    if-eq v0, p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1, p0, v0}, LP0/b;->d(LP0/d;I)LP0/b;

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0, v1}, LP0/d;->d(LP0/b;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public d(LP0/b;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_1

    .line 4
    .line 5
    :cond_0
    iget v0, p0, LP0/d;->k:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    add-int/2addr v0, v1

    .line 9
    iget v2, p0, LP0/d;->l:I

    .line 10
    .line 11
    if-ge v0, v2, :cond_1

    .line 12
    .line 13
    iget v0, p0, LP0/d;->j:I

    .line 14
    .line 15
    add-int/2addr v0, v1

    .line 16
    iget v2, p0, LP0/d;->e:I

    .line 17
    .line 18
    if-lt v0, v2, :cond_2

    .line 19
    .line 20
    :cond_1
    invoke-direct {p0}, LP0/d;->y()V

    .line 21
    .line 22
    .line 23
    :cond_2
    iget-boolean v0, p1, LP0/b;->f:Z

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    if-nez v0, :cond_9

    .line 27
    .line 28
    invoke-virtual {p1, p0}, LP0/b;->D(LP0/d;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, LP0/b;->u()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_3
    invoke-virtual {p1}, LP0/b;->r()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p0}, LP0/b;->f(LP0/d;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_6

    .line 46
    .line 47
    invoke-virtual {p0}, LP0/d;->p()LP0/i;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p1, LP0/b;->a:LP0/i;

    .line 52
    .line 53
    invoke-direct {p0, p1}, LP0/d;->l(LP0/b;)V

    .line 54
    .line 55
    .line 56
    iget-object v2, p0, LP0/d;->p:LP0/d$a;

    .line 57
    .line 58
    invoke-interface {v2, p1}, LP0/d$a;->c(LP0/d$a;)V

    .line 59
    .line 60
    .line 61
    iget-object v2, p0, LP0/d;->p:LP0/d$a;

    .line 62
    .line 63
    invoke-direct {p0, v2, v1}, LP0/d;->B(LP0/d$a;Z)I

    .line 64
    .line 65
    .line 66
    iget v2, v0, LP0/i;->d:I

    .line 67
    .line 68
    const/4 v3, -0x1

    .line 69
    if-ne v2, v3, :cond_7

    .line 70
    .line 71
    iget-object v2, p1, LP0/b;->a:LP0/i;

    .line 72
    .line 73
    if-ne v2, v0, :cond_4

    .line 74
    .line 75
    invoke-virtual {p1, v0}, LP0/b;->w(LP0/i;)LP0/i;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    invoke-virtual {p1, v0}, LP0/b;->y(LP0/i;)V

    .line 82
    .line 83
    .line 84
    :cond_4
    iget-boolean v0, p1, LP0/b;->f:Z

    .line 85
    .line 86
    if-nez v0, :cond_5

    .line 87
    .line 88
    iget-object v0, p1, LP0/b;->a:LP0/i;

    .line 89
    .line 90
    invoke-virtual {v0, p1}, LP0/i;->g(LP0/b;)V

    .line 91
    .line 92
    .line 93
    :cond_5
    iget v0, p0, LP0/d;->k:I

    .line 94
    .line 95
    sub-int/2addr v0, v1

    .line 96
    iput v0, p0, LP0/d;->k:I

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_6
    move v1, v2

    .line 100
    :cond_7
    :goto_0
    invoke-virtual {p1}, LP0/b;->s()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-nez v0, :cond_8

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_8
    move v2, v1

    .line 108
    :cond_9
    if-nez v2, :cond_a

    .line 109
    .line 110
    invoke-direct {p0, p1}, LP0/d;->l(LP0/b;)V

    .line 111
    .line 112
    .line 113
    :cond_a
    :goto_1
    return-void
.end method

.method public e(LP0/i;LP0/i;II)LP0/b;
    .locals 3

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-ne p4, v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p2, LP0/i;->g:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget v1, p1, LP0/i;->d:I

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    iget p2, p2, LP0/i;->f:F

    .line 15
    .line 16
    int-to-float p3, p3

    .line 17
    add-float/2addr p2, p3

    .line 18
    invoke-virtual {p1, p0, p2}, LP0/i;->e(LP0/d;F)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    return-object p1

    .line 23
    :cond_0
    invoke-virtual {p0}, LP0/d;->r()LP0/b;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, p1, p2, p3}, LP0/b;->n(LP0/i;LP0/i;I)LP0/b;

    .line 28
    .line 29
    .line 30
    if-eq p4, v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v1, p0, p4}, LP0/b;->d(LP0/d;I)LP0/b;

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-virtual {p0, v1}, LP0/d;->d(LP0/b;)V

    .line 36
    .line 37
    .line 38
    return-object v1
.end method

.method public f(LP0/i;I)V
    .locals 2

    .line 1
    iget v0, p1, LP0/i;->d:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    int-to-float p2, p2

    .line 7
    invoke-virtual {p1, p0, p2}, LP0/i;->e(LP0/d;F)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    if-eq v0, v1, :cond_3

    .line 12
    .line 13
    iget-object v1, p0, LP0/d;->f:[LP0/b;

    .line 14
    .line 15
    aget-object v0, v1, v0

    .line 16
    .line 17
    iget-boolean v1, v0, LP0/b;->f:Z

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    int-to-float p1, p2

    .line 22
    iput p1, v0, LP0/b;->b:F

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget-object v1, v0, LP0/b;->e:LP0/b$a;

    .line 26
    .line 27
    invoke-interface {v1}, LP0/b$a;->h()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_2

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    iput-boolean p1, v0, LP0/b;->f:Z

    .line 35
    .line 36
    int-to-float p1, p2

    .line 37
    iput p1, v0, LP0/b;->b:F

    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    invoke-virtual {p0}, LP0/d;->r()LP0/b;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0, p1, p2}, LP0/b;->m(LP0/i;I)LP0/b;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v0}, LP0/d;->d(LP0/b;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    invoke-virtual {p0}, LP0/d;->r()LP0/b;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0, p1, p2}, LP0/b;->i(LP0/i;I)LP0/b;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0}, LP0/d;->d(LP0/b;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public g(LP0/i;LP0/i;IZ)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LP0/d;->r()LP0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    invoke-virtual {p0}, LP0/d;->t()LP0/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    iput v1, v0, LP0/i;->e:I

    .line 11
    .line 12
    invoke-virtual {p4, p1, p2, v0, p3}, LP0/b;->o(LP0/i;LP0/i;LP0/i;I)LP0/b;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p4}, LP0/d;->d(LP0/b;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public h(LP0/i;LP0/i;II)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LP0/d;->r()LP0/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LP0/d;->t()LP0/i;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    iput v2, v1, LP0/i;->e:I

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2, v1, p3}, LP0/b;->o(LP0/i;LP0/i;LP0/i;I)LP0/b;

    .line 13
    .line 14
    .line 15
    const/16 p1, 0x8

    .line 16
    .line 17
    if-eq p4, p1, :cond_0

    .line 18
    .line 19
    iget-object p1, v0, LP0/b;->e:LP0/b$a;

    .line 20
    .line 21
    invoke-interface {p1, v1}, LP0/b$a;->g(LP0/i;)F

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const/high16 p2, -0x40800000    # -1.0f

    .line 26
    .line 27
    mul-float/2addr p1, p2

    .line 28
    float-to-int p1, p1

    .line 29
    invoke-virtual {p0, v0, p1, p4}, LP0/d;->m(LP0/b;II)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {p0, v0}, LP0/d;->d(LP0/b;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public i(LP0/i;LP0/i;IZ)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LP0/d;->r()LP0/b;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    invoke-virtual {p0}, LP0/d;->t()LP0/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    iput v1, v0, LP0/i;->e:I

    .line 11
    .line 12
    invoke-virtual {p4, p1, p2, v0, p3}, LP0/b;->p(LP0/i;LP0/i;LP0/i;I)LP0/b;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p4}, LP0/d;->d(LP0/b;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public j(LP0/i;LP0/i;II)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LP0/d;->r()LP0/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LP0/d;->t()LP0/i;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    iput v2, v1, LP0/i;->e:I

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2, v1, p3}, LP0/b;->p(LP0/i;LP0/i;LP0/i;I)LP0/b;

    .line 13
    .line 14
    .line 15
    const/16 p1, 0x8

    .line 16
    .line 17
    if-eq p4, p1, :cond_0

    .line 18
    .line 19
    iget-object p1, v0, LP0/b;->e:LP0/b$a;

    .line 20
    .line 21
    invoke-interface {p1, v1}, LP0/b$a;->g(LP0/i;)F

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const/high16 p2, -0x40800000    # -1.0f

    .line 26
    .line 27
    mul-float/2addr p1, p2

    .line 28
    float-to-int p1, p1

    .line 29
    invoke-virtual {p0, v0, p1, p4}, LP0/d;->m(LP0/b;II)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {p0, v0}, LP0/d;->d(LP0/b;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public k(LP0/i;LP0/i;LP0/i;LP0/i;FI)V
    .locals 6

    .line 1
    invoke-virtual {p0}, LP0/d;->r()LP0/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    move-object v4, p4

    .line 9
    move v5, p5

    .line 10
    invoke-virtual/range {v0 .. v5}, LP0/b;->k(LP0/i;LP0/i;LP0/i;LP0/i;F)LP0/b;

    .line 11
    .line 12
    .line 13
    const/16 p1, 0x8

    .line 14
    .line 15
    if-eq p6, p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, p0, p6}, LP0/b;->d(LP0/d;I)LP0/b;

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0, v0}, LP0/d;->d(LP0/b;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method m(LP0/b;II)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p3, v0}, LP0/d;->o(ILjava/lang/String;)LP0/i;

    .line 3
    .line 4
    .line 5
    move-result-object p3

    .line 6
    invoke-virtual {p1, p3, p2}, LP0/b;->e(LP0/i;I)LP0/b;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public o(ILjava/lang/String;)LP0/i;
    .locals 2

    .line 1
    iget v0, p0, LP0/d;->j:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget v1, p0, LP0/d;->e:I

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, LP0/d;->y()V

    .line 10
    .line 11
    .line 12
    :cond_0
    sget-object v0, LP0/i$a;->t:LP0/i$a;

    .line 13
    .line 14
    invoke-direct {p0, v0, p2}, LP0/d;->a(LP0/i$a;Ljava/lang/String;)LP0/i;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    iget v0, p0, LP0/d;->a:I

    .line 19
    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    iput v0, p0, LP0/d;->a:I

    .line 23
    .line 24
    iget v1, p0, LP0/d;->j:I

    .line 25
    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    iput v1, p0, LP0/d;->j:I

    .line 29
    .line 30
    iput v0, p2, LP0/i;->c:I

    .line 31
    .line 32
    iput p1, p2, LP0/i;->e:I

    .line 33
    .line 34
    iget-object p1, p0, LP0/d;->m:LP0/c;

    .line 35
    .line 36
    iget-object p1, p1, LP0/c;->d:[LP0/i;

    .line 37
    .line 38
    aput-object p2, p1, v0

    .line 39
    .line 40
    iget-object p1, p0, LP0/d;->c:LP0/d$a;

    .line 41
    .line 42
    invoke-interface {p1, p2}, LP0/d$a;->a(LP0/i;)V

    .line 43
    .line 44
    .line 45
    return-object p2
.end method

.method public p()LP0/i;
    .locals 3

    .line 1
    iget v0, p0, LP0/d;->j:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget v1, p0, LP0/d;->e:I

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, LP0/d;->y()V

    .line 10
    .line 11
    .line 12
    :cond_0
    sget-object v0, LP0/i$a;->s:LP0/i$a;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {p0, v0, v1}, LP0/d;->a(LP0/i$a;Ljava/lang/String;)LP0/i;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget v1, p0, LP0/d;->a:I

    .line 20
    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    iput v1, p0, LP0/d;->a:I

    .line 24
    .line 25
    iget v2, p0, LP0/d;->j:I

    .line 26
    .line 27
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    iput v2, p0, LP0/d;->j:I

    .line 30
    .line 31
    iput v1, v0, LP0/i;->c:I

    .line 32
    .line 33
    iget-object v2, p0, LP0/d;->m:LP0/c;

    .line 34
    .line 35
    iget-object v2, v2, LP0/c;->d:[LP0/i;

    .line 36
    .line 37
    aput-object v0, v2, v1

    .line 38
    .line 39
    return-object v0
.end method

.method public q(Ljava/lang/Object;)LP0/i;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    iget v1, p0, LP0/d;->j:I

    .line 6
    .line 7
    add-int/lit8 v1, v1, 0x1

    .line 8
    .line 9
    iget v2, p0, LP0/d;->e:I

    .line 10
    .line 11
    if-lt v1, v2, :cond_1

    .line 12
    .line 13
    invoke-direct {p0}, LP0/d;->y()V

    .line 14
    .line 15
    .line 16
    :cond_1
    instance-of v1, p1, LQ0/d;

    .line 17
    .line 18
    if-eqz v1, :cond_6

    .line 19
    .line 20
    check-cast p1, LQ0/d;

    .line 21
    .line 22
    invoke-virtual {p1}, LQ0/d;->f()LP0/i;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, LP0/d;->m:LP0/c;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, LQ0/d;->m(LP0/c;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, LQ0/d;->f()LP0/i;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :cond_2
    iget p1, v0, LP0/i;->c:I

    .line 38
    .line 39
    const/4 v1, -0x1

    .line 40
    if-eq p1, v1, :cond_4

    .line 41
    .line 42
    iget v2, p0, LP0/d;->a:I

    .line 43
    .line 44
    if-gt p1, v2, :cond_4

    .line 45
    .line 46
    iget-object v2, p0, LP0/d;->m:LP0/c;

    .line 47
    .line 48
    iget-object v2, v2, LP0/c;->d:[LP0/i;

    .line 49
    .line 50
    aget-object v2, v2, p1

    .line 51
    .line 52
    if-nez v2, :cond_3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    return-object v0

    .line 56
    :cond_4
    :goto_0
    if-eq p1, v1, :cond_5

    .line 57
    .line 58
    invoke-virtual {v0}, LP0/i;->d()V

    .line 59
    .line 60
    .line 61
    :cond_5
    iget p1, p0, LP0/d;->a:I

    .line 62
    .line 63
    add-int/lit8 p1, p1, 0x1

    .line 64
    .line 65
    iput p1, p0, LP0/d;->a:I

    .line 66
    .line 67
    iget v1, p0, LP0/d;->j:I

    .line 68
    .line 69
    add-int/lit8 v1, v1, 0x1

    .line 70
    .line 71
    iput v1, p0, LP0/d;->j:I

    .line 72
    .line 73
    iput p1, v0, LP0/i;->c:I

    .line 74
    .line 75
    sget-object v1, LP0/i$a;->q:LP0/i$a;

    .line 76
    .line 77
    iput-object v1, v0, LP0/i;->j:LP0/i$a;

    .line 78
    .line 79
    iget-object v1, p0, LP0/d;->m:LP0/c;

    .line 80
    .line 81
    iget-object v1, v1, LP0/c;->d:[LP0/i;

    .line 82
    .line 83
    aput-object v0, v1, p1

    .line 84
    .line 85
    :cond_6
    return-object v0
.end method

.method public r()LP0/b;
    .locals 5

    .line 1
    sget-boolean v0, LP0/d;->r:Z

    .line 2
    .line 3
    const-wide/16 v1, 0x1

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LP0/d;->m:LP0/c;

    .line 8
    .line 9
    iget-object v0, v0, LP0/c;->a:LP0/f;

    .line 10
    .line 11
    invoke-interface {v0}, LP0/f;->b()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LP0/b;

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    new-instance v0, LP0/d$b;

    .line 20
    .line 21
    iget-object v3, p0, LP0/d;->m:LP0/c;

    .line 22
    .line 23
    invoke-direct {v0, p0, v3}, LP0/d$b;-><init>(LP0/d;LP0/c;)V

    .line 24
    .line 25
    .line 26
    sget-wide v3, LP0/d;->t:J

    .line 27
    .line 28
    add-long/2addr v3, v1

    .line 29
    sput-wide v3, LP0/d;->t:J

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {v0}, LP0/b;->z()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v0, p0, LP0/d;->m:LP0/c;

    .line 37
    .line 38
    iget-object v0, v0, LP0/c;->b:LP0/f;

    .line 39
    .line 40
    invoke-interface {v0}, LP0/f;->b()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, LP0/b;

    .line 45
    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    new-instance v0, LP0/b;

    .line 49
    .line 50
    iget-object v3, p0, LP0/d;->m:LP0/c;

    .line 51
    .line 52
    invoke-direct {v0, v3}, LP0/b;-><init>(LP0/c;)V

    .line 53
    .line 54
    .line 55
    sget-wide v3, LP0/d;->s:J

    .line 56
    .line 57
    add-long/2addr v3, v1

    .line 58
    sput-wide v3, LP0/d;->s:J

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    invoke-virtual {v0}, LP0/b;->z()V

    .line 62
    .line 63
    .line 64
    :goto_0
    invoke-static {}, LP0/i;->b()V

    .line 65
    .line 66
    .line 67
    return-object v0
.end method

.method public t()LP0/i;
    .locals 3

    .line 1
    iget v0, p0, LP0/d;->j:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget v1, p0, LP0/d;->e:I

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, LP0/d;->y()V

    .line 10
    .line 11
    .line 12
    :cond_0
    sget-object v0, LP0/i$a;->s:LP0/i$a;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {p0, v0, v1}, LP0/d;->a(LP0/i$a;Ljava/lang/String;)LP0/i;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget v1, p0, LP0/d;->a:I

    .line 20
    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    iput v1, p0, LP0/d;->a:I

    .line 24
    .line 25
    iget v2, p0, LP0/d;->j:I

    .line 26
    .line 27
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    iput v2, p0, LP0/d;->j:I

    .line 30
    .line 31
    iput v1, v0, LP0/i;->c:I

    .line 32
    .line 33
    iget-object v2, p0, LP0/d;->m:LP0/c;

    .line 34
    .line 35
    iget-object v2, v2, LP0/c;->d:[LP0/i;

    .line 36
    .line 37
    aput-object v0, v2, v1

    .line 38
    .line 39
    return-object v0
.end method

.method public v()LP0/c;
    .locals 1

    .line 1
    iget-object v0, p0, LP0/d;->m:LP0/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public x(Ljava/lang/Object;)I
    .locals 1

    .line 1
    check-cast p1, LQ0/d;

    .line 2
    .line 3
    invoke-virtual {p1}, LQ0/d;->f()LP0/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget p1, p1, LP0/i;->f:F

    .line 10
    .line 11
    const/high16 v0, 0x3f000000    # 0.5f

    .line 12
    .line 13
    add-float/2addr p1, v0

    .line 14
    float-to-int p1, p1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public z()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LP0/d;->g:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, LP0/d;->h:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, LP0/d;->c:LP0/d$a;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, LP0/d;->A(LP0/d$a;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 17
    :goto_1
    iget v1, p0, LP0/d;->k:I

    .line 18
    .line 19
    if-ge v0, v1, :cond_3

    .line 20
    .line 21
    iget-object v1, p0, LP0/d;->f:[LP0/b;

    .line 22
    .line 23
    aget-object v1, v1, v0

    .line 24
    .line 25
    iget-boolean v1, v1, LP0/b;->f:Z

    .line 26
    .line 27
    if-nez v1, :cond_2

    .line 28
    .line 29
    iget-object v0, p0, LP0/d;->c:LP0/d$a;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, LP0/d;->A(LP0/d$a;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_3
    invoke-direct {p0}, LP0/d;->n()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

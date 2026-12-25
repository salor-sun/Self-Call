.class public final Lh2/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh2/J;


# instance fields
.field private final a:Lh2/y;

.field private final b:J


# direct methods
.method public constructor <init>(Lh2/y;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh2/x;->a:Lh2/y;

    .line 5
    .line 6
    iput-wide p2, p0, Lh2/x;->b:J

    .line 7
    .line 8
    return-void
.end method

.method private a(JJ)Lh2/K;
    .locals 2

    .line 1
    const-wide/32 v0, 0xf4240

    .line 2
    .line 3
    .line 4
    mul-long/2addr p1, v0

    .line 5
    iget-object v0, p0, Lh2/x;->a:Lh2/y;

    .line 6
    .line 7
    iget v0, v0, Lh2/y;->e:I

    .line 8
    .line 9
    int-to-long v0, v0

    .line 10
    div-long/2addr p1, v0

    .line 11
    iget-wide v0, p0, Lh2/x;->b:J

    .line 12
    .line 13
    add-long/2addr v0, p3

    .line 14
    new-instance p3, Lh2/K;

    .line 15
    .line 16
    invoke-direct {p3, p1, p2, v0, v1}, Lh2/K;-><init>(JJ)V

    .line 17
    .line 18
    .line 19
    return-object p3
.end method


# virtual methods
.method public f(J)Lh2/J$a;
    .locals 9

    .line 1
    iget-object v0, p0, Lh2/x;->a:Lh2/y;

    .line 2
    .line 3
    iget-object v0, v0, Lh2/y;->k:Lh2/y$a;

    .line 4
    .line 5
    invoke-static {v0}, LG1/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lh2/x;->a:Lh2/y;

    .line 9
    .line 10
    iget-object v1, v0, Lh2/y;->k:Lh2/y$a;

    .line 11
    .line 12
    iget-object v2, v1, Lh2/y$a;->a:[J

    .line 13
    .line 14
    iget-object v1, v1, Lh2/y$a;->b:[J

    .line 15
    .line 16
    invoke-virtual {v0, p1, p2}, Lh2/y;->i(J)J

    .line 17
    .line 18
    .line 19
    move-result-wide v3

    .line 20
    const/4 v0, 0x0

    .line 21
    const/4 v5, 0x1

    .line 22
    invoke-static {v2, v3, v4, v5, v0}, LG1/Y;->k([JJZZ)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const-wide/16 v3, 0x0

    .line 27
    .line 28
    const/4 v6, -0x1

    .line 29
    if-ne v0, v6, :cond_0

    .line 30
    .line 31
    move-wide v7, v3

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    aget-wide v7, v2, v0

    .line 34
    .line 35
    :goto_0
    if-ne v0, v6, :cond_1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    aget-wide v3, v1, v0

    .line 39
    .line 40
    :goto_1
    invoke-direct {p0, v7, v8, v3, v4}, Lh2/x;->a(JJ)Lh2/K;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    iget-wide v6, v3, Lh2/K;->a:J

    .line 45
    .line 46
    cmp-long p1, v6, p1

    .line 47
    .line 48
    if-eqz p1, :cond_3

    .line 49
    .line 50
    array-length p1, v2

    .line 51
    sub-int/2addr p1, v5

    .line 52
    if-ne v0, p1, :cond_2

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    add-int/2addr v0, v5

    .line 56
    aget-wide p1, v2, v0

    .line 57
    .line 58
    aget-wide v0, v1, v0

    .line 59
    .line 60
    invoke-direct {p0, p1, p2, v0, v1}, Lh2/x;->a(JJ)Lh2/K;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    new-instance p2, Lh2/J$a;

    .line 65
    .line 66
    invoke-direct {p2, v3, p1}, Lh2/J$a;-><init>(Lh2/K;Lh2/K;)V

    .line 67
    .line 68
    .line 69
    return-object p2

    .line 70
    :cond_3
    :goto_2
    new-instance p1, Lh2/J$a;

    .line 71
    .line 72
    invoke-direct {p1, v3}, Lh2/J$a;-><init>(Lh2/K;)V

    .line 73
    .line 74
    .line 75
    return-object p1
.end method

.method public j()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public m()J
    .locals 2

    .line 1
    iget-object v0, p0, Lh2/x;->a:Lh2/y;

    .line 2
    .line 3
    invoke-virtual {v0}, Lh2/y;->f()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.class public abstract LB2/r;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method private static a(ILG1/H;I)I
    .locals 3

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    const/16 p0, 0xf0

    .line 6
    .line 7
    return p0

    .line 8
    :cond_0
    const/16 v1, 0xd

    .line 9
    .line 10
    if-ne p0, v1, :cond_1

    .line 11
    .line 12
    const/16 p0, 0x78

    .line 13
    .line 14
    return p0

    .line 15
    :cond_1
    const/16 v1, 0x15

    .line 16
    .line 17
    const v2, -0x7fffffff

    .line 18
    .line 19
    .line 20
    if-eq p0, v1, :cond_2

    .line 21
    .line 22
    return v2

    .line 23
    :cond_2
    invoke-virtual {p1}, LG1/H;->a()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    const/16 v1, 0x8

    .line 28
    .line 29
    if-lt p0, v1, :cond_5

    .line 30
    .line 31
    invoke-virtual {p1}, LG1/H;->g()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    add-int/2addr p0, v1

    .line 36
    if-le p0, p2, :cond_3

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    invoke-virtual {p1}, LG1/H;->v()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    invoke-virtual {p1}, LG1/H;->v()I

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-lt p0, v0, :cond_5

    .line 48
    .line 49
    const p0, 0x73726672

    .line 50
    .line 51
    .line 52
    if-eq p2, p0, :cond_4

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_4
    invoke-virtual {p1}, LG1/H;->N()I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    return p0

    .line 60
    :cond_5
    :goto_0
    return v2
.end method

.method public static b(LG1/H;I)LD1/H;
    .locals 8

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LG1/H;->c0(I)V

    .line 4
    .line 5
    .line 6
    :goto_0
    invoke-virtual {p0}, LG1/H;->g()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-ge v0, p1, :cond_6

    .line 12
    .line 13
    invoke-virtual {p0}, LG1/H;->g()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {p0}, LG1/H;->v()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {p0}, LG1/H;->v()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const v4, 0x73617574

    .line 26
    .line 27
    .line 28
    if-ne v3, v4, :cond_5

    .line 29
    .line 30
    const/16 v0, 0x10

    .line 31
    .line 32
    if-ge v2, v0, :cond_0

    .line 33
    .line 34
    return-object v1

    .line 35
    :cond_0
    const/4 v0, 0x4

    .line 36
    invoke-virtual {p0, v0}, LG1/H;->c0(I)V

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    const/4 v2, -0x1

    .line 41
    move v3, v0

    .line 42
    move v4, v3

    .line 43
    :goto_1
    const/4 v5, 0x2

    .line 44
    const/4 v6, 0x1

    .line 45
    if-ge v3, v5, :cond_3

    .line 46
    .line 47
    invoke-virtual {p0}, LG1/H;->M()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    invoke-virtual {p0}, LG1/H;->M()I

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    if-nez v5, :cond_1

    .line 56
    .line 57
    move v2, v7

    .line 58
    goto :goto_2

    .line 59
    :cond_1
    if-ne v5, v6, :cond_2

    .line 60
    .line 61
    move v4, v7

    .line 62
    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    invoke-static {v2, p0, p1}, LB2/r;->a(ILG1/H;I)I

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    const p1, -0x7fffffff

    .line 70
    .line 71
    .line 72
    if-ne p0, p1, :cond_4

    .line 73
    .line 74
    return-object v1

    .line 75
    :cond_4
    new-instance p1, LD1/H;

    .line 76
    .line 77
    new-instance v1, Lw2/d;

    .line 78
    .line 79
    int-to-float p0, p0

    .line 80
    invoke-direct {v1, p0, v4}, Lw2/d;-><init>(FI)V

    .line 81
    .line 82
    .line 83
    new-array p0, v6, [LD1/H$a;

    .line 84
    .line 85
    aput-object v1, p0, v0

    .line 86
    .line 87
    invoke-direct {p1, p0}, LD1/H;-><init>([LD1/H$a;)V

    .line 88
    .line 89
    .line 90
    return-object p1

    .line 91
    :cond_5
    add-int/2addr v0, v2

    .line 92
    invoke-virtual {p0, v0}, LG1/H;->b0(I)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_6
    return-object v1
.end method

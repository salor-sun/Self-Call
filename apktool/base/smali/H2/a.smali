.class public final LH2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LE2/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH2/a$a;
    }
.end annotation


# instance fields
.field private final a:LG1/H;

.field private final b:LG1/H;

.field private final c:LH2/a$a;

.field private d:Ljava/util/zip/Inflater;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LG1/H;

    .line 5
    .line 6
    invoke-direct {v0}, LG1/H;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LH2/a;->a:LG1/H;

    .line 10
    .line 11
    new-instance v0, LG1/H;

    .line 12
    .line 13
    invoke-direct {v0}, LG1/H;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LH2/a;->b:LG1/H;

    .line 17
    .line 18
    new-instance v0, LH2/a$a;

    .line 19
    .line 20
    invoke-direct {v0}, LH2/a$a;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LH2/a;->c:LH2/a$a;

    .line 24
    .line 25
    return-void
.end method

.method private static d(LG1/H;LH2/a$a;)LF1/a;
    .locals 5

    .line 1
    invoke-virtual {p0}, LG1/H;->j()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, LG1/H;->M()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, LG1/H;->U()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-virtual {p0}, LG1/H;->g()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    add-int/2addr v3, v2

    .line 18
    const/4 v4, 0x0

    .line 19
    if-le v3, v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v0}, LG1/H;->b0(I)V

    .line 22
    .line 23
    .line 24
    return-object v4

    .line 25
    :cond_0
    const/16 v0, 0x80

    .line 26
    .line 27
    if-eq v1, v0, :cond_1

    .line 28
    .line 29
    packed-switch v1, :pswitch_data_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :pswitch_0
    invoke-static {p1, p0, v2}, LH2/a$a;->c(LH2/a$a;LG1/H;I)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :pswitch_1
    invoke-static {p1, p0, v2}, LH2/a$a;->b(LH2/a$a;LG1/H;I)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :pswitch_2
    invoke-static {p1, p0, v2}, LH2/a$a;->a(LH2/a$a;LG1/H;I)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-virtual {p1}, LH2/a$a;->d()LF1/a;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-virtual {p1}, LH2/a$a;->h()V

    .line 50
    .line 51
    .line 52
    :goto_0
    invoke-virtual {p0, v3}, LG1/H;->b0(I)V

    .line 53
    .line 54
    .line 55
    return-object v4

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x14
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public b()I
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    return v0
.end method

.method public c([BIILE2/r$b;LG1/m;)V
    .locals 6

    .line 1
    iget-object p4, p0, LH2/a;->a:LG1/H;

    .line 2
    .line 3
    add-int/2addr p3, p2

    .line 4
    invoke-virtual {p4, p1, p3}, LG1/H;->Z([BI)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LH2/a;->a:LG1/H;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LG1/H;->b0(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LH2/a;->d:Ljava/util/zip/Inflater;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    new-instance p1, Ljava/util/zip/Inflater;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/util/zip/Inflater;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LH2/a;->d:Ljava/util/zip/Inflater;

    .line 22
    .line 23
    :cond_0
    iget-object p1, p0, LH2/a;->a:LG1/H;

    .line 24
    .line 25
    iget-object p2, p0, LH2/a;->b:LG1/H;

    .line 26
    .line 27
    iget-object p3, p0, LH2/a;->d:Ljava/util/zip/Inflater;

    .line 28
    .line 29
    invoke-static {p1, p2, p3}, LG1/Y;->R0(LG1/H;LG1/H;Ljava/util/zip/Inflater;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    iget-object p1, p0, LH2/a;->a:LG1/H;

    .line 36
    .line 37
    iget-object p2, p0, LH2/a;->b:LG1/H;

    .line 38
    .line 39
    invoke-virtual {p2}, LG1/H;->f()[B

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    iget-object p3, p0, LH2/a;->b:LG1/H;

    .line 44
    .line 45
    invoke-virtual {p3}, LG1/H;->j()I

    .line 46
    .line 47
    .line 48
    move-result p3

    .line 49
    invoke-virtual {p1, p2, p3}, LG1/H;->Z([BI)V

    .line 50
    .line 51
    .line 52
    :cond_1
    iget-object p1, p0, LH2/a;->c:LH2/a$a;

    .line 53
    .line 54
    invoke-virtual {p1}, LH2/a$a;->h()V

    .line 55
    .line 56
    .line 57
    new-instance v1, Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_0
    iget-object p1, p0, LH2/a;->a:LG1/H;

    .line 63
    .line 64
    invoke-virtual {p1}, LG1/H;->a()I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    const/4 p2, 0x3

    .line 69
    if-lt p1, p2, :cond_3

    .line 70
    .line 71
    iget-object p1, p0, LH2/a;->a:LG1/H;

    .line 72
    .line 73
    iget-object p2, p0, LH2/a;->c:LH2/a$a;

    .line 74
    .line 75
    invoke-static {p1, p2}, LH2/a;->d(LG1/H;LH2/a$a;)LF1/a;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-eqz p1, :cond_2

    .line 80
    .line 81
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    new-instance v0, LE2/d;

    .line 86
    .line 87
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    invoke-direct/range {v0 .. v5}, LE2/d;-><init>(Ljava/util/List;JJ)V

    .line 98
    .line 99
    .line 100
    invoke-interface {p5, v0}, LG1/m;->accept(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    return-void
.end method

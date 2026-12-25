.class public final LZ1/h0;
.super LZ1/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ1/h0$b;
    }
.end annotation


# instance fields
.field private final A:J

.field private final B:Ld2/k;

.field private final C:Z

.field private final D:LD1/V;

.field private final E:LD1/A;

.field private final F:La8/q;

.field private G:LI1/B;

.field private final x:LI1/n;

.field private final y:LI1/f$a;

.field private final z:LD1/v;


# direct methods
.method private constructor <init>(Ljava/lang/String;LD1/A$k;LI1/f$a;JLd2/k;ZLjava/lang/Object;La8/q;)V
    .locals 8

    .line 2
    invoke-direct {p0}, LZ1/a;-><init>()V

    .line 3
    iput-object p3, p0, LZ1/h0;->y:LI1/f$a;

    .line 4
    iput-wide p4, p0, LZ1/h0;->A:J

    .line 5
    iput-object p6, p0, LZ1/h0;->B:Ld2/k;

    .line 6
    iput-boolean p7, p0, LZ1/h0;->C:Z

    .line 7
    new-instance p3, LD1/A$c;

    invoke-direct {p3}, LD1/A$c;-><init>()V

    sget-object p6, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 8
    invoke-virtual {p3, p6}, LD1/A$c;->h(Landroid/net/Uri;)LD1/A$c;

    move-result-object p3

    iget-object p6, p2, LD1/A$k;->a:Landroid/net/Uri;

    .line 9
    invoke-virtual {p6}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p6

    invoke-virtual {p3, p6}, LD1/A$c;->c(Ljava/lang/String;)LD1/A$c;

    move-result-object p3

    .line 10
    invoke-static {p2}, Lb8/u;->G(Ljava/lang/Object;)Lb8/u;

    move-result-object p6

    invoke-virtual {p3, p6}, LD1/A$c;->f(Ljava/util/List;)LD1/A$c;

    move-result-object p3

    move-object/from16 p6, p8

    .line 11
    invoke-virtual {p3, p6}, LD1/A$c;->g(Ljava/lang/Object;)LD1/A$c;

    move-result-object p3

    .line 12
    invoke-virtual {p3}, LD1/A$c;->a()LD1/A;

    move-result-object v7

    iput-object v7, p0, LZ1/h0;->E:LD1/A;

    .line 13
    new-instance p3, LD1/v$b;

    invoke-direct {p3}, LD1/v$b;-><init>()V

    iget-object p6, p2, LD1/A$k;->b:Ljava/lang/String;

    const-string p7, "text/x-unknown"

    .line 14
    invoke-static {p6, p7}, La8/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p6

    check-cast p6, Ljava/lang/String;

    invoke-virtual {p3, p6}, LD1/v$b;->y0(Ljava/lang/String;)LD1/v$b;

    move-result-object p3

    iget-object p6, p2, LD1/A$k;->c:Ljava/lang/String;

    .line 15
    invoke-virtual {p3, p6}, LD1/v$b;->n0(Ljava/lang/String;)LD1/v$b;

    move-result-object p3

    iget p6, p2, LD1/A$k;->d:I

    .line 16
    invoke-virtual {p3, p6}, LD1/v$b;->A0(I)LD1/v$b;

    move-result-object p3

    iget p6, p2, LD1/A$k;->e:I

    .line 17
    invoke-virtual {p3, p6}, LD1/v$b;->w0(I)LD1/v$b;

    move-result-object p3

    iget-object p6, p2, LD1/A$k;->f:Ljava/lang/String;

    .line 18
    invoke-virtual {p3, p6}, LD1/v$b;->l0(Ljava/lang/String;)LD1/v$b;

    move-result-object p3

    .line 19
    iget-object p6, p2, LD1/A$k;->g:Ljava/lang/String;

    if-eqz p6, :cond_0

    move-object p1, p6

    :cond_0
    invoke-virtual {p3, p1}, LD1/v$b;->j0(Ljava/lang/String;)LD1/v$b;

    move-result-object p1

    .line 20
    invoke-virtual {p1}, LD1/v$b;->P()LD1/v;

    move-result-object p1

    iput-object p1, p0, LZ1/h0;->z:LD1/v;

    .line 21
    new-instance p1, LI1/n$b;

    invoke-direct {p1}, LI1/n$b;-><init>()V

    iget-object p2, p2, LD1/A$k;->a:Landroid/net/Uri;

    .line 22
    invoke-virtual {p1, p2}, LI1/n$b;->i(Landroid/net/Uri;)LI1/n$b;

    move-result-object p1

    const/4 p2, 0x1

    .line 23
    invoke-virtual {p1, p2}, LI1/n$b;->b(I)LI1/n$b;

    move-result-object p1

    .line 24
    invoke-virtual {p1}, LI1/n$b;->a()LI1/n;

    move-result-object p1

    iput-object p1, p0, LZ1/h0;->x:LI1/n;

    .line 25
    new-instance v0, LZ1/f0;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x0

    move-wide v1, p4

    invoke-direct/range {v0 .. v7}, LZ1/f0;-><init>(JZZZLjava/lang/Object;LD1/A;)V

    iput-object v0, p0, LZ1/h0;->D:LD1/V;

    move-object/from16 p1, p9

    .line 26
    iput-object p1, p0, LZ1/h0;->F:La8/q;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;LD1/A$k;LI1/f$a;JLd2/k;ZLjava/lang/Object;La8/q;LZ1/h0$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p9}, LZ1/h0;-><init>(Ljava/lang/String;LD1/A$k;LI1/f$a;JLd2/k;ZLjava/lang/Object;La8/q;)V

    return-void
.end method


# virtual methods
.method protected E(LI1/B;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ1/h0;->G:LI1/B;

    .line 2
    .line 3
    iget-object p1, p0, LZ1/h0;->D:LD1/V;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LZ1/a;->F(LD1/V;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method protected G()V
    .locals 0

    .line 1
    return-void
.end method

.method public f()LD1/A;
    .locals 1

    .line 1
    iget-object v0, p0, LZ1/h0;->E:LD1/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public g(LZ1/C;)V
    .locals 0

    .line 1
    check-cast p1, LZ1/g0;

    .line 2
    .line 3
    invoke-virtual {p1}, LZ1/g0;->s()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public k()V
    .locals 0

    .line 1
    return-void
.end method

.method public u(LZ1/D$b;Ld2/b;J)LZ1/C;
    .locals 11

    .line 1
    new-instance v0, LZ1/g0;

    .line 2
    .line 3
    iget-object v1, p0, LZ1/h0;->x:LI1/n;

    .line 4
    .line 5
    iget-object v2, p0, LZ1/h0;->y:LI1/f$a;

    .line 6
    .line 7
    iget-object v3, p0, LZ1/h0;->G:LI1/B;

    .line 8
    .line 9
    iget-object v4, p0, LZ1/h0;->z:LD1/v;

    .line 10
    .line 11
    iget-wide v5, p0, LZ1/h0;->A:J

    .line 12
    .line 13
    iget-object v7, p0, LZ1/h0;->B:Ld2/k;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LZ1/a;->z(LZ1/D$b;)LZ1/L$a;

    .line 16
    .line 17
    .line 18
    move-result-object v8

    .line 19
    iget-boolean v9, p0, LZ1/h0;->C:Z

    .line 20
    .line 21
    iget-object p1, p0, LZ1/h0;->F:La8/q;

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-interface {p1}, La8/q;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Le2/a;

    .line 30
    .line 31
    :goto_0
    move-object v10, p1

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    goto :goto_0

    .line 35
    :goto_1
    invoke-direct/range {v0 .. v10}, LZ1/g0;-><init>(LI1/n;LI1/f$a;LI1/B;LD1/v;JLd2/k;LZ1/L$a;ZLe2/a;)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

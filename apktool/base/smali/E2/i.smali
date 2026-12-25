.class public abstract LE2/i;
.super LK1/h;
.source "SourceFile"

# interfaces
.implements LE2/k;


# instance fields
.field private final o:Ljava/lang/String;


# direct methods
.method protected constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v1, v0, [LE2/o;

    .line 3
    .line 4
    new-array v0, v0, [LE2/p;

    .line 5
    .line 6
    invoke-direct {p0, v1, v0}, LK1/h;-><init>([LK1/f;[LK1/g;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LE2/i;->o:Ljava/lang/String;

    .line 10
    .line 11
    const/16 p1, 0x400

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LK1/h;->x(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method static synthetic y(LE2/i;LK1/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LK1/h;->u(LK1/g;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method protected final A()LE2/p;
    .locals 1

    .line 1
    new-instance v0, LE2/i$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LE2/i$a;-><init>(LE2/i;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method protected final B(Ljava/lang/Throwable;)LE2/l;
    .locals 2

    .line 1
    new-instance v0, LE2/l;

    .line 2
    .line 3
    const-string v1, "Unexpected decode error"

    .line 4
    .line 5
    invoke-direct {v0, v1, p1}, LE2/l;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method protected abstract C([BIZ)LE2/j;
.end method

.method protected final D(LE2/o;LE2/p;Z)LE2/l;
    .locals 8

    .line 1
    :try_start_0
    iget-object v0, p1, LK1/f;->t:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-static {v0}, LG1/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {p0, v1, v0, p3}, LE2/i;->C([BIZ)LE2/j;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    iget-wide v3, p1, LK1/f;->v:J

    .line 22
    .line 23
    iget-wide v6, p1, LE2/o;->z:J

    .line 24
    .line 25
    move-object v2, p2

    .line 26
    invoke-virtual/range {v2 .. v7}, LE2/p;->y(JLE2/j;J)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    iput-boolean p1, v2, LK1/g;->t:Z
    :try_end_0
    .catch LE2/l; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    return-object p1

    .line 34
    :catch_0
    move-exception v0

    .line 35
    move-object p1, v0

    .line 36
    return-object p1
.end method

.method public c(J)V
    .locals 0

    .line 1
    return-void
.end method

.method protected bridge synthetic j()LK1/f;
    .locals 1

    .line 1
    invoke-virtual {p0}, LE2/i;->z()LE2/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected bridge synthetic k()LK1/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, LE2/i;->A()LE2/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected bridge synthetic l(Ljava/lang/Throwable;)LK1/e;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LE2/i;->B(Ljava/lang/Throwable;)LE2/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected bridge synthetic m(LK1/f;LK1/g;Z)LK1/e;
    .locals 0

    .line 1
    check-cast p1, LE2/o;

    .line 2
    .line 3
    check-cast p2, LE2/p;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3}, LE2/i;->D(LE2/o;LE2/p;Z)LE2/l;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method protected final z()LE2/o;
    .locals 1

    .line 1
    new-instance v0, LE2/o;

    .line 2
    .line 3
    invoke-direct {v0}, LE2/o;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.class public interface abstract La0/S;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static synthetic d(La0/S;LZ/g;IILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    sget-object p2, La0/Y;->a:La0/Y$a;

    .line 8
    .line 9
    invoke-virtual {p2}, La0/Y$a;->b()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    :cond_0
    invoke-interface {p0, p1, p2}, La0/S;->n(LZ/g;I)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 18
    .line 19
    const-string p1, "Super calls with default arguments not supported in this target, function: clipRect-mtrdD-E"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0
.end method

.method public static synthetic e(La0/S;La0/o0;IILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p4, :cond_1

    .line 2
    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    sget-object p2, La0/Y;->a:La0/Y$a;

    .line 8
    .line 9
    invoke-virtual {p2}, La0/Y$a;->b()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    :cond_0
    invoke-interface {p0, p1, p2}, La0/S;->a(La0/o0;I)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 18
    .line 19
    const-string p1, "Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0
.end method


# virtual methods
.method public abstract a(La0/o0;I)V
.end method

.method public abstract b(FFFFI)V
.end method

.method public abstract c(FFFFFFLa0/m0;)V
.end method

.method public abstract f(FF)V
.end method

.method public abstract g()V
.end method

.method public abstract h(JFLa0/m0;)V
.end method

.method public abstract i()V
.end method

.method public abstract j(FFFFLa0/m0;)V
.end method

.method public abstract k(La0/o0;La0/m0;)V
.end method

.method public abstract l()V
.end method

.method public abstract m()V
.end method

.method public n(LZ/g;I)V
    .locals 6

    .line 1
    invoke-virtual {p1}, LZ/g;->e()F

    .line 2
    .line 3
    .line 4
    move-result v1

    .line 5
    invoke-virtual {p1}, LZ/g;->h()F

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-virtual {p1}, LZ/g;->f()F

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    invoke-virtual {p1}, LZ/g;->c()F

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    move-object v0, p0

    .line 18
    move v5, p2

    .line 19
    invoke-interface/range {v0 .. v5}, La0/S;->b(FFFFI)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.class public Lh5/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh5/x;


# instance fields
.field private final a:Lh5/x;

.field private final b:Lh5/z;


# direct methods
.method public constructor <init>(Lh5/x;Lh5/z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh5/u;->a:Lh5/x;

    .line 5
    .line 6
    iput-object p2, p0, Lh5/u;->b:Lh5/z;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lh5/u;->a:Lh5/x;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lh5/x;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Lj4/l;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lh5/u;->a:Lh5/x;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lh5/x;->c(Lj4/l;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public f(Ljava/lang/Object;Ln4/a;)Ln4/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lh5/u;->b:Lh5/z;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lh5/z;->c(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh5/u;->a:Lh5/x;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2}, Lh5/x;->f(Ljava/lang/Object;Ln4/a;)Ln4/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public g(Lj4/l;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh5/u;->a:Lh5/x;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lh5/x;->g(Lj4/l;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public get(Ljava/lang/Object;)Ln4/a;
    .locals 2

    .line 1
    iget-object v0, p0, Lh5/u;->a:Lh5/x;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lh5/x;->get(Ljava/lang/Object;)Ln4/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lh5/u;->b:Lh5/z;

    .line 10
    .line 11
    invoke-interface {v1, p1}, Lh5/z;->b(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    iget-object v1, p0, Lh5/u;->b:Lh5/z;

    .line 16
    .line 17
    invoke-interface {v1, p1}, Lh5/z;->a(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

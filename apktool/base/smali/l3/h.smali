.class public final Ll3/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll3/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll3/h$a;
    }
.end annotation


# instance fields
.field private final a:Ll3/k;

.field private final b:Ll3/h$b;


# direct methods
.method public constructor <init>(JLl3/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Ll3/h;->a:Ll3/k;

    .line 5
    .line 6
    new-instance p3, Ll3/h$b;

    .line 7
    .line 8
    invoke-direct {p3, p1, p2, p0}, Ll3/h$b;-><init>(JLl3/h;)V

    .line 9
    .line 10
    .line 11
    iput-object p3, p0, Ll3/h;->b:Ll3/h$b;

    .line 12
    .line 13
    return-void
.end method

.method public static final synthetic f(Ll3/h;)Ll3/k;
    .locals 0

    .line 1
    iget-object p0, p0, Ll3/h;->a:Ll3/k;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()J
    .locals 2

    .line 1
    iget-object v0, p0, Ll3/h;->b:Ll3/h$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw3/t;->e()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public b(Ll3/d$b;)Ll3/d$c;
    .locals 2

    .line 1
    iget-object v0, p0, Ll3/h;->b:Ll3/h$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lw3/t;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ll3/h$a;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance v0, Ll3/d$c;

    .line 12
    .line 13
    invoke-virtual {p1}, Ll3/h$a;->b()Le3/n;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p1}, Ll3/h$a;->a()Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-direct {v0, v1, p1}, Ll3/d$c;-><init>(Le3/n;Ljava/util/Map;)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return-object p1
.end method

.method public c(Ll3/d$b;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/h;->b:Ll3/h$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lw3/t;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public clear()V
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/h;->b:Ll3/h$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw3/t;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Ll3/h;->b:Ll3/h$b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lw3/t;->k(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e(Ll3/d$b;Le3/n;Ljava/util/Map;J)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Ll3/h;->g()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    cmp-long v0, p4, v0

    .line 6
    .line 7
    if-gtz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/h$b;

    .line 10
    .line 11
    new-instance v1, Ll3/h$a;

    .line 12
    .line 13
    invoke-direct {v1, p2, p3, p4, p5}, Ll3/h$a;-><init>(Le3/n;Ljava/util/Map;J)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1, v1}, Lw3/t;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Ll3/h;->b:Ll3/h$b;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lw3/t;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Ll3/h;->a:Ll3/k;

    .line 26
    .line 27
    move-object v2, p1

    .line 28
    move-object v3, p2

    .line 29
    move-object v4, p3

    .line 30
    move-wide v5, p4

    .line 31
    invoke-interface/range {v1 .. v6}, Ll3/k;->e(Ll3/d$b;Le3/n;Ljava/util/Map;J)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public g()J
    .locals 2

    .line 1
    iget-object v0, p0, Ll3/h;->b:Ll3/h$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw3/t;->d()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

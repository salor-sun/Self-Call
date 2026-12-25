.class public final Ll3/h$b;
.super Lw3/t;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll3/h;-><init>(JLl3/k;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic d:Ll3/h;


# direct methods
.method constructor <init>(JLl3/h;)V
    .locals 0

    .line 1
    iput-object p3, p0, Ll3/h$b;->d:Ll3/h;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lw3/t;-><init>(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ll3/d$b;

    .line 2
    .line 3
    check-cast p2, Ll3/h$a;

    .line 4
    .line 5
    check-cast p3, Ll3/h$a;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Ll3/h$b;->l(Ll3/d$b;Ll3/h$a;Ll3/h$a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public bridge synthetic j(Ljava/lang/Object;Ljava/lang/Object;)J
    .locals 0

    .line 1
    check-cast p1, Ll3/d$b;

    .line 2
    .line 3
    check-cast p2, Ll3/h$a;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Ll3/h$b;->m(Ll3/d$b;Ll3/h$a;)J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    return-wide p1
.end method

.method public l(Ll3/d$b;Ll3/h$a;Ll3/h$a;)V
    .locals 6

    .line 1
    iget-object p3, p0, Ll3/h$b;->d:Ll3/h;

    .line 2
    .line 3
    invoke-static {p3}, Ll3/h;->f(Ll3/h;)Ll3/k;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p2}, Ll3/h$a;->b()Le3/n;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p2}, Ll3/h$a;->a()Ljava/util/Map;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {p2}, Ll3/h$a;->c()J

    .line 16
    .line 17
    .line 18
    move-result-wide v4

    .line 19
    move-object v1, p1

    .line 20
    invoke-interface/range {v0 .. v5}, Ll3/k;->e(Ll3/d$b;Le3/n;Ljava/util/Map;J)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public m(Ll3/d$b;Ll3/h$a;)J
    .locals 0

    .line 1
    invoke-virtual {p2}, Ll3/h$a;->c()J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    return-wide p1
.end method

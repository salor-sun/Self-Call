.class final LE/q$a$c;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/q$a;->a(Ly/o;LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:F

.field final synthetic s:F

.field final synthetic t:LE/r;


# direct methods
.method constructor <init>(FFLE/r;)V
    .locals 0

    .line 1
    iput p1, p0, LE/q$a$c;->r:F

    .line 2
    .line 3
    iput p2, p0, LE/q$a$c;->s:F

    .line 4
    .line 5
    iput-object p3, p0, LE/q$a$c;->t:LE/r;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()F
    .locals 3

    .line 1
    iget v0, p0, LE/q$a$c;->r:F

    .line 2
    .line 3
    iget v1, p0, LE/q$a$c;->s:F

    .line 4
    .line 5
    iget-object v2, p0, LE/q$a$c;->t:LE/r;

    .line 6
    .line 7
    invoke-virtual {v2}, LE/r;->d()LG/c2;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-interface {v2}, LG/c2;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-static {v0, v1, v2}, LE/q;->d(FFF)F

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    return v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LE/q$a$c;->a()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

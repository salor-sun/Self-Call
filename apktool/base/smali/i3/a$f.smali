.class final Li3/a$f;
.super LSa/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li3/a;->i(Le3/h;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field A:I

.field synthetic B:Ljava/lang/Object;

.field final synthetic C:Li3/a;

.field D:I

.field t:Ljava/lang/Object;

.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:Ljava/lang/Object;

.field x:Ljava/lang/Object;

.field y:Ljava/lang/Object;

.field z:Ljava/lang/Object;


# direct methods
.method constructor <init>(Li3/a;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li3/a$f;->C:Li3/a;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LSa/d;-><init>(LQa/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iput-object p1, p0, Li3/a$f;->B:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Li3/a$f;->D:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Li3/a$f;->D:I

    .line 9
    .line 10
    iget-object v0, p0, Li3/a$f;->C:Li3/a;

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    move-object v6, p0

    .line 18
    invoke-static/range {v0 .. v6}, Li3/a;->d(Li3/a;Le3/h;Lq3/f;Ljava/lang/Object;Lq3/o;Le3/j;LQa/e;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

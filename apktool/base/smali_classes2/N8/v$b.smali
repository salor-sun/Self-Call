.class final LN8/v$b;
.super LSa/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN8/v;->g(Lcom/android/billingclient/api/a;Ljava/util/List;Ljava/lang/String;LN8/h;LQa/e;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field t:Ljava/lang/Object;

.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:Ljava/lang/Object;

.field synthetic x:Ljava/lang/Object;

.field final synthetic y:LN8/v;

.field z:I


# direct methods
.method constructor <init>(LN8/v;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN8/v$b;->y:LN8/v;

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
    .locals 6

    .line 1
    iput-object p1, p0, LN8/v$b;->x:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LN8/v$b;->z:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LN8/v$b;->z:I

    .line 9
    .line 10
    iget-object v0, p0, LN8/v$b;->y:LN8/v;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    move-object v5, p0

    .line 17
    invoke-virtual/range {v0 .. v5}, LN8/v;->g(Lcom/android/billingclient/api/a;Ljava/util/List;Ljava/lang/String;LN8/h;LQa/e;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

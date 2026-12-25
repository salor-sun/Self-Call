.class public final Le6/h$a;
.super LWc/r;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le6/h;->E(LWc/a0;)LWc/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic r:Le6/h;


# direct methods
.method constructor <init>(LWc/a0;Le6/h;)V
    .locals 0

    .line 1
    iput-object p2, p0, Le6/h$a;->r:Le6/h;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LWc/r;-><init>(LWc/a0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public x(LWc/h;J)J
    .locals 9

    .line 1
    const-string v0, "sink"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, LWc/r;->x(LWc/h;J)J

    .line 7
    .line 8
    .line 9
    move-result-wide p1

    .line 10
    iget-object p3, p0, Le6/h$a;->r:Le6/h;

    .line 11
    .line 12
    const-wide/16 v0, -0x1

    .line 13
    .line 14
    cmp-long v0, p1, v0

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-static {p3}, Le6/h;->z(Le6/h;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    add-long/2addr v1, p1

    .line 23
    invoke-static {p3, v1, v2}, Le6/h;->B(Le6/h;J)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-static {p3}, Le6/h;->s(Le6/h;)Le6/f;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-static {p3}, Le6/h;->z(Le6/h;)J

    .line 31
    .line 32
    .line 33
    move-result-wide v4

    .line 34
    invoke-static {p3}, Le6/h;->u(Le6/h;)LHc/E;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-virtual {p3}, LHc/E;->j()J

    .line 39
    .line 40
    .line 41
    move-result-wide v6

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    const/4 p3, 0x1

    .line 45
    :goto_0
    move v8, p3

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/4 p3, 0x0

    .line 48
    goto :goto_0

    .line 49
    :goto_1
    invoke-interface/range {v3 .. v8}, Le6/f;->a(JJZ)V

    .line 50
    .line 51
    .line 52
    return-wide p1
.end method

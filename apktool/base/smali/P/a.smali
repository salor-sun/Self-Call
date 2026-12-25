.class public final synthetic LP/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LP/d;

.field public final synthetic r:LP/i;

.field public final synthetic s:LP/e;

.field public final synthetic t:Ljava/lang/String;

.field public final synthetic u:Ljava/lang/Object;

.field public final synthetic v:[Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LP/d;LP/i;LP/e;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP/a;->q:LP/d;

    iput-object p2, p0, LP/a;->r:LP/i;

    iput-object p3, p0, LP/a;->s:LP/e;

    iput-object p4, p0, LP/a;->t:Ljava/lang/String;

    iput-object p5, p0, LP/a;->u:Ljava/lang/Object;

    iput-object p6, p0, LP/a;->v:[Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LP/a;->q:LP/d;

    iget-object v1, p0, LP/a;->r:LP/i;

    iget-object v2, p0, LP/a;->s:LP/e;

    iget-object v3, p0, LP/a;->t:Ljava/lang/String;

    iget-object v4, p0, LP/a;->u:Ljava/lang/Object;

    iget-object v5, p0, LP/a;->v:[Ljava/lang/Object;

    invoke-static/range {v0 .. v5}, LP/b;->a(LP/d;LP/i;LP/e;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)LMa/D;

    move-result-object v0

    return-object v0
.end method

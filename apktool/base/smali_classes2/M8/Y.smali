.class public final synthetic LM8/Y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LM8/i0;

.field public final synthetic r:LM8/r;

.field public final synthetic s:Ljava/lang/String;

.field public final synthetic t:Ljava/lang/String;

.field public final synthetic u:Ljava/lang/String;

.field public final synthetic v:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(LM8/i0;LM8/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/Y;->q:LM8/i0;

    iput-object p2, p0, LM8/Y;->r:LM8/r;

    iput-object p3, p0, LM8/Y;->s:Ljava/lang/String;

    iput-object p4, p0, LM8/Y;->t:Ljava/lang/String;

    iput-object p5, p0, LM8/Y;->u:Ljava/lang/String;

    iput-object p6, p0, LM8/Y;->v:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LM8/Y;->q:LM8/i0;

    iget-object v1, p0, LM8/Y;->r:LM8/r;

    iget-object v2, p0, LM8/Y;->s:Ljava/lang/String;

    iget-object v3, p0, LM8/Y;->t:Ljava/lang/String;

    iget-object v4, p0, LM8/Y;->u:Ljava/lang/String;

    iget-object v5, p0, LM8/Y;->v:Ljava/util/List;

    invoke-static/range {v0 .. v5}, LM8/i0;->B(LM8/i0;LM8/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)LMa/D;

    move-result-object v0

    return-object v0
.end method

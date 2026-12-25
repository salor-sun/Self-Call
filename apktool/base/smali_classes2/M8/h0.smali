.class public final synthetic LM8/h0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LM8/i0;

.field public final synthetic r:LM8/O1;

.field public final synthetic s:Ljava/lang/String;

.field public final synthetic t:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(LM8/i0;LM8/O1;Ljava/lang/String;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/h0;->q:LM8/i0;

    iput-object p2, p0, LM8/h0;->r:LM8/O1;

    iput-object p3, p0, LM8/h0;->s:Ljava/lang/String;

    iput-object p4, p0, LM8/h0;->t:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LM8/h0;->q:LM8/i0;

    iget-object v1, p0, LM8/h0;->r:LM8/O1;

    iget-object v2, p0, LM8/h0;->s:Ljava/lang/String;

    iget-object v3, p0, LM8/h0;->t:Ljava/util/List;

    invoke-static {v0, v1, v2, v3}, LM8/i0;->r(LM8/i0;LM8/O1;Ljava/lang/String;Ljava/util/List;)LMa/D;

    move-result-object v0

    return-object v0
.end method

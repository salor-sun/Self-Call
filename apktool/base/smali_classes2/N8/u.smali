.class public final synthetic LN8/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Ljava/util/List;

.field public final synthetic r:LN8/v;

.field public final synthetic s:Ljava/util/List;

.field public final synthetic t:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;LN8/v;Ljava/util/List;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN8/u;->q:Ljava/util/List;

    iput-object p2, p0, LN8/u;->r:LN8/v;

    iput-object p3, p0, LN8/u;->s:Ljava/util/List;

    iput-object p4, p0, LN8/u;->t:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LN8/u;->q:Ljava/util/List;

    iget-object v1, p0, LN8/u;->r:LN8/v;

    iget-object v2, p0, LN8/u;->s:Ljava/util/List;

    iget-object v3, p0, LN8/u;->t:Ljava/lang/String;

    invoke-static {v0, v1, v2, v3}, LN8/v;->c(Ljava/util/List;LN8/v;Ljava/util/List;Ljava/lang/String;)LMa/D;

    move-result-object v0

    return-object v0
.end method

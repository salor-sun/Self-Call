.class public final synthetic LG/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LG/s;

.field public final synthetic r:LG/v0;


# direct methods
.method public synthetic constructor <init>(LG/s;LG/v0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG/o;->q:LG/s;

    iput-object p2, p0, LG/o;->r:LG/v0;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LG/o;->q:LG/s;

    iget-object v1, p0, LG/o;->r:LG/v0;

    invoke-static {v0, v1}, LG/s;->Y(LG/s;LG/v0;)LMa/D;

    move-result-object v0

    return-object v0
.end method

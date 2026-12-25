.class public final synthetic LX9/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LX9/i;

.field public final synthetic r:LX9/i;


# direct methods
.method public synthetic constructor <init>(LX9/i;LX9/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LX9/h;->q:LX9/i;

    iput-object p2, p0, LX9/h;->r:LX9/i;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LX9/h;->q:LX9/i;

    iget-object v1, p0, LX9/h;->r:LX9/i;

    invoke-static {v0, v1}, LX9/i;->a(LX9/i;LX9/i;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.class public final synthetic LZ9/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LZ9/e;


# direct methods
.method public synthetic constructor <init>(LZ9/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ9/d;->q:LZ9/e;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LZ9/d;->q:LZ9/e;

    invoke-static {v0}, LZ9/e;->g(LZ9/e;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

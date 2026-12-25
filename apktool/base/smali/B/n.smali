.class public final synthetic LB/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LG/z0;


# direct methods
.method public synthetic constructor <init>(LG/z0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/n;->q:LG/z0;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LB/n;->q:LG/z0;

    invoke-static {v0}, LB/o;->h(LG/z0;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

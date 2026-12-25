.class public final synthetic Le3/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lh3/j$a;

.field public final synthetic r:Lib/d;


# direct methods
.method public synthetic constructor <init>(Lh3/j$a;Lib/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/g;->q:Lh3/j$a;

    iput-object p2, p0, Le3/g;->r:Lib/d;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Le3/g;->q:Lh3/j$a;

    iget-object v1, p0, Le3/g;->r:Lib/d;

    invoke-static {v0, v1}, Le3/h$a;->d(Lh3/j$a;Lib/d;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

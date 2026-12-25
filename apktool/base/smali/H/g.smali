.class public final synthetic LH/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LG/b;

.field public final synthetic r:LG/D1;

.field public final synthetic s:LH/f;


# direct methods
.method public synthetic constructor <init>(LG/b;LG/D1;LH/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH/g;->q:LG/b;

    iput-object p2, p0, LH/g;->r:LG/D1;

    iput-object p3, p0, LH/g;->s:LH/f;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LH/g;->q:LG/b;

    iget-object v1, p0, LH/g;->r:LG/D1;

    iget-object v2, p0, LH/g;->s:LH/f;

    invoke-static {v0, v1, v2}, LH/h;->a(LG/b;LG/D1;LH/f;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

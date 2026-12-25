.class public final synthetic Laa/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Laa/b;

.field public final synthetic r:Ljava/lang/Class;


# direct methods
.method public synthetic constructor <init>(Laa/b;Ljava/lang/Class;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Laa/a;->q:Laa/b;

    iput-object p2, p0, Laa/a;->r:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Laa/a;->q:Laa/b;

    iget-object v1, p0, Laa/a;->r:Ljava/lang/Class;

    invoke-static {v0, v1}, Laa/b;->a(Laa/b;Ljava/lang/Class;)LMa/D;

    move-result-object v0

    return-object v0
.end method

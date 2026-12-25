.class public final synthetic Lu/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lbb/D;

.field public final synthetic r:Lu/k;


# direct methods
.method public synthetic constructor <init>(Lbb/D;Lu/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu/j;->q:Lbb/D;

    iput-object p2, p0, Lu/j;->r:Lu/k;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lu/j;->q:Lbb/D;

    iget-object v1, p0, Lu/j;->r:Lu/k;

    invoke-static {v0, v1}, Lu/k;->S1(Lbb/D;Lu/k;)LMa/D;

    move-result-object v0

    return-object v0
.end method

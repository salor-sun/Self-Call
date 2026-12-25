.class public final synthetic LS/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LS/h;

.field public final synthetic r:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LS/h;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS/g;->q:LS/h;

    iput-object p2, p0, LS/g;->r:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LS/g;->q:LS/h;

    iget-object v1, p0, LS/g;->r:Ljava/lang/Object;

    invoke-static {v0, v1}, LS/h;->d(LS/h;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

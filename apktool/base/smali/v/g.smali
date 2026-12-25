.class public final synthetic Lv/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:Lv/j;


# direct methods
.method public synthetic constructor <init>(Lv/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv/g;->q:Lv/j;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lv/g;->q:Lv/j;

    invoke-static {v0}, Lv/j$a;->e(Lv/j;)LMa/D;

    move-result-object v0

    return-object v0
.end method

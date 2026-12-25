.class public final synthetic Lv/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/o;


# instance fields
.field public final synthetic q:Lv/j;

.field public final synthetic r:Lj0/d;


# direct methods
.method public synthetic constructor <init>(Lv/j;Lj0/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv/e;->q:Lv/j;

    iput-object p2, p0, Lv/e;->r:Lj0/d;

    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lv/e;->q:Lv/j;

    iget-object v1, p0, Lv/e;->r:Lj0/d;

    check-cast p1, Li0/C;

    check-cast p2, Li0/C;

    check-cast p3, LZ/e;

    invoke-static {v0, v1, p1, p2, p3}, Lv/j$a;->d(Lv/j;Lj0/d;Li0/C;Li0/C;LZ/e;)LMa/D;

    move-result-object p1

    return-object p1
.end method

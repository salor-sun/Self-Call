.class public final synthetic Lv/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lv/k;

.field public final synthetic r:Lv/o;


# direct methods
.method public synthetic constructor <init>(Lv/k;Lv/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv/n;->q:Lv/k;

    iput-object p2, p0, Lv/n;->r:Lv/o;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lv/n;->q:Lv/k;

    iget-object v1, p0, Lv/n;->r:Lv/o;

    check-cast p1, Lv/b$b;

    invoke-static {v0, v1, p1}, Lv/o$a;->z(Lv/k;Lv/o;Lv/b$b;)LMa/D;

    move-result-object p1

    return-object p1
.end method

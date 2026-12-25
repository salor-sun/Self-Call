.class final Lv0/s$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv0/s;->c(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lv0/g;


# direct methods
.method constructor <init>(Lv0/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv0/s$a;->r:Lv0/g;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lv0/C;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv0/s$a;->r:Lv0/g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv0/g;->p()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {p1, v0}, Lv0/A;->q(Lv0/C;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lv0/C;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lv0/s$a;->a(Lv0/C;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method

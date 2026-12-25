.class final Lo0/g$a$g;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo0/g$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# static fields
.field public static final r:Lo0/g$a$g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lo0/g$a$g;

    .line 2
    .line 3
    invoke-direct {v0}, Lo0/g$a$g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lo0/g$a$g;->r:Lo0/g$a$g;

    .line 7
    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lbb/p;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(Lo0/g;Landroidx/compose/ui/platform/d1;)V
    .locals 0

    .line 1
    invoke-interface {p1, p2}, Lo0/g;->i(Landroidx/compose/ui/platform/d1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo0/g;

    .line 2
    .line 3
    check-cast p2, Landroidx/compose/ui/platform/d1;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lo0/g$a$g;->a(Lo0/g;Landroidx/compose/ui/platform/d1;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method

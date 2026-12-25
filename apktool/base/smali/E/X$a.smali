.class final LE/X$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/X;->g(Landroidx/compose/ui/e;LE/Y;Ljava/util/Map;Lv/s;ZZLw/k;Lkotlin/jvm/functions/Function2;LE/H;FILjava/lang/Object;)Landroidx/compose/ui/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# static fields
.field public static final r:LE/X$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LE/X$a;

    .line 2
    .line 3
    invoke-direct {v0}, LE/X$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE/X$a;->r:LE/X$a;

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
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)LE/B;
    .locals 1

    .line 1
    new-instance p1, LE/B;

    .line 2
    .line 3
    const/16 p2, 0x38

    .line 4
    .line 5
    int-to-float p2, p2

    .line 6
    invoke-static {p2}, LK0/h;->j(F)F

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-direct {p1, p2, v0}, LE/B;-><init>(FLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LE/X$a;->a(Ljava/lang/Object;Ljava/lang/Object;)LE/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

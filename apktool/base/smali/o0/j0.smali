.class public final Lo0/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/o0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo0/j0$b;
    }
.end annotation


# static fields
.field public static final r:Lo0/j0$b;

.field public static final s:I

.field private static final t:Lkotlin/jvm/functions/Function1;


# instance fields
.field private final q:Lo0/h0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo0/j0$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo0/j0$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lo0/j0;->r:Lo0/j0$b;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lo0/j0;->s:I

    .line 12
    .line 13
    sget-object v0, Lo0/j0$a;->r:Lo0/j0$a;

    .line 14
    .line 15
    sput-object v0, Lo0/j0;->t:Lkotlin/jvm/functions/Function1;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Lo0/h0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo0/j0;->q:Lo0/h0;

    .line 5
    .line 6
    return-void
.end method

.method public static final synthetic a()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    sget-object v0, Lo0/j0;->t:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public final b()Lo0/h0;
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/j0;->q:Lo0/h0;

    .line 2
    .line 3
    return-object v0
.end method

.method public y0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lo0/j0;->q:Lo0/h0;

    .line 2
    .line 3
    invoke-interface {v0}, Lo0/j;->e0()Landroidx/compose/ui/e$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->t1()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

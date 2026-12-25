.class public abstract Lbb/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lib/o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lbb/K$a;
    }
.end annotation


# static fields
.field public static final q:Lbb/K$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lbb/K$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lbb/K$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lbb/K;->q:Lbb/K$a;

    .line 8
    .line 9
    return-void
.end method

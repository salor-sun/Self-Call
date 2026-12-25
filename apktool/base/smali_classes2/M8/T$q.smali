.class public abstract LM8/T$q;
.super LM8/T;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM8/T;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "q"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM8/T$q$a;
    }
.end annotation


# static fields
.field public static final w:LM8/T$q$a;

.field public static final x:I

.field private static final y:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM8/T$q$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM8/T$q$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM8/T$q;->w:LM8/T$q$a;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, LM8/T$q;->x:I

    .line 12
    .line 13
    sget-object v0, LM8/x;->Y:LM8/x;

    .line 14
    .line 15
    invoke-virtual {v0}, LM8/x;->f()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, LM8/T$q;->y:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public static final synthetic k()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LM8/T$q;->y:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.class public interface abstract LG/r0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQa/i$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG/r0$a;,
        LG/r0$b;
    }
.end annotation


# static fields
.field public static final b:LG/r0$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LG/r0$b;->q:LG/r0$b;

    .line 2
    .line 3
    sput-object v0, LG/r0;->b:LG/r0$b;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public getKey()LQa/i$c;
    .locals 1

    .line 1
    sget-object v0, LG/r0;->b:LG/r0$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract z(Lkotlin/jvm/functions/Function1;LQa/e;)Ljava/lang/Object;
.end method

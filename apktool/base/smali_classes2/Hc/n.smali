.class public interface abstract LHc/n;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LHc/n$a;
    }
.end annotation


# static fields
.field public static final a:LHc/n$a;

.field public static final b:LHc/n;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LHc/n$a;->a:LHc/n$a;

    .line 2
    .line 3
    sput-object v0, LHc/n;->a:LHc/n$a;

    .line 4
    .line 5
    new-instance v0, LHc/n$a$a;

    .line 6
    .line 7
    invoke-direct {v0}, LHc/n$a$a;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, LHc/n;->b:LHc/n;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public abstract b(LHc/u;)Ljava/util/List;
.end method

.method public abstract c(LHc/u;Ljava/util/List;)V
.end method

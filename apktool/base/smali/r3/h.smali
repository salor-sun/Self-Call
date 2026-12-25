.class public interface abstract Lr3/h;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr3/h$a;
    }
.end annotation


# static fields
.field public static final a:Lr3/h$a;

.field public static final b:Lr3/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lr3/h$a;->a:Lr3/h$a;

    .line 2
    .line 3
    sput-object v0, Lr3/h;->a:Lr3/h$a;

    .line 4
    .line 5
    sget-object v0, Lr3/f;->d:Lr3/f;

    .line 6
    .line 7
    invoke-static {v0}, Lr3/i;->a(Lr3/f;)Lr3/h;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lr3/h;->b:Lr3/h;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public abstract a(LQa/e;)Ljava/lang/Object;
.end method

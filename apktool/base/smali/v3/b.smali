.class public interface abstract Lv3/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv3/b$a;
    }
.end annotation


# static fields
.field public static final a:Lv3/b$a;

.field public static final b:Lv3/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lv3/b$a;->a:Lv3/b$a;

    .line 2
    .line 3
    sput-object v0, Lv3/b;->a:Lv3/b$a;

    .line 4
    .line 5
    new-instance v0, Lv3/a;

    .line 6
    .line 7
    invoke-direct {v0}, Lv3/a;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lv3/b;->b:Lv3/b;

    .line 11
    .line 12
    return-void
.end method

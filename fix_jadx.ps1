$ErrorActionPreference = "Stop"
$root = "d:\jiujieScan\app\src\main\java"
$utf8 = New-Object System.Text.UTF8Encoding $false

function Write-JavaFile($path, $text) {
    [System.IO.File]::WriteAllText($path, $text, $utf8)
}

function Fix-ExceptionAssignments([string]$content) {
    for ($n = 2; $n -le 9; $n++) {
        $content = $content -replace "e = e$n;\s*\r?\n(\s*)Log\.e\(([^,]+),\s*([^,]+),\s*e\)", "Log.e(`$2, `$3, e$n)"
        $content = $content -replace "e = e$n;\s*\r?\n(\s*)Log\.w\(([^,]+),\s*([^,]+),\s*e\)", "Log.w(`$2, `$3, e$n)"
        $content = $content -replace "e = e$n;\s*\r?\n(\s*)Log\.i\(([^,]+),\s*([^,]+),\s*e\)", "Log.i(`$2, `$3, e$n)"
    }
    $content = $content -replace "\s*e = e;\s*\r?\n", "`r`n"
    return $content
}

function Fix-OrphanThrowableCatches([string]$content) {
    $content = $content -replace "\} catch \(Throwable th2\) \{ throw th2; \}\s*\} catch \(Throwable th3\) \{ throw th3; \}", "}"
    $content = $content -replace "\} catch \(Throwable th2\) \{\s*th = th2;\s*_statement = _statement2;\s*\}", ""
    $content = $content -replace "\} catch \(Throwable th3\) \{\s*th = th3;\s*_statement = _statement2;\s*\}", ""
    $content = $content -replace "\} catch \(Throwable th4\) \{\s*th = th4;\s*_statement = _statement2;\s*\}", ""
    $content = $content -replace "catch \(Throwable th\) \{\s*th = th;\s*", "catch (Throwable th) {`r`n                        "
    $content = $content -replace " throws Throwable", ""
    return $content
}

function Fix-PlaceholderLambdas([string]$content) {
    foreach ($n in @(17,21,41,54,59,60,61)) {
        $pattern = "PlaceholderFragment\.this\.(lambda\`$[^\r\n]+\`$PlaceholderFragment\`$$n)"
        $content = [regex]::Replace($content, $pattern, "AnonymousClass$n.this.`$1")
    }
    return $content
}

$changed = @()

# Delete stale imagepicker R.java
$rPath = Join-Path $root "com\lcw\library\imagepicker\R.java"
if (Test-Path $rPath) {
    Remove-Item $rPath -Force
    Write-Host "Deleted imagepicker R.java"
}

Get-ChildItem -Path $root -Recurse -Filter "*.java" | ForEach-Object {
    $text = [System.IO.File]::ReadAllText($_.FullName)
    $orig = $text

    switch ($_.Name) {
        "BulkScanAdapter.java" {
            $text = $text.Replace("BulkScanAdapter.this.lambda`$new`$0`$BulkScanAdapter`$ScanRecordViewHolder", "ScanRecordViewHolder.this.lambda`$new`$0`$BulkScanAdapter`$ScanRecordViewHolder")
        }
        "PendingScanAdapter.java" {
            $text = $text.Replace("PendingScanAdapter.this.lambda`$new`$0`$PendingScanAdapter`$ViewHolder", "ViewHolder.this.lambda`$new`$0`$PendingScanAdapter`$ViewHolder")
        }
        "PendingScanListActivity.java" {
            $text = $text.Replace("PendingScanListActivity.this.lambda`$", "AnonymousClass1.this.lambda`$")
        }
        "BaiduOCRRecognizer.java" {
            $text = $text.Replace("BaiduOCRRecognizer.this.lambda`$onResponse`$0`$BaiduOCRRecognizer`$2", "AnonymousClass2.this.lambda`$onResponse`$0`$BaiduOCRRecognizer`$2")
            $text = Fix-ExceptionAssignments $text
            $text = $text -replace "while \(r0\.hasNext\(\)\) \{\s*\r?\n\s*String str11 = str2;\s*\r?\n\s*Log\.i\(TAG, `"最终产品: `" \+ product\.productName", "for (ProductInfo product : products) {`r`n                                    String str11 = str2;`r`n                                    Log.i(TAG, `"最终产品: `" + product.productName"
        }
        "OptimizedScanExample.java" {
            $text = $text.Replace("OptimizedScanExample.this.lambda`$onSuccess`$0`$OptimizedScanExample`$2", "AnonymousClass2.this.lambda`$onSuccess`$0`$OptimizedScanExample`$2")
        }
        "PlaceholderFragment.java" {
            $text = Fix-PlaceholderLambdas $text
        }
        "SERVICEDATAHANDLER.java" {
            $text = $text -replace "0 == 0", "!callbackTriggered"
            $text = $text -replace "-1 != -1", "sessionId != -1"
            $text = $text -replace "-1 > 0", "sessionId2 > 0"
            $text = $text -replace "if \(!callbackTriggered && sessionId2 == -1", "if (!callbackTriggered && false"
            $text = $text -replace "if \(!callbackTriggered && sessionId == -1", "if (!callbackTriggered && sessionId == -1"
            $text = Fix-ExceptionAssignments $text
            $text = $text -replace "\} catch \(Exception e3\) \{\s*e = e3;\s*\}", "} catch (Exception e3) {`r`n            Log.e(`"SERVICEDATAHANDLER`", `"补传任务执行失败`", e3);`r`n        }"
            $text = $text -replace "\} catch \(Exception e5\) \{\s*e = e5;\s*\}", "} catch (Exception e5) {`r`n            Log.e(`"SERVICEDATAHANDLER`", `"更新上传状态失败`", e5);`r`n        }"
            $text = $text -replace "\} catch \(Throwable th7\) \{\s*th = th7;\s*str = `"SERVICEDATAHANDLER`";\s*str2 = str4;\s*\}", "} catch (Throwable th7) {`r`n            notifyUploadTracker(sessionId, success);`r`n            Log.i(`"SERVICEDATAHANDLER`", `"上传完成 - sessionId=`" + sessionId + `", barcode=`" + barcode + `", success=`" + success + `", error=`" + errorMessage);`r`n            throw th7;`r`n        }"
            $text = $text -replace "th = th2;\s*\r?\n(\s*)if \(!callbackTriggered\)", "if (!callbackTriggered)"
            $text = $text -replace "th = th;\s*\r?\n(\s*)if \(!callbackTriggered\)", "if (!callbackTriggered)"
            $text = $text.Replace("UploadRetryTracker.this.lambda`$finish`$0$SERVICEDATAHANDLER`$UploadRetryTracker", "UploadRetryTracker.this.lambda`$finish`$0$SERVICEDATAHANDLER`$UploadRetryTracker")
        }
        "ExcelUtil.java" {
            $text = $text -replace "throw th;", "if (th instanceof RuntimeException) { throw (RuntimeException) th; } else if (th instanceof Error) { throw (Error) th; } else { throw new RuntimeException(th); }"
        }
        "PageViewModel.java" {
            $text = $text -replace 'Transformations\.map\(mutableLiveData, new Function<Integer, String>\(\) \{.*?\}\);', 'mutableLiveData;`r`n        this.mText = Transformations.map(this.mIndex, index -> "");'
        }
        "StudentDataBase_Impl.java" {
            $text = $text.Replace("protected void onCreate(SupportSQLiteDatabase _db)", "public void onCreate(SupportSQLiteDatabase _db)")
            $text = $text.Replace("protected RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase _db)", "public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase _db)")
            $text = Fix-OrphanThrowableCatches $text
        }
        "ImagePickerActivity.java" {
            $text = $text -replace "public void onMediaClick\(View view, int position\) throws XmlPullParserException, IOException", "public void onMediaClick(View view, int position)"
            $text = $text -replace "public void onMediaCheck\(View view, int position\) throws XmlPullParserException, IOException", "public void onMediaCheck(View view, int position)"
        }
        "ImagePreActivity.java" {
            $text = $text -replace "public void onClick\(View v\) throws XmlPullParserException, IOException", "public void onClick(View v)"
        }
    }

    if ($_.Name -like "*Dao_Impl.java") {
        $text = Fix-OrphanThrowableCatches $text
    }

    if ($text -ne $orig) {
        Write-JavaFile $_.FullName $text
        $changed += $_.Name
    }
}

Write-Host "Fixed $($changed.Count) files:"
$changed | ForEach-Object { Write-Host "  $_" }

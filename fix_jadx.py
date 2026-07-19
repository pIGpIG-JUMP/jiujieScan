import re
from pathlib import Path

ROOT = Path(r"d:\jiujieScan\app\src\main\java\com\jiujie")

ORPHAN_CATCH = re.compile(
    r"\n\s*\} catch \(Throwable th2\) \{\n\s*th = th2;\n\s*_statement = _statement2;\n\s*\}\n\s*\} catch \(Throwable th3\) \{\n\s*th = th3;\n\s*_statement = _statement2;\n\s*\}",
    re.MULTILINE,
)


def fix_exception_scope(content: str) -> str:
    lines = content.splitlines(keepends=True)
    result = []
    i = 0
    while i < len(lines):
        line = lines[i]
        if re.match(r"\s*\} catch \(Exception e2\) \{\s*$", line):
            block = [line]
            i += 1
            while i < len(lines) and not re.match(r"\s*\}\s*$", lines[i]):
                block.append(lines[i])
                i += 1
            if i < len(lines):
                block.append(lines[i])
            block_text = "".join(block)
            if "e = e2" in block_text:
                j = i + 1
                uses_e = False
                while j < len(lines):
                    next_line = lines[j]
                    if re.match(r"\s*(public|private|protected|static|@|\})", next_line):
                        break
                    if re.search(r"\be\b", next_line) and "catch" not in next_line:
                        uses_e = True
                        break
                    j += 1
                if uses_e:
                    result.append("        Exception e = null;\n")
        result.append(line)
        i += 1
    return "".join(result)


def fix_bulk_scan_fragment(content: str) -> str:
    for n in range(2, 6):
        content = content.replace(
            f"BulkScanFragment.this.lambda",
            f"AnonymousClass{n}.this.lambda",
        )
    # setupListeners methods are on BulkScanFragment itself
    content = content.replace(
        "AnonymousClass2.this.lambda$setupListeners",
        "BulkScanFragment.this.lambda$setupListeners",
    )
    content = content.replace(
        "AnonymousClass3.this.lambda$setupListeners",
        "BulkScanFragment.this.lambda$setupListeners",
    )
    content = content.replace(
        "AnonymousClass4.this.lambda$setupListeners",
        "BulkScanFragment.this.lambda$setupListeners",
    )
    content = content.replace(
        "AnonymousClass5.this.lambda$setupListeners",
        "BulkScanFragment.this.lambda$setupListeners",
    )
    return content


def fix_service_data_handler(content: str) -> str:
    return content.replace(
        "SERVICEDATAHANDLER.this.lambda$finish$0$SERVICEDATAHANDLER$UploadRetryTracker",
        "UploadRetryTracker.this.lambda$finish$0$SERVICEDATAHANDLER$UploadRetryTracker",
    )


def process_file(path: Path) -> bool:
    text = path.read_text(encoding="utf-8")
    original = text
    if path.name.endswith("Dao_Impl.java"):
        text = ORPHAN_CATCH.sub("", text)
    if "e = e2" in text or "e = e3" in text:
        text = fix_exception_scope(text)
    if path.name == "BulkScanFragment.java":
        text = fix_bulk_scan_fragment(text)
    if path.name == "SERVICEDATAHANDLER.java":
        text = fix_service_data_handler(text)
    if text != original:
        path.write_text(text, encoding="utf-8", newline="\n")
        return True
    return False


changed = []
for java_file in ROOT.rglob("*.java"):
    if process_file(java_file):
        changed.append(str(java_file.relative_to(ROOT)))

print(f"fixed {len(changed)} files")
for name in changed:
    print(name)

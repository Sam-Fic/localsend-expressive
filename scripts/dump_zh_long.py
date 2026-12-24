"""Dump every zh-CN string longer than N chars, for copy review."""
import re
import sys

PATH = 'shared/src/commonMain/kotlin/dev/kurokawa/localsend/expressive/ui/UiStrings.kt'
LIMIT = int(sys.argv[1]) if len(sys.argv) > 1 else 24

src = open(PATH, encoding='utf-8').read()
start = src.index('"zh-CN" to UiStrings(mapOf(')
end = src.index('"zh-HK" to UiStrings(mapOf(')
block = src[start:end]

pat = re.compile(r'"(\w+)" to "((?:[^"\\]|\\.)*)"')
for m in pat.finditer(block):
    key, val = m.group(1), m.group(2)
    if len(val) >= LIMIT:
        print(f'{key} | {val}')

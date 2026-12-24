"""List UiStrings getters that no other Kotlin file references."""
import glob
import re

UI = 'shared/src/commonMain/kotlin/dev/kurokawa/localsend/expressive/ui/UiStrings.kt'
src = open(UI, encoding='utf-8').read()
names = re.findall(r'val (\w+):\s*String', src)

blob = []
for p in glob.glob('**/*.kt', recursive=True):
    if p.replace(chr(92), '/').endswith('ui/UiStrings.kt'):
        continue
    blob.append(open(p, encoding='utf-8').read())
blob = '\n'.join(blob)

unused = [n for n in names if not re.search(r'\b' + n + r'\b', blob)]
print(len(names), 'getters;', len(unused), 'unused')
for n in unused:
    print(' ', n)

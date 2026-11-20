import re, sys

p = 'shared/src/commonMain/kotlin/dev/kurokawa/localsend/expressive/ui/App.kt'
lines = open(p, encoding='utf-8').read().split('\n')
depth = 0
inblock = False
report = []

BS = chr(92)
DQ = chr(34)
SQ = chr(39)


def strip_line(s, inblock):
    out = []
    j = 0
    n = len(s)
    while j < n:
        if inblock:
            k = s.find('*/', j)
            if k == -1:
                return ''.join(out), True
            inblock = False
            j = k + 2
            continue
        c = s[j]
        if c == '/' and j + 1 < n and s[j + 1] == '*':
            inblock = True
            j += 2
            continue
        if c == '/' and j + 1 < n and s[j + 1] == '/':
            break
        if c == DQ:
            j += 1
            while j < n:
                if s[j] == BS:
                    j += 2
                    continue
                if s[j] == DQ:
                    j += 1
                    break
                j += 1
            continue
        if c == SQ:
            j += 1
            while j < n:
                if s[j] == BS:
                    j += 2
                    continue
                if s[j] == SQ:
                    j += 1
                    break
                j += 1
            continue
        out.append(c)
        j += 1
    return ''.join(out), inblock


for idx, l in enumerate(lines, 1):
    stripped, inblock = strip_line(l, inblock)
    if re.match(r'^(private |internal |public |)fun ', l) and depth != 0:
        report.append((idx, depth, l[:70]))
    depth += stripped.count('{') - stripped.count('}')

print('final depth', depth)
for r in report[:30]:
    print('BAD', r)

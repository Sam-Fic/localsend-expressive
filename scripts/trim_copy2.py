"""Finish the copy trim: English defaults + whitespace-only line cleanup."""
import re

PATH = 'shared/src/commonMain/kotlin/dev/kurokawa/localsend/expressive/ui/UiStrings.kt'
src = open(PATH, encoding='utf-8').read()

PAIRS = [
    ('pickDeviceFirst',
     'Pick a device first — the text goes to the selected device.',
     'Pick a device first.'),
    ('hotspotAssignedNote',
     "Android assigns the hotspot's name and password itself — regular apps can't choose them. "
     "Start the hotspot and the connection card shows the name and password that actually took effect, "
     "with a QR code to join.",
     'Android assigns the hotspot name and password itself — the connection card shows '
     'the ones that took effect.'),
    ('locationOffNote',
     "Location is off — Android hides nearby networks and can block Wi-Fi Direct while it's off.",
     'Location is off — Android hides nearby networks and may block Wi-Fi Direct.'),
    ('inputSettingsRemoteNote',
     'These settings live in input-from-web on the computer; the web page and this screen share them.',
     'These settings live on the computer; the web page and this screen share them.'),
]

for key, old, new in PAIRS:
    for needle, repl in (
        ('v("%s", "%s")' % (key, old), 'v("%s", "%s")' % (key, new)),
        ('"%s",\n        "%s",' % (key, old), '"%s",\n        "%s",' % (key, new)),
    ):
        if needle in src:
            src = src.replace(needle, repl)
            break
    else:
        print('  MISS', key)

lines = ['' if l.strip() == '' else l.rstrip() for l in src.split('\n')]
src = '\n'.join(lines)
open(PATH, 'w', encoding='utf-8', newline='').write(src)
print('done')

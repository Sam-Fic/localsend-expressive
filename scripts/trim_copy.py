"""One-off: drop dead UiStrings getters/entries and tighten verbose zh/es/en copy."""
import re

PATH = 'shared/src/commonMain/kotlin/dev/kurokawa/localsend/expressive/ui/UiStrings.kt'
src = open(PATH, encoding='utf-8').read()

DEAD = [
    'devicesFindEachOther', 'inFileBrowser', 'skipAcceptPromptEveryone',
    'splashAndMotion', 'startHotspotNote', 'advancedSectionsNote',
    'tapAvatarToChange',
]

# key -> {old: new} replacements, applied to the quoted value after the key.
TIGHTEN = {
    'pickDeviceFirst': {
        'Pick a device first — the text goes to the selected device.': 'Pick a device first.',
        'Elige primero un dispositivo — el texto va al dispositivo seleccionado.': 'Elige primero un dispositivo.',
        '请先选择一台设备——文本将发送到所选设备。': '请先选择一台设备',
        '請先選擇一臺裝置——文本將傳送到所選裝置。': '請先選擇一臺裝置',
        '請先選擇一台裝置——文本將傳送到所選裝置。': '請先選擇一台裝置',
    },
    'hotspotAssignedNote': {
        "Android assigns the hotspot's name and password itself — regular apps can't choose them. "
        "Start the hotspot and the connection card shows the name and password that actually took effect, "
        "with a QR code to join.":
            'Android assigns the hotspot name and password itself — the connection card shows '
            'the ones that took effect.',
        'Android asigna el nombre y la contraseña del punto de acceso por sí mismo — las apps normales no pueden elegirlos. '
        'Inicia el punto de acceso y la tarjeta de conexión muestra el nombre y la contraseña que realmente se aplicaron, '
        'con un código QR para unirse.':
            'Android asigna el nombre y la contraseña del punto de acceso; la tarjeta de conexión '
            'muestra los que se aplicaron.',
        '热点名称和密码由 Android 自动分配——普通应用无法自行选择。开启热点后，连接卡片会显示实际生效的名称和密码，并提供加入用的二维码。':
            '名称和密码由 Android 分配，连接卡片会显示实际生效的那一组。',
        '熱點名稱和密碼由 Android 自動分配——普通應用程式無法自行選擇。開啟熱點後，連接卡片會顯示實際生效的名稱和密碼，並提供加入用的二維碼。':
            '名稱和密碼由 Android 分配，連線卡片會顯示實際生效的那一組。',
    },
    'locationOffNote': {
        'Location is off — Android hides nearby networks when location is off, and may block Wi-Fi Direct.':
            'Location is off — Android hides nearby networks and may block Wi-Fi Direct.',
        '定位已关闭——Android 会在定位关闭时隐藏附近网络，并可能阻止 Wi-Fi 直连。':
            '定位已关闭——Android 会隐藏附近网络，并可能阻止 Wi-Fi 直连。',
        '定位已關閉——Android 會在定位關閉時隱藏附近網路，並可能阻止 Wi-Fi 直連。':
            '定位已關閉——Android 會隱藏附近網路，並可能阻止 Wi-Fi 直連。',
    },
    'inputSettingsRemoteNote': {
        "These settings live on the computer's input-from-web; the web page and this screen share them.":
            'These settings live on the computer; the web page and this screen share them.',
        'Estos ajustes viven en input-from-web del ordenador; la página web y esta pantalla los comparten.':
            'Estos ajustes viven en el ordenador; la página web y esta pantalla los comparten.',
        '这些设置保存在电脑端 input-from-web，网页与这里共用同一份。':
            '设置保存在电脑端，与网页共用同一份。',
        '這些設定保存在電腦端 input-from-web，網頁與這裡共用同一份。':
            '設定保存在電腦端，與網頁共用同一份。',
    },
}

lines = [l for l in src.split('\n')
         if not any(l.strip().startswith('val ' + k + ':') for k in DEAD)]
src = '\n'.join(lines)


def drop_entry(s, key):
    needle = '"' + key + '" to "'
    while True:
        i = s.find(needle)
        if i < 0:
            return s
        j = i + len(needle)
        while j < len(s):
            if s[j] == chr(92):
                j += 2
                continue
            if s[j] == '"':
                break
            j += 1
        j += 1
        k = j
        while k < len(s) and s[k] == ' ':
            k += 1
        if k < len(s) and s[k] == ',':
            k += 1
            if k < len(s) and s[k] == ' ':
                k += 1
        s = s[:i] + s[k:]


def replace_value(s, key, old, new):
    needle = '"' + key + '" to "' + old + '"'
    n = s.count(needle)
    if n == 0:
        print('  MISS', key, old[:24])
    return s.replace(needle, '"' + key + '" to "' + new + '"')


for k in DEAD:
    src = drop_entry(src, k)

for k, table in TIGHTEN.items():
    for old, new in table.items():
        src = replace_value(src, k, old, new)

open(PATH, 'w', encoding='utf-8', newline='').write(src)
print('lines', src.count('\n') + 1)
for k in DEAD:
    print(k, src.count('"' + k + '"'))

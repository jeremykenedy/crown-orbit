# Host integration contract

| Field | Value |
| --- | --- |
| Saver ID | `crown-orbit` |
| Repository | `jeremykenedy/crown-orbit` |
| Package | `com.jeremykenedy.crownorbit` |
| Dream | `com.jeremykenedy.crownorbit/.CrownDreamService` |
| Settings | `com.jeremykenedy.crownorbit/.SettingsActivity` |
| APK | `crown-orbit.apk` |
| Checksum | `crown-orbit.apk.sha256` |
| Preview | `res/drawable-nodpi/screensaver_preview.jpg` |
| Schema | `content://com.jeremykenedy.crownorbit.settings/schema` |
| Values | `content://com.jeremykenedy.crownorbit.settings/settings` |

Use [the 1.0.0 release](https://github.com/jeremykenedy/crown-orbit/releases/tag/v1.0.0) and verify the APK against its checksum. The signing certificate SHA256 is `9e74722f10146c9fecc2d2a4a1d85a4511bed1285f186c11575b2f66635b2bf5`.

Query the provider for accepted values, then write one key at a time. Settings apply when the next preview or dream begins.

```sh
adb -s YOUR_TV_IP:5555 shell content query --uri content://com.jeremykenedy.crownorbit.settings/schema
adb -s YOUR_TV_IP:5555 shell content update --uri content://com.jeremykenedy.crownorbit.settings/settings --bind key:s:palette --bind value:s:midnight
```

The provider exposes only visual preferences. Fire TV UI discovers the installed DreamService independently of its download catalog. For a new catalog pin, check the exact release size and digest, regenerate the preview from the reviewed scene, and verify selection, preview and Back on TV. The Toolkit registry uses the same ID, component and APK name.

The preview activity is `com.jeremykenedy.crownorbit/.PreviewActivity`. API 23 is the minimum. The Apache-2.0 release APK has 70565 bytes. Its SHA-256 digest is `cefe43e1b0c7657d25a027250925415f2d43e1aa5c6d1fcdc3a9902783d9b9d9`.

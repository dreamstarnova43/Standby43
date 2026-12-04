# Standby43

Android TV Box için açılışta 3 dakikalık geri sayım gösteren uygulama.

## Özellikler

- Kurulumdan sonra TV Box açıldığında uygulamayı başlatmaya çalışır
- Açılışta 3 dakikalık geri sayım gösterir
- Herhangi bir tuşa basılınca uygulamadan çıkar
- Süre dolunca kullanılabiliyorsa `DevicePolicyManager.lockNow()` ile ekrana kilitlenebilir
- Standart kullanıcı izniyle gerçek standby veya kapatma garanti edilmez

## Derleme

Bu proje Android Gradle Plugin ve Gradle Wrapper kullanır. Android Studio'da klasörü açın, **Build > Build APK(s)** veya terminalde aşağıdaki komutu çalıştırın:

```bash
./gradlew assembleDebug
```

APK çıktısı: `app/build/outputs/apk/debug/app-debug.apk`

## Cihazda kurulum

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

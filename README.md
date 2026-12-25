# Testing final project

Учебный проект по UI-автоматизации тестирования веб-версии и Android-приложения Wikipedia.

## Технологический стек

1. **JDK 17+**.
2. **Apache Maven 3.9+**.
3. **Браузер:** Google Chrome/Mozilla Firefox (драйвер загружается автоматически через WebDriverManager).
4. **Для мобильных тестов:**
   - Node.js и Appium Server.
   - Android Studio / Android SDK.
   - Запущенный Android-эмулятор через Android Studio.
   - Официальное приложение Wikipedia, установленное на эмулируемое устройство.

## Структура проекта

- `src/test/java/com/testing/pages/web` — Page Object для веб-страниц (`BaseWebPage`, `WikiPortalPage`, `WikiArticlePage`).
- `src/test/java/com/testing/pages/mobile` — Page Object для экранов Android-приложения (`BaseMobilePage`, `OnboardingPage`, `ExplorePage`, `SearchPage`, `ArticlePage`, `LanguagesPage`).
- `src/test/java/com/testing/tests/web` — веб-сьют (`BaseWebTest`, `WikipediaWebTests`): отображение элементов портала, переход в русский раздел, параметризованный поиск через `@DataProvider`, поиск из верхней формы статьи и проверка оглавления.
- `src/test/java/com/testing/tests/mobile` — мобильный сьют (`BaseMobileTest`, `WikipediaMobileTests`): поиск статьи о Java и проверка заголовка, открытие статьи о Python и прокрутка до раздела `History` / `История`, переключение поиска на русский язык (`RU` / `РУССКИЙ`) и открытие статьи о Selenium.
- `src/test/java/com/testing/utils` — чтение конфигурации (`ConfigReader`) и создание драйверов (`DriverFactory`).
- `src/test/resources` — `config.properties`, `testng-web.xml`, `testng-mobile.xml`.

## Запуск веб-тестов

```powershell
mvn test "-DsuiteXmlFile=src/test/resources/testng-web.xml"
```

По умолчанию `src/test/resources/testng-web.xml` уже указан в `pom.xml`, поэтому подходит и короткая команда `mvn test`.

## Запуск мобильных тестов

1. Запустите эмулятор Android и проверьте подключение:

```powershell
adb devices
```

2. В отдельном окне PowerShell запустите Appium Server:

```powershell
appium.cmd --address 127.0.0.1 --port 4723
```

3. Запустите мобильный тест сьют (подставьте ID устройства из `adb devices`):

```powershell
mvn test "-DsuiteXmlFile=src/test/resources/testng-mobile.xml" "-Dmobile.udid=emulator-5554"
```

## Отчёты

Отчёты TestNG и Maven Surefire сохраняются в `target/surefire-reports/`.

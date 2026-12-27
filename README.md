# Web & Mobile UI Test Automation (Wikipedia)

Учебный проект автоматизированного тестирования пользовательских интерфейсов на Java с использованием Page Object Model:
- **Web:** Selenium WebDriver + TestNG + WebDriverManager (`https://www.wikipedia.org`).
- **Mobile:** Appium Java Client + TestNG (Android-приложение Wikipedia).

## Структура проекта

```text
src/test/
├── java/
│   ├── base/
│   │   ├── BaseWebTest.java          # Инициализация и закрытие WebDriver
│   │   └── BaseMobileTest.java       # Инициализация и закрытие AndroidDriver
│   ├── config/
│   │   └── ConfigReader.java         # Чтение config.properties и -D параметров
│   ├── pages/
│   │   ├── web/
│   │   │   ├── BasePage.java
│   │   │   ├── WikipediaHomePage.java
│   │   │   └── WikipediaArticlePage.java
│   │   └── mobile/
│   │       ├── WikiOnboardingPage.java
│   │       ├── WikiSearchPage.java
│   │       └── WikiArticlePage.java
│   └── tests/
│       ├── web/
│       │   └── WikipediaWebTest.java
│       └── mobile/
│           └── WikipediaMobileTest.java
└── resources/
    ├── config.properties             # URL, путь к APK, таймауты и capabilities
    ├── testng-web.xml                # Сьют веб-тестов
    └── testng-mobile.xml             # Сьют мобильных тестов
```

## Требуемое окружение и зависимости

### Общие требования
- **JDK:** 11+ (проверено на JDK 17+)
- **Сборка:** Maven 3.8+
- **Git**

Библиотеки (подтягиваются через `pom.xml`):
- `selenium-java` 4.27.0
- `webdrivermanager` 5.9.2
- `java-client` (Appium) 9.3.0
- `testng` 7.10.2

### Для веб-тестов
- Установленный браузер **Google Chrome** (драйвер скачивается автоматически через `WebDriverManager`).

### Для мобильных тестов
- **Android SDK / Platform-Tools** (`adb`) и настроенный `ANDROID_HOME`
- Запущенный Android-эмулятор или реальное устройство с отладкой по USB (проверка: `adb devices`)
- **Node.js** + локальный **Appium Server** и драйвер `uiautomator2`:
  ```bash
  npm install -g appium
  appium driver install uiautomator2
  ```
- Официальный **APK Wikipedia**, помещённый в `apps/wikipedia.apk` (или путь, указанный в `config.properties`).

## Конфигурация

Основные параметры задаются в `src/test/resources/config.properties`:

```properties
web.base.url=https://www.wikipedia.org
browser=chrome
explicit.wait.seconds=15

appium.server.url=http://127.0.0.1:4723
android.device.name=emulator-5554
android.app.path=apps/wikipedia.apk
android.app.package=org.wikipedia
android.app.activity=org.wikipedia.main.MainActivity
```

Любой параметр можно переопределить при запуске через флаг `-D`, например:
`-Dweb.base.url=https://www.wikipedia.org -Dandroid.device.name=emulator-5554`

## Запуск тестов

### 1. Веб-тесты (Selenium + TestNG)
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-web.xml
```

Покрытые сценарии:
1. Отображение логотипа и поля поиска на главной странице.
2. Поиск статьи и проверка её заголовка (параметризован через `@DataProvider`).
3. Переход в английский раздел с главной страницы.
4. Поиск статьи на русском языке через выпадающий список языков.

### 2. Мобильные тесты (Appium + TestNG)
1. Запустите эмулятор или подключите Android-устройство (`adb devices`).
2. В отдельном терминале поднимите Appium Server:
   ```bash
   appium --address 127.0.0.1 --port 4723
   ```
3. Запустите сьют:
   ```bash
   mvn test -DsuiteXmlFile=src/test/resources/testng-mobile.xml
   ```

Покрытые сценарии:
1. Проверка отображения строки поиска на главном экране (с пропуском онбординга, если он появился).
2. Поиск статьи по ключевому слову и проверка заголовка открытой статьи.
3. Прокрутка статьи и проверка стабильной работы экрана.

## Отчёты

После запуска Maven Surefire сохраняет отчёты TestNG в директорию:
`target/surefire-reports/index.html`

## Окружение проверки

- **OS:** Windows 11
- **Browser:** Google Chrome 
- **Android:** Эмулятор Android SDK
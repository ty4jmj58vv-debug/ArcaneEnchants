# ArcaneEnchants (Forge 1.20.1)

## Сборка через GitHub (без установки программ)
Загрузите проект в репозиторий. Вкладка Actions, запуск Build, внизу Artifacts, ArcaneEnchants-mod. Внутри jar.

## Сборка у себя
JDK 17, затем `gradle build` (Gradle 8.1.1) или `./gradlew build`, если скопировали wrapper из Forge MDK.
Jar: `build/libs/arcaneenchants-1.0.0.jar`.

## Установка
Forge 47.2.0+, jar в `.minecraft/mods`.

## Проверка
Предмет в руку и `/enchant @s arcaneenchants:vampirism 2`.

## Доработать
Иконка эффекта-заглушка, звуков нет, баланс в пакете `event`.
Элитры зачаровываются только книгой на наковальне.

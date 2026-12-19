# Pr4_OOP_Uriadnickov_Maksim_5092zu

Практическая работа 4 по Java, вариант 3.

Игровые персонажи: состояние здоровья, урон, восстановление и ярость босса. Пример модификаторов доступа.

## Запуск

Нужен JDK 17 или новее. В IntelliJ IDEA отметьте `src` как Sources Root и запустите `game.app.Main`.

Из PowerShell в папке проекта

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem src -Recurse -Filter *.java
javac -encoding UTF-8 --release 17 -d out $files.FullName
java -cp out game.app.Main
```

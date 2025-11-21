
**Zadanie 1** Wprowadzenie do programowania funkcjonalnego

:white_check_mark: 3.0 Zaimplementuj funkcję isSorted, która sprawdza czy dana funkcja jest posortowana zgodnie z podaną funkcją porównawczą [Link do commita 1](https://github.com/aliaksandr-adamovich/funkcyjne/commit/7cc99432befc5134619abf212ed2f22ffbd5f8f9)

:white_check_mark: 3.5 Zaimplementuj funkcję, która zsumuje liczby po wierszach z trzech list na wejściu; wykorzystaj funkcję sprowadzi funkcję z trzema argumentami, do funkcji z dwoma [Link do commita2 ](https://github.com/aliaksandr-adamovich/funkcyjne/commit/f25cac23145557ba3a2dc428dff5a888abe5b128)

:white_check_mark: 4.0 Zaimplementuj funkcję setHead, która doda element na początku listy [Link do commita 3](https://github.com/aliaksandr-adamovich/funkcyjne/commit/385f459a8d59f9773f7dbeba09a2be1fdbe29056)

:white_check_mark: 4.5 Zaimplementuj funkcję append, która doda element we wskazanym miejscu w liście [Link do commita 4](https://github.com/aliaksandr-adamovich/funkcyjne/commit/33085ee0e9b3c95dc9624697047cfa88f4b68337)

:white_check_mark: 5.0 Zaimplementuj funkcję, która policzy kwadrat liczb z dwóch list (po wierszach) za pomocą funkcji map oraz funkcji anonimowej [Link do commita 5](https://github.com/aliaksandr-adamovich/funkcyjne/commit/5990aeceb7fe58293288577d78752399d13416c3)

**Zadanie 2** Docker
Stwórz obraz dockerowy, który bazuje na najnowszej wersji Ubuntu LTS
oraz który zawiera paczki:
- Java 8
- Python 3
- Scala (dowolna wersja)
- sbt
- vim

:white_check_mark: [Link do commita ](https://github.com/aliaksandr-adamovich/funkcyjne/pull/1/commits/8c33891e748cabeed8de35b7f13e0ad2277e56cf)



**Zadanie 3** Struktury danych

Do zadania 1 należy dodać kilka nowych endpointów, które:

:white_check_mark: 3.0 zwrócą wynik funkcji tail, która usuwa pierwszy element z listy
(parameter); należy rozważyć przypadek Nil jako parametr [Link do commita](https://github.com/aliaksandr-adamovich/funkcyjne/pull/2/commits/bdaade089ce4b8508ed552407e7bd00b82be7422)

:white_check_mark: 3.5 zwróci wynik funkcji drop, która usuwa n elementów z listy
dwukierunkowej [Link do commita](https://github.com/aliaksandr-adamovich/funkcyjne/pull/2/commits/dee25703cbf660d9211da2fa13f868d1d1d197d8)

:white_check_mark: 4.0 zwróci wynik funkcji dropWhile, która usuwa n elementów z listy
dwukierunkowej, które spełniają warunek funkcji (parametr); należy
wykorzystać podejście pattern match
[Link do commita](https://github.com/aliaksandr-adamovich/funkcyjne/pull/2/commits/b439739d6bdebc26d8e83cc65ef96f37a720f340)

:white_check_mark: 4.5 zwróci wynik funkcji foldLeft wykorzystując do tego companion
object [Link do commita](https://github.com/aliaksandr-adamovich/funkcyjne/pull/2/commits/39ba9d1660e3e09c6488c2e444b1c93ce23ce3fd)

:white_check_mark: 5.0 zwróci wynik funkcji concatenate na dwóch listach (parametry),
która zwraca jedną listę
[Link do commita](https://github.com/aliaksandr-adamovich/funkcyjne/pull/2/commits/ed984579d9083d5e418328519b6f23552a53cca9)






**Zadanie 4** Typ opcjonalny

Należy wykorzystać typ opcjonalny i rozszerzyć endpointy o endpoint,
który:

:white_check_mark: 3.0 zwróci taki sam wynik jak zad.1 4.5 ale wykorzysta typ opcjonalny [Link do commita](https://github.com/aliaksandr-adamovich/funkcyjne/pull/3/commits/e75ea5f9a1e628f2667ea679b6dc53b82b4c4b80)

:white_check_mark: 3.5 zwroci wariancję z listy; do implementacji wykorzystać należy typ
opcjonalny [Link do commita](https://github.com/aliaksandr-adamovich/funkcyjne/pull/3/commits/f1d5c2b0d368c943a838bfdaec467817b898ed63)

:white_check_mark: 4.0 zwróci listę (option), która jest wynikiem połączenia dwóch list
(option); w przypadku gdy jedna z list jest None, funkcja powinna
zwrócić None [Link do commita](https://github.com/aliaksandr-adamovich/funkcyjne/pull/3/commits/bccc06e527f736513257906070113a6c7e9c9096)


:white_check_mark: 4.5 zwróci listę za pomocą metody mojeMap[A,B,C](a: Option[A], b:
Option[B])(f:(A,B)=>C):Option[C]; należy wykorzystać metodę flatMap
oraz map [Link do commita](https://github.com/aliaksandr-adamovich/funkcyjne/pull/3/commits/edbcb8dda54d2f9ea513cdb0527e1cd5ea908318)

:white_check_mark: 5.0 zwróci taki średnią (mean) z listy zwracając Either [Link do commita](https://github.com/aliaksandr-adamovich/funkcyjne/pull/3/commits/259ad3e9a9d695ad53773f3b4150ea44439741fb)




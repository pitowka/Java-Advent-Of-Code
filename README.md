# Java-Advent-Of-Code

## 2026
### Day4
Celý beh (part1 aj part2) teraz trvá približne 0,09 s namiesto 5,8 s. Výsledky sú rovnaké ako predtým (7971 a 1655) a Day4Test.part1 prechádza.

  Prečo to bolo pomalé: pre každú skúšanú dĺžku (pri part2 je to 1655 dĺžok) sa celý 24 kB reťazec znova rozsekal na chunky. Pre každý chunk sa potom vytvorila Map<Integer, Set<Character>> a mapy sa cez reduce postupne zlučovali, pričom každý krok    
  vytvoril novú mapu a nové množiny. Vznikali tak milióny objektov a boxingu, aj keď by stačilo porovnávať znaky.

  Nová verzia robí to isté priamo nad reťazcom. Pre danú dĺžku si drží pole pattern so zatiaľ zisteným písmenom na každej pozícii i % length a prechádza reťazec raz:                                                                                      
  - ? preskočí,                                                                                                          
  - ak na tej pozícii ešte nie je písmeno, zapamätá si ho,
  - ak tam je iné písmeno, hneď vráti false.
                                                                                        
  Pravidlo je rovnaké ako tvoja kontrola allOk. Vonkajšia časť ostala v streamoch: IntStream.rangeClosed(1, n).filter(this::hasPeriod).findFirst().

  Zmazal som chunks, allEqual a recordy Stats a CharsAt a upratal importy. Z Day4Test som odstránil test f(), lebo len vypisoval výstup chunks, ktoré už neexistujú. Ak by si ho chcel nechať, viem ho upraviť.
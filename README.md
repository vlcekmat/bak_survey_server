# Semestrální práce - aplikace pro tvorbu dotazníků

Jako semestrální práci jsem se rozhodl zpracovat aplikaci, která bude sloužit jako jednoduchý editovatelný dotazník. 

## Business operace

Business operací bude například registrace nového administrátora, který bude moci dotazník editovat. Tato registrace je triviální pouze v případě, že v databázi žádného administrátora ještě nemáme vedeného, tento první administrátor je považován za vlastníka. (Musíme vytvořit dotaz, který nejprve zjistí, zda je tabulka s administrátorama prázdná). Po registraci administrátora přidáme do tabulky s atributy "is_owner" a "active" nastavenými na "true". Každá další registrace (dotaz na tabulku administrátorů nevrátí prázdný seznam) bude muset vytvořit další dotaz na to, zda administrátor s takovým usernamem už neexistuje, pokud ne, můžeme přidat do tabulky novou položku s atributy "is_owner" a "active" nastaveným na "false". Při loginu proběhne vždy nejprve dotaz na databázi, abychom zjistili, zda je uživatel aktivní, pokud ne, nenecháme ho se přihlásit, i přestože zadal správné údaje. Aby se nový adiministrátor stal aktivním a mohl se přihlásit, musí jeho registraci potvrdit administrátor, který má atribut "is_owner" nastavený na "true".

## Datový model v serverové části

![Data Model](/dataModel.JPG "Datový model")

## Komplexní dotaz navíc

Komplexním dotazem navíc bude zobrazení všech odpovědí konkrétního respondenta. Za tímto účelem budu muset volat SELECT spojující několik tabulek (Respondent, Answer, Question). Vzhledem k tomu, že odpovědi na otázky budou "multiple choice" od "Zcela nesouhlasí" po "Zcela souhlasí", má cenu ukládat nějakou "answer_value". Dalším zjímavým komplexním dotazem by tedy mohlo být seřazení odpovědí konkrétního respondenta podle této hodnoty.

## Spuštění a další

Od původního modelového návrhu jsem se trochu odchýlil, hashed_password a id_admin kvůli použití oauth2 jsem nahradil pouze oauth.

Spuštění: 
docker-compose up (kvůli postgres databázi)
./gradlew bootBuildImage

Dokumentace:
localhost:8080/swagger-ui/index.html

Klient:
https://gitlab.fit.cvut.cz/vlcekm15/tjv_surveyappclient.git

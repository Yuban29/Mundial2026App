package com.mundial2026.app.models

object TeamRepository {

    fun getTeams(): List<Team> = listOf(
        // GRUPO A
        Team(1, "México", "https://flagcdn.com/w160/mx.png", "CONCACAF", "Grupo A", 15,
            "Javier Aguirre", "Estadio Azteca", "Cuartos de Final", "Hirving Lozano, Raúl Jiménez",
            "Sede anfitriona", "México es uno de los países anfitriones del Mundial 2026 junto a EE.UU. y Canadá. Con una rica historia futbolística, busca superar la 'maldición del quinto partido' llegando por primera vez a semifinales."),

        Team(2, "Estados Unidos", "https://flagcdn.com/w160/us.png", "CONCACAF", "Grupo A", 13,
            "Gregg Berhalter", "MetLife Stadium", "Tercero (1930)", "Christian Pulisic, Tyler Adams",
            "Sede anfitriona", "Como país anfitrión, EE.UU. busca brillar ante su público. Con una generación talentosa liderada por Pulisic, aspira a llegar lejos en su propio torneo."),

        Team(3, "Canadá", "https://flagcdn.com/w160/ca.png", "CONCACAF", "Grupo A", 40,
            "Jesse Marsch", "BMO Field", "Primera participación (2026)", "Alphonso Davies, Jonathan David",
            "Sede anfitriona", "Canadá debuta como sede del mundial y llega con una generación histórica. Davies y David son referentes de una selección que sueña con hacer historia en casa."),

        Team(4, "Argentina", "https://flagcdn.com/w160/ar.png", "CONMEBOL", "Grupo B", 1,
            "Lionel Scaloni", "Estadio Monumental", "Campeón (1978, 1986, 2022)", "Lionel Messi, Julián Álvarez",
            "Clasificada", "Vigente campeón del mundo, Argentina llega a defender su corona. Lionel Messi busca cerrar su legado con otro título mundial."),

        Team(5, "Brasil", "https://flagcdn.com/w160/br.png", "CONMEBOL", "Grupo B", 5,
            "Dorival Júnior", "Maracaná", "Campeón (1958, 62, 70, 94, 2002)", "Vinicius Jr., Rodrygo",
            "Clasificada", "La Canarinha, pentacampeona del mundo, busca un sexto título. Con Vinicius Jr. como estandarte, Brasil siempre es candidata al título."),

        Team(6, "Francia", "https://flagcdn.com/w160/fr.png", "UEFA", "Grupo C", 2,
            "Didier Deschamps", "Stade de France", "Campeón (1998, 2018)", "Kylian Mbappé, Antoine Griezmann",
            "Clasificada", "Bicampeona del mundo, Francia llega con el mejor jugador del planeta, Kylian Mbappé. Los Bleus son favoritos indiscutibles para ganar el torneo."),

        Team(7, "España", "https://flagcdn.com/w160/es.png", "UEFA", "Grupo C", 8,
            "Luis de la Fuente", "Estadio Bernabéu", "Campeón (2010)", "Pedri, Lamine Yamal",
            "Clasificada", "Campeona de la Eurocopa 2024, España llega en un gran momento. Con Lamine Yamal como nueva estrella, La Roja aspira a revalidar su título mundial."),

        Team(8, "Alemania", "https://flagcdn.com/w160/de.png", "UEFA", "Grupo D", 12,
            "Julian Nagelsmann", "Allianz Arena", "Campeón (1954, 74, 90, 2014)", "Jamal Musiala, Florian Wirtz",
            "Clasificada", "La Mannschaft llega con hambre de revancha tras decepciones recientes. Con una generación joven y talentosa, Alemania quiere volver a lo más alto."),

        Team(9, "Inglaterra", "https://flagcdn.com/w160/gb-eng.png", "UEFA", "Grupo D", 4,
            "Gareth Southgate", "Wembley Stadium", "Campeón (1966)", "Harry Kane, Jude Bellingham",
            "Clasificada", "Los Tres Leones llegan con la generación más talentosa de los últimos años. Kane y Bellingham lideran el ataque inglés en busca de su segundo título mundial."),

        Team(10, "Portugal", "https://flagcdn.com/w160/pt.png", "UEFA", "Grupo E", 6,
            "Roberto Martínez", "Estadio da Luz", "Tercero (1966)", "Cristiano Ronaldo, Bruno Fernandes",
            "Clasificada", "Portugal busca su primer título mundial. Con Cristiano Ronaldo en posiblemente su último mundial, la Seleção das Quinas quiere regalarle al crack el mayor título posible."),

        Team(11, "Países Bajos", "https://flagcdn.com/w160/nl.png", "UEFA", "Grupo E", 7,
            "Ronald Koeman", "Johan Cruyff ArenA", "Finalista (1974, 78, 2010)", "Virgil van Dijk, Memphis Depay",
            "Clasificada", "La Naranja Mecánica busca su primer campeonato mundial. Con una mezcla de veteranía y juventud, Países Bajos es siempre un rival de cuidado."),

        Team(12, "Bélgica", "https://flagcdn.com/w160/be.png", "UEFA", "Grupo F", 3,
            "Domenico Tedesco", "Estadio Rey Balduino", "Tercero (2018)", "Kevin De Bruyne, Romelu Lukaku",
            "Clasificada", "Bélgica busca redención tras las decepciones de mundiales anteriores. De Bruyne y Lukaku lideran a los Diablos Rojos en su búsqueda del título."),

        Team(13, "Uruguay", "https://flagcdn.com/w160/uy.png", "CONMEBOL", "Grupo F", 17,
            "Marcelo Bielsa", "Estadio Centenario", "Campeón (1930, 1950)", "Darwin Núñez, Federico Valverde",
            "Clasificada", "La Celeste llega con hambre de gloria. Con Bielsa en el banquillo y Valverde y Núñez en ataque, Uruguay busca recuperar su protagonismo mundial."),

        Team(14, "Colombia", "https://flagcdn.com/w160/co.png", "CONMEBOL", "Grupo G", 14,
            "Néstor Lorenzo", "El Campín", "Cuartos de final (1990)", "James Rodríguez, Luis Díaz",
            "Clasificada", "Los Cafeteros llegan con confianza tras una excelente Copa América 2024. James y Luis Díaz son las principales armas de una Colombia que sueña con llegar lejos."),

        Team(15, "Ecuador", "https://flagcdn.com/w160/ec.png", "CONMEBOL", "Grupo G", 34,
            "Sebastián Beccacece", "Estadio Rodrigo Paz", "Segunda ronda (2006)", "Moisés Caicedo, Enner Valencia",
            "Clasificada", "La Tri llega a su cuarta Copa del Mundo con Caicedo como referente en el mediocampo. Ecuador busca superar la segunda ronda por primera vez en su historia."),

        Team(16, "Japón", "https://flagcdn.com/w160/jp.png", "AFC", "Grupo H", 18,
            "Hajime Moriyasu", "Estadio Nacional de Japón", "Octavos de final (2022)", "Takehiro Tomiyasu, Takumi Minamino",
            "Clasificada", "Los Samurái Blue vienen de dar la campanada en Qatar 2022 venciendo a Alemania y España. Japón es uno de los equipos más en forma de Asia."),

        Team(17, "Corea del Sur", "https://flagcdn.com/w160/kr.png", "AFC", "Grupo H", 23,
            "Hong Myung-bo", "Estadio de Seúl", "Semifinales (2002)", "Son Heung-min, Lee Kang-in",
            "Clasificada", "Corea del Sur tiene en Son Heung-min a uno de los mejores extremos del mundo. Los Guerreros de Taegeuk buscan repetir la hazaña del mundial en casa del 2002."),

        Team(18, "Marruecos", "https://flagcdn.com/w160/ma.png", "CAF", "Grupo I", 14,
            "Walid Regragui", "Estadio Mohammed V", "Semifinales (2022)", "Achraf Hakimi, Hakim Ziyech",
            "Clasificada", "Los Leones del Atlas escribieron historia en Qatar llegando a semifinales, el mejor resultado de África. Marruecos es ahora el equipo más temido del continente."),

        Team(19, "Senegal", "https://flagcdn.com/w160/sn.png", "CAF", "Grupo I", 21,
            "Aliou Cissé", "Estadio Léopold Sédar", "Campeón África (2021, 2022)", "Sadio Mané, Edouard Mendy",
            "Clasificada", "Campeones de África, Senegal llega con Sadio Mané como líder. Los Leones de la Teranga son el representante más fuerte del continente africano."),

        Team(20, "Australia", "https://flagcdn.com/w160/au.png", "AFC/OFC", "Grupo J", 25,
            "Tony Popovic", "Estadio Australia", "Semifinales (2006)", "Mat Ryan, Mitchell Duke",
            "Clasificada", "Los Socceroos llegan tras su histórica participación en Qatar 2022. Australia siempre da la sorpresa y será un rival complicado en el torneo."),

        Team(21, "Arabia Saudita", "https://flagcdn.com/w160/sa.png", "AFC", "Grupo J", 56,
            "Roberto Mancini", "Estadio Rey Fahd", "Segunda ronda (1994)", "Salem Al-Dawsari, Mohammed Al-Owais",
            "Clasificada", "Arabia Saudita sorprendió al mundo en Qatar venciendo a Argentina. Con Mancini en el banquillo, los Falcones Verdes buscan repetir esa hazaña."),

        Team(22, "Ghana", "https://flagcdn.com/w160/gh.png", "CAF", "Grupo K", 60,
            "Otto Addo", "Estadio Nacional Baba Yara", "Cuartos de final (2010)", "Mohammed Kudus, Thomas Partey",
            "Clasificada", "Las Estrellas Negras de Ghana tienen en Kudus a su gran referente ofensivo. Ghana busca revivir los días gloriosos del Mundial 2010 en Sudáfrica."),

        Team(23, "Nigeria", "https://flagcdn.com/w160/ng.png", "CAF", "Grupo K", 42,
            "Finidi George", "Estadio Nacional de Lagos", "Segunda ronda (1994, 98, 2014)", "Victor Osimhen, Alex Iwobi",
            "Clasificada", "Las Súper Águilas cuentan con Osimhen, uno de los mejores delanteros del mundo. Nigeria es siempre una potencia africana temida en los mundiales."),

        Team(24, "Irán", "https://flagcdn.com/w160/ir.png", "AFC", "Grupo L", 22,
            "Amir Ghalenoei", "Estadio Azadi", "Grupos (múltiples)", "Mehdi Taremi, Sardar Azmoun",
            "Clasificada", "Team Melli es el equipo más exitoso de Asia. Con Taremi como referente, Irán busca avanzar por primera vez a los octavos de final en la historia."),

        Team(25, "Polonia", "https://flagcdn.com/w160/pl.png", "UEFA", "Grupo L", 26,
            "Michał Probierz", "Estadio Nacional de Varsovia", "Tercero (1974, 1982)", "Robert Lewandowski, Piotr Zieliński",
            "Clasificada", "Polonia tiene en Lewandowski al mejor delantero centro del mundo. Los Águilas Blancas buscan repetir la gloria de los años 70 y 80."),

        Team(26, "Croacia", "https://flagcdn.com/w160/hr.png", "UEFA", "Grupo M", 10,
            "Zlatko Dalić", "Estadio Maksimir", "Finalista (2018), Tercero (2022)", "Luka Modrić, Marcelo Brozović",
            "Clasificada", "Croacia es el gigante inesperado del fútbol mundial. Con Modrić como capitán, los Vatreni buscan otro resultado histórico en esta Copa del Mundo."),

        Team(27, "Suiza", "https://flagcdn.com/w160/ch.png", "UEFA", "Grupo M", 19,
            "Murat Yakin", "Estadio Wankdorf", "Tercero (1954)", "Granit Xhaka, Xherdan Shaqiri",
            "Clasificada", "La Nati es siempre un equipo sólido y difícil de vencer. Con Xhaka como líder, Suiza aspira a superar los cuartos de final por primera vez desde 1954."),

        Team(28, "Dinamarca", "https://flagcdn.com/w160/dk.png", "UEFA", "Grupo N", 20,
            "Kasper Hjulmand", "Parken Stadium", "Semifinales (1992 Euro)", "Christian Eriksen, Pierre-Emile Højbjerg",
            "Clasificada", "Dinamarca es uno de los equipos más sólidos de Europa. Con Eriksen recuperado de su parada cardíaca, los daneses llegan motivados al torneo."),

        Team(29, "Serbia", "https://flagcdn.com/w160/rs.png", "UEFA", "Grupo N", 33,
            "Dragan Stojković", "Estadio Rajko Mitić", "Grupos (como Yugoslavia ganó 1 vez)", "Dušan Vlahović, Sergej Milinković-Savić",
            "Clasificada", "Serbia cuenta con Vlahović, uno de los mejores delanteros de la Serie A. Los Orlovi buscan superar la fase de grupos por primera vez como Serbia independiente."),

        Team(30, "Escocia", "https://flagcdn.com/w160/gb-sct.png", "UEFA", "Grupo O", 36,
            "Steve Clarke", "Hampden Park", "Segunda ronda (1974)", "Andrew Robertson, Scott McTominay",
            "Clasificada", "Escocia regresa al mundial tras décadas de ausencia. Robertson y McTominay son los líderes de una selección histórica y apasionada."),

        Team(31, "Austria", "https://flagcdn.com/w160/at.png", "UEFA", "Grupo O", 25,
            "Ralf Rangnick", "Ernst Happel Stadion", "Tercero (1954)", "David Alaba, Marcel Sabitzer",
            "Clasificada", "Austria llega con confianza tras sus buenas actuaciones en la Eurocopa. Alaba es el capitán y líder de una selección que quiere hacer historia."),

        Team(32, "Turquía", "https://flagcdn.com/w160/tr.png", "UEFA", "Grupo P", 29,
            "Vincenzo Montella", "Estadio Atatürk", "Tercero (2002)", "Hakan Çalhanoğlu, Arda Güler",
            "Clasificada", "Turquía tiene su mejor generación en años. Çalhanoğlu y el joven Güler son el motor de una selección que busca revivir el tercer lugar de 2002."),

        Team(33, "República Checa", "https://flagcdn.com/w160/cz.png", "UEFA", "Grupo P", 37,
            "Ivan Hašek", "Letná Stadium", "Finalista (1962 como Checoslovaquia)", "Tomáš Souček, Patrik Schick",
            "Clasificada", "La República Checa tiene en Schick a un delantero de clase mundial. Los Leones llegan a reivindicarse en el mayor escenario del fútbol."),

        Team(34, "Rumanía", "https://flagcdn.com/w160/ro.png", "UEFA", "Grupo Q", 46,
            "Edward Iordănescu", "Arena Națională", "Cuartos de final (1994)", "Radu Drăgușin, Florin Tănase",
            "Clasificada", "Rumanía regresa al mundial con ilusión. La generación actual busca emular las hazañas de la selección de los años 90 liderada por Hagi."),

        Team(35, "Eslovaquia", "https://flagcdn.com/w160/sk.png", "UEFA", "Grupo Q", 48,
            "Francesco Calzona", "Tehelné Pole", "Segunda ronda (2010, 2016)", "Marek Hamšík, Milan Škriniar",
            "Clasificada", "Eslovaquia es un equipo que siempre sorprende. Con Škriniar en defensa, los Halcones azules buscan dar la campanada una vez más."),

        Team(36, "Hungría", "https://flagcdn.com/w160/hu.png", "UEFA", "Grupo R", 32,
            "Marco Rossi", "Puskás Aréna", "Cuartos de final (1966)", "Dominik Szoboszlai, Péter Gulácsi",
            "Clasificada", "Hungría es uno de los equipos más en forma de Europa. Con Szoboszlai del Liverpool como capitán, los Magiares buscan un resultado histórico."),

        Team(37, "Ucrania", "https://flagcdn.com/w160/ua.png", "UEFA", "Grupo R", 24,
            "Serhiy Rebrov", "Estadio Olímpico de Kiev", "Cuartos de final (2006)", "Oleksandr Zinchenko, Artem Dovbyk",
            "Clasificada", "Ucrania clasifica con el apoyo de todo un país en conflicto. Su participación es un símbolo de resiliencia nacional y deportiva."),

        Team(38, "Grecia", "https://flagcdn.com/w160/gr.png", "UEFA", "Grupo S", 51,
            "Ioannis Ioannidis", "Estadio Olímpico de Atenas", "Segunda ronda (1994)", "Kostas Tsimikas, Vangelis Pavlidis",
            "Clasificada", "Grecia regresa a la Copa del Mundo con una generación renovada. El país campeón de la Euro 2004 busca volver a sorprender al mundo."),

        Team(39, "Albania", "https://flagcdn.com/w160/al.png", "UEFA", "Grupo S", 66,
            "Sylvinho", "Air Albania Stadium", "Primera Copa del Mundo", "Broja, Klaus Gjasula",
            "Clasificada", "Albania debuta en una Copa del Mundo con gran ilusión. Liderada por el goleador Broja, la selección busca hacer historia en su primera participación."),

        Team(40, "Chile", "https://flagcdn.com/w160/cl.png", "CONMEBOL", "Grupo T", 55,
            "Ricardo Gareca", "Estadio Nacional", "Tercero (1962)", "Arturo Vidal, Alexis Sánchez",
            "Clasificada", "La Roja regresa al mundial con los veteranos Vidal y Sánchez. Chile busca recuperar el protagonismo de la década dorada de los años 2010."),

        Team(41, "Venezuela", "https://flagcdn.com/w160/ve.png", "CONMEBOL", "Grupo T", 35,
            "Fernando Batista", "Estadio Metropolitano", "Primera Copa del Mundo", "Salomón Rondón, Yangel Herrera",
            "Clasificada", "Venezuela clasifica por primera vez a un Mundial, un hito histórico para el fútbol sudamericano. Herrera y Rondón lideran esta generación especial."),

        Team(42, "Bolivia", "https://flagcdn.com/w160/bo.png", "CONMEBOL", "Grupo U", 85,
            "Óscar Villegas", "Estadio Hernando Siles", "Segunda ronda (1994)", "Marcelo Moreno Martins, Henry Vaca",
            "Clasificada", "Bolivia regresa al mundial con el apoyo de su hinchada. Aunque siempre enfrentó dificultades fuera de la altura, llega con motivación renovada."),

        Team(43, "Perú", "https://flagcdn.com/w160/pe.png", "CONMEBOL", "Grupo U", 57,
            "Jorge Fossati", "Estadio Nacional", "Cuartos de final (1970)", "Paolo Guerrero, Christian Cueva",
            "Clasificada", "La Blanquirroja regresa a la Copa del Mundo. Con Paolo Guerrero como emblema, Perú busca volver al protagonismo que tuvo en el Mundial de 1970."),

        Team(44, "Costa Rica", "https://flagcdn.com/w160/cr.png", "CONCACAF", "Grupo V", 50,
            "Gustavo Alfaro", "Estadio Nacional de Costa Rica", "Cuartos de final (2014)", "Keylor Navas, Bryan Ruiz",
            "Clasificada", "Los Ticos tienen en Navas a uno de los mejores porteros de su generación. Costa Rica busca repetir la sorpresa del Mundial 2014 en Brasil."),

        Team(45, "Jamaica", "https://flagcdn.com/w160/jm.png", "CONCACAF", "Grupo V", 52,
            "Theodore Whitmore", "Independence Park", "Grupos (1998)", "Leon Bailey, Michail Antonio",
            "Clasificada", "Jamaica regresa al mundial tras años de ausencia. Bailey del Aston Villa y los jugadores de la diáspora dan una nueva dimensión a los Reggae Boyz."),

        Team(46, "Argelia", "https://flagcdn.com/w160/dz.png", "CAF", "Grupo W", 30,
            "Djamel Belmadi", "Estadio Ahmed Zabana", "Segunda ronda (2014)", "Riyad Mahrez, Islam Slimani",
            "Clasificada", "Argelia con Mahrez es uno de los equipos africanos más temidos. Los Zorros del Desierto buscan superar la segunda ronda por primera vez."),

        Team(47, "Camerún", "https://flagcdn.com/w160/cm.png", "CAF", "Grupo W", 43,
            "Rigobert Song", "Stade de Yaoundé", "Cuartos de final (1990)", "André Onana, Vincent Aboubakar",
            "Clasificada", "Los Leones Indomables del Camerún siempre son temibles. Con Onana como guardameta de clase mundial, Camerún busca otro cuartos de final."),

        Team(48, "Qatar", "https://flagcdn.com/w160/qa.png", "AFC", "Grupo X", 37,
            "Tin Marković", "Estadio Internacional de Khalifa", "Grupos (2022)", "Akram Afif, Almoez Ali",
            "Clasificada", "Qatar clasifica de nuevo a un Mundial. Después de la experiencia de 2022 como anfitrión, buscan demostrar que el trabajo realizado tiene sus frutos.")
    )

    fun getTeamById(id: Int): Team? = getTeams().find { it.id == id }

    fun getTeamsByConfederation(confederation: String): List<Team> =
        getTeams().filter { it.confederation == confederation }
}

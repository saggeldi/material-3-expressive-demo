package com.cavin.material3expressivecatalog.ui.composables

import kotlinx.serialization.Serializable

@Serializable
data class NewsArticle(
    val id: String,
    val title: String,
    val description: String,
    val url: String,
    val imageUrl: String,
    val publishedAt: String,
    val viewCount: String,
    val author: String = "TMCARS"
)

data class NewsResponse(
    val articles: List<NewsArticle>,
    val pagination: PaginationInfo
)

data class PaginationInfo(
    val currentPage: Int,
    val totalPages: Int,
    val hasNext: Boolean,
    val hasPrevious: Boolean,
    val nextPageUrl: String?,
    val previousPageUrl: String?
)

// Sample data based on the HTML content
val sampleNewsArticles = listOf(
    NewsArticle(
        id = "4082651081",
        title = "Kodak выпустила миниатюрные цифровые камеры-брелоки",
        description = "В продаже появились миниатюрные цифровые камеры-брелоки под названием Kodak Charmera. Их дизайн вдохновлён первой одноразовой камерой Kodak 1987 года. Аппарат производится компанией Reto по лицензионному соглашению с Kodak...",
        url = "https://tmcars.info/post/4082651081/kodak-vypustila-miniatyurnye-tsifrovye-kamery-breloki",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/10/47/85f54ece-26fc-4d73-88d0-d867407d24de.webp",
        publishedAt = "2025-09-15T05:54:31Z",
        viewCount = "163"
    ),
    NewsArticle(
        id = "4082577515",
        title = "Облегчение пациента после получения диагноза назвали «эффектом Румпельштильцхена»",
        description = "Медики обратили внимание на интересное явление: некоторые пациенты ощущают облегчение сразу после того, как узнают у врача точное название своей болезни. Из-за этого их самочувствие улучшается уже до начала лечения...",
        url = "https://tmcars.info/post/4082577515/oblegcenie-patsienta-posle-poluceniya-diagnoza-nazvali-effektom-rumpelshtiltshena",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/09/40/45f2ec7f-ba78-493f-9afc-f769b5796e87.webp",
        publishedAt = "2025-09-15T05:38:43Z",
        viewCount = "267"
    ),
    NewsArticle(
        id = "4082569351",
        title = "Восстановление лесов Амазонии способно предотвратить миллионы случаев заболеваний",
        description = "Международная группа экологов пришла к выводу, что регионы Амазонии с большими площадями первозданных лесов значительно реже сталкиваются с 27 болезнями, связанными с лесными пожарами и зоонозными инфекциями...",
        url = "https://tmcars.info/post/4082569351/vosstanovlenie-lesov-amazonii-sposobno-predotvratit-milliony-slucaev-zabolevanii",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/09/31/c5afcb9f-90f9-4d31-9b6f-5c815c24c9a7.webp",
        publishedAt = "2025-09-15T05:34:11Z",
        viewCount = "397"
    ),
    NewsArticle(
        id = "4082625674",
        title = "Рашид Мередов провёл в Дохе встречу с государственным министром Катара",
        description = "14 сентября в Дохе вице-премьер, министр иностранных дел Туркменистана Рашид Мередов встретился с государственным министром Катара по международному сотрудничеству Мариам бинт Али бин Нассер Аль-Миснад...",
        url = "https://tmcars.info/post/4082625674/rashid-meredov-provel-v-dohe-vstrecu-s-gosudarstvennym-ministrom-katara",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/10/26/d8c23ad7-b8f3-4941-a8e5-e7904c8a859d.webp",
        publishedAt = "2025-09-15T05:31:24Z",
        viewCount = "608"
    ),
    NewsArticle(
        id = "4082584232",
        title = "Китайские учёные впервые определили точный возраст яиц динозавров",
        description = "Китайские учёные впервые смогли точно определить возраст кладки яиц динозавров, найденной в центральной части страны. По данным издания Science XXI, новый подход поможет глубже изучить климат мелового периода...",
        url = "https://tmcars.info/post/4082584232/kitaiskie-ucenye-vpervye-opredelili-tocnyi-vozrast-yaits-dinozavrov",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/09/46/9ba6c179-304a-462c-80a9-cc7f4ac2c2ea.webp",
        publishedAt = "2025-09-15T04:54:31Z",
        viewCount = "750"
    ),
    NewsArticle(
        id = "4082651081",
        title = "Kodak выпустила миниатюрные цифровые камеры-брелоки",
        description = "В продаже появились миниатюрные цифровые камеры-брелоки под названием Kodak Charmera. Их дизайн вдохновлён первой одноразовой камерой Kodak 1987 года. Аппарат производится компанией Reto по лицензионному соглашению с Kodak...",
        url = "https://tmcars.info/post/4082651081/kodak-vypustila-miniatyurnye-tsifrovye-kamery-breloki",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/10/47/85f54ece-26fc-4d73-88d0-d867407d24de.webp",
        publishedAt = "2025-09-15T05:54:31Z",
        viewCount = "163"
    ),
    NewsArticle(
        id = "4082577515",
        title = "Облегчение пациента после получения диагноза назвали «эффектом Румпельштильцхена»",
        description = "Медики обратили внимание на интересное явление: некоторые пациенты ощущают облегчение сразу после того, как узнают у врача точное название своей болезни. Из-за этого их самочувствие улучшается уже до начала лечения...",
        url = "https://tmcars.info/post/4082577515/oblegcenie-patsienta-posle-poluceniya-diagnoza-nazvali-effektom-rumpelshtiltshena",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/09/40/45f2ec7f-ba78-493f-9afc-f769b5796e87.webp",
        publishedAt = "2025-09-15T05:38:43Z",
        viewCount = "267"
    ),
    NewsArticle(
        id = "4082569351",
        title = "Восстановление лесов Амазонии способно предотвратить миллионы случаев заболеваний",
        description = "Международная группа экологов пришла к выводу, что регионы Амазонии с большими площадями первозданных лесов значительно реже сталкиваются с 27 болезнями, связанными с лесными пожарами и зоонозными инфекциями...",
        url = "https://tmcars.info/post/4082569351/vosstanovlenie-lesov-amazonii-sposobno-predotvratit-milliony-slucaev-zabolevanii",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/09/31/c5afcb9f-90f9-4d31-9b6f-5c815c24c9a7.webp",
        publishedAt = "2025-09-15T05:34:11Z",
        viewCount = "397"
    ),
    NewsArticle(
        id = "4082625674",
        title = "Рашид Мередов провёл в Дохе встречу с государственным министром Катара",
        description = "14 сентября в Дохе вице-премьер, министр иностранных дел Туркменистана Рашид Мередов встретился с государственным министром Катара по международному сотрудничеству Мариам бинт Али бин Нассер Аль-Миснад...",
        url = "https://tmcars.info/post/4082625674/rashid-meredov-provel-v-dohe-vstrecu-s-gosudarstvennym-ministrom-katara",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/10/26/d8c23ad7-b8f3-4941-a8e5-e7904c8a859d.webp",
        publishedAt = "2025-09-15T05:31:24Z",
        viewCount = "608"
    ),
    NewsArticle(
        id = "4082584232",
        title = "Китайские учёные впервые определили точный возраст яиц динозавров",
        description = "Китайские учёные впервые смогли точно определить возраст кладки яиц динозавров, найденной в центральной части страны. По данным издания Science XXI, новый подход поможет глубже изучить климат мелового периода...",
        url = "https://tmcars.info/post/4082584232/kitaiskie-ucenye-vpervye-opredelili-tocnyi-vozrast-yaits-dinozavrov",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/09/46/9ba6c179-304a-462c-80a9-cc7f4ac2c2ea.webp",
        publishedAt = "2025-09-15T04:54:31Z",
        viewCount = "750"
    ),
    NewsArticle(
        id = "4082651081",
        title = "Kodak выпустила миниатюрные цифровые камеры-брелоки",
        description = "В продаже появились миниатюрные цифровые камеры-брелоки под названием Kodak Charmera. Их дизайн вдохновлён первой одноразовой камерой Kodak 1987 года. Аппарат производится компанией Reto по лицензионному соглашению с Kodak...",
        url = "https://tmcars.info/post/4082651081/kodak-vypustila-miniatyurnye-tsifrovye-kamery-breloki",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/10/47/85f54ece-26fc-4d73-88d0-d867407d24de.webp",
        publishedAt = "2025-09-15T05:54:31Z",
        viewCount = "163"
    ),
    NewsArticle(
        id = "4082577515",
        title = "Облегчение пациента после получения диагноза назвали «эффектом Румпельштильцхена»",
        description = "Медики обратили внимание на интересное явление: некоторые пациенты ощущают облегчение сразу после того, как узнают у врача точное название своей болезни. Из-за этого их самочувствие улучшается уже до начала лечения...",
        url = "https://tmcars.info/post/4082577515/oblegcenie-patsienta-posle-poluceniya-diagnoza-nazvali-effektom-rumpelshtiltshena",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/09/40/45f2ec7f-ba78-493f-9afc-f769b5796e87.webp",
        publishedAt = "2025-09-15T05:38:43Z",
        viewCount = "267"
    ),
    NewsArticle(
        id = "4082569351",
        title = "Восстановление лесов Амазонии способно предотвратить миллионы случаев заболеваний",
        description = "Международная группа экологов пришла к выводу, что регионы Амазонии с большими площадями первозданных лесов значительно реже сталкиваются с 27 болезнями, связанными с лесными пожарами и зоонозными инфекциями...",
        url = "https://tmcars.info/post/4082569351/vosstanovlenie-lesov-amazonii-sposobno-predotvratit-milliony-slucaev-zabolevanii",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/09/31/c5afcb9f-90f9-4d31-9b6f-5c815c24c9a7.webp",
        publishedAt = "2025-09-15T05:34:11Z",
        viewCount = "397"
    ),
    NewsArticle(
        id = "4082625674",
        title = "Рашид Мередов провёл в Дохе встречу с государственным министром Катара",
        description = "14 сентября в Дохе вице-премьер, министр иностранных дел Туркменистана Рашид Мередов встретился с государственным министром Катара по международному сотрудничеству Мариам бинт Али бин Нассер Аль-Миснад...",
        url = "https://tmcars.info/post/4082625674/rashid-meredov-provel-v-dohe-vstrecu-s-gosudarstvennym-ministrom-katara",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/10/26/d8c23ad7-b8f3-4941-a8e5-e7904c8a859d.webp",
        publishedAt = "2025-09-15T05:31:24Z",
        viewCount = "608"
    ),
    NewsArticle(
        id = "4082584232",
        title = "Китайские учёные впервые определили точный возраст яиц динозавров",
        description = "Китайские учёные впервые смогли точно определить возраст кладки яиц динозавров, найденной в центральной части страны. По данным издания Science XXI, новый подход поможет глубже изучить климат мелового периода...",
        url = "https://tmcars.info/post/4082584232/kitaiskie-ucenye-vpervye-opredelili-tocnyi-vozrast-yaits-dinozavrov",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/09/46/9ba6c179-304a-462c-80a9-cc7f4ac2c2ea.webp",
        publishedAt = "2025-09-15T04:54:31Z",
        viewCount = "750"
    ),
    NewsArticle(
        id = "4082651081",
        title = "Kodak выпустила миниатюрные цифровые камеры-брелоки",
        description = "В продаже появились миниатюрные цифровые камеры-брелоки под названием Kodak Charmera. Их дизайн вдохновлён первой одноразовой камерой Kodak 1987 года. Аппарат производится компанией Reto по лицензионному соглашению с Kodak...",
        url = "https://tmcars.info/post/4082651081/kodak-vypustila-miniatyurnye-tsifrovye-kamery-breloki",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/10/47/85f54ece-26fc-4d73-88d0-d867407d24de.webp",
        publishedAt = "2025-09-15T05:54:31Z",
        viewCount = "163"
    ),
    NewsArticle(
        id = "4082577515",
        title = "Облегчение пациента после получения диагноза назвали «эффектом Румпельштильцхена»",
        description = "Медики обратили внимание на интересное явление: некоторые пациенты ощущают облегчение сразу после того, как узнают у врача точное название своей болезни. Из-за этого их самочувствие улучшается уже до начала лечения...",
        url = "https://tmcars.info/post/4082577515/oblegcenie-patsienta-posle-poluceniya-diagnoza-nazvali-effektom-rumpelshtiltshena",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/09/40/45f2ec7f-ba78-493f-9afc-f769b5796e87.webp",
        publishedAt = "2025-09-15T05:38:43Z",
        viewCount = "267"
    ),
    NewsArticle(
        id = "4082569351",
        title = "Восстановление лесов Амазонии способно предотвратить миллионы случаев заболеваний",
        description = "Международная группа экологов пришла к выводу, что регионы Амазонии с большими площадями первозданных лесов значительно реже сталкиваются с 27 болезнями, связанными с лесными пожарами и зоонозными инфекциями...",
        url = "https://tmcars.info/post/4082569351/vosstanovlenie-lesov-amazonii-sposobno-predotvratit-milliony-slucaev-zabolevanii",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/09/31/c5afcb9f-90f9-4d31-9b6f-5c815c24c9a7.webp",
        publishedAt = "2025-09-15T05:34:11Z",
        viewCount = "397"
    ),
    NewsArticle(
        id = "4082625674",
        title = "Рашид Мередов провёл в Дохе встречу с государственным министром Катара",
        description = "14 сентября в Дохе вице-премьер, министр иностранных дел Туркменистана Рашид Мередов встретился с государственным министром Катара по международному сотрудничеству Мариам бинт Али бин Нассер Аль-Миснад...",
        url = "https://tmcars.info/post/4082625674/rashid-meredov-provel-v-dohe-vstrecu-s-gosudarstvennym-ministrom-katara",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/10/26/d8c23ad7-b8f3-4941-a8e5-e7904c8a859d.webp",
        publishedAt = "2025-09-15T05:31:24Z",
        viewCount = "608"
    ),
    NewsArticle(
        id = "4082584232",
        title = "Китайские учёные впервые определили точный возраст яиц динозавров",
        description = "Китайские учёные впервые смогли точно определить возраст кладки яиц динозавров, найденной в центральной части страны. По данным издания Science XXI, новый подход поможет глубже изучить климат мелового периода...",
        url = "https://tmcars.info/post/4082584232/kitaiskie-ucenye-vpervye-opredelili-tocnyi-vozrast-yaits-dinozavrov",
        imageUrl = "https://tmcars.info/tmcars/images/thumbnail/2025/09/15/09/46/9ba6c179-304a-462c-80a9-cc7f4ac2c2ea.webp",
        publishedAt = "2025-09-15T04:54:31Z",
        viewCount = "750"
    )
)

// Usage example
fun createNewsResponse(): NewsResponse {
    return NewsResponse(
        articles = sampleNewsArticles,
        pagination = PaginationInfo(
            currentPage = 1,
            totalPages = 920,
            hasNext = true,
            hasPrevious = false,
            nextPageUrl = "/posts/novosti?offset=40&max=40",
            previousPageUrl = null
        )
    )
}
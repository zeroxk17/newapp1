package com.example.tareanewapp1.models

data class NoticiasM(
    val id: Int,
    val title: String,
    val image: String
)

val noticiasMundialesList = listOf(
    NoticiasM(
        1,
        "El presidente de EE.UU. no muestra signos de arrepentimiento...",
        "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQxm883M1kGejY37-MVFvoqn1eklb0556LHbQ&s"
    ),
    NoticiasM(
        2,
        "Bañarse en la piscina del desierto de Cleopatra",
        "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT67idY8ENkGr-7QBlQQnfUtzX2hM4NnSAwWg&s"
    ),
    NoticiasM(
        3,
        "Gigantes tecnológicos",
        "https://preview.redd.it/the-iron-giant-in-supermans-pose-v0-63if7n8o5o3e1.png?width=640&crop=smart&auto=webp&s=623ce48b530d9f49a908394db8099db3be10eb59"
    ),
    NoticiasM(
        4,
        "El rover de Marte envía señales",
        "https://guaix.fis.ucm.es/~ncl/lucia_crespo/planeta_rojo.jpg"
    ),
    NoticiasM(
        5,
        "Atacan avion falso de iran",
        "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTxTnU09Q30JmtmU9zpSsQmJ76RjDYrS7Te2w&s"
    ),
    NoticiasM(
        6,
        "El nieto de maribel guardia ya baja las escaleras solito",
        "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTjUarccAdkEHGgw0msuxECzUz_PPKZLFSFBw&s"
    )

)
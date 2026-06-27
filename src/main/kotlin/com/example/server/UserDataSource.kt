package com.example.server

data class User(
    val name: String,
    val emailId: String,
)

object UserDataSource {
    val users = listOf<User>(
        User(
            name = "Manshal Khatri",
            emailId = "manshalsk@infusionanalysts.com"
        ),
        User(
            name = "Manshal Khatri",
            emailId = "khatrimanshal@gmail.com"
        ),
        User(
            name = "Hitesh Khatri",
            emailId = "hiteshdk@infusionanalysts.com"
        ),
        User(
            name = "Jaykishan Sewak",
            emailId = "jaykishanbs@infusionanalysts.com"
        ),
        User(
            name = "Raj Turakhia",
            emailId = "rajmt@infusionanalysts.com"
        ),
        User(
            name = "Akshat Shah",
            emailId = "akshatis@infusionanalysts.com"
        ),
        User(
            name = "Namrata Neelgar",
            emailId = "namratacn@infusionanalysts.com"
        ),
        User(
            name = "Deep Panwala",
            emailId = "deepjp@infusionanalysts.com"
        ),
        User(
            name = "Rajan Vagadiya",
            emailId = "rajanvv@infusionanalysts.com"
        ),
        User(
            name = "Vatsal Nayi",
            emailId = "vatsalnn@infusionanalysts.com"
        ),
        User(
            name = "Aayush Desai",
            emailId = "aayushhd@infusionanalysts.com"
        ),
        User(
            name = "Ayush Patel",
            emailId = "ayushhp@infusionanalysts.com"
        ),
        User(
            name = "Keyuri Thakkar",
            emailId = "keyurist@infusionanalysts.com"
        ),
    )
}
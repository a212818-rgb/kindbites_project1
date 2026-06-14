package com.example.kindbites20.data

object DataSource {
    const val PRICE_PER_MEAL = 3.50

    val donationVenues = listOf(
        "Foodbank Malaysia",
        "Kechara Soup Kitchen",
        "The Lost Food Project",
        "Pertiwi Soup Kitchen"
    )

    val campaigns = listOf(
        Campaign(
            title = "Ramadan Meal Drive",
            description = "Provide warm meals to families during Ramadan.",
            target = "Target: 500 meals",
            date = "Every Friday during Ramadan",
            location = "Foodbank Malaysia, Kuala Lumpur",
            details = "This campaign collects food donations and prepares meal packs for families who need support during Ramadan. Users can donate meals and support the campaign directly through KindBites."
        ),
        Campaign(
            title = "Campus Kindness Box",
            description = "Help students who need simple daily meals.",
            target = "Target: 300 meals",
            date = "Monday to Friday",
            location = "University Student Centre",
            details = "This campaign focuses on helping students who may not have enough budget for daily meals. Donated meals will be distributed through campus food boxes."
        ),
        Campaign(
            title = "Weekend Food Support",
            description = "Support low-income families during weekends.",
            target = "Target: 250 meals",
            date = "Saturday and Sunday",
            location = "Community Care Shelter",
            details = "This campaign provides weekend meal support for low-income families. The goal is to reduce food insecurity when normal weekday support is limited."
        )
    )

    val volunteerEvents = listOf(
        VolunteerOpportunity(
            title = "Food Packing Event",
            description = "Help prepare meal boxes for families in need.",
            date = "Saturday, 10:00 AM - 1:00 PM",
            location = "Foodbank Malaysia",
            requirement = "Volunteers will help pack food, label meal boxes, and arrange donations."
        ),
        VolunteerOpportunity(
            title = "Community Kitchen",
            description = "Assist in cooking and serving meals.",
            date = "Sunday, 9:00 AM - 2:00 PM",
            location = "Community Care Shelter",
            requirement = "Volunteers will assist kitchen staff with basic preparation and serving."
        ),
        VolunteerOpportunity(
            title = "Donation Collection",
            description = "Help collect food donations from local stores.",
            date = "Friday, 3:00 PM - 6:00 PM",
            location = "Partner grocery stores",
            requirement = "Volunteers will help collect, sort, and record donated food items."
        )
    )

    val shelters = listOf(
        Shelter(
            name = "Hope Food Center",
            location = "Kuching, Sarawak",
            details = "Open daily for food support and donation drop-off.",
            openingHours = "Monday - Sunday, 9:00 AM - 6:00 PM",
            contact = "082-123456",
            services = "Meal support, food donation drop-off, volunteer support"
        ),
        Shelter(
            name = "Community Care Shelter",
            location = "Samarahan, Sarawak",
            details = "Supports families and students with basic meal needs.",
            openingHours = "Monday - Saturday, 10:00 AM - 5:00 PM",
            contact = "082-654321",
            services = "Family food aid, student food packs, weekend meals"
        ),
        Shelter(
            name = "Food For All Hub",
            location = "Miri, Sarawak",
            details = "Accepts packed food donations and volunteer support.",
            openingHours = "Tuesday - Sunday, 8:30 AM - 5:30 PM",
            contact = "085-778899",
            services = "Packed meal distribution, dry food donation, community outreach"
        )
    )
}

data class Campaign(
    val title: String,
    val description: String,
    val target: String,
    val date: String,
    val location: String,
    val details: String
)

data class VolunteerOpportunity(
    val title: String,
    val description: String,
    val date: String,
    val location: String,
    val requirement: String
)

data class Shelter(
    val name: String,
    val location: String,
    val details: String,
    val openingHours: String,
    val contact: String,
    val services: String
)
// File 5: CourseRepository.kt
// ==========================================
package com.example.myapp

object CourseRepository {

    // লোকাল ইমেজ রিসোর্স ব্যবহার করছি (নেট ইমেজের বদলে)
    // এখন placeholder ইমেজ ব্যবহার করব
    val headerImage = "https://picsum.photos/400/200?random=1"

    fun getAllCourses(): List<Course> {
        return listOf(
            Course(
                id = 1,
                name = "ACS Medical Admission",
                price = "Tk. 5000",
                imageUrl = "https://picsum.photos/300/200?random=2",
                description = "Medical Admission Preparation",
                duration = "6 Months"
            ),
            Course(
                id = 2,
                name = "BCS Foundation",
                price = "Tk. 4500",
                imageUrl = "https://picsum.photos/300/200?random=3",
                description = "BCS Preparation Course",
                duration = "8 Months"
            ),
            Course(
                id = 3,
                name = "Engineering Entrance",
                price = "Tk. 6000",
                imageUrl = "https://picsum.photos/300/200?random=4",
                description = "Engineering Exam Prep",
                duration = "5 Months"
            ),
            Course(
                id = 4,
                name = "IELTS/TOEFL",
                price = "Tk. 3500",
                imageUrl = "https://picsum.photos/300/200?random=5",
                description = "English Language Training",
                duration = "12 Weeks"
            ),
            Course(
                id = 5,
                name = "Programming Basics",
                price = "Tk. 2500",
                imageUrl = "https://picsum.photos/300/200?random=6",
                description = "Learn Coding from Scratch",
                duration = "3 Months"
            ),
            Course(
                id = 6,
                name = "Web Development",
                price = "Tk. 5500",
                imageUrl = "https://picsum.photos/300/200?random=7",
                description = "Full Stack Development",
                duration = "4 Months"
            ),
            Course(
                id = 7,
                name = "Data Science",
                price = "Tk. 7000",
                imageUrl = "https://picsum.photos/300/200?random=8",
                description = "AI & Machine Learning",
                duration = "6 Months"
            ),
            Course(
                id = 8,
                name = "Digital Marketing",
                price = "Tk. 3000",
                imageUrl = "https://picsum.photos/300/200?random=9",
                description = "SEO, Social Media & More",
                duration = "2 Months"
            )
        )
    }
}


package com.example.data.local

import com.example.data.model.*

object InitialData {

    val BANGLADESH_DISTRICTS = listOf(
        "Dhaka", "Chittagong", "Sylhet", "Rajshahi", "Khulna", "Barisal", "Rangpur", "Mymensingh",
        "Cox's Bazar", "Cumilla", "Gazipur", "Narayanganj", "Bogura", "Noakhali", "Feni",
        "Brahmanbaria", "Tangail", "Jessore", "Pabna", "Dinajpur", "Kushtia", "Faridpur",
        "Jamalpur", "Habiganj", "Moulvibazar", "Sunamganj", "Lakshmipur", "Chandpur"
    )

    val BLOOD_GROUPS = listOf("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")

    val INITIAL_DONORS = listOf(
        DonorEntity(
            name = "Tanvir Ahmed",
            bloodGroup = "O+",
            phone = "+8801711223344",
            email = "tanvir.dhaka@rsbb.org",
            gender = "Male",
            age = 27,
            district = "Dhaka",
            upazila = "Dhanmondi",
            lastDonationDate = "2026-05-10",
            isAvailable = true,
            totalDonations = 12,
            badge = "Platinum Life Saver"
        ),
        DonorEntity(
            name = "Nusrat Jahan",
            bloodGroup = "A+",
            phone = "+8801819988776",
            email = "nusrat.ctg@rsbb.org",
            gender = "Female",
            age = 24,
            district = "Chittagong",
            upazila = "Panchlaish",
            lastDonationDate = "2026-04-18",
            isAvailable = true,
            totalDonations = 8,
            badge = "Gold Hero"
        ),
        DonorEntity(
            name = "Mahfuzur Rahman",
            bloodGroup = "O-",
            phone = "+8801912345678",
            email = "mahfuz.sylhet@gmail.com",
            gender = "Male",
            age = 31,
            district = "Sylhet",
            upazila = "Sylhet Sadar",
            lastDonationDate = "2026-03-01",
            isAvailable = true,
            totalDonations = 19,
            badge = "Universal Hero (O-)"
        ),
        DonorEntity(
            name = "Sumi Akter",
            bloodGroup = "B+",
            phone = "+8801552334455",
            email = "sumi.rajshahi@gmail.com",
            gender = "Female",
            age = 22,
            district = "Rajshahi",
            upazila = "Boalia",
            lastDonationDate = "2026-06-01",
            isAvailable = false,
            totalDonations = 4,
            badge = "Active Donor"
        ),
        DonorEntity(
            name = "Kazi Ariful Islam",
            bloodGroup = "AB+",
            phone = "+8801611882233",
            email = "arif.khulna@rsbb.org",
            gender = "Male",
            age = 29,
            district = "Khulna",
            upazila = "Sonadanga",
            lastDonationDate = "2026-02-14",
            isAvailable = true,
            totalDonations = 15,
            badge = "Silver Veteran"
        ),
        DonorEntity(
            name = "Rokeya Begum",
            bloodGroup = "AB-",
            phone = "+8801733445566",
            email = "rokeya.cumilla@gmail.com",
            gender = "Female",
            age = 28,
            district = "Cumilla",
            upazila = "Kandirpar",
            lastDonationDate = "2026-01-20",
            isAvailable = true,
            totalDonations = 9,
            badge = "Rare Blood Hero"
        ),
        DonorEntity(
            name = "Shakil Hossain",
            bloodGroup = "B-",
            phone = "+8801822331100",
            email = "shakil.bogura@gmail.com",
            gender = "Male",
            age = 25,
            district = "Bogura",
            upazila = "Bogura Sadar",
            lastDonationDate = "2026-05-25",
            isAvailable = true,
            totalDonations = 6,
            badge = "Youth Volunteer"
        )
    )

    val INITIAL_REQUESTS = listOf(
        BloodRequestEntity(
            patientName = "Rafiqul Islam",
            bloodGroup = "O-",
            unitsNeeded = 2,
            hospital = "Dhaka Medical College Hospital (DMCH)",
            district = "Dhaka",
            upazila = "Shahbagh",
            requiredDate = "Today (Emergency)",
            contactNumber = "+8801712001122",
            emergencyLevel = "CRITICAL",
            status = "PENDING",
            notes = "ICU Patient, accident trauma victim. Immediate blood needed!"
        ),
        BloodRequestEntity(
            patientName = "Sultana Razia (Thalassemia Patient)",
            bloodGroup = "A+",
            unitsNeeded = 1,
            hospital = "BSMMU (PG Hospital)",
            district = "Dhaka",
            upazila = "Shahbagh",
            requiredDate = "Tomorrow 10:00 AM",
            contactNumber = "+8801815554433",
            emergencyLevel = "URGENT",
            status = "DONOR_MATCHED",
            notes = "Monthly routine blood transfusion for 8-year-old Thalassemia warrior."
        ),
        BloodRequestEntity(
            patientName = "Abul Kashem",
            bloodGroup = "B+",
            unitsNeeded = 2,
            hospital = "Chittagong Medical College Hospital (CMCH)",
            district = "Chittagong",
            upazila = "Panchlaish",
            requiredDate = "2026-08-07",
            contactNumber = "+8801911224466",
            emergencyLevel = "NORMAL",
            status = "PENDING",
            notes = "Scheduled cardiac bypass surgery."
        ),
        BloodRequestEntity(
            patientName = "Fatema Khatun",
            bloodGroup = "AB-",
            unitsNeeded = 1,
            hospital = "Sylhet MAG Osmani Medical College Hospital",
            district = "Sylhet",
            upazila = "Sylhet Sadar",
            requiredDate = "Today Evening",
            contactNumber = "+8801677889900",
            emergencyLevel = "CRITICAL",
            status = "PENDING",
            notes = "Maternity delivery complication. Rare blood group required immediately."
        )
    )

    val INITIAL_EVENTS = listOf(
        EventEntity(
            title = "National Blood Donation Drive & Free Health Camp",
            category = "Blood Donation Camp",
            location = "Curzon Hall Grounds, University of Dhaka",
            district = "Dhaka",
            date = "15 August 2026",
            time = "09:00 AM - 05:00 PM",
            description = "Join RSBB volunteers for our grand annual blood donation camp. Free blood group testing, health checkups, and certificates for all donor heroes.",
            targetUnits = 250,
            isRegistered = false
        ),
        EventEntity(
            title = "Thalassemia Awareness & Youth Volunteer Workshop",
            category = "Awareness Program",
            location = "Chittagong Press Club Hall",
            district = "Chittagong",
            date = "22 August 2026",
            time = "10:00 AM - 02:00 PM",
            description = "Educating high school and college students on Thalassemia prevention, pre-marital blood screening, and voluntary donation culture.",
            targetUnits = 0,
            isRegistered = true
        ),
        EventEntity(
            title = "Sylhet Division Emergency Blood Volunteer Network Meet",
            category = "Volunteer Drive",
            location = "District Shilpakala Academy, Sylhet",
            district = "Sylhet",
            date = "28 August 2026",
            time = "03:00 PM - 06:00 PM",
            description = "Expanding RSBB's 24/7 hotline response network across Sylhet division upazilas.",
            targetUnits = 100,
            isRegistered = false
        )
    )

    val INITIAL_STORIES = listOf(
        SuccessStoryEntity(
            patientName = "Baby Ayesha (3 years old)",
            bloodGroup = "O-",
            hospital = "Dhaka Shishu Hospital",
            district = "Dhaka",
            storyContent = "Baby Ayesha required urgent O- negative blood during open heart surgery. RSBB volunteer Tanvir received the midnight alert, rode 15 km in heavy rain, and donated blood within 45 minutes. Ayesha is now healthy and smiling!",
            date = "July 2026",
            donorName = "Tanvir Ahmed"
        ),
        SuccessStoryEntity(
            patientName = "Farmer Kabir Hossain",
            bloodGroup = "AB-",
            hospital = "Barisal Sher-e-Bangla Medical College",
            district = "Barisal",
            storyContent = "When Kabir suffered severe hemorrhage after a farm accident, AB- blood was unavailable in the local blood bank. RSBB app matched 2 nearby registered donors within 10 minutes. Both responded immediately.",
            date = "June 2026",
            donorName = "RSBB Emergency Team"
        )
    )

    val INITIAL_BLOGS = listOf(
        BlogPostEntity(
            title = "Why Voluntary Blood Donation is Essential for Bangladesh",
            category = "Awareness",
            summary = "Every day, thousands of patients in Bangladesh require blood for surgery, childbirth, and Thalassemia treatment. Voluntary donors are the backbone of life safety.",
            fullContent = "In Bangladesh, over 1,000,000 units of blood are required annually. While professional/paid donors were once common, voluntary blood donation driven by youth networks like RSBB ensures 100% safe, screened, disease-free blood for patients in need. Regular blood donation also improves donor cardiovascular health, stimulates fresh red blood cell production, and provides a free health screening.",
            author = "Dr. Farhana Yasmin (RSBB Medical Advisor)",
            readTimeMinutes = 4,
            date = "01 August 2026"
        ),
        BlogPostEntity(
            title = "Understanding Thalassemia: How Donors Save Young Lives",
            category = "Thalassemia",
            summary = "Thalassemia patients require regular blood transfusions every 2 to 4 weeks. Learn how regular blood donors give children with Thalassemia a bright future.",
            fullContent = "Thalassemia is a genetic blood disorder where the body produces inadequate hemoglobin. In Bangladesh, over 60,000 children live with Thalassemia. For them, voluntary blood donors are true lifesavers. By registering as a regular donor on RSBB, you can be matched with a child in your district to provide consistent transfusions.",
            author = "RSBB Health Team",
            readTimeMinutes = 5,
            date = "28 July 2026"
        ),
        BlogPostEntity(
            title = "Who Can Donate Blood? Eligibility & Health Guidelines",
            category = "Health Tips",
            summary = "Check if you are eligible to donate blood: age 18-60, weight 45kg+, hemoglobin level 12.5g/dL+, and interval of 3 months since last donation.",
            fullContent = "Before donating blood: 1) Drink plenty of water and eat a healthy meal. 2) Avoid heavy physical strain immediately before. 3) Rest for 15 minutes after donation and enjoy juice/refreshments. 4) Donating 450ml of blood takes only 10 minutes and saves up to 3 lives!",
            author = "RSBB Editorial",
            readTimeMinutes = 3,
            date = "15 July 2026"
        )
    )

    val TEAM_MEMBERS = listOf(
        TeamMember(
            id = 1,
            name = "Kazi Mohammad Imran",
            role = "Founder & Chief Coordinator",
            district = "Dhaka",
            phone = "+8801700001111",
            email = "imran@rsbb.org",
            bio = "Dedicated blood donation advocate who started RSBB in 2018 to ensure no patient in Bangladesh dies due to lack of blood."
        ),
        TeamMember(
            id = 2,
            name = "Farzana Ritu",
            role = "Head of Volunteer Management",
            district = "Chittagong",
            phone = "+8801800002222",
            email = "ritu@rsbb.org",
            bio = "Managing 5,000+ active student and youth volunteers across 64 districts in Bangladesh."
        ),
        TeamMember(
            id = 3,
            name = "Dr. Sajjad Hossain",
            role = "Medical Affairs Director",
            district = "Dhaka",
            phone = "+8801900003333",
            email = "sajjad@rsbb.org",
            bio = "Hematologist ensuring strict safety standards, screening, and Thalassemia support programs."
        ),
        TeamMember(
            id = 4,
            name = "Anik Chowdhury",
            role = "Tech & Emergency Dispatch Lead",
            district = "Sylhet",
            phone = "+8801600004444",
            email = "anik@rsbb.org",
            bio = "Overseeing RSBB digital donor network and 24/7 hotline dispatch system."
        )
    )

    val LIVE_STATS = LiveStats(
        totalMembers = 48500,
        registeredDonors = 32400,
        requestsCompleted = 18950,
        livesSaved = 21400,
        activeVolunteers = 5200,
        bloodCampsOrganized = 340
    )

    val FAQ_ITEMS = listOf(
        FAQItem(
            questionEn = "How do I request emergency blood through RSBB?",
            questionBn = "আরএসবিবি-র মাধ্যমে কীভাবে জরুরি রক্তের জন্য আবেদন করবেন?",
            answerEn = "Click 'Request Blood' in the menu or quick button on home. Fill patient name, blood group, hospital, district, required date, and contact phone number. Our emergency dispatch will alert matching donors instantly.",
            answerBn = "মেনু বা হোমপেজের 'রক্তের আবেদন' বোতামে চাপ দিন। রোগীর নাম, রক্তের গ্রুপ, হাসপাতাল, জেলা এবং যোগাযোগের মোবাইল নম্বর পূরণ করুন। আমাদের ইমার্জেন্সি টিম মুহূর্তেই মিল থাকা ডোনারদের মেসেজ পাঠাবে।",
            category = "Emergency"
        ),
        FAQItem(
            questionEn = "Is RSBB blood donation completely free?",
            questionBn = "আরএসবিবি-র রক্তদান কি সম্পূর্ণ বিনামূল্যে?",
            answerEn = "YES! RSBB is a 100% non-profit volunteer organization. Buying or selling blood is strictly illegal and against RSBB principles. All voluntary donations are free.",
            answerBn = "হ্যাঁ! আরএসবিবি একটি ১০০% অলাভজনক স্বেচ্ছাসেবী সংস্থা। রক্ত বেচাকেনা সম্পূর্ণরূপে অবৈধ ও নীতিবিরোধী। সকল রক্তদান সম্পূর্ণ বিনামূল্যে করা হয়।",
            category = "General"
        ),
        FAQItem(
            questionEn = "How often can I donate blood?",
            questionBn = "আমি কত দিন পর পর রক্ত দিতে পারব?",
            answerEn = "Healthy males can donate blood every 3 months (90 days). Healthy females can donate every 4 months (120 days).",
            answerBn = "সুস্থ পুরুষ প্রতি ৩ মাস (৯০ দিন) পর পর এবং সুস্থ নারী প্রতি ৪ মাস (১২০ দিন) পর পর নিরাপদে রক্ত দান করতে পারেন।",
            category = "Health"
        ),
        FAQItem(
            questionEn = "How do I download my RSBB Digital Blood Donor Card?",
            questionBn = "কীভাবে আমার আরএসবিবি ডিজিটাল ডোনার কার্ড ডাউনলোড করব?",
            answerEn = "Go to 'Digital Donor Card' from the menu or your profile. Your card displays your Blood Group, QR code, Donor ID, and total donation count, ready to download or share.",
            answerBn = "মেনু থেকে 'ডিজিটাল ডোনার কার্ড'-এ যান। সেখানে আপনার রক্তের গ্রুপ, কিউআর কোড, ডোনার আইডি ও রক্তদানের রেকর্ড সম্বলিত কার্ড দেখা যাবে যা সরাসরি ডাউনলোড করা যাবে।",
            category = "Donor"
        )
    )
}

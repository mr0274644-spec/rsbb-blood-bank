package com.example.ui.language

import com.example.data.model.AppLanguage

object LanguageManager {

    fun getString(key: String, language: AppLanguage): String {
        val map = when (key) {
            "hero_headline" -> mapOf(
                AppLanguage.ENGLISH to "Donate Blood, Save Lives.",
                AppLanguage.BANGLA to "রক্ত দিন, জীবন বাঁচান।"
            )
            "hero_subheading" -> mapOf(
                AppLanguage.ENGLISH to "Connecting Volunteer Blood Donors with Patients Across Bangladesh.",
                AppLanguage.BANGLA to "সমগ্র বাংলাদেশে রক্তদাতা ও রোগীদের তাৎক্ষণিক সংযোগ।"
            )
            "btn_become_donor" -> mapOf(
                AppLanguage.ENGLISH to "Become a Donor",
                AppLanguage.BANGLA to "রক্তদাতা হোন"
            )
            "btn_request_blood" -> mapOf(
                AppLanguage.ENGLISH to "Request Blood",
                AppLanguage.BANGLA to "রক্তের আবেদন"
            )
            "btn_join_rsbb" -> mapOf(
                AppLanguage.ENGLISH to "Join RSBB",
                AppLanguage.BANGLA to "আরএসবিবি-তে যুক্ত হোন"
            )
            "btn_volunteer" -> mapOf(
                AppLanguage.ENGLISH to "Volunteer Now",
                AppLanguage.BANGLA to "স্বেচ্ছাসেবক হোন"
            )
            "stats_members" -> mapOf(
                AppLanguage.ENGLISH to "Total Members",
                AppLanguage.BANGLA to "মোট সদস্য"
            )
            "stats_donors" -> mapOf(
                AppLanguage.ENGLISH to "Registered Donors",
                AppLanguage.BANGLA to "নিবন্ধিত রক্তদাতা"
            )
            "stats_requests" -> mapOf(
                AppLanguage.ENGLISH to "Requests Completed",
                AppLanguage.BANGLA to "সম্পন্ন রক্তের আবেদন"
            )
            "stats_lives" -> mapOf(
                AppLanguage.ENGLISH to "Lives Saved",
                AppLanguage.BANGLA to "রক্ষিত অমূল্য জীবন"
            )
            "stats_volunteers" -> mapOf(
                AppLanguage.ENGLISH to "Active Volunteers",
                AppLanguage.BANGLA to "সক্রিয় স্বেচ্ছাসেবক"
            )
            "stats_camps" -> mapOf(
                AppLanguage.ENGLISH to "Blood Camps",
                AppLanguage.BANGLA to "রক্তদান শিবির"
            )
            "emergency_request_title" -> mapOf(
                AppLanguage.ENGLISH to "Emergency Blood Request",
                AppLanguage.BANGLA to "জরুরি রক্তের রিকোয়েস্ট"
            )
            "donor_directory_title" -> mapOf(
                AppLanguage.ENGLISH to "Blood Donor Directory",
                AppLanguage.BANGLA to "রক্তদাতা ডিরেক্টরি"
            )
            "blood_groups_compatibility" -> mapOf(
                AppLanguage.ENGLISH to "Blood Compatibility Chart",
                AppLanguage.BANGLA to "রক্তের গ্রুপের সামঞ্জস্যতা চার্ট"
            )
            "events_title" -> mapOf(
                AppLanguage.ENGLISH to "Blood Donation Camps & Events",
                AppLanguage.BANGLA to "রক্তদান ক্যাম্প ও কার্যক্রম"
            )
            "success_stories_title" -> mapOf(
                AppLanguage.ENGLISH to "Patient Recovery Success Stories",
                AppLanguage.BANGLA to "রোগীদের আরোগ্যের সাফল্যগাথা"
            )
            "volunteer_title" -> mapOf(
                AppLanguage.ENGLISH to "Become an RSBB Volunteer",
                AppLanguage.BANGLA to "আরএসবিবি স্বেচ্ছাসেবক আবেদন"
            )
            "contact_title" -> mapOf(
                AppLanguage.ENGLISH to "FAQ & Contact RSBB",
                AppLanguage.BANGLA to "প্রশ্নোত্তর ও যোগাযোগ"
            )
            "digital_donor_card" -> mapOf(
                AppLanguage.ENGLISH to "Digital Blood Donor Card",
                AppLanguage.BANGLA to "ডিজিটাল ব্লাড ডোনার কার্ড"
            )
            "filter_blood_group" -> mapOf(
                AppLanguage.ENGLISH to "Filter Blood Group",
                AppLanguage.BANGLA to "রক্তের গ্রুপ ফিল্টার"
            )
            "filter_district" -> mapOf(
                AppLanguage.ENGLISH to "Select District",
                AppLanguage.BANGLA to "জেলা নির্বাচন করুন"
            )
            "call_donor" -> mapOf(
                AppLanguage.ENGLISH to "Call Donor",
                AppLanguage.BANGLA to "কল করুন"
            )
            "whatsapp_donor" -> mapOf(
                AppLanguage.ENGLISH to "WhatsApp",
                AppLanguage.BANGLA to "হোয়াটসঅ্যাপ"
            )
            "emergency_hotline" -> mapOf(
                AppLanguage.ENGLISH to "Emergency Hotline: +8801700-001111",
                AppLanguage.BANGLA to "জরুরি হটলাইন: ০১৭০০-০০১১১১"
            )
            else -> mapOf(
                AppLanguage.ENGLISH to key,
                AppLanguage.BANGLA to key
            )
        }
        return map[language] ?: key
    }
}

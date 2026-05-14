package com.arogyanidhi.data.repository

import com.arogyanidhi.domain.DocumentRequirement
import com.arogyanidhi.domain.Hospital
import com.arogyanidhi.domain.Importance
import com.arogyanidhi.domain.Scheme

object LocalHealthCatalog {
    val schemes = listOf(
        Scheme(
            id = 1,
            nameEn = "Ayushman Bharat PM-JAY",
            nameHi = "\u0906\u092F\u0941\u0937\u094D\u092E\u093E\u0928 \u092D\u093E\u0930\u0924 \u092A\u0940\u090F\u092E-\u091C\u092F",
            descriptionEn = "Free hospitalization cover up to Rs. 5 lakh per family per year.",
            descriptionHi = "\u092A\u0930\u093F\u0935\u093E\u0930 \u0915\u0947 \u0932\u093F\u090F \u092A\u094D\u0930\u0924\u093F \u0935\u0930\u094D\u0937 5 \u0932\u093E\u0916 \u0930\u0941\u092A\u092F\u0947 \u0924\u0915 \u0915\u093E \u092E\u0941\u092B\u094D\u0924 \u0905\u0938\u094D\u092A\u0924\u093E\u0932 \u0909\u092A\u091A\u093E\u0930\u0964",
            maxIncomeLimit = 500000.0,
            minFamilySize = 1,
            bplRequired = true,
            tags = listOf("BPL", "Cashless", "Hospitalization"),
            benefits = listOf("Rs. 5 lakh family health cover", "Cashless treatment at empaneled hospitals", "Pre and post hospitalization support"),
            documents = commonDocuments() + DocumentRequirement("BPL card", "\u092C\u0940\u092A\u0940\u090F\u0932 \u0915\u093E\u0930\u094D\u0921", Importance.Mandatory),
            applyUrl = "https://pmjay.gov.in/"
        ),
        Scheme(
            id = 2,
            nameEn = "Rashtriya Swasthya Bima Yojana",
            nameHi = "\u0930\u093E\u0937\u094D\u091F\u094D\u0930\u0940\u092F \u0938\u094D\u0935\u093E\u0938\u094D\u0925\u094D\u092F \u092C\u0940\u092E\u093E \u092F\u094B\u091C\u0928\u093E",
            descriptionEn = "Health insurance support for unorganized workers and low-income households.",
            descriptionHi = "\u0905\u0938\u0902\u0917\u0920\u093F\u0924 \u0915\u093E\u092E\u0917\u093E\u0930\u094B\u0902 \u0914\u0930 \u0915\u092E \u0906\u092F \u0935\u093E\u0932\u0947 \u092A\u0930\u093F\u0935\u093E\u0930\u094B\u0902 \u0915\u0947 \u0932\u093F\u090F \u0938\u094D\u0935\u093E\u0938\u094D\u0925\u094D\u092F \u092C\u0940\u092E\u093E \u0938\u0939\u093E\u092F\u0924\u093E\u0964",
            maxIncomeLimit = 300000.0,
            minFamilySize = 1,
            bplRequired = false,
            tags = listOf("Workers", "Insurance"),
            benefits = listOf("Hospitalization support", "Coverage for enrolled family members", "Smart-card based claim support"),
            documents = commonDocuments() + DocumentRequirement("Employment proof", "\u0930\u094B\u091C\u0917\u093E\u0930 \u092A\u094D\u0930\u092E\u093E\u0923", Importance.Recommended),
            applyUrl = "https://www.india.gov.in/"
        ),
        Scheme(
            id = 3,
            nameEn = "Janani Shishu Suraksha Karyakram",
            nameHi = "\u091C\u0928\u0928\u0940 \u0936\u093F\u0936\u0941 \u0938\u0941\u0930\u0915\u094D\u0937\u093E \u0915\u093E\u0930\u094D\u092F\u0915\u094D\u0930\u092E",
            descriptionEn = "Free maternity and newborn care at public health facilities.",
            descriptionHi = "\u0938\u0930\u0915\u093E\u0930\u0940 \u0938\u094D\u0935\u093E\u0938\u094D\u0925\u094D\u092F \u0915\u0947\u0902\u0926\u094D\u0930\u094B\u0902 \u092E\u0947\u0902 \u092E\u093E\u0924\u0943\u0924\u094D\u0935 \u0914\u0930 \u0928\u0935\u091C\u093E\u0924 \u0926\u0947\u0916\u092D\u093E\u0932 \u0915\u0940 \u092E\u0941\u092B\u094D\u0924 \u0938\u0941\u0935\u093F\u0927\u093E\u0964",
            maxIncomeLimit = 700000.0,
            minFamilySize = 1,
            bplRequired = false,
            tags = listOf("Maternity", "Newborn", "Public hospitals"),
            benefits = listOf("Free delivery services", "Free diagnostics and medicines", "Free transport support"),
            documents = commonDocuments() + DocumentRequirement("Pregnancy record", "\u0917\u0930\u094D\u092D\u093E\u0935\u0938\u094D\u0925\u093E \u0930\u093F\u0915\u0949\u0930\u094D\u0921", Importance.Mandatory),
            applyUrl = "https://nhm.gov.in/"
        ),
        Scheme(
            id = 4,
            nameEn = "Chief Minister Health Insurance",
            nameHi = "\u092E\u0941\u0916\u094D\u092F\u092E\u0902\u0924\u094D\u0930\u0940 \u0938\u094D\u0935\u093E\u0938\u094D\u0925\u094D\u092F \u092C\u0940\u092E\u093E",
            descriptionEn = "State-linked tertiary care insurance for eligible resident families.",
            descriptionHi = "\u092F\u094B\u0917\u094D\u092F \u0928\u093F\u0935\u093E\u0938\u0940 \u092A\u0930\u093F\u0935\u093E\u0930\u094B\u0902 \u0915\u0947 \u0932\u093F\u090F \u0930\u093E\u091C\u094D\u092F \u0938\u094D\u0924\u0930\u0940\u092F \u0924\u0943\u0924\u0940\u092F\u0915 \u0909\u092A\u091A\u093E\u0930 \u092C\u0940\u092E\u093E\u0964",
            maxIncomeLimit = 600000.0,
            minFamilySize = 2,
            bplRequired = false,
            tags = listOf("State scheme", "Tertiary care"),
            benefits = listOf("Specialty treatment coverage", "Partner hospital network", "Maternity and emergency care support"),
            documents = commonDocuments() + DocumentRequirement("Residence certificate", "\u0928\u093F\u0935\u093E\u0938 \u092A\u094D\u0930\u092E\u093E\u0923 \u092A\u0924\u094D\u0930", Importance.Mandatory),
            applyUrl = "https://www.india.gov.in/"
        )
    )

    val hospitals = listOf(
        Hospital(1, "Bangalore Medical College", "Fort, Bengaluru", "Bengaluru Urban", "Karnataka", 13.0827, 77.6063, "+91-80-23215944", listOf(1, 2, 4), 4.5f),
        Hospital(2, "Victoria Hospital", "Kalasipalya, Bengaluru", "Bengaluru Urban", "Karnataka", 12.9634, 77.5739, "+91-80-26701150", listOf(1, 3, 4), 4.2f),
        Hospital(3, "District Hospital Mysuru", "Irwin Road, Mysuru", "Mysuru", "Karnataka", 12.3087, 76.6492, "+91-821-2423300", listOf(1, 2), 4.1f),
        Hospital(4, "Government General Hospital", "Shivajinagar, Bengaluru", "Bengaluru Urban", "Karnataka", 12.9855, 77.6051, "+91-80-22867222", listOf(1, 3), 4.0f)
    )

    private fun commonDocuments() = listOf(
        DocumentRequirement("Aadhaar card", "\u0906\u0927\u093E\u0930 \u0915\u093E\u0930\u094D\u0921", Importance.Mandatory),
        DocumentRequirement("Ration card", "\u0930\u093E\u0936\u0928 \u0915\u093E\u0930\u094D\u0921", Importance.Mandatory),
        DocumentRequirement("Income certificate", "\u0906\u092F \u092A\u094D\u0930\u092E\u093E\u0923 \u092A\u0924\u094D\u0930", Importance.Recommended),
        DocumentRequirement("Passport size photo", "\u092A\u093E\u0938\u092A\u094B\u0930\u094D\u091F \u092B\u094B\u091F\u094B", Importance.Optional)
    )
}

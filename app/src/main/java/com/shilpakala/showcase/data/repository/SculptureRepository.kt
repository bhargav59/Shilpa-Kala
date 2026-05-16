package com.shilpakala.showcase.data.repository

import com.shilpakala.showcase.data.model.HeritageStyle
import com.shilpakala.showcase.data.model.Sculpture
import com.shilpakala.showcase.data.model.TimelineStep

/**
 * Repository providing sculpture data for the Shilpa-Kala gallery.
 *
 * Currently uses hardcoded sample data representing the work of
 * master carvers from Shivarapatna, Karnataka. Designed with a clean
 * interface so a remote API or Room database can replace this later.
 *
 * Images use picsum.photos with stable seeds for consistent demo previews.
 */
object SculptureRepository {

    // ──────────────────────────────────────────────────
    // Timeline steps for the featured "Dancing Nataraja"
    // ──────────────────────────────────────────────────
    private val natarajaTimeline = listOf(
        TimelineStep(
            stepNumber = 1,
            title = "Raw Block Selection",
            description = "The master Shilpi visits the quarry to hand-pick a flawless block of chlorite soapstone. The stone must be free of cracks and have a uniform grain — a skill passed down through generations.",
            imageUrl = "https://shivarapatna.com/wp-content/uploads/2021/08/Stone-Selection.jpg",
            daysElapsed = 1
        ),
        TimelineStep(
            stepNumber = 2,
            title = "Rough Shaping (Thadabantu)",
            description = "Using heavy chisels and hammers, the block is shaped into the rough silhouette of Nataraja. The cosmic dance pose — with one leg raised — demands precise weight distribution in the stone.",
            imageUrl = "https://shivarapatna.com/wp-content/uploads/2021/08/Rough-Carving.jpg",
            daysElapsed = 5
        ),
        TimelineStep(
            stepNumber = 3,
            title = "Primary Carving (Sthula Shilpa)",
            description = "Major features emerge: the four arms, the ring of fire (Prabhavali), and the dwarf Apasmara beneath the foot. Each arm's gesture (mudra) is carefully measured using traditional palm-width proportions.",
            imageUrl = "https://shivarapatna.com/wp-content/uploads/2021/08/Intermediate-Carving.jpg",
            daysElapsed = 15
        ),
        TimelineStep(
            stepNumber = 4,
            title = "Detail Carving (Sukshma Shilpa)",
            description = "The most skilled phase. Intricate details are carved: the crescent moon in the matted hair, individual flame tongues, facial expressions, and ornamental jewelry. Fine chisels as thin as 2mm are used.",
            imageUrl = "https://shivarapatna.com/wp-content/uploads/2021/08/Detail-Carving.jpg",
            daysElapsed = 30
        ),
        TimelineStep(
            stepNumber = 5,
            title = "Sanding & Polishing",
            description = "The sculpture is hand-sanded using progressively finer abrasives — from coarse emery to fine river sand. This reveals the stone's natural lustre and the depth of the carving details.",
            imageUrl = "https://shivarapatna.com/wp-content/uploads/2021/08/Polishing.jpg",
            daysElapsed = 40
        ),
        TimelineStep(
            stepNumber = 6,
            title = "Final Finishing & Patina",
            description = "A traditional oil-based patina is applied to protect the stone and give it the characteristic dark sheen. The eyes are the last detail carved — breathing life into the deity. The sculpture is then consecrated.",
            imageUrl = "https://shivarapatna.com/wp-content/uploads/2021/08/Final-Product.jpg",
            daysElapsed = 45
        )
    )

    // ──────────────────────────────────────────────────
    // Full sculpture catalogue (22 pieces)
    // ──────────────────────────────────────────────────

    private val allSculptures = listOf(
        Sculpture(
            id = "SKS-001",
            name = "Dancing Nataraja",
            description = "A masterful depiction of Lord Shiva as the cosmic dancer, performing the Tandava. The Prabhavali (ring of fire) symbolizes the cycle of creation and destruction. Carved from a single block of chlorite soapstone in the Hoysala tradition.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/c/cc/Nataraja_Halebidu.jpg/1024px-Nataraja_Halebidu.jpg",
            material = "Chlorite Soapstone",
            dimensions = "24\" × 16\" × 8\"",
            price = "₹1,25,000",
            artist = "Sri Raghavendra Shilpi",
            style = "Hoysala",
            isAvailable = true,
            timelineSteps = natarajaTimeline,
            aspectRatio = 0.75f
        ),
        Sculpture(
            id = "SKS-002",
            name = "Ganesha in Meditation",
            description = "Lord Ganesha in a rare meditative posture (Dhyana Mudra), seated on a lotus pedestal. The trunk curves gently to the left — considered the most auspicious form. Four arms hold the pasha, ankusha, modaka, and blessing gesture.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c2/Ganesha_Belur.jpg/1024px-Ganesha_Belur.jpg",
            material = "Black Granite",
            dimensions = "18\" × 12\" × 10\"",
            price = "₹85,000",
            artist = "Sri Raghavendra Shilpi",
            style = "Dravidian",
            isAvailable = true,
            aspectRatio = 0.67f
        ),
        Sculpture(
            id = "SKS-003",
            name = "Hoysala Madanika",
            description = "A celestial bracket figure (Madanika) inspired by the iconic sculptures of Belur temple. She stands in the tribhanga (triple-bend) pose, adorned with elaborate jewelry and a flowing garment.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/b/b5/Belur_Madanika_3.jpg/1024px-Belur_Madanika_3.jpg",
            material = "Chlorite Soapstone",
            dimensions = "30\" × 10\" × 8\"",
            price = "₹2,50,000",
            artist = "Sri Nagaraja Shilpi",
            style = "Hoysala",
            isAvailable = true,
            aspectRatio = 0.6f
        ),
        Sculpture(
            id = "SKS-004",
            name = "Lakshmi Standing",
            description = "Goddess Lakshmi in the Abhaya-Varada posture — one hand granting fearlessness, the other bestowing boons. Elephants flank her, pouring water from pitchers — the classic Gajalakshmi motif.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/0/0e/Lakshmi_Halebidu.jpg/1024px-Lakshmi_Halebidu.jpg",
            material = "White Marble",
            dimensions = "22\" × 10\" × 7\"",
            price = "₹1,10,000",
            artist = "Sri Raghavendra Shilpi",
            style = "Chalukyan",
            isAvailable = true,
            aspectRatio = 0.71f
        ),
        Sculpture(
            id = "SKS-005",
            name = "Saraswati with Veena",
            description = "The goddess of knowledge and arts, seated gracefully with her veena. Every string of the instrument is individually carved. A peacock and lotus complete the composition.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/0/08/Saraswati_Belur.jpg/1024px-Saraswati_Belur.jpg",
            material = "Chlorite Soapstone",
            dimensions = "20\" × 14\" × 8\"",
            price = "₹95,000",
            artist = "Sri Nagaraja Shilpi",
            style = "Hoysala",
            isAvailable = false,
            aspectRatio = 0.75f
        ),
        Sculpture(
            id = "SKS-006",
            name = "Shiva Lingam with Nandi",
            description = "A traditional Shiva Lingam on a Yoni base with a beautifully carved Nandi bull facing the Lingam in devotion. The base features intricate floral scrollwork.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7b/Nandi_Halebidu.jpg/1024px-Nandi_Halebidu.jpg",
            material = "Black Granite",
            dimensions = "16\" × 12\" × 12\"",
            price = "₹65,000",
            artist = "Sri Raghavendra Shilpi",
            style = "Dravidian",
            isAvailable = true,
            aspectRatio = 0.86f
        ),
        Sculpture(
            id = "SKS-007",
            name = "Buddha in Dhyana Mudra",
            description = "Siddhartha Gautama in deep meditation, eyes half-closed in inner contemplation. The elongated earlobes, ushnisha, and serene expression capture the moment of enlightenment.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c5/Sarnath_Buddha.jpg/1024px-Sarnath_Buddha.jpg",
            material = "Red Sandstone",
            dimensions = "24\" × 14\" × 10\"",
            price = "₹1,15,000",
            artist = "Sri Vishwanath Shilpi",
            style = "Gandhara",
            isAvailable = true,
            aspectRatio = 0.67f
        ),
        Sculpture(
            id = "SKS-008",
            name = "Vishnu Sthanaka",
            description = "Lord Vishnu in the standing (Sthanaka) pose, holding the Shankha (conch), Chakra (disc), Gada (mace), and Padma (lotus). Detailed Kiritamukuta crown.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e0/Vishnu_Belur.jpg/1024px-Vishnu_Belur.jpg",
            material = "Black Granite",
            dimensions = "28\" × 12\" × 8\"",
            price = "₹1,80,000",
            artist = "Sri Nagaraja Shilpi",
            style = "Dravidian",
            isAvailable = true,
            aspectRatio = 0.63f
        ),
        Sculpture(
            id = "SKS-009",
            name = "Durga Mahishasura Mardini",
            description = "The fierce goddess Durga slaying the buffalo demon Mahishasura. An eight-armed dynamic composition showing the moment of victory.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/77/Durga_Halebidu.jpg/1024px-Durga_Halebidu.jpg",
            material = "Chlorite Soapstone",
            dimensions = "26\" × 18\" × 10\"",
            price = "₹2,20,000",
            artist = "Sri Raghavendra Shilpi",
            style = "Hoysala",
            isAvailable = true,
            aspectRatio = 0.75f
        ),
        Sculpture(
            id = "SKS-010",
            name = "Hanuman in Flight",
            description = "Lord Hanuman carrying the Sanjeevani mountain, leaping across the sky to save Lakshmana. Dynamic pose captures motion frozen in stone.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/21/Hanuman_Halebidu.jpg/1024px-Hanuman_Halebidu.jpg",
            material = "Red Sandstone",
            dimensions = "22\" × 16\" × 10\"",
            price = "₹1,05,000",
            artist = "Sri Vishwanath Shilpi",
            style = "Chalukyan",
            isAvailable = true,
            aspectRatio = 0.71f
        ),
        Sculpture(
            id = "SKS-011",
            name = "Apsara Dancer",
            description = "A celestial nymph (Apsara) frozen mid-dance. The transparent drapery carved in stone — a hallmark of Hoysala mastery.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/9/90/Belur_Temple_Wall.jpg/1024px-Belur_Temple_Wall.jpg",
            material = "Chlorite Soapstone",
            dimensions = "28\" × 10\" × 7\"",
            price = "₹1,95,000",
            artist = "Sri Nagaraja Shilpi",
            style = "Hoysala",
            isAvailable = true,
            aspectRatio = 0.6f
        ),
        Sculpture(
            id = "SKS-012",
            name = "Temple Pillar with Yali",
            description = "A miniature temple pillar topped with the mythical Yali — a composite creature with a lion's body and elephant's trunk.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a3/Badami_Cave_1.jpg/1024px-Badami_Cave_1.jpg",
            material = "Black Granite",
            dimensions = "36\" × 8\" × 8\"",
            price = "₹1,45,000",
            artist = "Sri Raghavendra Shilpi",
            style = "Dravidian",
            isAvailable = true,
            aspectRatio = 0.55f
        ),
        Sculpture(
            id = "SKS-013",
            name = "Garuda Carrying Vishnu",
            description = "The divine eagle Garuda in flight, carrying Lord Vishnu and Goddess Lakshmi.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/b/b5/Belur_Madanika_3.jpg/1024px-Belur_Madanika_3.jpg",
            material = "Chlorite Soapstone",
            dimensions = "20\" × 18\" × 10\"",
            price = "₹2,80,000",
            artist = "Sri Nagaraja Shilpi",
            style = "Hoysala",
            isAvailable = false,
            aspectRatio = 0.75f
        ),
        Sculpture(
            id = "SKS-014",
            name = "Krishna Playing Flute",
            description = "Young Krishna stands in the iconic cross-legged pose, playing the flute. Cows gather at his feet.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/0/08/Saraswati_Belur.jpg/1024px-Saraswati_Belur.jpg",
            material = "White Marble",
            dimensions = "18\" × 8\" × 6\"",
            price = "₹75,000",
            artist = "Sri Vishwanath Shilpi",
            style = "Chalukyan",
            isAvailable = true,
            aspectRatio = 0.67f
        ),
        Sculpture(
            id = "SKS-015",
            name = "Parvati Standing",
            description = "Goddess Parvati in her benevolent form, holding a lotus. Elaborate crown (Karandamukuta).",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/0/0e/Lakshmi_Halebidu.jpg/1024px-Lakshmi_Halebidu.jpg",
            material = "Chlorite Soapstone",
            dimensions = "26\" × 10\" × 7\"",
            price = "₹1,35,000",
            artist = "Sri Raghavendra Shilpi",
            style = "Hoysala",
            isAvailable = true,
            aspectRatio = 0.63f
        ),
        Sculpture(
            id = "SKS-016",
            name = "Dwarapala Guardian",
            description = "A temple door guardian (Dwarapala) in a powerful stance, wielding a mace.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e0/Hampi_Temple_Car.jpg/1024px-Hampi_Temple_Car.jpg",
            material = "Black Granite",
            dimensions = "32\" × 12\" × 10\"",
            price = "₹1,60,000",
            artist = "Sri Nagaraja Shilpi",
            style = "Dravidian",
            isAvailable = true,
            aspectRatio = 0.6f
        ),
        Sculpture(
            id = "SKS-017",
            name = "Makara Torana Arch",
            description = "A decorative archway (Torana) with makaras at the base, flowing into an elaborate scroll of foliage.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/9/90/Belur_Temple_Wall.jpg/1024px-Belur_Temple_Wall.jpg",
            material = "Chlorite Soapstone",
            dimensions = "20\" × 24\" × 4\"",
            price = "₹1,75,000",
            artist = "Sri Raghavendra Shilpi",
            style = "Hoysala",
            isAvailable = true,
            aspectRatio = 1.33f
        ),
        Sculpture(
            id = "SKS-018",
            name = "Surya on Chariot",
            description = "The Sun God Surya riding his chariot drawn by seven horses, representing the seven days of the week.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a3/Badami_Cave_1.jpg/1024px-Badami_Cave_1.jpg",
            material = "Red Sandstone",
            dimensions = "18\" × 22\" × 5\"",
            price = "₹1,40,000",
            artist = "Sri Vishwanath Shilpi",
            style = "Kalinga",
            isAvailable = true,
            aspectRatio = 1.17f
        ),
        Sculpture(
            id = "SKS-019",
            name = "Jain Tirthankara Seated",
            description = "A Jain Tirthankara in deep meditation (Kayotsarga), seated in Padmasana.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/c/c5/Sarnath_Buddha.jpg/1024px-Sarnath_Buddha.jpg",
            material = "White Marble",
            dimensions = "20\" × 14\" × 8\"",
            price = "₹90,000",
            artist = "Sri Nagaraja Shilpi",
            style = "Chalukyan",
            isAvailable = true,
            aspectRatio = 0.75f
        ),
        Sculpture(
            id = "SKS-020",
            name = "Nandi Bull Seated",
            description = "The sacred bull Nandi, vehicle of Lord Shiva, seated with folded legs and alert ears.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7b/Nandi_Halebidu.jpg/1024px-Nandi_Halebidu.jpg",
            material = "Black Granite",
            dimensions = "14\" × 18\" × 12\"",
            price = "₹70,000",
            artist = "Sri Raghavendra Shilpi",
            style = "Dravidian",
            isAvailable = true,
            aspectRatio = 1.17f
        ),
        Sculpture(
            id = "SKS-021",
            name = "Chamundi Devi Panel",
            description = "A relief panel depicting Goddess Chamundeshwari, the fierce form of Durga, patron deity of Mysuru.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/77/Durga_Halebidu.jpg/1024px-Durga_Halebidu.jpg",
            material = "Chlorite Soapstone",
            dimensions = "22\" × 16\" × 4\"",
            price = "₹1,85,000",
            artist = "Sri Nagaraja Shilpi",
            style = "Hoysala",
            isAvailable = false,
            aspectRatio = 0.75f
        ),
        Sculpture(
            id = "SKS-022",
            name = "Kamadahana Relief",
            description = "The dramatic scene of Shiva opening his third eye to incinerate Kamadeva. A masterwork of narrative sculpture.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/c/cc/Nataraja_Halebidu.jpg/1024px-Nataraja_Halebidu.jpg",
            material = "Chlorite Soapstone",
            dimensions = "18\" × 18\" × 5\"",
            price = "₹2,10,000",
            artist = "Sri Raghavendra Shilpi",
            style = "Hoysala",
            isAvailable = true,
            aspectRatio = 1.0f
        )
    )

    // ──────────────────────────────────────────────────
    // Heritage styles
    // ──────────────────────────────────────────────────

    private val heritageStyles = listOf(
        HeritageStyle(
            name = "Hoysala",
            origin = "Belur, Halebidu & Somnathpura, Karnataka",
            period = "12th–13th Century CE",
            description = "The Hoysala style is renowned for its extraordinary attention to detail — often described as 'jewelry in stone.' Master Shilpis created sculptures so intricate that individual strands of hair and jewelry chains could be discerned.",
            characteristics = listOf(
                "Extremely fine detail — hair strands, turning chains, transparent cloth",
                "Star-shaped temple plans with layered horizontal friezes",
                "Madanika bracket figures in tribhanga pose",
                "Lathe-turned pillar appearance carved entirely by hand",
                "Narrative panels from the Ramayana and Mahabharata",
                "Use of chlorite soapstone"
            ),
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/9/90/Belur_Temple_Wall.jpg/1024px-Belur_Temple_Wall.jpg"
        ),
        HeritageStyle(
            name = "Dravidian",
            origin = "Tamil Nadu, Karnataka & Andhra Pradesh",
            period = "7th Century CE onwards",
            description = "The Dravidian style is characterized by towering gopurams, massive Nandi bulls, and the iconic Dwarapala guardians. Favoring bold, powerful forms in hard materials like black granite.",
            characteristics = listOf(
                "Towering gopuram gateway towers covered in sculpture",
                "Monolithic rathas at Mamallapuram",
                "Powerful, muscular forms in black granite",
                "Massive Nandi bull sculptures facing the sanctum",
                "Dwarapala figures with fierce expressions",
                "Strict Agamic proportional systems"
            ),
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e0/Hampi_Temple_Car.jpg/1024px-Hampi_Temple_Car.jpg"
        ),
        HeritageStyle(
            name = "Chalukyan",
            origin = "Badami, Aihole & Pattadakal, Karnataka",
            period = "6th–8th Century CE",
            description = "The Chalukyan style represents one of India's earliest experiments in structural stone temple building, featuring a fusion of northern and southern elements.",
            characteristics = listOf(
                "Rock-cut cave temples with elaborate sculptural programs",
                "Fusion of Nagara (North) and Dravidian (South) elements",
                "Large narrative relief panels carved into cave walls",
                "Experimental temple forms at Aihole",
                "Ceiling panels with Brahma, Vishnu, and Shiva",
                "Elegant, restrained ornamentation"
            ),
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a3/Badami_Cave_1.jpg/1024px-Badami_Cave_1.jpg"
        )
    )

    // ──────────────────────────────────────────────────
    // Public API
    // ──────────────────────────────────────────────────

    /** Returns the full catalogue of sculptures (22 pieces). */
    fun getAllSculptures(): List<Sculpture> = allSculptures

    /** Finds a sculpture by its product ID (e.g., "SKS-001"). */
    fun getSculptureById(id: String): Sculpture? =
        allSculptures.find { it.id == id }

    /** Returns all heritage carving styles. */
    fun getHeritageStyles(): List<HeritageStyle> = heritageStyles

    /** Returns the total count of sculptures in the catalogue. */
    fun getSculptureCount(): Int = allSculptures.size
}

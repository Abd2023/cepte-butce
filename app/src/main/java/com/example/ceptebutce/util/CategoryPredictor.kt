package com.example.ceptebutce.util

object CategoryPredictor {
    
    // Simulate an AI prediction based on keywords
    fun predictCategory(description: String): String {
        val lowerDesc = description.lowercase()
        return when {
            lowerDesc.contains("market") || lowerDesc.contains("yemek") || lowerDesc.contains("su") || lowerDesc.contains("ekmek") -> "Gıda"
            lowerDesc.contains("otobüs") || lowerDesc.contains("yakıt") || lowerDesc.contains("benzin") || lowerDesc.contains("bilet") -> "Ulaşım"
            lowerDesc.contains("kira") || lowerDesc.contains("fatura") || lowerDesc.contains("elektrik") -> "Ev"
            lowerDesc.contains("sinema") || lowerDesc.contains("oyun") || lowerDesc.contains("netflix") -> "Eğlence"
            else -> "Diğer"
        }
    }
}

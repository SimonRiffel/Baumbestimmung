package simons.baumbestimmung.project

import baumbestimmung.shared.generated.resources.Res
import baumbestimmung.shared.generated.resources.char0
import baumbestimmung.shared.generated.resources.char1
import baumbestimmung.shared.generated.resources.char2
import baumbestimmung.shared.generated.resources.char3
import baumbestimmung.shared.generated.resources.char4
import baumbestimmung.shared.generated.resources.char5
import baumbestimmung.shared.generated.resources.char6
import baumbestimmung.shared.generated.resources.char7
import baumbestimmung.shared.generated.resources.char8
import baumbestimmung.shared.generated.resources.char9
import baumbestimmung.shared.generated.resources.char10
import baumbestimmung.shared.generated.resources.char11
import baumbestimmung.shared.generated.resources.char12
import baumbestimmung.shared.generated.resources.char13
import baumbestimmung.shared.generated.resources.char14
import baumbestimmung.shared.generated.resources.char15
import baumbestimmung.shared.generated.resources.char16
import baumbestimmung.shared.generated.resources.char17
import baumbestimmung.shared.generated.resources.char18
import baumbestimmung.shared.generated.resources.char19
import baumbestimmung.shared.generated.resources.char20
import baumbestimmung.shared.generated.resources.char21
import baumbestimmung.shared.generated.resources.char22
import baumbestimmung.shared.generated.resources.char23
import baumbestimmung.shared.generated.resources.failure
import org.jetbrains.compose.resources.DrawableResource

/**
 * Mapper um string und link umzuwandeln
 */
object QuestionImageMapper {
    fun getQuestionImage(questionImage : String): DrawableResource {
        return when (questionImage) {
            "char0" -> Res.drawable.char0
            "char1" -> Res.drawable.char1
            "char2" -> Res.drawable.char2
            "char3" -> Res.drawable.char3
            "char4" -> Res.drawable.char4
            "char5" -> Res.drawable.char5
            "char6" -> Res.drawable.char6
            "char7" -> Res.drawable.char7
            "char8" -> Res.drawable.char8
            "char9" -> Res.drawable.char9
            "char10" -> Res.drawable.char10
            "char11" -> Res.drawable.char11
            "char12" -> Res.drawable.char12
            "char13" -> Res.drawable.char13
            "char14" -> Res.drawable.char14
            "char15" -> Res.drawable.char15
            "char16" -> Res.drawable.char16
            "char17" -> Res.drawable.char17
            "char18" -> Res.drawable.char18
            "char19" -> Res.drawable.char19
            "char20" -> Res.drawable.char20
            "char21" -> Res.drawable.char21
            "char22" -> Res.drawable.char22
            "char23" -> Res.drawable.char23
            else -> {
                Res.drawable.failure
            }
        }
    }
}
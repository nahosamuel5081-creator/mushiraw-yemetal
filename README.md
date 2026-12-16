# ለጌታ መምጣት የተዘጋጁ ሙሽሮች (Mushiraw Yemetal)

ለወጣት ፕሮቴስታንት ክርስቲያኖች የተዘጋጀ የቅድመ ጋብቻ ምክር፣ ጭውውትና የAndroid መተግበሪያ ይዘት Repository።

## የፋይሎች አቀማመጥ (Repository Structure)
- `app/src/main/assets/mushiraw_yemetal_content_2.json` — የ6ቱ ሞጁሎች፣ ትምህርቶች፣ የ5ቱ የፍቅር ቋንቋዎች፣ የአደገኛ ምልክቶች ዝርዝርና የዲጂታል ቃል ኪዳኖች ሙሉ የJSON ይዘት።
- `app/src/main/java/com/mushiraw/yemetal/model/Models.kt` — የKotlin Serialization Data Classes።
- `app/src/main/java/com/mushiraw/yemetal/data/ContentRepository.kt` — ከAssets ያለ ኢንተርኔት (Offline) ውሂብ የሚያነብ Repository።
- `app/src/main/java/com/mushiraw/yemetal/ui/screens/LoveLanguagesScreen.kt` — የ5ቱ የፍቅር ቋንቋዎች መመዘኛና ማሳያ Jetpack Compose ገጽ።
- `app/src/main/java/com/mushiraw/yemetal/ui/MainAppNavigation.kt` — የ4 ዋና ገጾች (ዛሬ፣ ትምህርቶች፣ ጉዞዬ፣ ኅብረት) አሰሳ።
- `.github/workflows/validate.yml` — የJSON ፋይል ሲቀየር ቅርጹ ትክክል መሆኑን በራስ-ሰር የሚፈትሽ GitHub Action።

## በGitHub ላይ ለመሥራት (በስልክ ወይም በኮምፒውተር)
1. በGitHub ላይ አዲስ Repository ይፍጠሩ (ለምሳሌ `mushiraw-yemetal-android`)።
2. የወረደውን `mushiraw-yemetal-github-ready.zip` ፋይል ከፍተው ፋይሎቹን ወደ Repository ይስቀሉ (Upload files)።
3. ይዘቱን ወይም ኮዱን በGitHub Web Editor ወይም በስልክ Browser በቀጥታ ማርትዕ ይችላሉ፤ ማንኛውም ለውጥ ሲደረግ GitHub Actions JSON ፋይሉን በራስ-ሰር ያረጋግጣል።

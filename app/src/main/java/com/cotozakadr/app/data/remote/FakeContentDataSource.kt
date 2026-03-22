package com.cotozakadr.app.data.remote

import com.cotozakadr.app.domain.model.Category
import com.cotozakadr.app.domain.model.CategoryCode
import com.cotozakadr.app.domain.model.ChallengeHint
import com.cotozakadr.app.domain.model.ChallengeType
import com.cotozakadr.app.domain.model.DifficultyLevel
import com.cotozakadr.app.domain.model.Friend
import com.cotozakadr.app.domain.model.HintType
import com.cotozakadr.app.domain.model.LeaderboardEntry
import com.cotozakadr.app.domain.model.MovieFrameChallenge
import com.cotozakadr.app.domain.model.UserProfile
import com.cotozakadr.app.domain.model.UserStats
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FakeContentDataSource @Inject constructor() {

    fun dailyChallenges(): List<MovieFrameChallenge> = listOf(
        MovieFrameChallenge(
            id = "daily_1",
            imageUrl = "https://picsum.photos/seed/coto_daily_1/1200/800",
            correctTitle = "Inception",
            acceptableAnswers = listOf("Inception"),
            year = 2010,
            genres = listOf("Sci-Fi", "Thriller"),
            type = ChallengeType.MOVIE,
            hints = listOf(
                ChallengeHint(HintType.YEAR, "2010"),
                ChallengeHint(HintType.GENRE, "Sci-Fi, Thriller"),
                ChallengeHint(HintType.TYPE, "Movie"),
            ),
            categoryCode = CategoryCode.DAILY,
            difficulty = DifficultyLevel.MEDIUM,
            frameCredit = "Sample frame library",
        ),
        MovieFrameChallenge(
            id = "daily_2",
            imageUrl = "https://picsum.photos/seed/coto_daily_2/1200/800",
            correctTitle = "Stranger Things",
            acceptableAnswers = listOf("Stranger Things"),
            year = 2016,
            genres = listOf("Mystery", "Drama"),
            type = ChallengeType.SERIES,
            hints = listOf(
                ChallengeHint(HintType.YEAR, "2016"),
                ChallengeHint(HintType.GENRE, "Mystery, Drama"),
                ChallengeHint(HintType.TYPE, "Series"),
            ),
            categoryCode = CategoryCode.TV_SERIES,
            difficulty = DifficultyLevel.EASY,
            frameCredit = "Sample frame library",
        ),
        MovieFrameChallenge(
            id = "daily_3",
            imageUrl = "https://picsum.photos/seed/coto_daily_3/1200/800",
            correctTitle = "Parasite",
            acceptableAnswers = listOf("Parasite", "Gisaengchung"),
            year = 2019,
            genres = listOf("Thriller", "Drama"),
            type = ChallengeType.MOVIE,
            hints = listOf(
                ChallengeHint(HintType.YEAR, "2019"),
                ChallengeHint(HintType.GENRE, "Thriller, Drama"),
                ChallengeHint(HintType.TYPE, "Movie"),
            ),
            categoryCode = CategoryCode.KOREAN_DRAMA,
            difficulty = DifficultyLevel.HARD,
            frameCredit = "Sample frame library",
        ),
    )

    fun categories(): List<Category> = listOf(
        Category("daily", CategoryCode.DAILY, 1, false, "https://picsum.photos/seed/catdaily/900/600", "#E4B75F", "Fresh frame every day"),
        Category("popular_movies", CategoryCode.POPULAR_MOVIES, 120, false, "https://picsum.photos/seed/catpopular/900/600", "#C66B4E", "Blockbusters and beloved favorites"),
        Category("tv_series", CategoryCode.TV_SERIES, 90, false, "https://picsum.photos/seed/cattv/900/600", "#6288B1", "Prestige shows and binge-worthy mysteries"),
        Category("classics", CategoryCode.CLASSICS, 70, true, "https://picsum.photos/seed/catclassic/900/600", "#C2AA74", "Iconic cinema across decades"),
        Category("action", CategoryCode.ACTION, 85, true, "https://picsum.photos/seed/cataction/900/600", "#DA5F4A", "Explosive scenes and legendary chases"),
        Category("horror", CategoryCode.HORROR, 68, true, "https://picsum.photos/seed/cathorror/900/600", "#6D3941", "Atmospheric dread and cult scares"),
        Category("romance", CategoryCode.ROMANCE, 64, true, "https://picsum.photos/seed/catromance/900/600", "#B45D7A", "Timeless chemistry and heartbreak"),
        Category("sci_fi", CategoryCode.SCI_FI, 72, true, "https://picsum.photos/seed/catscifi/900/600", "#4F7CB3", "Future worlds and mind-benders"),
        Category("anime", CategoryCode.ANIME, 54, true, "https://picsum.photos/seed/catanime/900/600", "#8C61A8", "Stylized classics and modern hits"),
        Category("korean_drama", CategoryCode.KOREAN_DRAMA, 48, true, "https://picsum.photos/seed/catkdrama/900/600", "#7A577E", "Tense thrillers and heartfelt stories"),
        Category("polish_cinema", CategoryCode.POLISH_CINEMA, 42, true, "https://picsum.photos/seed/catpl/900/600", "#8C6A4A", "Landmark Polish films and cult series"),
    )

    fun globalLeaderboard(): List<LeaderboardEntry> = listOf(
        LeaderboardEntry(1, "u1", "FrameHunter", 12450, 29, null, false),
        LeaderboardEntry(2, "u2", "CelluloidFox", 11820, 23, null, true),
        LeaderboardEntry(3, "u3", "NoirNova", 11430, 20, null, false),
        LeaderboardEntry(4, "u4", "KinoPulse", 10970, 17, null, true),
        LeaderboardEntry(5, "u5", "SceneWhisper", 10350, 16, null, false),
    )

    fun friends(): List<Friend> = listOf(
        Friend("f1", "CelluloidFox", null, 23, 31, 11820),
        Friend("f2", "KinoPulse", null, 17, 24, 10970),
        Friend("f3", "MonoFrame", null, 9, 15, 8250),
    )

    fun currentUser(isPremium: Boolean): UserProfile = UserProfile(
        id = "self",
        username = "CineSeeker",
        avatarUrl = null,
        isPremium = isPremium,
        languageTag = "en",
        stats = UserStats(
            currentStreak = 12,
            bestStreak = 18,
            totalWins = 46,
            totalGames = 59,
            averageScore = 812,
        ),
    )
}

package com.example.homework

import com.example.homework.data.mock.MockData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MockDataTest {

    @Test
    fun repositoryListIsNotEmpty() {
        assertTrue(MockData.repositories.isNotEmpty())
    }

    @Test
    fun repositoryListContains20Items() {
        assertEquals(20, MockData.repositories.size)
    }

    @Test
    fun allRepositoriesHaveUniqueIds() {
        val ids = MockData.repositories.map { it.id }
        assertEquals(ids.size, ids.distinct().size)
    }

    @Test
    fun allRepositoriesHaveNonEmptyNames() {
        MockData.repositories.forEach { repo ->
            assertTrue("Repository id=${repo.id} has empty name", repo.name.isNotBlank())
        }
    }

    @Test
    fun allRepositoriesHaveNonEmptyOwner() {
        MockData.repositories.forEach { repo ->
            assertTrue("Repository id=${repo.id} has empty owner", repo.owner.isNotBlank())
        }
    }

    @Test
    fun allRepositoriesHaveNonEmptyDescription() {
        MockData.repositories.forEach { repo ->
            assertTrue("Repository id=${repo.id} has empty description", repo.description.isNotBlank())
        }
    }

    @Test
    fun allRepositoriesHavePositiveStars() {
        MockData.repositories.forEach { repo ->
            assertTrue("Repository id=${repo.id} has non-positive stars", repo.stars > 0)
        }
    }

    @Test
    fun allRepositoriesHaveNonNegativeForks() {
        MockData.repositories.forEach { repo ->
            assertTrue("Repository id=${repo.id} has negative forks", repo.forks >= 0)
        }
    }

    @Test
    fun allRepositoriesHaveValidLanguage() {
        val validLanguages = setOf("Kotlin", "Java")
        MockData.repositories.forEach { repo ->
            assertTrue(
                "Repository id=${repo.id} has unexpected language: ${repo.language}",
                repo.language in validLanguages
            )
        }
    }

    @Test
    fun allRepositoriesHaveNonEmptyTopics() {
        MockData.repositories.forEach { repo ->
            assertTrue("Repository id=${repo.id} has empty topics", repo.topics.isNotEmpty())
        }
    }

    @Test
    fun firstRepositoryHasExpectedOwner() {
        val first = MockData.repositories.first()
        assertEquals("IoTLabs", first.owner)
    }

    @Test
    fun noRepositoryContainsSolevarLive() {
        MockData.repositories.forEach { repo ->
            assertTrue(
                "Repository id=${repo.id} still references forbidden owner",
                repo.owner != "SolevarLive"
            )
        }
    }

    @Test
    fun repositoryIdsAreSequential() {
        val ids = MockData.repositories.map { it.id }
        val expected = (1L..20L).toList()
        assertEquals(expected, ids)
    }

    @Test
    fun allRepositoriesHaveNonEmptyReadme() {
        MockData.repositories.forEach { repo ->
            assertTrue("Repository id=${repo.id} has empty readme", repo.readme.isNotBlank())
        }
    }

    @Test
    fun allRepositoriesHaveUpdatedAtDate() {
        MockData.repositories.forEach { repo ->
            assertTrue("Repository id=${repo.id} has empty updatedAt", repo.updatedAt.isNotBlank())
            assertTrue(
                "Repository id=${repo.id} has invalid date format",
                repo.updatedAt.matches(Regex("\\d{4}-\\d{2}-\\d{2}"))
            )
        }
    }
}

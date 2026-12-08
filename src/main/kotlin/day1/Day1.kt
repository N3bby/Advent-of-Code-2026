package day1

typealias Id = String
typealias Frequency = Int

fun getIdFrequencies(ids: List<Id>): Map<Id, Frequency> = ids
    .groupBy { it }
    .mapValues { (_, value) -> value.size }

fun Map<Id, Frequency>.getNMostFrequentIds(n: Int) : List<Id> = toList()
    .sortedByDescending { (_, count) -> count }
    .take(3)
    .map { (id, _) -> id }

fun Map<Id, Frequency>.getNLeastFrequentIds(n: Int) : List<Id> = toList()
    .sortedByDescending { (_, count) -> count }
    .takeLast(3)
    .map { (id, _) -> id }
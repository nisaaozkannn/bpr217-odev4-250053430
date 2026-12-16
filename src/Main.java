import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        System.out.println("BPR215 Ödev 2 | Hayriye Nisa Özkan| 250053430");
        System.out.println("--------------------------------------------------");

        long studentSeed = 250053430L;
        Runner[] runners = RunnerGenerator.generate(1000, studentSeed);

        System.out.println("İlk 5 Koşucu:");
        for (int i = 0; i < 5; i++) {
            System.out.println(runners[i]);
        }

        long totalDuration = SearchTools.totalSeconds(runners, 0);
        long averageDuration = totalDuration / runners.length;
        Runner fastestRunner = SearchTools.fastest(runners, 0);
        int alanyaCount = SearchTools.countByCity(runners, 0, "Alanya");

        System.out.println("\n--- Özyinelemeli Metot Sonuçları ---");
        System.out.println("Toplam Süre (sn): " + totalDuration);
        System.out.println("Ortalama Süre (sn): " + averageDuration);
        System.out.println("En Hızlı Koşucu: " + fastestRunner);
        System.out.println("Alanya'dan Katılan Koşucu Sayısı: " + alanyaCount);

        // 3. Arama deneyleri
        System.out.println("\n--- Arama Deneyleri ---");
        SearchTools.inspectedCount = 0;
        int existingBib = 1500;
        int foundBibIndex = SearchTools.binarySearchByBib(runners, existingBib, 0, runners.length - 1);
        System.out.println("İkili Arama (Göğüs No " + existingBib + "): İndeks = " + foundBibIndex + ", Bakılan Eleman = " + SearchTools.inspectedCount);

        SearchTools.inspectedCount = 0;
        int missingBib = 9999;
        int missingBibIndex = SearchTools.binarySearchByBib(runners, missingBib, 0, runners.length - 1);
        System.out.println("İkili Arama (Göğüs No " + missingBib + "): İndeks = " + missingBibIndex + ", Bakılan Eleman = " + SearchTools.inspectedCount);

        SearchTools.inspectedCount = 0;
        String lastRunnerName = runners[runners.length - 1].getName();
        int foundNameIndex = SearchTools.linearSearchByName(runners, lastRunnerName);
        System.out.println("Doğrusal Arama (Ad '" + lastRunnerName + "'): İndeks = " + foundNameIndex + ", Bakılan Eleman = " + SearchTools.inspectedCount);

        SearchTools.inspectedCount = 0;
        String missingName = "Ali Veli";
        int missingNameIndex = SearchTools.linearSearchByName(runners, missingName);
        System.out.println("Doğrusal Arama (Ad '" + missingName + "'): İndeks = " + missingNameIndex + ", Bakılan Eleman = " + SearchTools.inspectedCount);

        // 4. Sıralama deneyi (100, 1.000, 10.000)
        System.out.println("\n--- Sıralama Deneyi ---");
        System.out.println("Boyut\tAlgoritma\tKarşılaştırma\tSüre (ms)\tDoğrulama");
        int[] sampleSizes = {100, 1000, 10000};

        for (int size : sampleSizes) {
            Runner[] baseData = RunnerGenerator.generate(size, studentSeed);
            Runner[] expectedSorted = baseData.clone();
            Arrays.sort(expectedSorted);

            // Selection Sort
            Runner[] selectionCopy = baseData.clone();
            Sorter.comparisonCount = 0;
            long startSelection = System.nanoTime();
            Sorter.selectionSort(selectionCopy);
            double selectionMs = (System.nanoTime() - startSelection) / 1_000_000.0;
            System.out.printf("%d\tSelectionSort\t%d\t%.3f\t%s\n",
                    size, Sorter.comparisonCount, selectionMs, verifySorted(selectionCopy, expectedSorted));

            // Insertion Sort
            Runner[] insertionCopy = baseData.clone();
            Sorter.comparisonCount = 0;
            long startInsertion = System.nanoTime();
            Sorter.insertionSort(insertionCopy);
            double insertionMs = (System.nanoTime() - startInsertion) / 1_000_000.0;
            System.out.printf("%d\tInsertionSort\t%d\t%.3f\t%s\n",
                    size, Sorter.comparisonCount, insertionMs, verifySorted(insertionCopy, expectedSorted));

            // Merge Sort
            Runner[] mergeCopy = baseData.clone();
            Sorter.comparisonCount = 0;
            long startMerge = System.nanoTime();
            Runner[] mergeResult = Sorter.mergeSort(mergeCopy);
            double mergeMs = (System.nanoTime() - startMerge) / 1_000_000.0;
            System.out.printf("%d\tMergeSort\t%d\t%.3f\t%s\n",
                    size, Sorter.comparisonCount, mergeMs, verifySorted(mergeResult, expectedSorted));
        }

        // 5. Kararlılık deneyi
        System.out.println("\n--- Kararlılık Deneyi ---");
        Runner[] stabilityList = {
                new Runner(1001, "Ali", "Alanya", 12000),
                new Runner(1002, "Banu", "Konya", 11000),
                new Runner(1003, "Cem", "Alanya", 12000),
                new Runner(1004, "Duru", "İzmir", 10500),
                new Runner(1005, "Eda", "Antalya", 11000),
                new Runner(1006, "Fatih", "Ankara", 12000),
                new Runner(1007, "Gül", "Manavgat", 10500),
                new Runner(1008, "Hakan", "Alanya", 11000)
        };

        Runner[] stabilitySelection = stabilityList.clone();
        Sorter.selectionSort(stabilitySelection);
        System.out.println("Selection Sort Sonucu:");
        for (Runner runner : stabilitySelection) {
            System.out.println(runner);
        }

        Runner[] stabilityInsertion = stabilityList.clone();
        Sorter.insertionSort(stabilityInsertion);
        System.out.println("\nInsertion Sort Sonucu:");
        for (Runner runner : stabilityInsertion) {
            System.out.println(runner);
        }
    }

    private static String verifySorted(Runner[] actual, Runner[] expected) {
        if (actual.length != expected.length) {
            return "hatalı";
        }
        for (int i = 0; i < actual.length; i++) {
            if (actual[i].getFinishSeconds() != expected[i].getFinishSeconds()) {
                return "hatalı";
            }
        }
        return "doğru";
    }
}

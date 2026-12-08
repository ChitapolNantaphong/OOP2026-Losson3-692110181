  // Task 5 - This file does NOT compile. It has 3 errors from the static rules.
// TODO Task 5: fix it. Follow the rules in the comments.
// Do not add static just to make an error go away.
  public class StoreReport {
      String storeName;
      static int reportsPrinted = 0;

      StoreReport(String storeName) {
          this.storeName = storeName;
      }

      void printHeader() {
          System.out.println("=== " + storeName + " ===");
          reportsPrinted++;
      }

      void printFooter() {
          System.out.println("Reports printed: " + reportsPrinted);
      }

      static int getReportsPrinted() {
          return reportsPrinted;
      }

      public static void main(String[] args) {
          StoreReport report = new StoreReport("Campus Store");

          report.printHeader();
          report.printFooter();
      }
  }

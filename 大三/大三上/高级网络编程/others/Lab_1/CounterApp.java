// public class CounterApp {
//     public static void main(String[] args) {
//         Counter a = new Counter();
//         Thread b = new Thread(new SleepyCounter());
//         a.start();
//         b.start();
//         try {
//             Thread.sleep(1000); // Sleep for 1 second
//         } catch (InterruptedException e) {
//             e.printStackTrace();
//         }
//         b.interrupt();
//             try {
//                 a.join();
//                 b.join();
//             } catch (InterruptedException e) {
//                 e.printStackTrace();
//             }
//         System.out.println("Finished");
//     }
// }

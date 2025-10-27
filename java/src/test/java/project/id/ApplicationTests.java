package project.id;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import project.id.dto.CreateProductDto;
import project.id.service.ProductionService;

import javax.persistence.OptimisticLockException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@SpringBootTest
class ApplicationTests {
	//                    try {
//                        Thread.sleep(500); // delay 0.5 detik
//                    } catch (InterruptedException e) {
//                        Thread.currentThread().interrupt(); // best practice
//                    }

//	@Autowired
//	private ProductionService productionService;
//
//	@Test
//	void testOptimisticLock() throws InterruptedException {
//		// Input yang sama, supaya dua thread tabrakan di row sama
//		CreateProductDto input = new CreateProductDto();
//		input.setProductId("MEJA-01");
//		input.setQty(5L);
//		input.setProsess("cutting");
//
//		int threadCount = 2; // thread yang mau dijalanin
//		ExecutorService executor = Executors.newFixedThreadPool(threadCount); // buat jalanin thread
//		CountDownLatch readyLatch = new CountDownLatch(threadCount); // mastii thread siap sebelum update
//		CountDownLatch startLatch = new CountDownLatch(1); // lepas thread barengan biar tabrakan
//
//		for (int i = 0; i < threadCount; i++) {
//			executor.submit(() -> {
//				try {
//					readyLatch.countDown(); // thread siap
//					startLatch.await();     // tunggu semua siap
//
//					productionService.startProduction(input);
//					System.out.println("SUCCESS");
//				} catch (ObjectOptimisticLockingFailureException e) {
//					System.out.println("FAILED: Update gagal, data sedang diubah orang lain. Silakan coba lagi.");
////					System.out.println("FAILED: " + e.getMessage());
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			});
//		}
//
//		// Tunggu semua thread siap
//		readyLatch.await();
//		startLatch.countDown(); // lepas semua thread
//
//		executor.shutdown();
//		executor.awaitTermination(5, TimeUnit.SECONDS);
//	}
}

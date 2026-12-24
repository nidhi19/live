package com.showpass.live;

import com.showpass.live.catalog.Event;
import com.showpass.live.catalog.EventType;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.Duration;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class LiveApplication {

	public static void main(String[] args) {

		SpringApplication.run(LiveApplication.class, args);
//		Event ok = Event.builder("Kal Ho Naa Ho", EventType.MOVIE)
//				.language("Hindi")
//				.duration(Duration.ofMinutes(186))
//				.build();
//		System.out.println(ok);

		ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 20, 5, TimeUnit.MINUTES, new ArrayBlockingQueue<>(5) );

		threadPoolExecutor.submit(() -> {
			for( int i = 0; i < 101; i++) {
				Event ok1 = Event.builder("Kal Ho Naa Ho", EventType.MOVIE)
						.language("Hindi")
						.duration(Duration.ofMinutes(186))
						.build();
				System.out.println(ok1);

			}
		});

//		Event bad = Event.builder("Kal Ho Naa Ho", EventType.MOVIE)
//				.duration(Duration.ZERO)
//				.build();
	}

}

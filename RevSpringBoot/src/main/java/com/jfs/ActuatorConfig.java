package com.jfs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.micrometer.core.aop.CountedAspect;
import io.micrometer.core.aop.TimedAspect;
import io.micrometer.core.instrument.MeterRegistry;

@Configuration
public class ActuatorConfig {
	
	@Bean
	public TimedAspect sampleTimedAspect(MeterRegistry m) {
		return new TimedAspect(m);
	}
	@Bean
	public CountedAspect sampleCountedAspect(MeterRegistry m) {
		return new CountedAspect(m);
	}
	
	
}

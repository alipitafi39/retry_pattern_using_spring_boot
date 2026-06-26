package com.retry_pattern.config;

import org.springframework.context.annotation.Bean;
import org.springframework.retry.backoff.FixedBackOffPolicy;
import org.springframework.retry.policy.SimpleRetryPolicy;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.stereotype.Component;

@Component
public class RetryTemplateConfig {

	@Bean
	public RetryTemplate retryTemplate() {

	    RetryTemplate retryTemplate = new RetryTemplate();

	    FixedBackOffPolicy backOff = new FixedBackOffPolicy();
	    backOff.setBackOffPeriod(10000);

	    retryTemplate.setBackOffPolicy(backOff);

	    SimpleRetryPolicy retryPolicy =
	            new SimpleRetryPolicy(3);

	    retryTemplate.setRetryPolicy(retryPolicy);

	    return retryTemplate;
	}
}
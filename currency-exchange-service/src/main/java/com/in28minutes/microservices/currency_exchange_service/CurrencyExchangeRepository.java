package com.in28minutes.microservices.currency_exchange_service;

import org.springframework.data.repository.Repository;

public interface CurrencyExchangeRepository extends Repository<CurrencyExchange,Long>{
	
	CurrencyExchange findByFromAndTo(String from,String to);

}

package spring.microservices.currency_exchange_service;

import io.micrometer.observation.annotation.Observed;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;


@RestController
@Observed
public class CurrencyExchangeController {

    private Logger logger =  LoggerFactory.getLogger(CurrencyExchangeController.class);

    @Autowired
    private CurrencyExchangeRepository currencyExchangeRepository;
    @Autowired
    private Environment environment;
    @Observed
    @GetMapping("currency-exchange/from/{from}/to/{to}")
    public CurrencyExchange retrieveExchangeValue(@PathVariable String from,
                                                  @PathVariable String to){

        //2026-02-26T15:32:11.442-06:00  INFO [currency-exchange,2cf9b2516bab76b7ff0785ef83c96da1,a624bdf4b93a6e5a] 18644 --- [currency-exchange] [nio-8000-exec-1] [2cf9b2516bab76b7ff0785ef83c96da1-a624bdf4b93a6e5a] s.m.c.CurrencyExchangeController         : Currency exchange happeing from USD to INR
        logger.info("Currency exchange happeing from {} to {}", from,to);
        //CurrencyExchange currencyExchange = new CurrencyExchange(1000L, from, to, BigDecimal.valueOf(86.5));
        CurrencyExchange currencyExchange = currencyExchangeRepository.findByFromAndTo(from, to);

        if(currencyExchange == null){
            throw  new RuntimeException("Unable to find the data from "+from+" to "+to);
        }
        String port = environment.getProperty("local.server.port");
        currencyExchange.setEnvironment(port);
        return currencyExchange;
    }
}

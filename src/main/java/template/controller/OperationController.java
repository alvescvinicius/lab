package template.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import template.client.BinanceClient;
import template.dto.Kline;
import template.model.Operation;
import template.params.OperationParams;
import template.service.OperationService;
import template.util.EmaCalculator;

@Component
public class OperationController {

	@Autowired
	private BinanceClient binanceClient;

	@Autowired
	private OperationService operationService;

	public void startOperation() throws Exception {

		// --
		// -- 1. Recupera operacao
		// --
		Operation operation = this.operationService.getOperation();
		System.out.println(operation);

		// --
		// -- 2. Recupera intervalos para geração de EMA
		// --
		List<Kline> macroCandles = this.binanceClient.getKlineInformations(OperationParams.COIN_SYMBOL,
				OperationParams.INTERVAL, OperationParams.LIMIT);
		List<Double> macroCloses = macroCandles.stream().map(Kline::getClose).map(Double::valueOf)
				.collect(Collectors.toList());

		// --
		// -- 3. Gera EMA macro
		// --
		List<Double> macroEma9 = EmaCalculator.calculateEMA(macroCloses, 9);
		List<Double> macroEma21 = EmaCalculator.calculateEMA(macroCloses, 21);
		List<Double> macroEma48 = EmaCalculator.calculateEMA(macroCloses, 48);

		Double lastMacroEma9 = EmaCalculator.getLastValue(macroEma9);
		Double lastMacroEma21 = EmaCalculator.getLastValue(macroEma21);
		Double lastMacroEma48 = EmaCalculator.getLastValue(macroEma48);

		System.out.println("MACRO EMA9  = " + lastMacroEma9);
		System.out.println("MACRO EMA21 = " + lastMacroEma21);
		System.out.println("MACRO EMA48 = " + lastMacroEma48);

		// --
		// -- 4. Gera EMA micro
		// --

		// --
		// -- 5. Recupera valores atuais do ativo
		// --

		// --
		// -- 6. Processa compra
		// -- 6.1 Enquanto preço de compra nao foi alcancado, monitorar
		// -- 6.2 Comprar

		// --
		// -- 7. Processa venda
		// -- 7.1 Enquanto preço de venda nao foi alcancado, monitorar
		// -- 7.2 Vender

	}

	public Operation getOperation() {

		return null;
	}

}

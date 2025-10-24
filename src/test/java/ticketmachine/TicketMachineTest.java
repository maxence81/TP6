package ticketmachine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TicketMachineTest {
	private static final int PRICE = 50; 

	private TicketMachine machine; 

	@BeforeEach
	public void setUp() {
 		machine = new TicketMachine(PRICE); 
	}

	@Test
	//le prix affiché correspond à l’initialisation
	void prixInitialisation() {
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	//la balance change quand on insère de l’argent
	void insertBalance() {
		machine.insertMoney(10);
		machine.insertMoney(20);
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test
	//on n’imprime pas le ticket si le montant inséré est insuffisant
	void impressionTicketInsufisant() {
		machine.insertMoney(PRICE -10);
		assertFalse(machine.printTicket(), "Le ticket ne devrait pas être imprimé si le paiement est incomplet");
	}

	@Test
	//on imprime le ticket si le montant inséré est suffisant
	void impressionTicketSufisant() {
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(), "Le ticket devrait être imprimé si le paiement est complet");
	}

	@Test
	//Quand on imprime un ticket la balance est décrémentée du prix du ticket
	void BalanceDecrementation() {
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		assertEquals(20, machine.getBalance(), "La balance n'est pas maj");
	}

	@Test
	//le montant collecté est mis à jour quand on imprime un ticket (pas avant)
	void majBalance() {
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		assertEquals(PRICE, machine.getTotal(), "Le total n'est pas correctement maj après impression du ticket");
	}

	@Test
	//refund() rend correctement la monnaie
	void BalancePasmaj() {
		machine.insertMoney(PRICE - 10);
		machine.printTicket();
		assertEquals(0, machine.getTotal(), "Le total ne devrait pas changer si le ticket n'est pas imprimé");
	}

	@Test
	//refund()remet la balance à zéro
	void testRenboursement() {
		machine.insertMoney(30);
		int refund = machine.refund();
		assertEquals(30, refund, "Le montant remboursé est incorrect");
		assertEquals(0, machine.getBalance(), "La balance devrait être remise à zéro après remboursement");
	}

	@Test
	//on ne peut pas insérer un montant négatif
	void testInsertionNegative() {
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
			machine.insertMoney(0);
		});
		assertEquals("Amount must be positive", exception.getMessage());

		exception = assertThrows(IllegalArgumentException.class, () -> {
			machine.insertMoney(-10);
		});
		assertEquals("Amount must be positive", exception.getMessage());
	}

	@Test
	//on ne peut pas créer de machine qui délivre des tickets dont le prix est négatif
	void testNegatifNull() {
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
			new TicketMachine(0);
		});
		assertEquals("Ticket price must be positive", exception.getMessage());

		exception = assertThrows(IllegalArgumentException.class, () -> {
			new TicketMachine(-10);
		});
		assertEquals("Ticket price must be positive", exception.getMessage());
	}

}
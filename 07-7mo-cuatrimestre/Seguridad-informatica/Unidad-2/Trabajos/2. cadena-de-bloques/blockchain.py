from time import time
from typing import List, Dict, Any
from block import Block


class Blockchain:
    """
    Clase que representa la cadena de bloques completa.
    
    Atributos:
        chain: Lista de bloques en la cadena
        pending_transactions: Transacciones pendientes de ser minadas
        difficulty: Dificultad de minado (número de ceros requeridos)
        mining_reward: Recompensa por minar un bloque
    """
    
    def __init__(self, difficulty: int = 4):
        self.chain: List[Block] = []
        self.pending_transactions: List[Dict[str, Any]] = []
        self.difficulty = difficulty
        self.mining_reward = 10
        self.create_genesis_block()
    
    def create_genesis_block(self):
        """
        Crea el primer bloque de la cadena (bloque génesis).
        """
        genesis_block = Block(0, time(), [], "0")
        genesis_block.mine_block(self.difficulty)
        self.chain.append(genesis_block)
    
    def get_latest_block(self) -> Block:
        """
        Obtiene el último bloque de la cadena.
        
        Returns:
            El bloque más reciente
        """
        return self.chain[-1]
    
    def add_transaction(self, sender: str, recipient: str, amount: float) -> bool:
        """
        Agrega una nueva transacción a la lista de transacciones pendientes.
        
        Args:
            sender: Dirección del emisor
            recipient: Dirección del receptor
            amount: Cantidad a transferir
            
        Returns:
            True si la transacción fue agregada exitosamente
        """
        transaction = {
            'sender': sender,
            'recipient': recipient,
            'amount': amount,
            'timestamp': time()
        }
        self.pending_transactions.append(transaction)
        return True
    
    def mine_pending_transactions(self, miner_address: str):
        """
        Mina todas las transacciones pendientes y crea un nuevo bloque.
        Agrega la recompensa de minado como transacción pendiente.
        
        Args:
            miner_address: Dirección del minero que recibirá la recompensa
        """
        if not self.pending_transactions:
            print("No hay transacciones pendientes para minar.")
            return
        
        # Crear nuevo bloque con las transacciones pendientes
        block = Block(
            index=len(self.chain),
            timestamp=time(),
            transactions=self.pending_transactions,
            previous_hash=self.get_latest_block().hash
        )
        
        print(f"\nMinando bloque {block.index}...")
        block.mine_block(self.difficulty)
        print(f"Bloque minado: {block.hash}")
        
        # Agregar el bloque a la cadena
        self.chain.append(block)
        
        # Resetear transacciones pendientes y agregar recompensa
        self.pending_transactions = [
            {
                'sender': 'SISTEMA',
                'recipient': miner_address,
                'amount': self.mining_reward,
                'timestamp': time()
            }
        ]
    
    def get_balance(self, address: str) -> float:
        """
        Calcula el balance de una dirección específica.
        
        Args:
            address: Dirección a consultar
            
        Returns:
            Balance total de la dirección
        """
        balance = 0
        
        # Revisar todas las transacciones en todos los bloques
        for block in self.chain:
            for transaction in block.transactions:
                if transaction['sender'] == address:
                    balance -= transaction['amount']
                if transaction['recipient'] == address:
                    balance += transaction['amount']
        
        # Revisar transacciones pendientes
        for transaction in self.pending_transactions:
            if transaction['sender'] == address:
                balance -= transaction['amount']
            if transaction['recipient'] == address:
                balance += transaction['amount']
        
        return balance
    
    def is_chain_valid(self) -> bool:
        """
        Valida la integridad de toda la cadena de bloques.
        Verifica que los hashes sean correctos y estén enlazados apropiadamente.
        
        Returns:
            True si la cadena es válida, False en caso contrario
        """
        # Verificar desde el segundo bloque (el génesis es válido por definición)
        for i in range(1, len(self.chain)):
            current_block = self.chain[i]
            previous_block = self.chain[i - 1]
            
            # Verificar que el hash del bloque sea correcto
            if current_block.hash != current_block.calculate_hash():
                print(f"Hash inválido en bloque {i}")
                return False
            
            # Verificar que el enlace al bloque anterior sea correcto
            if current_block.previous_hash != previous_block.hash:
                print(f"Enlace roto entre bloques {i-1} y {i}")
                return False
            
            # Verificar que cumpla con la dificultad
            if not current_block.hash.startswith('0' * self.difficulty):
                print(f"Bloque {i} no cumple con la dificultad requerida")
                return False
        
        return True
    
    def print_chain(self):
        """
        Imprime toda la cadena de bloques de forma legible.
        """
        print("\n" + "="*80)
        print("BLOCKCHAIN COMPLETA")
        print("="*80)
        
        for block in self.chain:
            print(f"\nBloque #{block.index}")
            print(f"Timestamp: {block.timestamp}")
            print(f"Hash: {block.hash}")
            print(f"Hash Anterior: {block.previous_hash}")
            print(f"Nonce: {block.nonce}")
            print(f"Transacciones ({len(block.transactions)}):")
            for i, tx in enumerate(block.transactions, 1):
                print(f"  {i}. {tx['sender']} -> {tx['recipient']}: {tx['amount']}")
            print("-" * 80)


def main():
    """
    Función principal que demuestra el uso del blockchain.
    """
    print("="*80)
    print("DEMOSTRACIÓN DE BLOCKCHAIN EN PYTHON")
    print("="*80)
    
    # Crear blockchain con dificultad 4 (requiere 4 ceros al inicio del hash)
    print("\n1. Creando blockchain...")
    blockchain = Blockchain(difficulty=4)
    print(f"Bloque génesis creado: {blockchain.get_latest_block().hash}")
    
    # Agregar transacciones
    print("\n2. Agregando transacciones...")
    blockchain.add_transaction("Alice", "Bob", 50)
    blockchain.add_transaction("Bob", "Carlos", 25)
    blockchain.add_transaction("Carlos", "Diana", 10)
    print(f"Transacciones agregadas: {len(blockchain.pending_transactions)}")
    
    # Minar bloque
    print("\n3. Minando primer bloque...")
    blockchain.mine_pending_transactions("Minero1")
    
    # Agregar más transacciones
    print("\n4. Agregando más transacciones...")
    blockchain.add_transaction("Diana", "Alice", 15)
    blockchain.add_transaction("Alice", "Carlos", 30)
    print(f"Transacciones agregadas: {len(blockchain.pending_transactions)}")
    
    # Minar segundo bloque
    print("\n5. Minando segundo bloque...")
    blockchain.mine_pending_transactions("Minero2")
    
    # Minar recompensas pendientes
    print("\n6. Minando recompensas de mineros...")
    blockchain.mine_pending_transactions("Minero1")
    
    # Mostrar balances
    print("\n7. Balances de las cuentas:")
    print("="*80)
    addresses = ["Alice", "Bob", "Carlos", "Diana", "Minero1", "Minero2"]
    for address in addresses:
        balance = blockchain.get_balance(address)
        print(f"{address}: {balance}")
    
    # Validar blockchain
    print("\n8. Validando integridad del blockchain...")
    is_valid = blockchain.is_chain_valid()
    print(f"¿Blockchain válido? {'✓ SÍ' if is_valid else '✗ NO'}")
    
    # Mostrar blockchain completo
    blockchain.print_chain()
    
    # Demostrar intento de manipulación
    print("\n9. Demostrando seguridad: Intentando manipular un bloque...")
    print("Modificando la primera transacción del bloque 1...")
    original_amount = blockchain.chain[1].transactions[0]['amount']
    blockchain.chain[1].transactions[0]['amount'] = 1000
    
    print(f"Validando blockchain después de la manipulación...")
    is_valid_after = blockchain.is_chain_valid()
    print(f"¿Blockchain válido? {'✓ SÍ' if is_valid_after else '✗ NO (Manipulación detectada!)'}")
    
    # Restaurar valor original
    blockchain.chain[1].transactions[0]['amount'] = original_amount
    
    print("\n" + "="*80)
    print("DEMOSTRACIÓN COMPLETADA")
    print("="*80)


if __name__ == "__main__":
    main()

import hashlib
import json
from typing import List, Dict, Any


class Block:
    """
    Clase que representa un bloque individual en la blockchain.
    
    Atributos:
        index: Posición del bloque en la cadena
        timestamp: Marca de tiempo de creación del bloque
        transactions: Lista de transacciones incluidas en el bloque
        previous_hash: Hash del bloque anterior
        nonce: Número usado para el proof of work
        hash: Hash calculado del bloque actual
    """
    
    def __init__(self, index: int, timestamp: float, transactions: List[Dict[str, Any]], 
                 previous_hash: str, nonce: int = 0):
        self.index = index
        self.timestamp = timestamp
        self.transactions = transactions
        self.previous_hash = previous_hash
        self.nonce = nonce
        self.hash = self.calculate_hash()
    
    def calculate_hash(self) -> str:
        """
        Calcula el hash SHA-256 del bloque usando sus atributos.
        
        Returns:
            String hexadecimal del hash calculado
        """
        block_data = {
            'index': self.index,
            'timestamp': self.timestamp,
            'transactions': self.transactions,
            'previous_hash': self.previous_hash,
            'nonce': self.nonce
        }
        block_string = json.dumps(block_data, sort_keys=True)
        return hashlib.sha256(block_string.encode()).hexdigest()
    
    def mine_block(self, difficulty: int):
        """
        Mina el bloque ajustando el nonce hasta encontrar un hash que cumple
        con la dificultad especificada (número de ceros al inicio).
        
        Args:
            difficulty: Número de ceros que debe tener el hash al inicio
        """
        target = '0' * difficulty
        while self.hash[:difficulty] != target:
            self.nonce += 1
            self.hash = self.calculate_hash()
    
    def __repr__(self) -> str:
        return f"Block(index={self.index}, hash={self.hash[:10]}..., prev={self.previous_hash[:10]}...)"

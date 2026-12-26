import React from 'react';
import './DeleteModal.css'

const DeleteModal = ({
    isOpen,
    onClose,
    onConfirm,
    animalName
}) => {
    if (!isOpen) return null;

    return (
        <div className="delete-modal-overlay">
            <div className="delete-modal-container">
                <div className="delete-modal-content">
                    <h2 className="delete-modal-title">¿Estás seguro de que quieres borrar a</h2>
                    <p className="delete-modal-animal-name">{animalName}?</p>
                </div>

                <div className="delete-modal-actions">
                    <button
                        className="delete-modal-btn delete-modal-btn-cancel"
                        onClick={onClose}
                    >
                        Cancelar
                    </button>
                    <button
                        className="delete-modal-btn delete-modal-btn-confirm"
                        onClick={onConfirm}
                    >
                        Continuar
                    </button>
                </div>
            </div>
        </div>
    );
};

export default DeleteModal;
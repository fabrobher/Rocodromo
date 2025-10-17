import { Button, Modal, ModalBody, ModalFooter, ModalHeader } from "reactstrap";

/**
 * Modal que se muestra al comienzo del turno del jugador
 * para elegir entre PREPARING o CLIMBING.
 *
 * @param {function} setVisible - Función para actualizar visibilidad.
 * @param {boolean} visible - Estado actual de visibilidad.
 * @param {function} onChooseState - Callback que recibe el estado elegido ("PREPARING" o "CLIMBING").
 */
export default function getStateChoiceModal(setVisible, visible, onChooseState) {
    const handleVisible = () => setVisible(!visible);

    const handleChoose = (state) => {
        onChooseState(state);
        handleVisible();
    };

    return (
        <Modal isOpen={visible} toggle={handleVisible} keyboard={false} centered>
            <ModalHeader toggle={handleVisible}>Your Turn!</ModalHeader>
            <ModalBody>
                <p>Choose your action for this turn:</p>
            </ModalBody>
            <ModalFooter>
                <Button color="warning" onClick={() => handleChoose("PREPARING")}>
                    🧰 Preparing
                </Button>
                <Button color="primary" onClick={() => handleChoose("CLIMBING")}>
                    🧗‍♂️ Climbing
                </Button>
            </ModalFooter>
        </Modal>
    );
}

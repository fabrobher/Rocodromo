import { useState } from 'react';
import { Button, Input, Modal, ModalBody, ModalFooter, ModalHeader } from 'reactstrap';

function JoinModal({ isOpen, toggle, match, onJoin }) {
    const [code, setCode] = useState("");

    const handleJoin = () => {
        if (code.trim() === match.code) {
            onJoin(match);
        } else {
            alert("Invalid match code");
        }
    };

    return (
        <Modal isOpen={isOpen} toggle={toggle}>
            <ModalHeader toggle={toggle}>Enter Match Code</ModalHeader>
            <ModalBody>
                <Input
                    type="text"
                    placeholder="Enter code"
                    value={code}
                    onChange={(e) => setCode(e.target.value)}
                />
            </ModalBody>
            <ModalFooter>
                <Button color="primary" onClick={handleJoin}>Join</Button>
                <Button color="secondary" onClick={toggle}>Cancel</Button>
            </ModalFooter>
        </Modal>
    );
}

export default JoinModal;
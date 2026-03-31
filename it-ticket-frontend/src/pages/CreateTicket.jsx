import {useState} from "react";
import api from "../services/api";

function CreateTicket() {
    const [title, setTitle] = useState("");
    const [description, setDescription] = useState("");
    const [status, setStatus] = useState("OPEN");
    const [priority, setPriority] = useState("LOW");

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            await api.post("/tickets/create", {
                title,
                description,
                status,
                priority
            });
            alert("Ticket created successfully!");
            // Reset form or show success message
            setTitle("");
            setDescription("");
            setStatus("OPEN");
            setPriority("LOW");
            
        } catch (error) {
            console.error("Error creating ticket:", error);
        }
    };

    return (
        <div>
            <h2>Create Ticket</h2>
            <form onSubmit={handleSubmit}>
                <div>
                    <label>Title:</label>
                    <input
                        type="text"
                        value={title}
                        onChange={(e) => setTitle(e.target.value)}
                        required
                    />
                </div>
                <div>
                    <label>Description:</label>
                    <textarea
                        value={description}
                        onChange={(e) => setDescription(e.target.value)}
                        required
                    />
                </div>
                <div>
                    <label>Status:</label>
                    <select value={status} onChange={(e) => setStatus(e.target.value)}>
                        <option value="OPEN">Open</option>
                        <option value="IN_PROGRESS">In Progress</option>
                        <option value="CLOSED">Closed</option>
                    </select>
                </div>
                <div>
                    <label>Priority:</label>
                    <select value={priority} onChange={(e) => setPriority(e.target.value)}>
                        <option value="LOW">Low</option>
                        <option value="MEDIUM">Medium</option>
                        <option value="HIGH">High</option>
                    </select>
                </div>
                <button type="submit">Create Ticket</button>
            </form>
        </div>
    );
}

export default CreateTicket;


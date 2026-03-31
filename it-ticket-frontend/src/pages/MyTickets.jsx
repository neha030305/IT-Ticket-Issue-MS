import { useEffect } from "react";
import api from "../services/api";
import { useState } from "react";

function MyTickets() {
    const [tickets, setTickets] = useState([]);

    useEffect(() => {
        api.get("/tickets/user").then((response) => {
            setTickets(response.data);
        }).catch((error) => {
            alert("Failed to fetch tickets: " + error.response.data.message);
        });
    }, []);

    return (
        <div>
            <h2>My Tickets</h2>
            {tickets.map((ticket) => (
                <div key={ticket.id}>
                    <h3>{ticket.title}</h3>
                    <p>{ticket.description}</p>
                    <p>Status: {ticket.status}</p>
                    <p>Priority: {ticket.priority}</p>
                </div>
            ))}

        </div>
    );
} 
export default MyTickets;
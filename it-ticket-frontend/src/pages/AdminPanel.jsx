import {useEffect , useState} from "react";
import api from "../services/api";

function AdminPanel() {
    const [tickets, setTickets] = useState([]);

    
    useEffect(() => {
        api.get("/tickets").then((response) => {
            setTickets(response.data);
        }).catch((error) => {
            alert("Failed to fetch tickets: " + error.response.data.message);
        });
    }, []);
    
    const assignTicket = async (ticketId) => {
        await api.put(`/tickets/assign/${ticketId}`);
        alert("Assigned!");
    };

     const resolveTicket = async (ticketId) => {
      await api.put(`/tickets/status/${ticketId}?status=RESOLVED`);
      alert("Resolved!");
    };

    return (
        <div>
            <h2>Admin Panel</h2>

            {tickets.map((ticket) => (
                <div key={ticket.id}>
                    <h3>{ticket.title}</h3>
                    <p>Status: {ticket.status}</p>
                    <p>Priority: {ticket.priority}</p>

                    <button onClick={()=> assignTicket(ticket.id)}>Assign</button>
                    <button onClick={()=> resolveTicket(ticket.id)}>Resolve</button> 
                </div>
            ))}

        </div>
    );
}
export default AdminPanel;
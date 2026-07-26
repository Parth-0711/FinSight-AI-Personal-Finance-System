import { useState } from "react";
import { sendMessage } from "../../services/chatService";

function Chatbot() {

    const [isOpen, setIsOpen] = useState(false);

    const [message, setMessage] = useState("");

    const [messages, setMessages] = useState([]);

    const handleSend = async () => {

        if (!message.trim()) return;

        const userMessage = {
            sender: "user",
            text: message
        };

        setMessages(prev => [...prev, userMessage]);

        try {

            const response =
                await sendMessage(message);

            const botMessage = {
                sender: "bot",
                text: response.reply
            };

            setMessages(prev => [
                ...prev,
                botMessage
            ]);

        } catch (error) {

            console.log(error);
        }

        setMessage("");
    };

    return (
        <>
            <button
                className="btn btn-primary position-fixed"
                style={{
                    bottom: "20px",
                    right: "20px",
                    zIndex: 1000
                }}
                onClick={() => setIsOpen(!isOpen)}
            >
                💬 AI Assistant
            </button>

            {isOpen && (
                <div
                    className="card position-fixed"
                    style={{
                        width: "350px",
                        height: "450px",
                        bottom: "80px",
                        right: "20px",
                        zIndex: 1000
                    }}
                >
                    <div className="card-header">
                        FinSight AI Assistant
                    </div>

                    <div
                        className="card-body"
                        style={{
                            overflowY: "auto"
                        }}
                    >
                        {messages.map((msg, index) => (
                            <div
                                key={index}
                                className={
                                    msg.sender === "user"
                                        ? "text-end mb-2"
                                        : "text-start mb-2"
                                }
                            >
                                <span
                                    className="badge bg-secondary text-wrap"
                                    style={{
                                        whiteSpace: "normal",
                                        maxWidth: "250px",
                                        display: "inline-block",
                                        textAlign: "left"
                                    }}
                                >
                                    {msg.text}
                                </span>
                            </div>
                        ))}
                    </div>

                    <div className="card-footer">
                        <input
                            className="form-control mb-2"
                            value={message}
                            onChange={(e) =>
                                setMessage(e.target.value)
                            }
                        onKeyDown={(e) => {
                            if (e.key === "Enter" && message.trim()) {
                                handleSend();
                            }
                        }}
                            placeholder="Ask me anything..."
                        />

                        <button
                            className="btn btn-success w-100"
                            onClick={handleSend}
                        >
                            Send
                        </button>
                    </div>
                </div>
            )}
        </>
    );
}

export default Chatbot;
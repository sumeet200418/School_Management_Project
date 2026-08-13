import { FaSignOutAlt } from "react-icons/fa";
import { useNavigate } from "react-router-dom";
import { logout } from "../services/authService";

export default function Navbar() {
  const navigate = useNavigate();
  const user = JSON.parse(localStorage.getItem("user") || "null");
  const handleLogout = () => { logout(); navigate("/login", { replace: true }); };
  return <header className="topbar"><div><h5>School Management System</h5><small>{user?.message === "login successfull" ? "Administrator" : "Administrator"}</small></div><button className="btn btn-outline-danger" onClick={handleLogout}><FaSignOutAlt /> Logout</button></header>;
}

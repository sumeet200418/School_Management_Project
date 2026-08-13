import { NavLink } from "react-router-dom";
import { FaTachometerAlt, FaUserGraduate, FaChalkboardTeacher, FaSchool, FaLayerGroup, FaBook, FaCalendarCheck, FaClipboardList, FaChartBar } from "react-icons/fa";

const items = [
  ["/dashboard", "Dashboard", FaTachometerAlt],
  ["/students", "Students", FaUserGraduate],
  ["/teachers", "Teachers", FaChalkboardTeacher],
  ["/classes", "Classes", FaSchool],
  ["/sections", "Sections", FaLayerGroup],
  ["/subjects", "Subjects", FaBook],
  ["/attendance", "Attendance", FaCalendarCheck],
  ["/exams", "Exams", FaClipboardList],
  ["/results", "Results", FaChartBar],
];

export default function Sidebar() {
  return <aside className="sidebar"><h3>School ERP</h3><nav>{items.map(([to,label,Icon]) => <NavLink key={to} to={to} className={({isActive}) => isActive ? "nav-item active" : "nav-item"}><Icon /> <span>{label}</span></NavLink>)}</nav></aside>;
}

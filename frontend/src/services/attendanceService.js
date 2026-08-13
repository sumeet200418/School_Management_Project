import api from "./api";
export const getAttendanceByStudent = (studentId) => api.get(`/attendance/student/${studentId}`);
export const getAttendanceByDate = (date) => api.get(`/attendance/date/${date}`);

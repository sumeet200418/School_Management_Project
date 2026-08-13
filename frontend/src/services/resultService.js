import api from "./api";
export const getResultsByStudent = (studentId) => api.get(`/results/student/${studentId}`);
export const getResultsByExam = (examId) => api.get(`/results/exam/${examId}`);

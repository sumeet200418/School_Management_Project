import api from "./api";
import { endpoints } from "./resourceService";
export const searchTeacherByName = (name) => api.get(`${endpoints.teachers}/search/name/${encodeURIComponent(name)}`);
export const searchTeacherByEmail = (email) => api.get(`${endpoints.teachers}/search/email/${encodeURIComponent(email)}`);
export const searchTeacherById = (id) => api.get(`${endpoints.teachers}/search/teacherId/${encodeURIComponent(id)}`);
export const assignTeacherSubject = (teacherId, subjectId) => api.post(`${endpoints.teachers}/${teacherId}/subjects/${subjectId}`);
export const getTeacherSubjects = (teacherId) => api.get(`${endpoints.teachers}/${teacherId}/subjects`);
export const removeTeacherSubject = (teacherId, subjectId) => api.delete(`${endpoints.teachers}/${teacherId}/subjects/${subjectId}`);

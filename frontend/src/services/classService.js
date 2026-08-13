import api from "./api";
import { endpoints } from "./resourceService";
export const assignClassSubject = (classId, subjectId) => api.post(`${endpoints.classes}/${classId}/subjects/${subjectId}`);
export const getClassSubjects = (classId) => api.get(`${endpoints.classes}/${classId}/subjects`);
export const removeClassSubject = (classId, subjectId) => api.delete(`${endpoints.classes}/${classId}/subjects/${subjectId}`);

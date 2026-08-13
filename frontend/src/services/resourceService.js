import api from "./api";

export const endpoints = {
  students: "/students",
  teachers: "/teachers",
  classes: "/classes",
  sections: "/sections",
  subjects: "/subjects",
  exams: "/exams",
  attendance: "/attendance",
  results: "/results",
};

export const getResource = (resource) => api.get(endpoints[resource]);
export const getResourceById = (resource, id) => api.get(`${endpoints[resource]}/${id}`);
export const createResource = (resource, data) => api.post(endpoints[resource], data);
export const updateResource = (resource, id, data) => api.put(`${endpoints[resource]}/${id}`, data);
export const deleteResource = (resource, id) => api.delete(`${endpoints[resource]}/${id}`);
export const getPage = (resource, page = 0, size = 5, sortBy) => {
  const params = { page, size };
  if (sortBy) params.sortBy = sortBy;
  return api.get(`${endpoints[resource]}/page`, { params });
};

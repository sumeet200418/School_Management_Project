import api from "./api";

const upload = (url, file) => {

    const formData = new FormData();

    formData.append("file", file);

    return api.post(url, formData, {
        headers: {
            "Content-Type": "multipart/form-data"
        }
    });
};

export const uploadStudentPhoto = (id, file) =>
    upload(`/upload/student/${id}`, file);

export const uploadTeacherPhoto = (id, file) =>
    upload(`/upload/teacher/${id}`, file);
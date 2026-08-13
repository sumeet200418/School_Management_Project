import api from "./api";

export const uploadStudentPhoto = (studentId, file) => {

    const formData = new FormData();

    formData.append("file", file);

    return api.post(
        `/upload/student/${studentId}`,
        formData,
        {
            headers: {
                "Content-Type": "multipart/form-data"
            }
        }
    );
};

export const uploadTeacherPhoto = (teacherId, file) => {

    const formData = new FormData();

    formData.append("file", file);

    return api.post(
        `/upload/teacher/${teacherId}`,
        formData,
        {
            headers: {
                "Content-Type": "multipart/form-data"
            }
        }
    );
};
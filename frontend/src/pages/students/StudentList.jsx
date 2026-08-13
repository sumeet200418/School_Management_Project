import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

import {
    getResource,
    deleteResource
} from "../../services/resourceService";

import api from "../../services/api";


function StudentList() {

    const navigate = useNavigate();

    // =========================================================
    // STATE
    // =========================================================

    const [students, setStudents] = useState([]);

    const [loading, setLoading] = useState(true);

    const [error, setError] = useState("");

    const [searchType, setSearchType] = useState("name");

    const [searchValue, setSearchValue] = useState("");

    const [searchLoading, setSearchLoading] = useState(false);


    // =========================================================
    // LOAD ALL STUDENTS
    // =========================================================

    const loadStudents = async () => {

        try {

            setLoading(true);

            setError("");

            const response = await getResource("students");

            setStudents(response.data || []);

        } catch (error) {

            console.error(
                "Error loading students:",
                error
            );

            setError(
                error.response?.data?.message ||
                "Failed to load students."
            );

        } finally {

            setLoading(false);

        }
    };


    // =========================================================
    // LOAD STUDENTS WHEN PAGE OPENS
    // =========================================================

    useEffect(() => {

        loadStudents();

    }, []);


    // =========================================================
    // SEARCH
    // =========================================================

    const handleSearch = async (event) => {

        event.preventDefault();

        if (!searchValue.trim()) {

            loadStudents();

            return;
        }

        try {

            setSearchLoading(true);

            setError("");

            let response;


            // -------------------------------------------------
            // SEARCH BY NAME
            // Backend:
            // GET /api/students/search/name/{name}
            // Returns List<StudentResponse>
            // -------------------------------------------------

            if (searchType === "name") {

                response = await api.get(
                    `/students/search/name/${encodeURIComponent(
                        searchValue.trim()
                    )}`
                );

                setStudents(response.data || []);

            }


            // -------------------------------------------------
            // SEARCH BY EMAIL
            // Backend:
            // GET /api/students/search/email/{email}
            // Returns StudentResponse
            // -------------------------------------------------

            else if (searchType === "email") {

                response = await api.get(
                    `/students/search/email/${encodeURIComponent(
                        searchValue.trim()
                    )}`
                );

                if (response.data) {

                    setStudents([response.data]);

                } else {

                    setStudents([]);

                }

            }


            // -------------------------------------------------
            // SEARCH BY STUDENT ID
            // Backend:
            // GET /api/students/search/studentId/{studentId}
            // Returns StudentResponse
            // -------------------------------------------------

            else if (searchType === "studentId") {

                response = await api.get(
                    `/students/search/studentId/${encodeURIComponent(
                        searchValue.trim()
                    )}`
                );

                if (response.data) {

                    setStudents([response.data]);

                } else {

                    setStudents([]);

                }

            }

        } catch (error) {

            console.error(
                "Search error:",
                error
            );

            if (error.response?.status === 404) {

                setStudents([]);

                setError("Student not found.");

            } else {

                setStudents([]);

                setError(
                    error.response?.data?.message ||
                    "Failed to search students."
                );

            }

        } finally {

            setSearchLoading(false);

        }
    };


    // =========================================================
    // CLEAR SEARCH
    // =========================================================

    const handleClearSearch = () => {

        setSearchValue("");

        setError("");

        loadStudents();

    };


    // =========================================================
    // DELETE STUDENT
    // =========================================================

    const handleDelete = async (id) => {

        const confirmDelete = window.confirm(
            "Are you sure you want to delete this student?"
        );

        if (!confirmDelete) {

            return;

        }

        try {

            setError("");

            await deleteResource(
                "students",
                id
            );

            alert(
                "Student deleted successfully."
            );

            await loadStudents();

        } catch (error) {

            console.error(
                "Delete student error:",
                error
            );

            setError(
                error.response?.data?.message ||
                "Failed to delete student."
            );

        }
    };


    // =========================================================
    // EDIT STUDENT
    // =========================================================

    const handleEdit = (id) => {

        navigate(`/students/edit/${id}`);

    };


    // =========================================================
    // UPLOAD STUDENT PHOTO
    // =========================================================

    const handlePhotoUpload = (id) => {

        navigate(`/students/${id}/photo`);

    };


    // =========================================================
    // LOADING
    // =========================================================

    if (loading) {

        return (

            <div className="text-center mt-5">

                <div
                    className="spinner-border text-primary"
                    role="status"
                >
                </div>

                <p className="mt-3">
                    Loading students...
                </p>

            </div>

        );

    }


    // =========================================================
    // PAGE
    // =========================================================

    return (

        <div>

            {/* =================================================
                PAGE HEADER
            ================================================= */}

            <div className="page-heading">

                <div>

                    <h2>
                        Students
                    </h2>

                    <p className="text-muted">
                        Manage students
                    </p>

                </div>


                <div>

                    <button
                        type="button"
                        className="btn btn-primary"
                        onClick={() =>
                            navigate("/students/add")
                        }
                    >

                        + Add Student

                    </button>

                </div>

            </div>


            {/* =================================================
                ERROR MESSAGE
            ================================================= */}

            {error && (

                <div
                    className="alert alert-danger"
                    role="alert"
                >

                    {error}

                </div>

            )}


            {/* =================================================
                SEARCH CARD
            ================================================= */}

            <div className="card border-0 shadow-sm mb-4">

                <div className="card-body">

                    <form
                        onSubmit={handleSearch}
                    >

                        <div className="row g-3 align-items-end">


                            {/* SEARCH TYPE */}

                            <div className="col-md-3">

                                <label className="form-label">

                                    Search By

                                </label>

                                <select
                                    className="form-select"
                                    value={searchType}
                                    onChange={(event) =>
                                        setSearchType(
                                            event.target.value
                                        )
                                    }
                                >

                                    <option value="name">
                                        Name
                                    </option>

                                    <option value="email">
                                        Email
                                    </option>

                                    <option value="studentId">
                                        Student ID
                                    </option>

                                </select>

                            </div>


                            {/* SEARCH INPUT */}

                            <div className="col-md-5">

                                <label className="form-label">

                                    Search

                                </label>

                                <input
                                    type="text"
                                    className="form-control"
                                    value={searchValue}
                                    onChange={(event) =>
                                        setSearchValue(
                                            event.target.value
                                        )
                                    }
                                    placeholder={
                                        searchType === "name"
                                            ? "Enter student name"
                                            : searchType === "email"
                                                ? "Enter email"
                                                : "Enter student ID"
                                    }
                                />

                            </div>


                            {/* SEARCH BUTTON */}

                            <div className="col-md-2">

                                <button
                                    type="submit"
                                    className="btn btn-primary w-100"
                                    disabled={searchLoading}
                                >

                                    {searchLoading
                                        ? "Searching..."
                                        : "Search"}

                                </button>

                            </div>


                            {/* CLEAR BUTTON */}

                            <div className="col-md-2">

                                <button
                                    type="button"
                                    className="btn btn-secondary w-100"
                                    onClick={handleClearSearch}
                                >

                                    Clear

                                </button>

                            </div>

                        </div>

                    </form>

                </div>

            </div>


            {/* =================================================
                STUDENT TABLE
            ================================================= */}

            <div className="card border-0 shadow-sm">

                <div className="card-body">


                    {/* TABLE HEADER */}

                    <div className="d-flex justify-content-between align-items-center mb-3">

                        <h5 className="mb-0">

                            Student List

                        </h5>


                        <button
                            type="button"
                            className="btn btn-outline-primary btn-sm"
                            onClick={loadStudents}
                        >

                            Refresh

                        </button>

                    </div>


                    {/* TABLE */}

                    <div className="table-responsive">

                        <table className="table table-hover align-middle">

                            <thead>

                                <tr>

                                    <th>
                                        ID
                                    </th>

                                    <th>
                                        Photo
                                    </th>

                                    <th>
                                        Student ID
                                    </th>

                                    <th>
                                        First Name
                                    </th>

                                    <th>
                                        Last Name
                                    </th>

                                    <th>
                                        Email
                                    </th>

                                    <th>
                                        Phone
                                    </th>

                                    <th>
                                        Gender
                                    </th>

                                    <th>
                                        Date of Birth
                                    </th>

                                    <th>
                                        Address
                                    </th>

                                    <th>
                                        Class
                                    </th>

                                    <th>
                                        Section
                                    </th>

                                    <th>
                                        Admission Date
                                    </th>

                                    <th>
                                        Status
                                    </th>

                                    <th>
                                        Actions
                                    </th>

                                </tr>

                            </thead>


                            <tbody>

                                {/* =================================
                                    NO STUDENTS
                                ================================= */}

                                {students.length === 0 ? (

                                    <tr>

                                        <td
                                            colSpan="15"
                                            className="text-center py-4"
                                        >

                                            No students found.

                                        </td>

                                    </tr>

                                ) : (

                                    students.map((student) => (

                                        <tr
                                            key={student.id}
                                        >

                                            {/* ID */}

                                            <td>
                                                {student.id}
                                            </td>


                                            {/* PHOTO */}

                                            <td>

                                                {student.photo ? (

                                                    <span
                                                        className="text-success"
                                                    >

                                                        Uploaded

                                                    </span>

                                                ) : (

                                                    <span
                                                        className="text-muted"
                                                    >

                                                        No Photo

                                                    </span>

                                                )}

                                            </td>


                                            {/* STUDENT ID */}

                                            <td>
                                                {student.studentId || "-"}
                                            </td>


                                            {/* FIRST NAME */}

                                            <td>
                                                {student.firstName || "-"}
                                            </td>


                                            {/* LAST NAME */}

                                            <td>
                                                {student.lastName || "-"}
                                            </td>


                                            {/* EMAIL */}

                                            <td>
                                                {student.email || "-"}
                                            </td>


                                            {/* PHONE */}

                                            <td>
                                                {student.phone || "-"}
                                            </td>


                                            {/* GENDER */}

                                            <td>
                                                {student.gender || "-"}
                                            </td>


                                            {/* DATE OF BIRTH */}

                                            <td>
                                                {student.dateOfBirth || "-"}
                                            </td>


                                            {/* ADDRESS */}

                                            <td>
                                                {student.address || "-"}
                                            </td>


                                            {/* CLASS */}

                                            <td>
                                                {student.className || "-"}
                                            </td>


                                            {/* SECTION */}

                                            <td>
                                                {student.sectionName || "-"}
                                            </td>


                                            {/* ADMISSION DATE */}

                                            <td>
                                                {student.admissionDate || "-"}
                                            </td>


                                            {/* STATUS */}

                                            <td>

                                                {student.status ? (

                                                    <span className="badge bg-success">
                                                        Active
                                                    </span>

                                                ) : (

                                                    <span className="badge bg-danger">
                                                        Inactive
                                                    </span>

                                                )}

                                            </td>


                                            {/* ACTIONS */}

                                            <td>

                                                <div className="d-flex gap-2 flex-wrap">


                                                    {/* EDIT */}

                                                    <button
                                                        type="button"
                                                        className="btn btn-sm btn-outline-primary"
                                                        onClick={() =>
                                                            handleEdit(
                                                                student.id
                                                            )
                                                        }
                                                    >

                                                        Edit

                                                    </button>


                                                    {/* PHOTO */}

                                                    <button
                                                        type="button"
                                                        className="btn btn-sm btn-outline-success"
                                                        onClick={() =>
                                                            handlePhotoUpload(
                                                                student.id
                                                            )
                                                        }
                                                    >

                                                        Photo

                                                    </button>


                                                    {/* DELETE */}

                                                    <button
                                                        type="button"
                                                        className="btn btn-sm btn-outline-danger"
                                                        onClick={() =>
                                                            handleDelete(
                                                                student.id
                                                            )
                                                        }
                                                    >

                                                        Delete

                                                    </button>

                                                </div>

                                            </td>

                                        </tr>

                                    ))

                                )}

                            </tbody>

                        </table>

                    </div>

                </div>

            </div>

        </div>

    );

}


export default StudentList;
